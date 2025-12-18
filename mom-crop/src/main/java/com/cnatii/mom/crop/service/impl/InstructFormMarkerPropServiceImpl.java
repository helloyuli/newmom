package com.cnatii.mom.crop.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedNumQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.cnatii.mom.common.data.client.DataDeviceClient;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.common.enums.crop.CropStatus;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.enums.crop.TicketPrintStatus;
import com.cnatii.mom.common.enums.product.ProductInstructCropType;
import com.cnatii.mom.common.product.client.MarkerPropBedClient;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.InstructFormBedMapper;
import com.cnatii.mom.crop.mapper.InstructFormMarkerPropMapper;
import com.cnatii.mom.crop.service.InstructFormMarkerPropService;
import com.cnatii.mom.crop.service.MatingKittingProgressService;
import com.cnatii.mom.crop.vo.input.CropObject;
import com.cnatii.mom.crop.vo.input.InstructFormMarkerPropPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormBedGetVo;
import com.cnatii.mom.crop.vo.output.InstructFormMarkerPropGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormMarkerPropQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪任务主表(布种) 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Service
@AllArgsConstructor
public class InstructFormMarkerPropServiceImpl implements InstructFormMarkerPropService {
    @Resource
    private InstructFormMarkerPropBiz instructFormMarkerPropBiz;

    @Resource
    private InstructFormBedBiz instructFormBedBiz;

    @Resource
    private DataDeviceClient dataDeviceClient;

    @Resource
    private MarkerPropBedClient markerPropBedClient;
    @Autowired
    private InstructFormBedNumBiz instructFormBedNumBiz;
    @Autowired
    private InstructSpreaderDetailBiz instructSpreaderDetailBiz;

    @Autowired
    private ProductModelBomClient productModelBomClient;

    @Autowired
    private MatingKittingProgressService matingKittingProgressService;


    @Autowired
    private AccountDeptClient accountDeptClient;


    /**
     * 查询待分配+已分配裁剪任务数据
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<InstructFormMarkerPropViewDto> queryAllocatedPage(InstructFormMarkerPropQueryDto queryDto) {

        //查询条件必填
        if (queryDto.getAllocatedStatus() == null) {
            throw new ServiceException("任务分配状态比传:allocatedStatus");
        }

        PageInfo<InstructFormMarkerPropViewDto> dtoPageInfo = getHandleGeneralInstructFormMarkerPropViewDtoPageInfo(queryDto);
        if (dtoPageInfo == null) {
            return null;
        }
        //设置分配按钮状态
        List<InstructFormMarkerPropViewDto> pageInfoList = dtoPageInfo.getList();
//        if (queryDto.getAllocatedStatus() != null && queryDto.getAllocatedStatus()){
//            //已分配展示菲票打印按钮
//            pageInfoList.forEach(InstructFormMarkerPropServiceImpl::setButtonStatus);
//        }

        return dtoPageInfo;
    }

    /**
     * 查询班组分配列表
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<InstructFormMarkerPropViewDto> queryDeptAllocatedPage(InstructFormMarkerPropQueryDto queryDto){
        PageInfo<InstructFormMarkerPropViewDto> dtoPageInfo = getHandleGeneralInstructFormMarkerPropViewDtoPageInfo(queryDto);
        if (dtoPageInfo == null) {
            return null;
        }
        //设置分配按钮状态
        List<InstructFormMarkerPropViewDto> pageInfoList = dtoPageInfo.getList();
        return dtoPageInfo;
    }

    /**
     * 查询推送撤销列表
     *
     * @param queryDto
     * @return List
     */
    @Override
    public List<InstructFormMarkerPropGetVo> queryPushRevokeList(InstructFormMarkerPropQueryDto queryDto) {

        if (StrUtil.isBlank(queryDto.getProductInstructCropId()) || StrUtil.isBlank(queryDto.getArticleNo())){
            throw new ServiceException("指令单主键、货号参数错误:productInstructCropId,articleNo");
        }
        List<InstructFormMarkerProp> instructFormMarkerProps = instructFormMarkerPropBiz.queryList(InstructFormMarkerPropQueryDto.builder()
                .articleNo(queryDto.getArticleNo())
                .productInstructCropId(queryDto.getProductInstructCropId())
                .spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue())
                .build());

        if (CollUtil.isEmpty(instructFormMarkerProps)){
            return null;
        }
        //转换
        List<InstructFormMarkerPropViewDto> markerPropViewDtoList = InstructFormMarkerPropMapper.INSTANCE.entityList2ViewDtoList(instructFormMarkerProps);
        handleResultList(markerPropViewDtoList);

