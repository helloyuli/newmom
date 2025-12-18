package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.modify.BedDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.BedDetailViewDto;
import com.cnatii.mom.common.data.client.DataDeviceClient;
import com.cnatii.mom.common.data.client.DataDevicePersonClient;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
import com.cnatii.mom.common.enums.crop.CropStatus;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.enums.data.DevicePersonType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ProductCropPlanTimesClient;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.BedDetailMapper;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailMapper;
import com.cnatii.mom.crop.service.BedDetailService;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪指令床次表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@Service
public class BedDetailServiceImpl implements BedDetailService {

    private final BedDetailBiz biz;

    private final InstructSpreaderDetailBiz instructSpreaderDetailBiz;

    private final ProductCropPlanTimesClient productCropPlanTimesClient;

    private final CropInstructFormBiz cropInstructFormBiz;
    private final InstructFormAllocationBiz instructFormAllocationBiz;

    private final InstructFromAllBiz instructFromAllBiz;
    private final DataDeviceClient dataDeviceClient;

    @Resource
    private DeviceBindBiz deviceBindBiz;

    @Resource
    private DataDevicePersonClient dataDevicePersonClient;

    @Autowired
    public BedDetailServiceImpl(BedDetailBiz biz, InstructSpreaderDetailBiz instructSpreaderDetailBiz
            , ProductCropPlanTimesClient productCropPlanTimesClient, CropInstructFormBiz cropInstructFormBiz
            , InstructFormAllocationBiz instructFormAllocationBiz, InstructFromAllBiz instructFromAllBiz, DataDeviceClient dataDeviceClient) {
        this.biz = biz;
        this.instructSpreaderDetailBiz = instructSpreaderDetailBiz;
        this.productCropPlanTimesClient = productCropPlanTimesClient;
        this.cropInstructFormBiz = cropInstructFormBiz;
        this.instructFormAllocationBiz = instructFormAllocationBiz;
        this.instructFromAllBiz = instructFromAllBiz;
        this.dataDeviceClient = dataDeviceClient;
    }

    /**
     * 分页查询
     *
     * @param queryBedDetailDto 查询床详细信息dto
     * @return {@link PageInfo}<{@link BedDetailViewDto}>
     */
    @Override
    public PageInfo<BedDetailViewDto> queryPage(BedDetailQueryDto queryBedDetailDto) {

        Map<String, String> instructFormMap = new HashMap<>();
        if (CollUtil.isNotEmpty(queryBedDetailDto.getSpreaderCodeList())) {
            List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().spreaderIdList(queryBedDetailDto.getSpreaderCodeList()).build());
            if (CollUtil.isEmpty(cropInstructFormList)) {
                return null;
            }
            instructFormMap = cropInstructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, CropInstructForm::getSpreaderId));
            List<String> instructFormIdList = cropInstructFormList.stream().map(CropInstructForm::getId).collect(Collectors.toList());
            queryBedDetailDto.setInstructFormIdList(instructFormIdList);
        }

        PageInfo<BedDetailViewDto> pageInfo = biz.queryBedDetailPage(queryBedDetailDto);
        if (pageInfo == null) {
            return null;
        }

        // 赋值拉布机名称
        List<DataDeviceViewDto> dataDeviceViewDtoList = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceCodeList(queryBedDetailDto.getSpreaderCodeList()).build());
        Map<String, String> deviceMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dataDeviceViewDtoList)) {
            deviceMap = dataDeviceViewDtoList.stream().collect(Collectors.toMap(DataDeviceViewDto::getDeviceCode, DataDeviceViewDto::getDeviceName));
        }

        // 如果没有根据拉布机去筛选 则需要通过裁剪任务主键去查询拉布机数据
        if (MapUtil.isEmpty(instructFormMap)) {
            List<String> insteuctFormIdList = pageInfo.getList().stream().map(BedDetailViewDto::getInstructFormId).distinct().collect(Collectors.toList());
            List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(insteuctFormIdList).build());
            instructFormMap = cropInstructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, CropInstructForm::getSpreaderId));
        }

        if (MapUtil.isEmpty(deviceMap) || MapUtil.isEmpty(instructFormMap)) {
            initListResult(pageInfo.getList());
            return pageInfo;
        }

        for (BedDetailViewDto model : pageInfo.getList()) {
            model.setSpreaderName(deviceMap.get(instructFormMap.get(model.getInstructFormId())));
        }

        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 查询裁剪报工新列表
     *
     * @param queryBedDetailDto
     * @return
     */
    @Override
    public PageInfo<BedDetailViewDto> queryCropNewPage(BedDetailQueryDto queryBedDetailDto) {

        if (CollUtil.isEmpty(queryBedDetailDto.getSpreaderCodeList())) {
            throw new ServiceException("拉布机必填");
        }

        //拉布机前置条件处理
        if (queryCriteria(queryBedDetailDto)) {
            return null;
        }

        PageInfo<BedDetailViewDto> pageInfo = biz.queryBedDetailPage(queryBedDetailDto);
        if (pageInfo == null) {
            return null;
        }

        List<BedDetailViewDto> infoList = pageInfo.getList();

        // 过滤掉裁剪任务单 为空的数据
        Map<String, CropInstructForm> instructFormMap = new HashMap<>();
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(infoList.stream().map(BedDetailViewDto::getInstructFormId).distinct().collect(Collectors.toList())).build());
        if (CollUtil.isNotEmpty(cropInstructFormList)){
            instructFormMap = cropInstructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));
        }
        Map<String, CropInstructForm> finalInstructFormMap = instructFormMap;
        infoList.removeIf(next -> !finalInstructFormMap.containsKey(next.getInstructFormId()));
        // 封装响应数据
        encapsulateResponseData(infoList);

        return pageInfo;
    }

    /**
     * 封装响应数据
     *
     * @param infoList 信息列表
     * @author lifuhao
     * @date 2024/11/21 10:54:08
     */
    private void encapsulateResponseData(List<BedDetailViewDto> infoList) {
        // 如果没有根据拉布机去筛选 则需要通过裁剪任务主键去查询拉布机数据
        Map<String, CropInstructForm> instructFormMap = new HashMap<>();
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(infoList.stream().map(BedDetailViewDto::getInstructFormId).distinct().collect(Collectors.toList())).build());
        if (CollUtil.isNotEmpty(cropInstructFormList)){
            instructFormMap = cropInstructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));
        }

        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().instructFormIdList(infoList.stream().map(BedDetailViewDto::getInstructFormId).distinct().collect(Collectors.toList())).build());
        Map<String, List<InstructFormAllocation>> instructFormAllMap = new HashMap<>();
        if (CollUtil.isNotEmpty(instructFormAllocations)){
            instructFormAllMap = instructFormAllocations.stream().collect(Collectors.groupingBy(InstructFormAllocation::getInstructFormId));
        }


        List<String> timesIdList = infoList.stream().map(BedDetailViewDto::getCropPlanTimesId).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, ProductCropPlanTimesViewDto> timesMap = new HashMap<>();
        if (CollUtil.isNotEmpty(timesIdList)) {
            List<ProductCropPlanTimesViewDto> cropPlanTimesList = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().idList(timesIdList).build());
            if (CollUtil.isNotEmpty(cropPlanTimesList)) {
                timesMap = cropPlanTimesList.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));
            }
        }

        for (BedDetailViewDto bedDetailViewDto : infoList) {

            String instructFormId = bedDetailViewDto.getInstructFormId();

            CropInstructForm instructForm = new CropInstructForm();
            if (instructFormMap.containsKey(instructFormId)){
               instructForm = instructFormMap.get(instructFormId);
            }

            // 封装拉布机名称
            if (instructFormAllMap.containsKey(instructFormId)){
                InstructFormAllocation instructFormAllocation = instructFormAllMap.get(instructFormId).get(0);
                bedDetailViewDto.setSpreaderName(instructFormAllocation.getSpreaderName());
                bedDetailViewDto.setSpreaderCode(instructFormAllocation.getSpreaderId());
            }else {
                bedDetailViewDto.setSpreaderName(instructForm.getSpreaderName());
                bedDetailViewDto.setSpreaderCode(instructForm.getSpreaderId());
            }

            //bom物料颜色
            bedDetailViewDto.setItemColour(instructForm.getItemColour());
            bedDetailViewDto.setFlowingId(instructForm.getFlowingId());
            //尺码
            if (CollUtil.isNotEmpty(timesMap) && StrUtil.isNotBlank(instructForm.getCropPlanTimesId())) {
                ProductCropPlanTimesViewDto times = timesMap.get(bedDetailViewDto.getCropPlanTimesId());
                if (times != null) {
                    if (CollUtil.isNotEmpty(times.getTimesDetailList())) {
                        bedDetailViewDto.setSizeMarker(times.getTimesDetailList().stream().map(i -> i.getMeasures() + "*" + i.getSizeMarker()).collect(Collectors.joining(",")));
                    }
                }
            }

        }
    }

    private boolean queryCriteria(BedDetailQueryDto queryBedDetailDto) {
        //按照拉布机查询拉布任务分配数据
        InstructFormAllocationQueryDto allocationQueryDto = InstructFormAllocationQueryDto.builder().build();
        allocationQueryDto.setSpreaderIdList(queryBedDetailDto.getSpreaderCodeList());
        //查询拉布为全部状态和部分拉布状态(裁剪报工只能查部分拉布和全部拉布的数据)
        allocationQueryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.PARTSPREADER.getValue().byteValue(), SpreaderStatus.ONSPREADER.getValue().byteValue()));
        //查询待裁剪和部分裁剪
        allocationQueryDto.setCropStatusList(Arrays.asList(CropStatus.WAITCROP.getValue().byteValue(), CropStatus.PARTCROP.getValue().byteValue()));
        allocationQueryDto.setFlowingId(queryBedDetailDto.getFlowingId());
        allocationQueryDto.setModelCode(queryBedDetailDto.getModelCode());
        List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(allocationQueryDto);
        if (CollUtil.isEmpty(formAllocations)) {
            return true;
        }
        queryBedDetailDto.setInstructFormIdList(formAllocations.stream().sorted(Comparator.comparing(InstructFormAllocation::getCreateTime).reversed()).map(InstructFormAllocation::getInstructFormId).collect(Collectors.toList()));
        return false;
    }

    /**
     * 查询裁剪弹出提示
     *
     * @param bedDetailQueryDto 床详细信息查询dto
     * @return {@link ObjectNode }
     * @author lifuhao
     * @date 2024/11/21 10:15:58
     */
    @Override
    public ObjectNode queryCropPopUpPrompt(BedDetailQueryDto bedDetailQueryDto) {
        if (CollUtil.isEmpty(bedDetailQueryDto.getSpreaderCodeList())) {
            throw new ServiceException("拉布机必填");
        }

        //拉布机前置条件处理
        if (queryCriteria(bedDetailQueryDto)) {
            return null;
        }
        ObjectNode returnNode = JsonUtils.createJson();
        if (CollUtil.isNotEmpty(bedDetailQueryDto.getInstructFormIdList())){
            bedDetailQueryDto.setInstructFormIdList(Collections.singletonList(bedDetailQueryDto.getInstructFormIdList().get(0)));
        }
        List<BedDetail> bedDetails = biz.queryList(bedDetailQueryDto);
        // 取最近的一条数据
        if (CollUtil.isNotEmpty(bedDetails)) {
            BedDetail bedDetail = bedDetails.stream().sorted(Comparator.comparing(BedDetail::getCreateTime).reversed()).findFirst().orElse(null);
            if (!Objects.isNull(bedDetail)) {
                CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(bedDetail.getInstructFormId());
                String flowingId = "";
                if (!Objects.isNull(cropInstructForm)){
                    flowingId = cropInstructForm.getFlowingId().toString();
                }
                returnNode.putPOJO("message",bedDetail.getModelCode()+"款"+bedDetail.getPartCode()+"布种" +
                        ",裁次:"+bedDetail.getCropTimes()+"任务ID:"+flowingId + ","+LocalDateTimeUtil.format(bedDetail.getCreateTime(),"yyyy-MM-dd HH:mm:ss")+"拉布完成，请及时裁剪");

                // 获取 相同裁次和款 所有的裁剪指令床次信息
                List<BedDetail> bedDetailList = biz.queryList(BedDetailQueryDto.builder().cropFlag(false).modelCode(bedDetail.getModelCode()).cropTimes(bedDetail.getCropTimes()).build());
                List<BedDetailViewDto> bedDetailViewDtos = BedDetailMapper.INSTANCE.entityList2ViewDtoList(bedDetailList);
                encapsulateResponseData(bedDetailViewDtos);

                returnNode.putPOJO("voList",bedDetailViewDtos);
            }else {
                returnNode.putPOJO("message",null).putPOJO("voList",null);
            }
        }else {
            returnNode.putPOJO("message",null).putPOJO("voList",null);
            return returnNode;
        }

        return returnNode;
    }

    @Override
    public List<BedDetailViewDto> queryCropNewList(BedDetailQueryDto queryBedDetailDto) {

        //拉布机前置条件处理
        if (StrUtil.isNotBlank(queryBedDetailDto.getSpreaderCode())){
            queryBedDetailDto.setSpreaderCodeList(Collections.singletonList(queryBedDetailDto.getSpreaderCode()));
        }
        if (queryCriteria(queryBedDetailDto)) {
            return null;
        }
        BedDetailQueryDto bedDetailQueryDto = new BedDetailQueryDto();
        bedDetailQueryDto.setModelCode(queryBedDetailDto.getModelCode());
        if (CollUtil.isNotEmpty(queryBedDetailDto.getSpreaderCodeList())){
            bedDetailQueryDto.setSpreaderCodeList(queryBedDetailDto.getSpreaderCodeList());
        }
        if (CollUtil.isEmpty(bedDetailQueryDto.getSpreaderCodeList())) {
            throw new ServiceException("拉布机必填");
        }
        bedDetailQueryDto.setCropTimes(queryBedDetailDto.getCropTimes());

        List<BedDetail> bedDetailList = biz.queryList(bedDetailQueryDto);
        if (CollUtil.isEmpty(bedDetailList)) {
            return null;
        }

        List<BedDetailViewDto> infoList = BedDetailMapper.INSTANCE.entityList2ViewDtoList(bedDetailList);

        // 封装响应数据
        encapsulateResponseData(infoList);

        return infoList;
    }

    /**
     * 通过主键查询数据
     *
     * @param id id
     * @return {@link BedDetailViewDto}
     */
    @Override
    public BedDetailViewDto queryById(String id) {
        BedDetail bedDetail = biz.queryById(id);
        if (bedDetail == null) {
            return null;
        }
        BedDetailViewDto viewDto = BedDetailMapper.INSTANCE.entity2ViewDto(bedDetail);
        initVoResult(viewDto);
        return viewDto;
    }

    /**
     * 裁剪开始
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean cropStart(BedDetailModifyDto modifyDto) {
        List<String> bedDetailIdList = modifyDto.getIdList();


        List<BedDetail> bedDetails = biz.queryList(BedDetailQueryDto.builder().idList(bedDetailIdList).build());

        //更新裁剪任务的裁剪实际时间
        List<String> instructFormIdList = bedDetails.stream().map(BedDetail::getInstructFormId).toList();
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
        for (CropInstructForm instructForm : cropInstructFormList) {
            if (instructForm.getCropRealityStartTime() == null) {
                instructForm.setCropRealityStartTime(LocalDateTime.now());
                cropInstructFormBiz.updateById(instructForm);
            }
        }

        //更新裁剪任务分配的状态
        List<String> instructFormAllocationIdList = bedDetails.stream().map(BedDetail::getCropInstructFormAllocationId).toList();
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().idList(instructFormAllocationIdList).build());
        for (InstructFormAllocation instructFormAllocation : instructFormAllocations) {
            if (instructFormAllocation.getCropRealityStartTime() == null) {
                instructFormAllocation.setCropRealityStartTime(LocalDateTime.now());
                instructFormAllocationBiz.updateById(instructFormAllocation);
            }
        }


        List<BedDetail> details = new ArrayList<>();
        bedDetails.forEach(f -> {
            if (f.getCropBeginTime() == null) {
                f.setCropBeginTime(LocalDateTime.now());
                details.add(f);
            }
        });
        //都是已经开始裁剪的数据，不需要变了
        if (CollUtil.isEmpty(details)) {
            return true;
        }
        return biz.updateBatchById(details);
/**
 //裁剪报工改为多选了
 BedDetail bedDetail = biz.queryById(modifyDto.getId());

 CropInstructForm instructForm = cropInstructFormBiz.queryById(bedDetail.getInstructFormId());
 if (instructForm.getCropRealityStartTime() == null) {
 instructForm.setCropRealityStartTime(LocalDateTime.now());
 cropInstructFormBiz.updateById(instructForm);
 }
 modifyDto.setCropBeginTime(LocalDateTime.now());
 return biz.update(modifyDto);
 */
    }