        return InstructFormMarkerPropMapper.INSTANCE.viewDtoList2Vo(markerPropViewDtoList);
    }

    /**
     * 推送撤销
     *
     * @param queryDto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean pushRevoke(InstructFormMarkerPropQueryDto queryDto) {
        if (CollUtil.isEmpty(queryDto.getIdList())){
            throw new ServiceException("推送撤销参数错误:idList");
        }
        List<InstructFormMarkerProp> instructFormMarkerProps = instructFormMarkerPropBiz.queryList(InstructFormMarkerPropQueryDto.builder().idList(queryDto.getIdList()).build());
        //校验是否分配
        boolean anyMatch = instructFormMarkerProps.stream().anyMatch(a -> !a.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue()));
        if (anyMatch){
            throw new ServiceException("裁剪任务拉布,禁止撤回");
        }

        //删除任务
        boolean pushRevokeFlag = instructFormMarkerPropBiz.removeBatchByIds(queryDto.getIdList());

        //删除床次
        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().cropInstructFormMarkerPropIdList(queryDto.getIdList()).build());
        if (CollUtil.isNotEmpty(instructFormBeds)){
            List<String> propBedIdList = instructFormBeds.stream().map(InstructFormBed::getProductMarkerPropBedId).distinct().toList();
            QueryWrapper<InstructFormBed> bedQueryWrapper = new QueryWrapper<>();
            bedQueryWrapper.in("crop_instruct_form_marker_prop_id", queryDto.getIdList());
            instructFormBedBiz.remove(bedQueryWrapper);

            //更新唛架床次状态
            markerPropBedClient.updatePushPushStatus(MarkerPropBedModifyDto.builder().idList(propBedIdList).cropPushStatus(Boolean.FALSE).build());
        }

        //删除床次明细
        QueryWrapper<InstructFormBedNum> bedNumQueryWrapper = new QueryWrapper<>();
        bedNumQueryWrapper.in("crop_instruct_form_marker_prop_id", queryDto.getIdList());
        instructFormBedNumBiz.remove(bedNumQueryWrapper);

        return pushRevokeFlag;
    }


    /**
     * 撤销分配
     * @param queryDto
     * @return
     */
    @Override
    public Boolean allocateRevoke(InstructFormMarkerPropQueryDto queryDto){
        if (CollUtil.isEmpty(queryDto.getIdList())){
            throw new ServiceException("推送撤销参数错误:idList");
        }
        List<InstructFormMarkerProp> instructFormMarkerProps = instructFormMarkerPropBiz.queryList(InstructFormMarkerPropQueryDto.builder().idList(queryDto.getIdList()).build());
        //校验是否分配
        boolean anyMatch = instructFormMarkerProps.stream().anyMatch(a -> !a.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue()));
        if (anyMatch){
            throw new ServiceException("裁剪任务拉布,禁止撤回");
        }

        UpdateWrapper<InstructFormMarkerProp> updateWrapper = new UpdateWrapper<>();
        updateWrapper.in("id", queryDto.getIdList());
        updateWrapper.set("spreader_code_join", null);
        updateWrapper.set("spreader_name_join", null);
        updateWrapper.set("spreader_reality_start_time", null);
        updateWrapper.set("spreader_reality_end_time", null);
        updateWrapper.set("crop_reality_start_time", null);
        updateWrapper.set("crop_reality_end_time", null);
        updateWrapper.set("allocated_status", Boolean.FALSE);

        //todo 查看对应床次是否有拼床任务，如有则删除对应的拼床任务床次

        return instructFormMarkerPropBiz.update(updateWrapper);
    }

    /**
     * 查询待裁剪床次
     *
     * @param queryVo
     * @return
     */
    @Override
    public List<InstructFormBedGetVo> queryWaitCropBed(InstructFormMarkerPropQueryVo queryVo) {

        if (StrUtil.isBlank(queryVo.getId())){
            throw new ServiceException("裁剪任务单id参数错误:id");
        }

        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().cropInstructFormMarkerPropId(queryVo.getId()).build());
        //过滤已拉布未裁剪的床次数据
        List<InstructFormBed> formBedList = instructFormBeds.stream().filter(f -> f.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue()) &&  !f.getCropStatus().equals(CropStatus.ONCROP.getValue().byteValue())).toList();
        if (CollUtil.isEmpty(formBedList)){
            return null;
        }
        return InstructFormBedMapper.INSTANCE.entityList2VoList(formBedList);
    }


    /**
     * 查询已分配已拉布  菲票打印数据
     *
     * @param queryDto
     * @return PageInfo
     */
    @Override
    public PageInfo<InstructFormMarkerPropViewDto> ticketPrintPage(InstructFormMarkerPropQueryDto queryDto) {
        //查询条件过滤
        queryDto.setAllocatedStatus(Boolean.TRUE);
        PageInfo<InstructFormMarkerPropViewDto> dtoPageInfo = getHandleGeneralInstructFormMarkerPropViewDtoPageInfo(queryDto);
        if (dtoPageInfo == null) {
            return null;
        }
        //菲票按钮、确认裁剪显示  todo 暂时先全部展示
        dtoPageInfo.getList().forEach(f -> {
            if (f.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue())) {
                //待拉布(展示为空)
                f.setBtnsStatus(1);
            } else if (f.getCropStatus().equals(CropStatus.ONCROP.getValue().byteValue()) || f.getSpreaderStatus().equals(SpreaderStatus.PARTSPREADER.getValue().byteValue())) {
                //已裁剪 | 部分拉布 (仅有打印菲票)
                f.setBtnsStatus(3);
            } else {
                //展示打印菲票、确认裁剪按钮
                f.setBtnsStatus(2);
            }
        });
        return dtoPageInfo;
    }

    /**
     * 裁剪分配
     *
     * @param cropObject
     * @return Boolean
     */
    @Override
    public Boolean allocation(CropObject cropObject) {
        //校验
        if (CollUtil.isEmpty(cropObject.getSpreaderCodeList()) || CollUtil.isEmpty(cropObject.getIdList())) {
            throw new ServiceException("裁剪分配,拉布机、主键必填:spreaderCodeList,idList");
        }
        //裁剪时间校验
        LocalDateTime startCropTime = null;
        LocalDateTime endCropTime = null;
        if (CollUtil.isNotEmpty(cropObject.getCropTimeList())) {
            startCropTime = LocalDateTime.parse(cropObject.getCropTimeList().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            endCropTime = LocalDateTime.parse(cropObject.getCropTimeList().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        }

        //查询拉布机数据
        List<DataDeviceViewDto> dataDeviceViewDtos = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceCodeList(cropObject.getSpreaderCodeList()).build());
        if (CollUtil.isEmpty(dataDeviceViewDtos)) {
            throw new ServiceException("查询不到拉布机数据");
        }
        //拉布机code
        String spreaderCodeJoin = dataDeviceViewDtos.stream().map(DataDeviceViewDto::getDeviceCode).collect(Collectors.joining(","));
        //拉布机name
        String spreaderNameJoin = dataDeviceViewDtos.stream().map(DataDeviceViewDto::getDeviceName).collect(Collectors.joining(","));
        //todo 后续可能不需要这些数据，工段（班组） 待定 部门主键、部门名称
        //查询已分配的
        List<InstructFormMarkerProp> instructFormMarkerProps = instructFormMarkerPropBiz.queryList(InstructFormMarkerPropQueryDto.builder().idList(cropObject.getIdList()).build());
        if (instructFormMarkerProps == null || instructFormMarkerProps.size() != cropObject.getIdList().size()) {
            throw new ServiceException("选中的任务有已分配的数据");
        }
        //处理分配数据
        ArrayList<InstructFormMarkerProp> markerPropArrayList = new ArrayList<>();
        //遍历组装对象
        for (InstructFormMarkerProp instructFormMarkerProp : instructFormMarkerProps) {
            InstructFormMarkerProp formMarkerProp = InstructFormMarkerProp.builder().id(instructFormMarkerProp.getId()).spreaderCodeJoin(spreaderCodeJoin).spreaderNameJoin(spreaderNameJoin).build();
            //未分配数据更改未已分配数据
            if (!instructFormMarkerProp.getAllocatedStatus()) {
                formMarkerProp.setAllocatedStatus(Boolean.TRUE);
            }
            //分配裁剪时间(这里先放实际的)
            formMarkerProp.setCropRealityStartTime(startCropTime);
            formMarkerProp.setCropRealityEndTime(endCropTime);
            markerPropArrayList.add(formMarkerProp);
        }
        return instructFormMarkerPropBiz.updateBatchById(markerPropArrayList);
    }

    /**
     * 床次拆分任务分配
     *
     * @param cropObject
     * @return Boolean
     */
    @Override
    public Boolean splitBedAllocation(CropObject cropObject) {
        if (StrUtil.isBlank(cropObject.getCropInstructFormMarkerPropId())){
            throw new ServiceException("拆分任务分配,裁剪指令单主键必填:cropInstructFormMarkerPropId");
        }
        if (CollUtil.isEmpty(cropObject.getMarkerBedNumList())){
            throw new ServiceException("拆分任务分配,床次拆分数据必填:markerBedNumList");
        }
        if (CollUtil.isEmpty(cropObject.getSpreaderCodeList()) || StrUtil.isBlank(cropObject.getDeptId())){
            throw new ServiceException("拆分任务分配,拉布机、部门主键:spreaderCodeList,deptId");
        }

        //查询老的任务
        InstructFormMarkerProp instructFormMarkerProp = instructFormMarkerPropBiz.queryById(cropObject.getCropInstructFormMarkerPropId());
        List<String> list = Arrays.stream(instructFormMarkerProp.getSpreaderCodeJoin().split(",")).toList();
        boolean anyMatch = cropObject.getSpreaderCodeList().stream().anyMatch(s -> list.contains(s));
        if (anyMatch){
            throw new ServiceException("拆分拉布机不可以重复");
        }


        //查询原始床次
        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().cropInstructFormMarkerPropId(cropObject.getCropInstructFormMarkerPropId()).build());
        if (instructFormBeds.size() == cropObject.getMarkerBedNumList().size()){
            throw new ServiceException("不可将全部床次拆分出去");
        }


        //查询拉布机数据
        List<DataDeviceViewDto> dataDeviceViewDtos = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceCodeList(cropObject.getSpreaderCodeList()).build());
        if (CollUtil.isEmpty(dataDeviceViewDtos)) {
            throw new ServiceException("查询不到拉布机数据");
        }
        //拉布机code
        String spreaderCodeJoin = dataDeviceViewDtos.stream().map(DataDeviceViewDto::getDeviceCode).collect(Collectors.joining(","));
        //拉布机name
        String spreaderNameJoin = dataDeviceViewDtos.stream().map(DataDeviceViewDto::getDeviceName).collect(Collectors.joining(","));

        //查询班组
        AccountDeptViewDto accountDeptViewDto = accountDeptClient.queryById(AccountDeptQueryDto.builder().id(cropObject.getDeptId()).build());
        if (Objects.isNull(accountDeptViewDto)){
            throw new ServiceException("查询不到班组");
        }

        //新增任务处理
        InstructFormMarkerProp formMarkerProp = BeanUtil.copyProperties(instructFormMarkerProp, InstructFormMarkerProp.class);
        formMarkerProp.setAllocatedStatus(Boolean.TRUE);
        formMarkerProp.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue());
        formMarkerProp.setCropStatus(CropStatus.WAITCROP.getValue().byteValue());
        formMarkerProp.setTicketPrintStatus(TicketPrintStatus.UNPRINTED.getValue());
        //班组
        formMarkerProp.setIsClassMete(Boolean.TRUE);
        formMarkerProp.setDeptId(accountDeptViewDto.getId());
        formMarkerProp.setDeptName(accountDeptViewDto.getName());
        //拉布
        formMarkerProp.setSpreaderCodeJoin(spreaderCodeJoin);
        formMarkerProp.setSpreaderNameJoin(spreaderNameJoin);
        //操作人设置未null
        formMarkerProp.setCreator(null);
        formMarkerProp.setCreateName(null);
        formMarkerProp.setCreateTime(null);
        formMarkerProp.setUpdater(null);
        formMarkerProp.setUpdateName(null);
        formMarkerProp.setUpdateTime(null);

        formMarkerProp.setId(IdUtil.getSnowflakeNextIdStr());

        //需要更新的床次数据
        List<InstructFormBed> formBedNums = instructFormBeds.stream().filter(f -> cropObject.getMarkerBedNumList().contains(f.getMarkerBedNum())).toList();
        if (CollUtil.isEmpty(formBedNums)){
            throw new ServiceException("查询不到对应的拆分床次");
        }

        UpdateWrapper<InstructFormBed> updateBedWrapper = new UpdateWrapper<>();
        updateBedWrapper.set("crop_instruct_form_marker_prop_id", formMarkerProp.getId());
        updateBedWrapper.in("id", formBedNums.stream().map(InstructFormBed::getId).toList());
        instructFormBedBiz.update(updateBedWrapper);


        UpdateWrapper<InstructFormBedNum> updateBedNumWrapper = new UpdateWrapper<>();
        updateBedNumWrapper.set("crop_instruct_form_marker_prop_id", formMarkerProp.getId());
        updateBedNumWrapper.in("crop_instruct_form_bed_id", formBedNums.stream().map(InstructFormBed::getId).toList());
        instructFormBedNumBiz.update(updateBedNumWrapper);

        return instructFormMarkerPropBiz.save(formMarkerProp);
    }

    /**
     * 班组分配
     * @param cropObject
     * @return
     */
    @Override
    public Boolean deptAllocation(CropObject cropObject){
        //校验
        if (StrUtil.isBlank(cropObject.getDeptId()) || CollUtil.isEmpty(cropObject.getIdList())) {
            throw new ServiceException("班组分配,班组、主键必填:deptId,idList");
        }
        //查询班组
        AccountDeptViewDto accountDeptViewDto = accountDeptClient.queryById(AccountDeptQueryDto.builder().id(cropObject.getDeptId()).build());
        if (Objects.isNull(accountDeptViewDto)){
            throw new ServiceException("查询不到班组");
        }
        //处理分配数据
        List<InstructFormMarkerProp> markerPropArrayList = new ArrayList<>();
        //遍历组装对象
        for (String markerPropId : cropObject.getIdList()) {
            InstructFormMarkerProp formMarkerProp = InstructFormMarkerProp.builder().id(markerPropId)
                    .deptId(accountDeptViewDto.getId())
                    .deptName(accountDeptViewDto.getName())
                    .isClassMete(Boolean.TRUE)
                    .build();
            markerPropArrayList.add(formMarkerProp);
        }
        return instructFormMarkerPropBiz.updateBatchById(markerPropArrayList);
    }


    /**
     * 确认裁剪
     *
     * @param modifyDto
     * @return  Boolean
     */
    @Override
    public Boolean confirmFormCrop(InstructFormMarkerPropModifyDto modifyDto) {
        //校验id
        if (StrUtil.isBlank(modifyDto.getId())) {
            throw new ServiceException("主键必传:id");
        }
        if (CollUtil.isEmpty(modifyDto.getInstructFormBedIdList())){
            throw new ServiceException("床次必填:instructFormBedIdList");
        }
        //查询主数据
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(modifyDto.getId());
        if (markerProp == null) {
            throw new ServiceException("主键查询不到裁剪任务数据");
        }


        //查询床次
        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().idList(modifyDto.getInstructFormBedIdList()).build());
        if (CollUtil.isEmpty(instructFormBeds) || instructFormBeds.stream().anyMatch(f -> !f.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue()) )){
            throw new ServiceException("查询不到床次数据 或 有未拉布完成的床次");
        }

        //更新任务床次数据
        UpdateWrapper<InstructFormBed> updateBedWrapper = new UpdateWrapper<>();
        updateBedWrapper.in("id", modifyDto.getInstructFormBedIdList());
        updateBedWrapper.set("crop_status",CropStatus.ONCROP.getValue().byteValue() );
        instructFormBedBiz.update(updateBedWrapper);

        List<InstructFormBed> instructFormBedList = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().cropInstructFormMarkerPropId(markerProp.getId()).build());
        boolean allMatch = instructFormBedList.stream().allMatch(f -> f.getCropStatus().equals(CropStatus.ONCROP.getValue().byteValue()));

        InstructFormMarkerProp formMarkerProp = InstructFormMarkerProp.builder().id(markerProp.getId()).build();
        if (allMatch){
            formMarkerProp.setCropStatus(CropStatus.ONCROP.getValue().byteValue());
            formMarkerProp.setCropRealityEndTime(LocalDateTime.now());
        }else {
            formMarkerProp.setCropStatus(CropStatus.PARTCROP.getValue().byteValue());
        }
        //修改裁剪数据
        boolean updatePropCropStatus = instructFormMarkerPropBiz.updateById(formMarkerProp);


        //更新同步配套进度裁剪数量
        for (String articleNo : markerProp.getArticleNo().split("/")) {

            //这里将货号拆开，如果是多色合裁，这里拆开直接可以统计
            markerProp.setArticleNo(articleNo);
            updateSyncMatingKittingProgress(markerProp);

        }

        return updatePropCropStatus;
    }

    /**
     * 更新同步配套进度裁剪数量
     * @param markerProp
     */
    private void updateSyncMatingKittingProgress(InstructFormMarkerProp markerProp) {

        if (StrUtil.isBlank(markerProp.getSuit())){
            //确认裁剪(查询同步配套进度数量)
            //查询所有已确认裁剪的任务
//            InstructFormMarkerPropQueryDto markerPropQueryDto = InstructFormMarkerPropQueryDto.builder()
//                    .articleNo(markerProp.getArticleNo())
//                    .productInstructCropId(markerProp.getProductInstructCropId())
//                    .cropStatus(CropStatus.ONCROP.getValue().byteValue())
//                    .build();
//            List<InstructFormMarkerProp> instructFormMarkerProps = instructFormMarkerPropBiz.queryList(markerPropQueryDto);


            List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder()
                    .productInstructCropId(markerProp.getProductInstructCropId())
                    .cropStatus(CropStatus.ONCROP.getValue().byteValue())
//                    .articleNo(markerProp.getArticleNo())
                    .likeArticleNo(markerProp.getArticleNo())
                    .build());


            //处理已裁剪数量比对
            if (CollUtil.isNotEmpty(instructFormBeds)){
                //查询床次唛架数据
                InstructFormBedNumQueryDto numQueryDto = InstructFormBedNumQueryDto
                        .builder()
                        .cropInstructFormBedIdList(instructFormBeds.stream().map(InstructFormBed::getId).distinct().toList())
                        .build();
                List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(numQueryDto);
                Map<String, List<InstructFormBedNum>> bedIdAndSizeMarkerGroup = instructFormBedNums.stream().collect(Collectors.groupingBy(InstructFormBedNum::getCropInstructFormBedId));


                //床次对应的布种(为了应对合裁)
                HashMap<String, List<String>> bedIdAndPartCodeListMap = new HashMap<>();
                instructFormBeds.forEach(instructFormBed -> {
                    String selectPartCode = instructFormBed.getPartCode() + "/" + instructFormBed.getSelectPartCode();
                    List<String> partCodeList = Arrays.stream(selectPartCode.split("/")).distinct().toList();
                    bedIdAndPartCodeListMap.put(instructFormBed.getId(), partCodeList);
                });


                //查询床次拉布明细
                InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder()
                        .cropInstructFormBedIdList(instructFormBeds.stream().map(InstructFormBed::getId).distinct().toList())
                        .build();
                List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(detailQueryDto);

                //查询款式货号对应的bom布种
                List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder()
                        .modelId(markerProp.getModelId())
                        .articleNo(markerProp.getArticleNo())
//                        .suitType(markerProp.getSuit())
                        .build());
                //过滤全部bom(这里不需要判空，能走到这一步说明肯定是有bom的)
                List<String> partCodeList = bomViewDtoList.stream()
                        .filter(f -> StrUtil.isNotBlank(f.getPartCode())
                        &&  (f.getKittingSettingStatus() == null || f.getKittingSettingStatus()))
                        .map(ModelBomViewDto::getPartCode).toList();

                //  尺码 | (布种 | 数量)

                HashMap<String, HashMap<String, Integer>> sizeAndPartCodeAndNumMap = getSizeAndPartCodeAndNumMap(instructSpreaderDetails, bedIdAndSizeMarkerGroup,bedIdAndPartCodeListMap);

                //遍历全部确认裁剪数据，比对对应的布种是否全部完成
                if (CollUtil.isNotEmpty(sizeAndPartCodeAndNumMap)){

                    List<MatingKittingProgressModifyDto> progressModifyDtos = new ArrayList<>();
                    sizeAndPartCodeAndNumMap.forEach((size, partCodeAndNumMap) -> {
                        Set<String> partCodeSet = partCodeAndNumMap.keySet();
                        //如果全部布种都有确认裁剪，查询最小布种完整数量
                        if (partCodeSet.containsAll(partCodeList)){
                            int minNum = partCodeAndNumMap.values().stream().min(Integer::compareTo).orElse(0);
                            if (minNum > 0){
                                progressModifyDtos.add(MatingKittingProgressModifyDto
                                        .builder()
                                        .productInstructCropId(markerProp.getProductInstructCropId())
                                        .productInstructCropCode(markerProp.getProductInstructCropCode())
                                        .articleNo(markerProp.getArticleNo())
                                        .measures(size)
                                        .modelId(markerProp.getModelId())
                                        .cropReportNum(minNum)
                                        .build());
                            }
                        }
                    });
                    if (CollUtil.isNotEmpty(progressModifyDtos)){
                        matingKittingProgressService.batchModifyNum(progressModifyDtos);
                    }
                }

            }
        }else {

            //场景
            //套装

            //确认裁剪(查询同步配套进度数量)
            //查询所有已确认裁剪的任务
//            InstructFormMarkerPropQueryDto markerPropQueryDto = InstructFormMarkerPropQueryDto.builder()
//                    .articleNo(markerProp.getArticleNo())
//                    .productInstructCropId(markerProp.getProductInstructCropId())
//                    .cropStatus(CropStatus.ONCROP.getValue().byteValue())
//                    .build();
//            List<InstructFormMarkerProp> instructFormMarkerProps = instructFormMarkerPropBiz.queryList(markerPropQueryDto);


            List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder()
                    .productInstructCropId(markerProp.getProductInstructCropId())
//                    .articleNo(markerProp.getArticleNo())
                    .likeArticleNo(markerProp.getArticleNo())
                    .cropStatus(CropStatus.ONCROP.getValue().byteValue())
                    .build());

            //处理已裁剪数量比对
            if (CollUtil.isNotEmpty(instructFormBeds)){
                //查询床次唛架数据
                InstructFormBedNumQueryDto numQueryDto = InstructFormBedNumQueryDto
                        .builder()
                        .cropInstructFormBedIdList(instructFormBeds.stream().map(InstructFormBed::getId).distinct().toList())
                        .build();
                List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(numQueryDto);
                Map<String, List<InstructFormBedNum>> bedIdAndSizeMarkerGroup = instructFormBedNums.stream().collect(Collectors.groupingBy(InstructFormBedNum::getCropInstructFormBedId));


                //床次对应的布种(为了应对合裁)
                HashMap<String, List<String>> bedIdAndPartCodeListMap = new HashMap<>();
                instructFormBeds.forEach(instructFormBed -> {
                    String selectPartCode = instructFormBed.getPartCode() + "/" + instructFormBed.getSelectPartCode();
                    List<String> partCodeList = Arrays.stream(selectPartCode.split("/")).distinct().toList();
                    bedIdAndPartCodeListMap.put(instructFormBed.getId(), partCodeList);
                });

                //查询床次拉布明细
                InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder()
//                        .cropInstructFormMarkerPropIdList(instructFormMarkerProps.stream().map(InstructFormMarkerProp::getId).toList())
                        .cropInstructFormBedIdList(instructFormBeds.stream().map(InstructFormBed::getId).distinct().toList())
                        .build();
                List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(detailQueryDto);

                //查询款式货号对应的bom布种
                List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder()
                        .modelId(markerProp.getModelId())
                        .articleNo(markerProp.getArticleNo())
                        //按照套装查询
                        .suitType(markerProp.getSuit())
                        .build());
                //过滤全部bom(这里不需要判空，能走到这一步说明肯定是有bom的)
                List<String> partCodeList = bomViewDtoList.stream()
                        .filter(f -> StrUtil.isNotBlank(f.getPartCode())
                        &&  (f.getKittingSettingStatus() == null || f.getKittingSettingStatus()))
                        .map(ModelBomViewDto::getPartCode).distinct().toList();

                //  尺码 | (布种 | 数量)

                HashMap<String, HashMap<String, Integer>> sizeAndPartCodeAndNumMap = getSizeAndPartCodeAndNumMap(instructSpreaderDetails, bedIdAndSizeMarkerGroup,bedIdAndPartCodeListMap);


                //遍历全部确认裁剪数据，比对对应的布种是否全部完成
                if (CollUtil.isNotEmpty(sizeAndPartCodeAndNumMap)){

                    List<MatingKittingProgressModifyDto> progressModifyDtos = new ArrayList<>();
                    sizeAndPartCodeAndNumMap.forEach((size, partCodeAndNumMap) -> {
                        Set<String> partCodeSet = partCodeAndNumMap.keySet();
                        //如果全部布种都有确认裁剪，查询最小布种完整数量
                        if (partCodeSet.containsAll(partCodeList)){
                            int minNum = partCodeAndNumMap.values().stream().min(Integer::compareTo).orElse(0);
                            if (minNum > 0){
                                progressModifyDtos.add(MatingKittingProgressModifyDto
                                        .builder()
                                        .productInstructCropId(markerProp.getProductInstructCropId())
                                        .productInstructCropCode(markerProp.getProductInstructCropCode())
                                        .articleNo(markerProp.getArticleNo())
                                        .modelId(markerProp.getModelId())
                                        .measures(size)
                                        .cropReportNum(minNum)
                                        .build());
                            }
                        }else if (StrUtil.isNotBlank(markerProp.getSuit())){
                            //如果该指令单是套装数据，且没有对应的布种，则查询其他套装是否有该布种裁片数据

                            //todo 待定，需要确认的生产订单怎么拆分
                            //1、反查询另外一个套装
                            //2、根据另外一个套装查询查询对应的任务确认布种数据
                            List<String> otherPartCodeList = partCodeList.stream().filter(partCode -> !partCodeSet.contains(partCode)).toList();
                            //查询对应布种在裁片中是否有多个套装标识，如果是则查询裁剪任务
                            //查询裁剪任务是否已确认
                            //查询对应的尺码、拉布、具体数量

                        }
                    });
                    if (CollUtil.isNotEmpty(progressModifyDtos)){
                        matingKittingProgressService.batchModifyNum(progressModifyDtos);
                    }
                }

            }
        }

    }

    private static HashMap<String, HashMap<String, Integer>> getSizeAndPartCodeAndNumMap(List<InstructSpreaderDetail> instructSpreaderDetails,
                                                                                         Map<String, List<InstructFormBedNum>> bedIdAndSizeMarkerGroup,
                                                                                         HashMap<String, List<String>> bedIdAndPartCodeListMap) {
        HashMap<String,HashMap<String, Integer>> sizeAndPartCodeAndNumMap = new HashMap<>();

        //遍历拉布明细
        instructSpreaderDetails.forEach(instructSpreaderDetail -> {
            //查询拉布过的床次明细数量
            List<InstructFormBedNum> formBedNumList = bedIdAndSizeMarkerGroup.get(instructSpreaderDetail.getCropInstructFormBedId());

            //查询拉布过的床次对应的布种(合裁就会出现多个)
            List<String> partCodeList = bedIdAndPartCodeListMap.get(instructSpreaderDetail.getCropInstructFormBedId());


            formBedNumList.forEach(instructFormBedNum -> {
                //唛架 * 层数 = 实际数量
                int i = instructFormBedNum.getSizeMarker() * instructSpreaderDetail.getSpreaderStorey();

                HashMap<String, Integer> partCodeAndNumMap = sizeAndPartCodeAndNumMap.get(instructFormBedNum.getMeasures());
                if (partCodeAndNumMap == null){
                    //直接为空、插入数据
                    partCodeAndNumMap = new HashMap<>();
                    //所有布种设置数量初始
                    for (String partCode : partCodeList) {
                        partCodeAndNumMap.put(partCode, i);
                    }
                    sizeAndPartCodeAndNumMap.put(instructFormBedNum.getMeasures(),partCodeAndNumMap);
//                    sizeAndPartCodeAndNumMap.put(instructFormBedNum.getMeasures(), new HashMap<>(){{put(instructFormBedNum.getPartCode(), i);}});
                }else {
                    for (String partCode : partCodeList) {
                        //没有对应布种数据，插入对应布种数据
                        //对应数据递增
                        partCodeAndNumMap.merge(partCode, i, Integer::sum);
                    }
                    sizeAndPartCodeAndNumMap.put(instructFormBedNum.getMeasures(), partCodeAndNumMap);

//                    Integer partCodeAndNum = partCodeAndNumMap.get(instructFormBedNum.getPartCode());
//                    if (partCodeAndNum == null){
//                        //没有对应布种数据，插入对应布种数据
//                        partCodeAndNumMap.put(instructFormBedNum.getPartCode(), i);
//                        sizeAndPartCodeAndNumMap.put(instructFormBedNum.getMeasures(), partCodeAndNumMap);
//                    }else {
//                        //对应数据递增
//                        partCodeAndNumMap.put(instructFormBedNum.getPartCode(), partCodeAndNum + i);
//                        sizeAndPartCodeAndNumMap.put(instructFormBedNum.getMeasures(), partCodeAndNumMap);
//                    }
                }
            });
        });
        return sizeAndPartCodeAndNumMap;
    }

    /**
     * 查询裁剪任务裁次数据
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<String> queryTaskTimes(InstructFormMarkerPropQueryDto queryDto) {
        //校验
        if (StrUtil.isBlank(queryDto.getId())) {
            throw new ServiceException("主键必传:id");
        }
        //仅查询已拉布的裁次数据
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(queryDto.getId());
        if (markerProp == null) {
            throw new ServiceException("查询不到裁剪任务主数据");
        }
        //查询已拉布的裁次数据 (理论上只有 待拉布 和 已拉布，这里做一个兼容)
        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().cropInstructFormMarkerPropId(markerProp.getId()).neSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue()).build());
        if (CollUtil.isEmpty(instructFormBeds)) {
            throw new ServiceException("查询不到已拉布的床次");
        }


        //床次拼接优化
        List<String> bedNumJoin = instructFormBeds.stream().sorted(Comparator.comparing(InstructFormBed::getMarkerBedNum)).map(m -> {
            if (m.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue())) {
                //待拉布床次，需要显示待拉布
                return m.getMarkerBedNum() + "-" + "待";
            }else if (m.getSpreaderStatus().equals(SpreaderStatus.PARTSPREADER.getValue().byteValue())) {
                //部分拉布
                return m.getMarkerBedNum() + "-" + "部";
            }
            //已完工床次，需要显示完成
            return m.getMarkerBedNum().toString();
        }).toList();

        return bedNumJoin;
    }

    /**
     * 平板拉布待拉布数据 任务列表
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<InstructFormMarkerPropViewDto> queryListSpreader(InstructFormMarkerPropQueryDto queryDto) {

        if (StrUtil.isBlank(queryDto.getSpreaderCodeJoin())) {
            throw new ServiceException("拉布机不能未空:spreaderCodeJoin");
        }
        //查询已分配\未完成拉布的任务数据
        queryDto.setAllocatedStatus(Boolean.TRUE);
        queryDto.setNeSpreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue());

        PageInfo<InstructFormMarkerPropViewDto> dtoPageInfo = getHandleGeneralInstructFormMarkerPropViewDtoPageInfo(queryDto);
        if (dtoPageInfo == null) {
            return null;
        }

        List<String> markerPropIdList = dtoPageInfo.getList().stream().map(InstructFormMarkerPropViewDto::getProductMarkerPropId).toList();

        //查询床次，用布量数据合计优化
        Map<String, List<MarkerPropBedViewDto>> propIdAndBedGroup;
        List<MarkerPropBedViewDto> markerPropBedViewDtos = markerPropBedClient.queryList(MarkerPropBedQueryDto.builder().propIdList(markerPropIdList).build());
        if (CollUtil.isNotEmpty(markerPropBedViewDtos)) {
            propIdAndBedGroup = markerPropBedViewDtos.stream().collect(Collectors.groupingBy(MarkerPropBedViewDto::getPropId));
        } else {
            propIdAndBedGroup = new HashMap<>();
        }

        //计划用码量转换
        dtoPageInfo.getList().forEach(f -> {
            //计划用码量 = 此裁剪任务的总用布量
            if (propIdAndBedGroup.containsKey(f.getProductMarkerPropId())) {
                List<MarkerPropBedViewDto> bedViewDtos = propIdAndBedGroup.get(f.getProductMarkerPropId());
                f.setPlannedClothUsage(bedViewDtos.stream().map(MarkerPropBedViewDto::getClothUsage).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            }
        });

        return dtoPageInfo;
    }

    /**
     * 查询平板拉布拉布记录任务列表
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<InstructFormMarkerPropViewDto> queryListRecordSpreader(InstructFormMarkerPropQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getSpreaderCodeJoin())) {
            throw new ServiceException("拉布机不能未空:spreaderCodeJoin");
        }
        //查询已分配\未拉布的任务数据()
        queryDto.setAllocatedStatus(Boolean.TRUE);
        queryDto.setSpreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue());
        //分页查询拉布数据
        PageInfo<InstructFormMarkerPropViewDto> dtoPageInfo = getHandleGeneralInstructFormMarkerPropViewDtoPageInfo(queryDto);
        if (dtoPageInfo == null) {
            return null;
        }
        return dtoPageInfo;
    }

    /**
     * @param putVo
     * @return
     */
    @Override
    public Boolean updateStartTime(InstructFormMarkerPropPutVo putVo) {

        //校验裁剪任务
        if (StrUtil.isBlank(putVo.getId())) {
            throw new ServiceException("裁剪任务主键必填:id");
        }
        //校验数据
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(putVo.getId());
        if (markerProp == null) {
            throw new ServiceException("主键查询不到裁剪任务");
        }

        //如果开始时间已有了不进行更新
        if (markerProp.getSpreaderRealityStartTime() != null) {
            throw new ServiceException("裁剪任务已有开始时间,不许要再进行更新");
        }

        return instructFormMarkerPropBiz.updateById(InstructFormMarkerProp.builder().spreaderRealityStartTime(LocalDateTime.now()).id(putVo.getId()).build());
    }


    /**
     * 裁剪任务-多色合裁
     * @param queryDto
     * @return
     */
    @Override
    public boolean mergeFormMarkerProp(InstructFormMarkerPropQueryDto queryDto) {

        //功能待定
        //校验
        if (CollUtil.isEmpty(queryDto.getIdList())){
            throw new ServiceException("裁剪任务主键必填:idList");
        }
        //查询任务
        List<InstructFormMarkerProp> instructFormMarkerProps = instructFormMarkerPropBiz.queryList(InstructFormMarkerPropQueryDto.builder().idList(queryDto.getIdList()).build());
        //查询所有的历史数据出来进行更新
        List<String> propMarkerPropIdList = instructFormMarkerProps.stream().map(InstructFormMarkerProp::getProductMarkerPropId).distinct().toList();
        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().productMarkerPropIdList(propMarkerPropIdList).build());
        boolean anyMatch = instructFormBeds.stream().anyMatch(f -> f.getSpreaderStatus() != SpreaderStatus.WAITSPREADER.getValue().byteValue());
        if (anyMatch){
            throw new ServiceException("选中合裁布种唛架有已拉布的裁剪任务、床次");
        }
        //校验唛架是否支持合并
        checkMarkerPropMerge(instructFormMarkerProps);

        //获取勾选任务的床次(需要合裁)
        List<InstructFormBed> formBeds = instructFormBeds.stream().
                filter(f -> queryDto.getIdList().contains(f.getCropInstructFormMarkerPropId()))
                .toList();
        List<String> markerPropBedIdList = formBeds.stream().map(InstructFormBed::getProductMarkerPropBedId).distinct().toList();

        //和裁新的id
        MarkerPropViewDto markerPropViewDto  = markerPropBedClient.mergeMarkerPropFormBed(MarkerPropBedModifyDto.builder().idList(markerPropBedIdList).build());

        boolean mergeMarkerPropFlag = Objects.nonNull(markerPropViewDto);
        if (mergeMarkerPropFlag && !markerPropViewDto.getId().equals(instructFormMarkerProps.get(0).getProductMarkerPropId())){
            //更新唛架床次
            updateFormBedMarkerBedNum(queryDto, markerPropViewDto, instructFormBeds);
        }

        //删除合裁裁剪任务id
        QueryWrapper<InstructFormMarkerProp> markerPropQueryWrapper = new QueryWrapper<>();
        markerPropQueryWrapper.in("id", queryDto.getIdList());
        boolean remove = instructFormMarkerPropBiz.remove(markerPropQueryWrapper);
        //删除裁剪任务床次id
        List<String> bedIdList = instructFormBeds.stream().map(InstructFormBed::getId).toList();
        QueryWrapper<InstructFormBed> bedQueryWrapper = new QueryWrapper<>();
        bedQueryWrapper.in("crop_instruct_form_marker_prop_id", queryDto.getIdList());
        boolean remove1 = instructFormBedBiz.remove(bedQueryWrapper);
        //删除裁剪任务床次明细
        QueryWrapper<InstructFormBedNum> bedNumQueryWrapper = new QueryWrapper<>();
        bedNumQueryWrapper.in("crop_instruct_form_marker_prop_id", queryDto.getIdList());
        boolean remove2 = instructFormBedNumBiz.remove(bedNumQueryWrapper);

        return mergeMarkerPropFlag;
    }

    private void updateFormBedMarkerBedNum(InstructFormMarkerPropQueryDto queryDto, MarkerPropViewDto markerPropViewDto, List<InstructFormBed> instructFormBeds) {
        //更新历史的任务床次
        InstructFormMarkerProp newFormMarkerProp = instructFormMarkerPropBiz.queryByModel(InstructFormMarkerPropQueryDto.builder().productMarkerPropId(markerPropViewDto.getId()).build());
        //查询所有的历史数据出来进行更新(排除当前货号)
        List<String> updateMarkerPropIdList = instructFormBeds.stream().map(InstructFormBed::getCropInstructFormMarkerPropId).filter(f -> !queryDto.getIdList().contains(f)).toList();
        if (CollUtil.isNotEmpty(updateMarkerPropIdList)){

            UpdateWrapper<InstructFormMarkerProp> markerPropQueryWrapper = new UpdateWrapper<>();
            markerPropQueryWrapper.in("product_marker_prop_id", updateMarkerPropIdList);
            markerPropQueryWrapper.eq("product_marker_prop_id", markerPropViewDto.getId());
            markerPropQueryWrapper.eq("article_no", newFormMarkerProp.getArticleNo());
            markerPropQueryWrapper.eq("colour_details", newFormMarkerProp.getColourDetails());
            markerPropQueryWrapper.eq("item_colour", newFormMarkerProp.getItemColour());
            instructFormMarkerPropBiz.update(markerPropQueryWrapper);

            //已经更新过的床次数据
            List<MarkerPropBedViewDto> markerPropBedViewDtos = markerPropBedClient.queryList(MarkerPropBedQueryDto.builder().propId(markerPropViewDto.getId()).build());
            Map<String, Integer> propBedAndBedCodeMap = markerPropBedViewDtos.stream().collect(Collectors.toMap(MarkerPropBedViewDto::getId, MarkerPropBedViewDto::getBedCode));
            //需要更新的床次数据
            List<InstructFormBed> updateInstructFormBedList = new ArrayList<>();
            List<InstructFormBed> instructFormBedList = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().productMarkerPropIdList(updateMarkerPropIdList).build());

            List<InstructFormBedNum> updateInstructFormBedNumList = new ArrayList<>();
            List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder().productMarkerPropIdList(updateMarkerPropIdList).build());
            Map<String, List<InstructFormBedNum>> formBedGoup = instructFormBedNums.stream().collect(Collectors.groupingBy(InstructFormBedNum::getCropInstructFormBedId));

            for (InstructFormBed instructFormBed : instructFormBedList) {

                //更新床次
                InstructFormBed updateFormBed = InstructFormBed.builder()
                        .id(instructFormBed.getId())
                        .markerBedNum(propBedAndBedCodeMap.get(instructFormBed.getProductMarkerPropBedId()))
                        .build();
                updateInstructFormBedList.add(updateFormBed);

                //更新床次明细
                for (InstructFormBedNum instructFormBedNum : formBedGoup.get(instructFormBed.getId())) {
                    updateInstructFormBedNumList.add(InstructFormBedNum.builder().id(instructFormBedNum.getId()).markerBedNum(updateFormBed.getMarkerBedNum()).build());
                }
            }
            instructFormBedBiz.updateBatchById(updateInstructFormBedList);
            instructFormBedNumBiz.updateBatchById(updateInstructFormBedNumList);
        }
    }

    private void checkMarkerPropMerge(List<InstructFormMarkerProp> instructFormMarkerProps) {
        //查询唛架是否相同(裁剪指令单id相同、货号不同、布种相同、材料编码、名称、幅宽、 --> 唛架是否一样)
        List<String> articleNoList = instructFormMarkerProps.stream()
                .map(m -> Arrays.stream(m.getArticleNo().split("/")).toList())
                .flatMap(Collection::stream)
                .distinct().toList();
        //按照 裁剪指令单id、布种、材料编码、名称 分组校验
        Map<String, List<InstructFormMarkerProp>> checkGroup = instructFormMarkerProps.stream()
                .collect(Collectors.groupingBy(g -> g.getProductInstructCropId() +
                        g.getSelectPartCode() +
                        g.getMaterialCode() +
                        g.getMaterialCode() +
                        g.getMaterialName()));
        if (checkGroup.size() > 1){
            throw new ServiceException("裁剪任务布种、材料编码、名称、幅宽 不同不可多色合裁");
        }
        //校验多个货号，布种，材料、名称 的幅宽是否一致，不一致也不可合裁
        InstructFormMarkerProp markerProp = instructFormMarkerProps.get(0);
        ModelBomQueryDto bomQueryDto = ModelBomQueryDto.builder()
                .modelId(markerProp.getModelId())
                .articleNoList(articleNoList)
                .partCode(markerProp.getPartCode())
                .materialCode(markerProp.getMaterialCode())
                .build();
        List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(bomQueryDto);
        List<String> widthList = bomViewDtoList.stream().map(ModelBomViewDto::getWidth).distinct().toList();
        if (widthList.size() != 1){
            throw new ServiceException("裁剪任务货号物料幅宽不一致不可合裁");
        }
    }


    /**
     * 查询条件单独处理
     *
     * @param queryDto
     * @return
     */
    private static InstructFormMarkerPropQueryDto getInstructFormMarkerPropQueryDto(InstructFormMarkerPropQueryDto queryDto) {
        InstructFormMarkerPropQueryDto markerPropQueryDto = InstructFormMarkerPropQueryDto
                .builder()
                //任务单号模糊
                .likeCropMarkerPropTaskCode(queryDto.getCropMarkerPropTaskCode())
                //板拉布机模糊
                .spreaderCodeJoin(queryDto.getSpreaderCodeJoin())
                //裁剪指令单号模糊
                .likeProductInstructCropCode(queryDto.getProductInstructCropCode())
                //裁剪指令单类型
                .instructCropTypeList(queryDto.getInstructCropTypeList())
                //生产指令单号模糊
                .likeProductionOrderCode(queryDto.getProductionOrderCode())
                //款式编码模糊
                .likeModelCode(queryDto.getModelCode())
                //货单号模糊
                .likeArticleNo(queryDto.getArticleNo())
                //款式分类名称模糊
                .styleClassifyName(queryDto.getStyleClassifyName())
                //品牌
                .brandId(queryDto.getBrandId())
                .brandIdList(queryDto.getBrandIdList())
                //季度
                .quarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode())
                .quarterDictionaryDetailCodeList(queryDto.getQuarterDictionaryDetailCodeList())
                //阶段
                .stageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode())
                .stageDictionaryDetailCodeList(queryDto.getStageDictionaryDetailCodeList())
                //国家
                .countryIdList(queryDto.getCountryIdList())
                //批次
                .orderBatchList(queryDto.getOrderBatchList())
                //物料
                .materialCode(queryDto.getMaterialCode())
                .materialName(queryDto.getMaterialName())
                .itemColour(queryDto.getItemColour())
                //分配状态
                .allocatedStatus(queryDto.getAllocatedStatus())
                .allocatedStatusList(queryDto.getAllocatedStatusList())
                //票据打印状态
                .ticketPrintStatus(queryDto.getTicketPrintStatus())
                .ticketPrintStatusList(queryDto.getTicketPrintStatusList())
                //拉布状态
                .spreaderStatus(queryDto.getSpreaderStatus())
                .spreaderStatusList(queryDto.getSpreaderStatusList())
                //裁剪状态
                .cropStatus(queryDto.getCropStatus())
                .cropStatusList(queryDto.getCropStatusList())
                .flowingId(queryDto.getFlowingId())
                .index(queryDto.getIndex())
                .size(queryDto.getSize())
                .neSpreaderStatus(queryDto.getNeSpreaderStatus())
                .isClassMete(queryDto.getIsClassMete())