/*

    */
/**
     * 裁剪结束
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     *//*

    @Override
    public Boolean cropEnd(BedDetailModifyDto modifyDto) {

        List<String> idList = modifyDto.getIdList();
        List<BedDetail> bedDetails = biz.queryList(BedDetailQueryDto.builder().idList(idList).build());

        //1、查询前置处理
        //更新拉布数据
        List<String> instructFormIdList = bedDetails.stream().map(BedDetail::getInstructFormId).distinct().toList();
        //查询全部对应的拉布任务
        List<CropInstructForm> cropInstructForms = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());

//        List<String> cropInstructFormList = cropInstructForms.stream().map(CropInstructForm::getId).toList();
        //查询出所有的拉布记录
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder()
                .instructFormIdList(instructFormIdList).build());
        if (CollUtil.isEmpty(instructSpreaderDetails)) {
            throw new ServiceException("数据异常");
        }
        Map<String, List<InstructSpreaderDetail>> instructSpreaderDetailGroup = instructSpreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getInstructFormId));


        //2、更新裁剪任务、拉布详情的裁剪数据
        Map<String, List<BedDetail>> bedDetailFormGroup = bedDetails.stream().collect(Collectors.groupingBy(BedDetail::getInstructFormId));
        for (Map.Entry<String, List<BedDetail>> entry : bedDetailFormGroup.entrySet()) {
            String instructFormId = entry.getKey();

            //床次列表
            List<Integer> bedNumList = entry.getValue().stream().map(BedDetail::getBedNum).toList();

            //当前裁剪任务下所有的裁剪拉布数据
            List<InstructSpreaderDetail> spreaderDetailList = instructSpreaderDetailGroup.get(instructFormId);
            //当前指令结束床次
            List<InstructSpreaderDetail> spreaderDetails = spreaderDetailList.stream().filter(f -> bedNumList.contains(f.getBedNum())).toList();
            for (InstructSpreaderDetail instructSpreaderDetail : spreaderDetails) {
                instructSpreaderDetail.setCropFlag(Boolean.TRUE);
            }
            instructSpreaderDetailBiz.updateBatchById(spreaderDetails);

            //非本床且并没有裁剪的拉布记录
            List<InstructSpreaderDetail> otherDetail = instructSpreaderDetails.stream().filter(i -> !bedNumList.contains(i.getBedNum()) && Boolean.FALSE.equals(i.getCropFlag())).toList();

            //裁剪任务单状态判断
//            CropInstructForm instructForm = cropInstructFormBiz.queryById(instructFormId);
            //没有为拉布的直接改为已裁剪
            if (CollUtil.isEmpty(otherDetail)) {
                cropInstructFormBiz.update(new LambdaUpdateWrapper<CropInstructForm>().set(CropInstructForm::getCropRealityEndTime, LocalDateTime.now())
                        .set(CropInstructForm::getCropStatus, CropStatus.ONCROP.getValue()).eq(CropInstructForm::getId, instructFormId));
            } else {
                cropInstructFormBiz.update(new LambdaUpdateWrapper<CropInstructForm>().set(CropInstructForm::getCropStatus, CropStatus.PARTCROP.getValue()).eq(CropInstructForm::getId, instructFormId));
            }
        }

        //3、过滤裁剪指令单
        List<String> cropInstructFormAllIdList = cropInstructForms.stream().map(CropInstructForm::getCropInstructFormAllId).toList();
        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().cropInstructFormAllIdList(cropInstructFormAllIdList).build());
        Map<String, List<CropInstructForm>> cropInstructFormAllIdGroup = instructFormList.stream().collect(Collectors.groupingBy(CropInstructForm::getCropInstructFormAllId));
        for (Map.Entry<String, List<CropInstructForm>> formAllEntry : cropInstructFormAllIdGroup.entrySet()) {

            String instructFromAllId = formAllEntry.getKey();
            //更改裁剪指令单的裁剪状态数据
            List<CropInstructForm> allEntryValue = formAllEntry.getValue();
            List<CropInstructForm> instructForms = allEntryValue.stream().filter(f -> f.getCropStatus().equals(CropStatus.PARTCROP.getValue()) || f.getCropStatus().equals(CropStatus.WAITCROP.getValue())).toList();
            if (CollUtil.isEmpty(instructForms)) {
                instructFromAllBiz.update(new LambdaUpdateWrapper<InstructFromAll>().set(InstructFromAll::getCropStatus, CropStatus.ONCROP.getValue()).set(InstructFromAll::getCropRealityEndTime, LocalDateTime.now()).eq(InstructFromAll::getId, instructFromAllId));
            } else {
                instructFromAllBiz.update(new LambdaUpdateWrapper<InstructFromAll>().set(InstructFromAll::getCropStatus, CropStatus.PARTCROP.getValue()).eq(InstructFromAll::getId, instructFromAllId));
            }
        }

        //更改裁剪报工数据
        bedDetails.forEach(f -> {
            f.setCropEndTime(LocalDateTime.now());
            f.setCropFlag(Boolean.TRUE);
        });
        return biz.updateBatchById(bedDetails);


*/
/**
 BedDetail bedDetail = biz.queryById(modifyDto.getId());
 //查询出所有的拉布记录
 List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder()
 .eqInstructFormId(bedDetail.getInstructFormId()).build());
 if (CollUtil.isEmpty(instructSpreaderDetails)) {
 throw new ServiceException("数据异常");
 }
 //取出当前的拉布记录，并进行更新操作
 List<InstructSpreaderDetail> currentDetail = instructSpreaderDetails.stream().filter(i -> i.getBedNum().equals(bedDetail.getBedNum())).toList();
 for (InstructSpreaderDetail instructSpreaderDetail : currentDetail) {
 instructSpreaderDetail.setCropFlag(Boolean.TRUE);
 }
 instructSpreaderDetailBiz.updateBatchById(currentDetail);

 //非本床且并没有裁剪的拉布记录
 List<InstructSpreaderDetail> otherDetail = instructSpreaderDetails.stream().filter(i -> !i.getBedNum().equals(bedDetail.getBedNum()) && Boolean.FALSE.equals(i.getCropFlag())).toList();

 //裁剪任务单状态判断
 CropInstructForm instructForm = cropInstructFormBiz.queryById(bedDetail.getInstructFormId());
 if (instructForm.getSpreaderRealityEndTime() != null && CollUtil.isEmpty(otherDetail)) {
 cropInstructFormBiz.update(new LambdaUpdateWrapper<CropInstructForm>().set(CropInstructForm::getCropRealityEndTime, LocalDateTime.now())
 .set(CropInstructForm::getCropStatus, CropStatus.ONCROP.getValue()).eq(CropInstructForm::getId, bedDetail.getInstructFormId()));
 } else {
 cropInstructFormBiz.update(new LambdaUpdateWrapper<CropInstructForm>().set(CropInstructForm::getCropStatus, CropStatus.PARTCROP.getValue()).eq(CropInstructForm::getId, bedDetail.getInstructFormId()));
 }
 //裁剪指令单状态设置
 if (StrUtil.isNotBlank(instructForm.getCropInstructFormAllId())) {
 List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().cropInstructFormAllId(instructForm.getCropInstructFormAllId()).cropStatusList(CollUtil.toList(CropStatus.WAITCROP.getValue(), CropStatus.PARTCROP.getValue())).build());
 if (CollUtil.isEmpty(cropInstructFormList)) {
 instructFromAllBiz.update(new LambdaUpdateWrapper<InstructFromAll>().set(InstructFromAll::getCropStatus, CropStatus.ONCROP.getValue()).set(InstructFromAll::getCropRealityEndTime, LocalDateTime.now()).eq(InstructFromAll::getId, instructForm.getCropInstructFormAllId()));
 } else {
 instructFromAllBiz.update(new LambdaUpdateWrapper<InstructFromAll>().set(InstructFromAll::getCropStatus, CropStatus.PARTCROP.getValue()).eq(InstructFromAll::getId, instructForm.getCropInstructFormAllId()));
 }
 }

 //
 return biz.update(new LambdaUpdateWrapper<BedDetail>().set(BedDetail::getCropFlag, Boolean.TRUE)
 .set(BedDetail::getCropEndTime, LocalDateTime.now()).eq(BedDetail::getId, modifyDto.getId()));
 *//*

    }
*/


    public Boolean cropEnd(BedDetailModifyDto modifyDto) {


        //获取裁剪报工操作人员设置
        String operatePersonIdJoin = getOperatePersonIdJoin();

        //查询裁剪报工数据
        List<String> idList = modifyDto.getIdList();
        List<BedDetail> bedDetails = biz.queryList(BedDetailQueryDto.builder().idList(idList).build());
        //更改裁剪报工数据
        bedDetails.forEach(f -> {
            f.setCropEndTime(LocalDateTime.now());
            f.setCropFlag(Boolean.TRUE);
            f.setOperatePersonIdJoin(operatePersonIdJoin);
        });
        boolean updateBedDetailsFlag = biz.updateBatchById(bedDetails);


        //拉布明细状态调整
        //更改拉布明细状态
        //查询出所有的拉布记录
        List<String> allocationIdAndBedNumList = bedDetails.stream().map(m -> m.getCropInstructFormAllocationId() + "-" + m.getBedNum()).distinct().toList();
        List<InstructSpreaderDetail> allInstructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder()
                .instructFormIdList(bedDetails.stream().map(BedDetail::getInstructFormId).distinct().toList()).build());
        if (CollUtil.isEmpty(allInstructSpreaderDetails)){
            return updateBedDetailsFlag;
        }
        allInstructSpreaderDetails.forEach(f -> {
            if (allocationIdAndBedNumList.contains(f.getCropInstructFormAllocationId() + "-" + f.getBedNum())){
                //更新拉布床次裁剪状态
                f.setCropFlag(Boolean.TRUE);
                instructSpreaderDetailBiz.updateById(f);
            }
        });

        //裁剪任务分配、 裁剪任务查询
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().idList(bedDetails.stream().map(BedDetail::getCropInstructFormAllocationId).distinct().toList()).build());
        List<CropInstructForm> cropInstructForms = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(bedDetails.stream().map(BedDetail::getInstructFormId).distinct().toList()).build());
        //裁剪任务、任务分配状态
        Map<String, Byte> allocationAndSpreaderStatusMap = instructFormAllocations.stream().collect(Collectors.toMap(InstructFormAllocation::getId, InstructFormAllocation::getSpreaderStatus));
        Map<String, Integer> formAndSpreaderStatusMap = cropInstructForms.stream().collect(Collectors.toMap(CropInstructForm::getId, CropInstructForm::getSpreaderStatus));


        //2、遍历所有拉布明细更新裁剪状态
        //按任务 和 任务分配分组  如果当前拉布明细下面全部状态为裁剪完成，则任务状态为裁剪完成
        Map<String, Map<String, List<InstructSpreaderDetail>>> formIdGroupAndAllocationIdGroup = allInstructSpreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getInstructFormId, Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId)));
        //遍历 任务
        formIdGroupAndAllocationIdGroup.forEach((formId, allocationIdGroup)-> {
            AtomicBoolean atomicBoolean = new AtomicBoolean(Boolean.TRUE);
            //任务分配
            allocationIdGroup.forEach((allocationId, instructSpreaderDetailList) -> {
                //任务分配状态
                Byte allocationAndSpreaderStatus = allocationAndSpreaderStatusMap.get(allocationId);
                if (allocationAndSpreaderStatus != null){
                    InstructFormAllocation formAllocation = InstructFormAllocation.builder().id(allocationId).build();
                    //仅全部拉布才可为已裁剪
                    if (allocationAndSpreaderStatus.equals(SpreaderStatus.ONSPREADER.getValue().byteValue()) && instructSpreaderDetailList.stream().allMatch(i -> Boolean.TRUE.equals(i.getCropFlag()))){
                        //更新任务分配状态为裁剪完成
                        formAllocation.setCropStatus(CropStatus.ONCROP.getValue().byteValue());
                        formAllocation.setCropRealityEndTime(LocalDateTime.now());
                    }else {
                        formAllocation.setCropStatus(CropStatus.PARTCROP.getValue().byteValue());
                        //部分裁剪状态
                        atomicBoolean.set(Boolean.FALSE);
                    }
                    instructFormAllocationBiz.updateById(formAllocation);
                }
            });
            //任务分配状态
            Integer formAndSpreaderStatus = formAndSpreaderStatusMap.get(formId);
            //更新裁剪任务的裁剪状态
            CropInstructForm cropInstructForm = CropInstructForm.builder().id(formId).cropRealityEndTime(LocalDateTime.now()).build();
            //仅全部拉布才可以是全部裁剪
            if (SpreaderStatus.ONSPREADER.getValue().equals(formAndSpreaderStatus) && atomicBoolean.get()){
                cropInstructForm.setCropStatus(CropStatus.ONCROP.getValue());
            }else {
                cropInstructForm.setCropStatus(CropStatus.PARTCROP.getValue());
            }
            cropInstructFormBiz.updateById(cropInstructForm);
        });


        //3、指令单裁剪状态
        List<String> cropInstructFormAllIdList = instructFormAllocations.stream().map(InstructFormAllocation::getCropInstructFormAllId).toList();
        List<InstructFormAllocation> instructFormAllocationList = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllIdList(cropInstructFormAllIdList).build());
        Map<String, List<InstructFormAllocation>> cropInstructFormAllIdGroup = instructFormAllocationList.stream().collect(Collectors.groupingBy(InstructFormAllocation::getCropInstructFormAllId));
        for (Map.Entry<String, List<InstructFormAllocation>> formAllEntry : cropInstructFormAllIdGroup.entrySet()) {
            String instructFromAllId = formAllEntry.getKey();
            //更改裁剪指令单的裁剪状态数据
            List<InstructFormAllocation> allEntryValue = formAllEntry.getValue();
            List<InstructFormAllocation> allocationList = allEntryValue.stream().filter(f -> f.getCropStatus().equals(CropStatus.PARTCROP.getValue().byteValue()) || f.getCropStatus().equals(CropStatus.WAITCROP.getValue().byteValue())).toList();
            if (CollUtil.isEmpty(allocationList)) {
                instructFromAllBiz.update(new LambdaUpdateWrapper<InstructFromAll>().set(InstructFromAll::getCropStatus, CropStatus.ONCROP.getValue()).set(InstructFromAll::getCropRealityEndTime, LocalDateTime.now()).eq(InstructFromAll::getId, instructFromAllId));
            } else {
                instructFromAllBiz.update(new LambdaUpdateWrapper<InstructFromAll>().set(InstructFromAll::getCropStatus, CropStatus.PARTCROP.getValue()).eq(InstructFromAll::getId, instructFromAllId));
            }
        }

        return updateBedDetailsFlag;
    }

    /**
     * 初始化对象查询结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(BedDetailViewDto viewDto) {
        if (viewDto != null) {
            //款式信息
            if (StrUtil.isNotBlank(viewDto.getCropPlanTimesId())) {
                ProductCropPlanTimesViewDto productCropPlanTimesViewDto = productCropPlanTimesClient.queryModel(ProductCropPlanTimesQueryDto.builder().id(viewDto.getCropPlanTimesId()).build());
                if (productCropPlanTimesViewDto != null) {
                    viewDto.setStyleClassifyName(productCropPlanTimesViewDto.getStyleClassifyName());
                    viewDto.setModelCode(productCropPlanTimesViewDto.getModelCode());
                    viewDto.setQuarter(productCropPlanTimesViewDto.getQuarter());
                    viewDto.setColor(productCropPlanTimesViewDto.getColor());
                    viewDto.setMaterialNo(productCropPlanTimesViewDto.getMaterialNo());
                    viewDto.setMaterialName(productCropPlanTimesViewDto.getMaterialName());
                    viewDto.setFabricSpec(productCropPlanTimesViewDto.getFabricSpecs());
                    viewDto.setMaterialWidth(productCropPlanTimesViewDto.getMaterialWidth());
                    viewDto.setWeight(productCropPlanTimesViewDto.getMaterialWeight());
                    viewDto.setYardSum(productCropPlanTimesViewDto.getYardSum());
                }
            }


            //拉布列表
            List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().eqInstructFormId(viewDto.getInstructFormId()).bedNum(viewDto.getBedNum()).build());
            if (CollUtil.isNotEmpty(instructSpreaderDetails)) {
                viewDto.setSpreaderDetailList(InstructSpreaderDetailMapper.INSTANCE.entityList2ViewDtoList(instructSpreaderDetails));
            }
        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<BedDetailViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {

            List<String> timesIdList = viewDtoList.stream().map(BedDetailViewDto::getCropPlanTimesId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, ProductCropPlanTimesViewDto> timesMap = new HashMap<>();
            if (CollUtil.isNotEmpty(timesIdList)) {
                List<ProductCropPlanTimesViewDto> cropPlanTimesList = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().idList(timesIdList).build());
                if (CollUtil.isNotEmpty(cropPlanTimesList)) {
                    timesMap = cropPlanTimesList.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));
                }

            }
            List<String> instructFormIdList = viewDtoList.stream().map(BedDetailViewDto::getInstructFormId).filter(StrUtil::isNotBlank).toList();
            Map<String, List<InstructSpreaderDetail>> instructFormMap = new HashMap<>();
            if (CollUtil.isNotEmpty(instructFormIdList)) {
                List<InstructSpreaderDetail> details = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().instructFormIdList(instructFormIdList).build());
                if (CollUtil.isNotEmpty(details)) {
                    instructFormMap = details.stream().collect(Collectors.groupingBy(i -> i.getInstructFormId() + "-" + i.getBedNum()));
                }
            }

            for (BedDetailViewDto viewDto : viewDtoList) {
                if (CollUtil.isNotEmpty(timesMap) && StrUtil.isNotBlank(viewDto.getCropPlanTimesId())) {
                    ProductCropPlanTimesViewDto times = timesMap.get(viewDto.getCropPlanTimesId());
                    if (times != null) {
                        viewDto.setImage(times.getImage());
                        viewDto.setStyleClassifyName(times.getStyleClassifyName());
                        viewDto.setQuarter(times.getStyleClassifyName());
                        viewDto.setColor(times.getColor());
                        viewDto.setFabricSpecStr(times.getFabricSpecStr());
                        viewDto.setAllMeasure(times.getAllMeasure());
                        viewDto.setMarkerSum(times.getMarkerSum());
                        viewDto.setYardSum(times.getYardSum());
                        viewDto.setColorAndMeasure(viewDto.getColor() + "/" + viewDto.getAllMeasure());
                        if (CollUtil.isNotEmpty(times.getTimesDetailList())) {
                            viewDto.setSizeMarker(times.getTimesDetailList().stream().map(i -> i.getMeasures() + "*" + i.getSizeMarker()).collect(Collectors.joining(",")));
                        }
                    }
                }
                if (CollUtil.isNotEmpty(instructFormMap) && StrUtil.isNotBlank(viewDto.getInstructFormId())) {
                    List<InstructSpreaderDetail> instructSpreaderDetails = instructFormMap.get(viewDto.getInstructFormId() + "-" + viewDto.getBedNum());
                    if (CollUtil.isNotEmpty(instructSpreaderDetails)) {
                        viewDto.setCurrentStorey(instructSpreaderDetails.stream().map(InstructSpreaderDetail::getSpreaderStorey).findFirst().orElse(null));
                        viewDto.setSumClothHeadNum(instructSpreaderDetails.stream().map(InstructSpreaderDetail::getClothHeadNum).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
                    }
                }
            }

        }
    }
    /**
     * 获取操作人员信息
     * @return
     */
    private String getOperatePersonIdJoin() {
        String operatePersonIdJoin = "";
        List<DeviceBind> deviceBinds = deviceBindBiz.queryList(DeviceBindQueryDto.builder().eqUserId(LoginHelper.getUserId()).bindType(1).build());
        if (CollUtil.isEmpty(deviceBinds)){
            List<DevicePersonViewDto> personViewDtos = dataDevicePersonClient.queryList(DevicePersonQueryDto.builder().deviceIdList(deviceBinds.stream().map(DeviceBind::getDeviceId).distinct().toList()).personType(DevicePersonType.SPREADER_PERSON.getCode()).build());
            if (CollUtil.isNotEmpty(personViewDtos)){
                operatePersonIdJoin = personViewDtos.stream().map(DevicePersonViewDto::getUserId).distinct().collect(Collectors.joining(","));
            }
        }
        return operatePersonIdJoin;
    }

}