//                .partCode(queryDto.getPartCode())
                .likeSelectPartCode(queryDto.getPartCode())
                .build();

        //拉布开始时间区间
        if (CollUtil.isNotEmpty(queryDto.getSpreaderRealityStartTimeList())) {
            LocalDateTime startDateTime = LocalDate.parse(queryDto.getSpreaderRealityStartTimeList().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd")).atTime(LocalTime.MIN);
            LocalDateTime endDateTime = LocalDate.parse(queryDto.getSpreaderRealityStartTimeList().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd")).atTime(LocalTime.MAX);
            markerPropQueryDto.setStartSpreaderRealityStartTime(startDateTime);
            markerPropQueryDto.setEndSpreaderRealityStartTime(endDateTime);
        }

        //拉布结束时间区间
        if (CollUtil.isNotEmpty(queryDto.getSpreaderRealityEndTimeList())) {
            LocalDateTime startDateTime = LocalDate.parse(queryDto.getSpreaderRealityEndTimeList().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd")).atTime(LocalTime.MIN);
            LocalDateTime endDateTime = LocalDate.parse(queryDto.getSpreaderRealityEndTimeList().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd")).atTime(LocalTime.MAX);
            markerPropQueryDto.setStartSpreaderRealityEndTime(startDateTime);
            markerPropQueryDto.setEndSpreaderRealityEndTime(endDateTime);
        }

        return markerPropQueryDto;
    }


    /**
     * 设置按钮状态
     *
     * @param getVo 获取vo
     * @param getVo 指示表格
     */
    private static void setButtonStatus(InstructFormMarkerPropViewDto getVo) {
        if (SpreaderStatus.WAITSPREADER.getValue().equals(getVo.getSpreaderStatus().intValue())) {
            //打菲空白
            getVo.setBtnsStatus(SpreaderStatus.WAITSPREADER.getValue());
        } else if (SpreaderStatus.PARTSPREADER.getValue().equals(getVo.getSpreaderStatus().intValue())) {
            //2 是 显示打印菲票显示按钮
            getVo.setBtnsStatus(SpreaderStatus.PARTSPREADER.getValue());
        } else {
            //2 是 显示打印菲票显示按钮
            getVo.setBtnsStatus(SpreaderStatus.ONSPREADER.getValue());
        }
    }


    /**
     * 查询分页公共数据
     *
     * @param queryDto
     * @return
     */
    private PageInfo<InstructFormMarkerPropViewDto> getHandleGeneralInstructFormMarkerPropViewDtoPageInfo(InstructFormMarkerPropQueryDto queryDto) {
        //查询条件处理拆分
        InstructFormMarkerPropQueryDto propQueryDto = getInstructFormMarkerPropQueryDto(queryDto);
        //查询
        PageInfo<InstructFormMarkerPropViewDto> dtoPageInfo = instructFormMarkerPropBiz.queryInstructFormMarkerPropPage(propQueryDto);
        if (dtoPageInfo == null) {
            return null;
        }

        List<InstructFormMarkerPropViewDto> pageInfoList = dtoPageInfo.getList();

        handleResultList(pageInfoList);
        return dtoPageInfo;
    }

    private void handleResultList(List<InstructFormMarkerPropViewDto> pageInfoList) {
        //查询计划层数以及实际层数数据
        List<String> formPropIdList = pageInfoList.stream().map(InstructFormMarkerPropViewDto::getId).toList();

        //查询唛架床次
        Map<String, List<InstructFormBed>> instructFormBedMarkerPropIdMap = new HashMap<>();
        //查询床次，用布量数据合计优化
        Map<String, List<MarkerPropBedViewDto>> propIdAndBedGroup = new HashMap<>();

        getFormBedMarkerPropIdMap(formPropIdList,instructFormBedMarkerPropIdMap,propIdAndBedGroup);
        //查询唛架明细
        Map<String, List<InstructFormBedNum>> bedNumPropIdGroup = getBedNumPropIdGroup(formPropIdList);

        pageInfoList.forEach(f -> {
            //裁剪类型
            f.setInstructCropTypeName(ProductInstructCropType.getNameByValue(f.getInstructCropType()));

            //层数
            List<InstructFormBed> instructFormBed = instructFormBedMarkerPropIdMap.get(f.getId());
            if (instructFormBed != null) {
                //计划层数
                f.setPlannedStorey(instructFormBed.stream().mapToInt(m -> m.getPlannedStorey() == null ? 0 : m.getPlannedStorey()).sum());
                //实际层数
                f.setSpreaderTorey(instructFormBed.stream().mapToInt(m -> m.getSpreaderTorey() == null ? 0 : m.getSpreaderTorey()).sum());
                //床次组合
                String bedCodeJoin = instructFormBed.stream().map(m -> m.getMarkerBedNum().toString()).collect(Collectors.joining("/"));
                f.setMarkerBedNumJoin(bedCodeJoin);
                f.setBedCodeJoin(bedCodeJoin);
                //计划-实际层数 = 剩余层数
                f.setResidueStorey(f.getPlannedStorey() - f.getSpreaderTorey());

                //已拉布床次
                String alreadySpreaderStatusBedCode = instructFormBed.stream()
                        .filter(bedFilter -> !bedFilter.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue()))
                        .map(m -> m.getMarkerBedNum().toString()).collect(Collectors.joining("/"));
                f.setAlreadyCompleteBedCode(alreadySpreaderStatusBedCode);
            }

            //计划用码量 = 此裁剪任务的总用布量
            if (propIdAndBedGroup.containsKey(f.getProductMarkerPropId())) {
                List<MarkerPropBedViewDto> bedViewDtos = propIdAndBedGroup.get(f.getProductMarkerPropId());
                f.setPlannedClothUsage(bedViewDtos.stream().map(MarkerPropBedViewDto::getClothUsage).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            }
            //唛架每笔
            if (bedNumPropIdGroup.containsKey(f.getId())){
                String measuresAndSizeMarker = bedNumPropIdGroup.get(f.getId()).stream()
                        .sorted(Comparator.comparingInt(InstructFormBedNum::getMarkerBedNum))
                        .map(m -> m.getMeasures() + "-" + m.getSizeMarker())
                        .collect(Collectors.joining(","));
                f.setMeasuresAndSizeMarker(measuresAndSizeMarker);
            }

            //拉布状态
            f.setSpreaderStatusName(SpreaderStatus.getNameByCode(f.getSpreaderStatus().intValue()));
            //裁剪状态
            f.setCropStatusName(CropStatus.getNameByCode(f.getCropStatus().intValue()));
            //打菲状态
            f.setTicketPrintStatusName(TicketPrintStatus.getNameByCode(f.getTicketPrintStatus()));

            //唛架详情


        });
    }

    private Map<String, List<InstructFormBedNum>> getBedNumPropIdGroup(List<String> formPropIdList) {
        Map<String, List<InstructFormBedNum>> bedNumPropIdGroup;
        List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder().cropInstructFormMarkerPropIdList(formPropIdList).build());
        if (CollUtil.isNotEmpty(instructFormBedNums)){
            bedNumPropIdGroup = instructFormBedNums.stream().collect(Collectors.groupingBy(InstructFormBedNum::getCropInstructFormMarkerPropId));
        }else {
            bedNumPropIdGroup = new HashMap<>();
        }
        return bedNumPropIdGroup;
    }


    private void getFormBedMarkerPropIdMap(List<String> formPropIdList,
                                                                         Map<String, List<InstructFormBed>> instructFormBedMarkerPropIdMap,
                                                                         Map<String, List<MarkerPropBedViewDto>> propIdAndBedGroup) {
        //查询床次统计数据
        List<InstructFormBed> instructFormBedList = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().cropInstructFormMarkerPropIdList(formPropIdList).build());
        if (CollUtil.isNotEmpty(formPropIdList)) {
            instructFormBedMarkerPropIdMap.putAll(instructFormBedList.stream().collect(Collectors.groupingBy(InstructFormBed::getCropInstructFormMarkerPropId)));
            //查询唛架床次
            List<MarkerPropBedViewDto> markerPropBedViewDtos = markerPropBedClient.queryList(MarkerPropBedQueryDto.builder().idList(instructFormBedList.stream().map(InstructFormBed::getProductMarkerPropBedId).distinct().toList()).build());
            if (CollUtil.isNotEmpty(markerPropBedViewDtos)){
                propIdAndBedGroup.putAll(markerPropBedViewDtos.stream().collect(Collectors.groupingBy(MarkerPropBedViewDto::getPropId)));
            }
        }
    }


}
