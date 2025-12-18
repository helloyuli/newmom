package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.InstructBindAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructBindDetailAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructBindDetailSerialAddDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailSerialViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailViewDto;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesDetailQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.InstructBindDetailMapper;
import com.cnatii.mom.crop.mapper.InstructBindDetailSerialMapper;
import com.cnatii.mom.crop.mapper.ProductCropPlanTimesMapper;
import com.cnatii.mom.crop.service.InstructBindService;
import com.cnatii.mom.crop.service.PrintCreateService;
import com.cnatii.mom.crop.vo.input.CropInfoPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormPrintCreateVo;
import com.cnatii.mom.crop.vo.output.BindMeasureQualityVo;
import com.cnatii.mom.crop.vo.output.BindNumberVo;
import com.cnatii.mom.crop.vo.output.CropPlanTimesDetailGetVo;
import com.cnatii.mom.crop.vo.output.MeasureQualityVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定记录 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-12-11
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class InstructBindServiceImpl implements InstructBindService {

    @Resource
    private InstructBindBiz instructBindBiz;

    @Resource
    private InstructBindDetailBiz instructBindDetailBiz;

    @Resource
    private InstructBindDetailSerialBiz instructBindDetailSerialBiz;

    @Resource
    @Lazy
    private PrintCreateService printCreateService;

    @Resource
    private InstructSpreaderDetailBiz instructSpreaderDetailBiz;

    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;

    @Resource
    private CropInstructFormBiz cropInstructFormBiz;

    @Resource
    private InstructFormClothBindBiz instructFormClothBindBiz;

    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;
    @Resource
    private ProductCropPlanClient productCropPlanClient;

    @Resource
    private ProductCropPlanTimesDetailClient productCropPlanTimesDetailClient;

    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;

    @Resource
    private InstructFormAllocationBiz instructFormAllocationBiz;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;


    @Override
    public Boolean createPrintV2(InstructBindAddDto addDto) {
        List<InstructFormAllocation> instructFormAllocations = getAllocationList(addDto);
        //查询裁剪任务
        CropInstructForm instructForm = cropInstructFormBiz.queryById(instructFormAllocations.get(0).getInstructFormId());
        //查询拉布详情id
        List<String> instructFormIdList = instructFormAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList();
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().bedNum(addDto.getBedNum()).cropInstructFormAllocationIdList(addDto.getCropInstructFormAllocationIdList()).instructFormIdList(instructFormIdList).build());
        Map<String, InstructSpreaderDetail> spreaderDetailMap = instructSpreaderDetails.stream().collect(Collectors.toMap(InstructSpreaderDetail::getCropInstructFormAllocationId, instructSpreaderDetail -> instructSpreaderDetail));


        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(instructForm.getModelId())./*colourArticleNoList(List.of(instructForm.getArticleNo())).*/build());


        AtomicBoolean returnBoolean = new AtomicBoolean(true);
        if (checkInstructPrint(addDto, instructSpreaderDetails)) {
            return true;
        }


        //2、生成新的绑定数据
        List<InstructBindDetailAddDto> instructBindDetailAddDtoList = addDto.getInstructBindDetailAddDtoList();
        if (CollUtil.isEmpty(instructBindDetailAddDtoList)) {
            throw new ServiceException("绑定数据未空");
        }
        //按照分配任务id分组
        Map<String, List<InstructBindDetailAddDto>> timesIdGroup = instructBindDetailAddDtoList.stream().collect(Collectors.groupingBy(InstructBindDetailAddDto::getCropPlanTimesId));

        //遍历分配任务(不同的分配任务不同去生成打印菲票)
        instructFormAllocations.forEach(allocation -> {
            //兼容历史数据,一个任务已生成，一个任务没生成可以打印菲票
            List<InstructBind> instructBinds = instructBindBiz.queryList(InstructBindQueryDto.builder().cropInstructFormAllocationId(allocation.getId()).bedNum(addDto.getBedNum()).build());
            if (CollUtil.isNotEmpty(instructBinds)) {
                return;
            }

            InstructSpreaderDetail instructSpreaderDetail = getInstructSpreaderDetail(allocation, spreaderDetailMap);
            if (ObjectUtil.isEmpty(instructSpreaderDetail)) {
                //当前床次没拉布不处理数据
                return;
            }

            //新增绑定主数据
            InstructBindAddDto instructBindAddDto = BeanUtil.copyProperties(addDto, InstructBindAddDto.class);
            instructBindAddDto.setInstructFormId(allocation.getInstructFormId());
            instructBindAddDto.setCropInstructFormAllocationId(allocation.getId());
            instructBindAddDto.setSpreaderDetailId(instructSpreaderDetail.getId());
            instructBindAddDto.setCropPlanTimesId(allocation.getCropPlanTimesId());
            instructBindAddDto.setCropPlanId(allocation.getProductCropPlanId());

            instructBindBiz.add(instructBindAddDto);

            //3、绑定数据重新赋值
            List<InstructBindDetailAddDto> instructBindDetailAddDtos = timesIdGroup.get(allocation.getCropPlanTimesId());
            if (CollUtil.isEmpty(instructBindDetailAddDtos)) {
                return;
            }
            //绑定数据校验(多个任务校验（ps:没办法同时校验，才在里面校验了）)
            instructBindAddDto.setInstructBindDetailAddDtoList(instructBindDetailAddDtos);
            checkQualityBindNum(instructBindAddDto, articleNoIndexPartCode);

            instructBindDetailAddDtos.forEach(instructBindDetailAddDto -> {
                instructBindDetailAddDto.setInstructFormId(instructBindAddDto.getInstructFormId());
                instructBindDetailAddDto.setInstructBindId(instructBindAddDto.getId());
                instructBindDetailAddDto.setBedNum(instructBindAddDto.getBedNum());
                instructBindDetailAddDto.setCropInstructFormAllocationId(instructBindAddDto.getCropInstructFormAllocationId());
                instructBindDetailAddDto.setCropPlanTimesId(instructBindAddDto.getCropPlanTimesId());
                instructBindDetailAddDto.setId(IdUtil.getSnowflakeNextIdStr());

                try {
                    Thread.sleep(1);
                } catch (Exception e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException("绑定数据赋值异常");
                }
            });
            Boolean batchBindDetailBoolean = instructBindDetailBiz.batchAddDto(instructBindDetailAddDtos);
            if (!batchBindDetailBoolean) {
                throw new ServiceException("保存绑定尺码详情信息失败");
            }

            //4、保存床次尺码信息对应的顺序号件数
            instructBindDetailAddDtos.forEach(instructBindDetailAddDto -> {
                List<InstructBindDetailSerialAddDto> detailSerialAddDtoList = instructBindDetailAddDto.getInstructBindDetailSerialAddDtoList();
                detailSerialAddDtoList.forEach(instructBindDetailSerialAddDto -> {
                    instructBindDetailSerialAddDto.setInstructBindDetailId(instructBindDetailAddDto.getId());
                    instructBindDetailSerialAddDto.setInstructFormId(instructBindAddDto.getInstructFormId());

                    //绑定件数
                    int wait = instructBindDetailSerialAddDto.getQualityWait();
                    instructBindDetailSerialAddDto.setQualityBind(wait);
                    instructBindDetailSerialAddDto.setCropInstructFormAllocationId(instructBindAddDto.getCropInstructFormAllocationId());
                });

                log.info("InstructBindDetailSerialAddDtoList:{}", JSONUtil.toJsonStr(instructBindDetailAddDto.getInstructBindDetailSerialAddDtoList()));
                Boolean addBindDetailSerial = instructBindDetailSerialBiz.batchAdd(instructBindDetailAddDto.getInstructBindDetailSerialAddDtoList());
                if (!addBindDetailSerial) {
                    throw new ServiceException("保存床次尺码信息对应的顺序号件数失败");
                }
            });

            //5、保存菲票优化
            //传入参数优化
            InstructFormPrintCreateVo formPrintCreateVo = InstructFormPrintCreateVo.builder().build();
            formPrintCreateVo.setInstructFormId(allocation.getInstructFormId());
            formPrintCreateVo.setBedNumber(addDto.getBedNum());
            formPrintCreateVo.setCropPlanTimesId(allocation.getCropPlanTimesId());
            formPrintCreateVo.setCropInstructFormAllocationId(allocation.getId());
            formPrintCreateVo.setSpreaderDetailId(instructSpreaderDetail.getId());

//                if (addDto.getButtonPrintType() == null){
//                    //默认是生成小包菲票不生成卷包菲票
//                    addDto.setButtonPrintType(1);
//                }
            //上面已经设置默认值
            formPrintCreateVo.setButtonPrintType(addDto.getButtonPrintType());

            Boolean addFlag = printCreateService.createPrintNew(formPrintCreateVo);
            if (!addFlag) {
                throw new ServiceException("生成菲票失败");
            }


        });


        //如果是A布种点击生成顺序号（小包菲票），直接生成，不需要关联绑定数据
        if (instructForm.getPartCode().equals(articleNoIndexPartCode.getOrDefault(instructForm.getArticleNo(), PartCodeStatus.INDEX.getValue())) && (addDto.getButtonPrintType() == null || addDto.getButtonPrintType() == 1)) {

            //检查是否有相同的顺序号，并且按照合并顺序号处理数据
            List<String> planTimesIdList = instructSpreaderDetails.stream().map(InstructSpreaderDetail::getCropPlanTimesId).distinct().toList();


            //查询工作指令单顺序号
            ProductCropPlanViewDto productCropPlanViewDto = productCropPlanClient.queryById(instructForm.getProductCropPlanId());
            List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder().instructFormId(productCropPlanViewDto.getInstructFormId()).build());
            //过滤顺序号大于0的数据
            //货号/颜色/尺码/顺序号 ---> 都相同
            List<InstructFormCropSortViewDto> serialNumberListDtos = instructFormCropSortViewDtos
                    .stream()
                    .collect(Collectors.groupingBy(g -> g.getArticleNo() + "-" + g.getMeasures() + "-" + g.getSerialNumber(), Collectors.toList()))
                    .entrySet().stream()
                    .filter(entry -> entry.getValue().size() > 1)
                    .flatMap(entry -> entry.getValue().stream()).toList();


            //有重复顺序号，进行比对是否在当前打印的裁次中出现
            if (CollUtil.isNotEmpty(serialNumberListDtos) && !serialNumberListDtos.isEmpty()) {
                handle(addDto, serialNumberListDtos, planTimesIdList);

            }

            return returnBoolean.get();
        }


        return returnBoolean.get();
    }

    private static InstructSpreaderDetail getInstructSpreaderDetail(InstructFormAllocation allocation, Map<String, InstructSpreaderDetail> spreaderDetailMap) {
        InstructSpreaderDetail instructSpreaderDetail;
        if (StrUtil.isNotBlank(allocation.getMergeHostAllocationId())) {
            instructSpreaderDetail = spreaderDetailMap.get(allocation.getMergeHostAllocationId());
        } else {
            instructSpreaderDetail = spreaderDetailMap.get(allocation.getId());
        }
        return instructSpreaderDetail;
    }

    private List<InstructFormAllocation> getAllocationList(InstructBindAddDto addDto) {
        //
        String cropInstructFormAllocationId = addDto.getCropInstructFormAllocationId();
        InstructFormAllocation instructFormAllocation = instructFormAllocationBiz.queryById(cropInstructFormAllocationId);
//        CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(instructFormAllocation.getInstructFormId());
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryListAndForm(CropInstructFormQueryDto.builder()
                .eqArticleNo(instructFormAllocation.getArticleNo())
                .productCropPlanId(instructFormAllocation.getProductCropPlanId())
                .cropInstructFormAllId(instructFormAllocation.getCropInstructFormAllId()).build());

        addDto.setCheckPrintAllocationIdList(instructFormAllocations.stream().map(InstructFormAllocation::getId).distinct().toList());
        addDto.setCropInstructFormAllocationIdList(instructFormAllocations.stream().map(InstructFormAllocation::getId).distinct().toList());
        if (StrUtil.isNotBlank(instructFormAllocation.getMergeHostAllocationId())) {
            addDto.setCropInstructFormAllocationIdList(instructFormAllocations.stream().map(InstructFormAllocation::getMergeHostAllocationId).distinct().toList());
        }
        addDto.setCropPlanTimesIdList(instructFormAllocations.stream().map(InstructFormAllocation::getCropPlanTimesId).distinct().toList());
        addDto.setInstructFormIdList(instructFormAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList());

        //菲票类型
        if (addDto.getButtonPrintType() == null) {
            //默认是生成小包菲票不生成卷包菲票
            addDto.setButtonPrintType(1);
        }
        return instructFormAllocations;
    }

    private void handle(InstructBindAddDto addDto, List<InstructFormCropSortViewDto> serialNumberListDtos, List<String> planTimesIdList) {
        //裁剪计划裁次
        List<ProductCropPlanTimesDetailViewDto> planTimesDetailViewDtoList = productCropPlanTimesDetailClient.queryList(ProductCropPlanTimesDetailQueryDto.builder().measuresList(serialNumberListDtos.stream().map(InstructFormCropSortViewDto::getMeasures).distinct().toList()).cropPlanTimesIdList(planTimesIdList).build());

        //货号 + 尺码 --->
        Map<String, List<InstructFormCropSortViewDto>> articleNoAndMeasuresGroup = serialNumberListDtos.stream().collect(Collectors.groupingBy(g -> g.getArticleNo() + g.getMeasures()));

        //没有对应尺码，不做合并序号处理
        if (CollUtil.isNotEmpty(planTimesDetailViewDtoList)) {
            //需要合并的顺序号
            HashMap<String, InstructFormCropSortViewDto> articleNoAndMeasureAndSerialNumberMap = new HashMap<>();
            //需要合并的裁剪计划裁次
            HashSet<String> timesIdList = new HashSet<>();
            //遍历对应的裁次，获取对应的顺序号（进行菲票合并处理）
            planTimesDetailViewDtoList.forEach(planTimesDetail -> {
                //对应裁次，尺码没有顺序号不做处理
                List<InstructFormCropSortViewDto> formCropSortViewDtos = articleNoAndMeasuresGroup.get(planTimesDetail.getArticleNo() + planTimesDetail.getMeasures());
                if (CollUtil.isEmpty(formCropSortViewDtos)) {
                    return;
                }

                //解析裁次的顺序号
                List<Integer> sortNumberList = Arrays.stream(planTimesDetail.getSortNumber().split("/")).map(Integer::parseInt).toList();
                sortNumberList.forEach(sort -> {
                    //遍历顺序号
                    formCropSortViewDtos.forEach(f -> {
                        if (f.getSerialNumber().equals(sort)) {
                            articleNoAndMeasureAndSerialNumberMap.put(f.getArticleNo() + "-" + f.getMeasures() + "-" + f.getSerialNumber(), f);
                            timesIdList.add(planTimesDetail.getCropPlanTimesId());
                        }

                    });
                });
            });

            if (CollUtil.isNotEmpty(articleNoAndMeasureAndSerialNumberMap) && !articleNoAndMeasureAndSerialNumberMap.isEmpty()) {

                //菲票合并
                printCreateService.printMerge(addDto.getBedNum(), articleNoAndMeasureAndSerialNumberMap, timesIdList);

            }
        }
    }

    private boolean checkInstructPrint(InstructBindAddDto addDto, List<InstructSpreaderDetail> instructSpreaderDetails) {
        //cropInstructFormAllocationIdList 上面已经赋值
        QueryWrapper<InstructFormPrint> queryWrapper = new QueryWrapper<InstructFormPrint>().select("id").eq("bed_number", addDto.getBedNum()).in("crop_instruct_form_allocation_id", addDto.getCheckPrintAllocationIdList());
        if (instructFormPrintBiz.count(queryWrapper) > 0) {
            //如果是卷包生成,需要先删除卷包绑定数据
            if (addDto.getButtonPrintType() != null && addDto.getButtonPrintType().equals(2)) {
                List<InstructFormClothBind> formClothBinds = instructFormClothBindBiz.queryList(InstructFormClothBindQueryDto.builder().instructSpreaderDetailIdList(instructSpreaderDetails.stream().map(InstructSpreaderDetail::getId).toList()).bedNumber(addDto.getBedNum()).build());
                if (CollUtil.isEmpty(formClothBinds)) {
                    //删除历史绑定的数据，让他们再次绑定
                    instructFormClothBindBiz.removeBatchByIds(formClothBinds);
                }
            }
            return true;
        }
        return false;
    }

    private void checkQualityBindNum(InstructBindAddDto addDto, Map<String, String> articleNoIndexPartCode) {

        //校验对应的尺码在裁剪计划非A有没有对应尺码,如果有裁剪计划对应的尺码也需要勾选
        List<InstructBindDetailAddDto> instructBindDetailAddDtoList = addDto.getInstructBindDetailAddDtoList();
        if (CollUtil.isEmpty(instructBindDetailAddDtoList)) {
            throw new ServiceException("尺码顺序号数据未选择");
        }


        //裁剪计划详情
        ProductCropPlanTimesViewDto planTimesViewDto = productCropPlanTimesClient.queryModel(ProductCropPlanTimesQueryDto.builder().id(addDto.getCropPlanTimesId()).idList(addDto.getCropPlanTimesIdList()).build());

        //查询裁剪计划裁次对应的尺码
        //查询A布种对应尺码
        List<ProductCropPlanTimesDetailViewDto> planTimesDetailViewDtoList = productCropPlanTimesDetailClient.queryList(ProductCropPlanTimesDetailQueryDto.builder().cropPlanTimesIdList(addDto.getCropPlanTimesIdList()).eqCropPlanTimesId(addDto.getCropPlanTimesId()).build());
        if (CollUtil.isEmpty(planTimesDetailViewDtoList)) {
            throw new ServiceException("裁剪计划裁次查询不到对应的尺码");
        }

        //查询主布种数据
        //A布种件计划对应裁次id  (查询非A布种的尺码，  然后通过非A的尺码查询 A布种是否有对应的 尺码，如果没有则抛出错误不让生成菲票)
        ProductCropPlanTimesDetailQueryDto cropPlanTimesDetailQueryDto = ProductCropPlanTimesDetailQueryDto.builder().cropPlanId(addDto.getCropPlanId())
                .articleNo(planTimesViewDto.getArticleNo()).measuresList(planTimesDetailViewDtoList.stream().map(ProductCropPlanTimesDetailViewDto::getMeasures).collect(Collectors.toList()))
                .partCode(articleNoIndexPartCode.getOrDefault(planTimesViewDto.getArticleNo(), PartCodeStatus.INDEX.getValue())).build();
        List<ProductCropPlanTimesDetailViewDto> timesDetailViewDtos = productCropPlanTimesDetailClient.queryList(cropPlanTimesDetailQueryDto);
        if (CollUtil.isEmpty(timesDetailViewDtos)) {
            throw new ServiceException("当前裁次尺码和" + articleNoIndexPartCode.get(planTimesViewDto.getArticleNo()) + "布种的尺码一个也没有对上,查询条件:" + JSON.toJSONString(cropPlanTimesDetailQueryDto));
        }
        //尺码A布种尺码列表(过滤A布种和非Ad对应的尺码)
        List<String> measuresList = timesDetailViewDtos.stream().map(ProductCropPlanTimesDetailViewDto::getMeasures).distinct().toList();


        //绑定菲票尺码数据 过滤 符合A布种的菲票
        List<InstructBindDetailAddDto> instructBindDetailAddDtos = instructBindDetailAddDtoList.stream().filter(instructBindDetailAddDto -> measuresList.contains(instructBindDetailAddDto.getMeasures())).toList();
        //需要保存的尺码数据
        List<String> saveMeasure = instructBindDetailAddDtos.stream().map(InstructBindDetailAddDto::getMeasures).toList();

        //过滤出未选择的尺码  如： A: XL L    B:XL L   但是B的L没有选择绑定顺序号,需要校验这个L是否数量绑定完了，如果没有，则抛出异常
        List<String> filterMeasureList = measuresList.stream().filter(f -> !saveMeasure.contains(f)).toList();
        for (String measure : filterMeasureList) {

            InstructBindQueryDto queryInstructBindDto = InstructBindQueryDto
                    .builder()
                    .cloneId(addDto.getCropInstructFormAllocationId())
                    .cropPlanId(addDto.getCropPlanId())
                    .cropPlanTimesId(addDto.getCropPlanTimesId())
                    .instructFormId(addDto.getInstructFormId())
                    .measures(measure)
                    .spreaderDetailId(addDto.getSpreaderDetailId())
                    .build();

            BindMeasureQualityVo bindMeasureQualityVo = queryList(queryInstructBindDto);
            //校验所有的可绑定件数是否不为0，抛出异常
            int totalQualityWaitSum = bindMeasureQualityVo.getMeasureQualityVoList().stream().mapToInt(MeasureQualityVo::getQualityWait).sum();
            if (totalQualityWaitSum > 0) {
                throw new ServiceException("尺码" + measure + "可绑定件数未绑定完,请先绑定");
            }
        }


/*        if (CollUtil.isEmpty(instructBindDetailAddDtos) || instructBindDetailAddDtos.size() != measuresList.size()){
            throw new ServiceException("A布种可绑定尺码"+ JSON.toJSONString(measuresList)+",和当前裁剪计划裁次的尺码"+JSON.toJSONString(instructBindDetailAddDtoList.stream().map(InstructBindDetailAddDto::getMeasures).toList())+",勾选对应不上");
        }*/
        //重新设置过滤后的尺码数据
        addDto.setInstructBindDetailAddDtoList(instructBindDetailAddDtos);


        //1、历史尺码 顺序号 {“尺码”:"顺序号绑定列表"}
        Map<String, List<InstructBindDetailSerial>> listMapSerial = new HashMap<>();
        //裁剪任务单绑定历史数据历史
        List<InstructBindDetail> instructBindDetailList = instructBindDetailBiz.queryList(InstructBindDetailQueryDto.builder().instructFormIdList(addDto.getInstructFormIdList()).instructFormId(addDto.getInstructFormId()).build());

        if (CollectionUtil.isNotEmpty(instructBindDetailList)) {
            Map<String, List<InstructBindDetail>> listMapMeasure = instructBindDetailList.stream().collect(Collectors.groupingBy(InstructBindDetail::getMeasures));
            for (Map.Entry<String, List<InstructBindDetail>> stringListEntry : listMapMeasure.entrySet()) {

                List<String> instructBindDetailIdList = stringListEntry.getValue().stream().map(InstructBindDetail::getId).collect(Collectors.toList());
                List<InstructBindDetailSerial> instructBindDetailSerialList = instructBindDetailSerialBiz.queryList(InstructBindDetailSerialQueryDto.builder().instructBindDetailIdList(instructBindDetailIdList).build());

                if (CollectionUtil.isNotEmpty(instructBindDetailSerialList)) {
                    listMapSerial.put(stringListEntry.getKey(), instructBindDetailSerialList);
                }
            }
        }


        //数据校验处理
        List<InstructBindDetailAddDto> bindDetailAddDtoList = addDto.getInstructBindDetailAddDtoList();
        bindDetailAddDtoList.forEach(instructBindDetailAddDto -> {

            //这一块不知道为什么这么写，沿用之前的,可能绑定的时候有时候会传id过来
            instructBindDetailAddDto.getInstructBindDetailSerialAddDtoList().forEach(instructBindDetailSerialAddDto -> {
                instructBindDetailSerialAddDto.setInstructBindDetailId(instructBindDetailAddDto.getId());
            });

            //历史的绑定数据和目前已经绑的数据校验是否会超出绑定
            instructBindDetailAddDto.getInstructBindDetailSerialAddDtoList().forEach(instructBindDetailSerialAddDto -> {

                if (CollectionUtil.isNotEmpty(listMapSerial)) {

                    List<InstructBindDetailSerial> instructBindDetailSerials = listMapSerial.get(instructBindDetailAddDto.getMeasures());
                    if (CollectionUtil.isNotEmpty(instructBindDetailSerials)) {
                        //获取历史尺码顺序号件数
                        int qualityBindSum = instructBindDetailSerials.stream().filter(instructBindDetailSerial -> instructBindDetailSerial.getSerialNumber().equals(instructBindDetailSerialAddDto.getSerialNumber())).mapToInt(InstructBindDetailSerial::getQualityBind).sum();

                        int oldNum = instructBindDetailSerialAddDto.getQualityWait() + qualityBindSum;
                        //与业务确定的可以超出20件数量
                        int exceedNum = 20;
                        log.info("diff:{}", oldNum);
                        if (oldNum > instructBindDetailSerialAddDto.getQualityPlan() + exceedNum) {

                            String s = "当前绑定件数" + instructBindDetailSerialAddDto.getQualityWait();
                            String s1 = "与历史绑定件数:" + qualityBindSum;
                            String s2 = "合计之后超出计划件数20件,计划件数:" + instructBindDetailSerialAddDto.getQualityPlan();
                            throw new ServiceException(s + "," + s1 + "," + s2);
//                            throw new ServiceException("绑定件数与待绑定件数合计:"+oldNum+",不能大于计划件数:"+instructBindDetailSerialAddDto.getQualityPlan());
//                            throw new ServiceException("绑定件数与待绑定件数合计和不能大于计划件数");
                        }
                    }
                }
            });
        });
    }


    @Override
    public ProductCropPlanTimesViewDto queryPlanTimesByPrintCreateVo(InstructFormPrintCreateVo instructFormPrintCreateVo, String articleNo) {
        //床次下数据
        List<InstructBind> instructBindList = instructBindBiz.queryList(InstructBindQueryDto.builder().cropInstructFormAllocationId(instructFormPrintCreateVo.getCropInstructFormAllocationId()).eqInstructFormId(instructFormPrintCreateVo.getInstructFormId()).eqCropPlanTimesId(instructFormPrintCreateVo.getCropPlanTimesId()).bedNum(instructFormPrintCreateVo.getBedNumber()).build());
        if (ObjectUtil.isEmpty(instructBindList)) {
            return null;
        }

        InstructBind instructBind = instructBindList.get(0);

        //床次下所有尺码信息
        List<String> instructBindIdList = instructBindList.stream().map(InstructBind::getId).collect(Collectors.toList());
        List<InstructBindDetail> instructBindDetailList = instructBindDetailBiz.queryList(InstructBindDetailQueryDto.builder().instructBindIdList(instructBindIdList).build());
        if (CollectionUtil.isEmpty(instructBindDetailList)) {
            return null;
        }

        List<ProductCropPlanTimesDetailViewDto> timesDetailList = new ArrayList<>();

        Map<String, List<InstructBindDetail>> measuresInstructBindDetailGroupMap = instructBindDetailList.stream().collect(Collectors.groupingBy(InstructBindDetail::getMeasures));

        //尺码对应的顺序号和件数
        for (Map.Entry<String, List<InstructBindDetail>> stringListEntry : measuresInstructBindDetailGroupMap.entrySet()) {

            String measure = stringListEntry.getKey();

            log.info("InstructBindServiceImpl,queryPlanTimesByPrintCreateVo,measure:{}", measure);
            InstructBindDetail instructBindDetail = stringListEntry.getValue().get(0);
            Integer currStorey = instructBindDetail.getCurrentStorey();
            Integer sizeMark = instructBindDetail.getSizeMarker();

            //尺码对应的数据
            List<String> instructBindDetailIds = stringListEntry.getValue().stream().map(InstructBindDetail::getId).collect(Collectors.toList());

            List<InstructBindDetailSerial> instructBindDetailSerialList = instructBindDetailSerialBiz.queryList(InstructBindDetailSerialQueryDto.builder().instructBindDetailIdList(instructBindDetailIds).build());

            String sort = null;
            List<String> stringList = new ArrayList<>();

            if (CollectionUtil.isNotEmpty(instructBindDetailSerialList)) {

                List<Integer> nextIds = new ArrayList<>(instructBindDetailSerialList.stream().map(InstructBindDetailSerial::getSerialNumber).toList());
                log.info("InstructBindServiceImpl,queryPlanTimesByPrintCreateVo,nextIds:{}", JSONUtil.toJsonStr(nextIds));
                if (CollectionUtil.isNotEmpty(nextIds)) {
                    // 使用逗号作为分隔符
                    sort = nextIds.stream().map(String::valueOf).collect(Collectors.joining("/"));
                }

                instructBindDetailSerialList.forEach(instructBindDetailSerial -> {
                    //增加顺序号对应的计划件数 100:20@30
                    stringList.add(instructBindDetailSerial.getSerialNumber() + ":" + instructBindDetailSerial.getQualityBind() + "@" + instructBindDetailSerial.getQualityPlan());
                });
                log.info("stringList:{}", JSONUtil.toJsonStr(stringList));
            }
            if (ObjectUtil.isEmpty(sort)) {
                throw new ServiceException("顺序号不能为空");
            }

            String sortQuality = String.join(",", stringList);
            log.info("sortQuality:{}", sortQuality);

            //组装数据
            ProductCropPlanTimesDetailViewDto detailViewDto = ProductCropPlanTimesDetailViewDto
                    .builder()
                    .articleNo(articleNo)
                    .cropPlanId(instructBind.getCropPlanId())
                    .cropPlanTimesId(instructFormPrintCreateVo.getCropPlanTimesId())
                    .currentStorey(currStorey)
                    .sizeMarker(sizeMark)
                    .measures(measure)
                    .sortNumber(sort)
                    .sortQuality(sortQuality)
                    .build();

            timesDetailList.add(detailViewDto);

        }
        ProductCropPlanTimesViewDto productCropPlanTimesViewDto = ProductCropPlanTimesViewDto
                .builder()
                .articleNo(articleNo)
                .cropPlanId(instructBind.getCropPlanId())
                .spreaderDetailId(instructBind.getSpreaderDetailId())
                .timesDetailList(timesDetailList)
                .build();

        log.info("查询B布种对应的A布种顺序号:{}", JSONUtil.toJsonStr(productCropPlanTimesViewDto));
        return productCropPlanTimesViewDto;
    }


    @Override
    public List<InstructBindDetailViewDto> queryListByInfo(InstructBindQueryDto queryDto) {

        //床次下数据
//        List<InstructBind> instructBindList = instructBindBiz.queryList(InstructBindQueryDto.builder().eqInstructFormId(queryDto.getEqInstructFormId()).eqCropPlanTimesId(queryDto.getEqCropPlanTimesId()).build());
        List<InstructBind> instructBindList = instructBindBiz.queryList(queryDto);
//        List<InstructBind> instructBindList = instructBindBiz.queryList(InstructBindQueryDto.builder().cropPlanId(queryDto.getCropPlanId()).partCode(queryDto.getPartCode()).build());
        if (ObjectUtil.isEmpty(instructBindList)) {
            return null;
        }

        //床次下所有尺码信息
        List<String> ids = instructBindList.stream().map(InstructBind::getId).collect(Collectors.toList());
        List<InstructBindDetail> instructBindDetailList = instructBindDetailBiz.queryList(InstructBindDetailQueryDto.builder().instructBindIdList(ids).build());
        if (CollectionUtil.isEmpty(instructBindDetailList)) {
            return null;
        }

        List<InstructBindDetailViewDto> instructBindDetailViewDtoList = InstructBindDetailMapper.INSTANCE.entityList2ViewDtoList(instructBindDetailList);

        instructBindDetailViewDtoList.forEach(instructBindDetailViewDto -> {
            List<InstructBindDetailSerial> instructBindDetailSerialList = instructBindDetailSerialBiz.queryList(InstructBindDetailSerialQueryDto.builder().instructBindDetailId(instructBindDetailViewDto.getId()).build());
            List<InstructBindDetailSerialViewDto> instructBindDetailSerialViewDtoList = InstructBindDetailSerialMapper.INSTANCE.entityList2ViewDtoList(instructBindDetailSerialList);
            instructBindDetailViewDto.setInstructBindDetailSerialViewDtoList(instructBindDetailSerialViewDtoList);
        });

        return instructBindDetailViewDtoList;
    }

    @Override
    public int queryByInstructId(CropInfoPostVo cropInfoPostVo, String measure, Integer sort) {

        int flag = 0;
        List<InstructBind> instructBindList = instructBindBiz.queryList(InstructBindQueryDto.builder().eqInstructFormId(cropInfoPostVo.getId()).eqCropPlanTimesId(cropInfoPostVo.getCropPlanTimesId()).build());
        if (CollectionUtil.isEmpty(instructBindList)) {
            return flag;
        }

        List<String> instructBindIdList = instructBindList.stream().map(InstructBind::getId).collect(Collectors.toList());
        List<InstructBindDetail> instructBindDetailList = instructBindDetailBiz.queryList(InstructBindDetailQueryDto.builder().instructBindIdList(instructBindIdList).eqMeasures(measure).build());
        if (CollectionUtil.isEmpty(instructBindDetailList)) {
            return flag;
        }

        List<String> instructBindDetailIdlList = instructBindDetailList.stream().map(InstructBindDetail::getId).collect(Collectors.toList());
        List<InstructBindDetailSerial> instructBindDetailSerialListLast = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(instructBindDetailIdlList)) {
            List<InstructBindDetailSerial> instructBindDetailSerialList = new ArrayList<>();
            List<InstructBindDetailSerial> instructBindDetailSerialListOld = instructBindDetailSerialBiz.queryList(InstructBindDetailSerialQueryDto.builder().instructBindDetailIdList(instructBindDetailIdlList).build());
            if (CollectionUtil.isNotEmpty(instructBindDetailSerialListOld)) {

//                instructBindDetailSerialList = instructBindDetailSerialListOld.stream() // 获取流对象
//                        .collect(Collectors.toMap(InstructBindDetailSerial::getSerialNumber, y -> y,(s, a) -> s))// 将List根据Person类中的name属性收集为Map，key为name，value为Person对象，当后面对象name属性跟前者相同时，使用前者。
//                        .values()    // 获取Map中的key
//                        .stream()
//                        .collect(Collectors.toList());

                instructBindDetailSerialListLast = instructBindDetailSerialListOld.stream().filter(instructBindDetailSerial -> instructBindDetailSerial.getSerialNumber().equals(sort)).collect(Collectors.toList());
            }
        }
        if (CollectionUtil.isNotEmpty(instructBindDetailSerialListLast)) {
            //顺序号对应的尺码信息
            List<String> idbds = instructBindDetailSerialListLast.stream().map(InstructBindDetailSerial::getInstructBindDetailId).collect(Collectors.toList());
            List<InstructBindDetail> instructBindDetailListExist = instructBindDetailBiz.queryList(InstructBindDetailQueryDto.builder().idList(idbds).build());
            List<String> idbinds = instructBindDetailListExist.stream().map(InstructBindDetail::getInstructBindId).collect(Collectors.toList());
            List<InstructBind> instructBindListExist = instructBindBiz.queryList(InstructBindQueryDto.builder().idList(idbinds).build());
            List<Integer> integerList = instructBindListExist.stream().map(InstructBind::getBedNum).collect(Collectors.toList());
            return integerList.size();
        }
        return flag;
    }


    @Override
    public String queryByAll(CropInstructForm cropInstructForm, CropInfoPostVo cropInfoPostVo, String measure) {

        List<InstructBind> instructBindList = instructBindBiz.queryList(InstructBindQueryDto.builder().cropInstructFormAllocationId(cropInfoPostVo.getCropInstructFormAllocationId()).eqInstructFormId(cropInfoPostVo.getInstructFormId()).eqCropPlanTimesId(cropInfoPostVo.getCropPlanTimesId()).bedNum(cropInfoPostVo.getBedNumber()).build());
        if (CollectionUtil.isEmpty(instructBindList)) {
            return null;
        }

        List<String> instructBindIdList = instructBindList.stream().map(InstructBind::getId).collect(Collectors.toList());
        List<InstructBindDetail> instructBindDetailList = instructBindDetailBiz.queryList(InstructBindDetailQueryDto.builder().instructBindIdList(instructBindIdList).eqMeasures(measure).build());
        if (CollectionUtil.isEmpty(instructBindDetailList)) {
            return null;
        }

        List<String> instructBindDetailIdlList = instructBindDetailList.stream().map(InstructBindDetail::getId).collect(Collectors.toList());
        List<String> sortString = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(instructBindDetailIdlList)) {
            List<InstructBindDetailSerial> instructBindDetailSerialList = new ArrayList<>();
            List<InstructBindDetailSerial> instructBindDetailSerialListOld = instructBindDetailSerialBiz.queryList(InstructBindDetailSerialQueryDto.builder().instructBindDetailIdList(instructBindDetailIdlList).build());
            if (CollectionUtil.isNotEmpty(instructBindDetailSerialListOld)) {

                instructBindDetailSerialList = instructBindDetailSerialListOld.stream() // 获取流对象
                        .collect(Collectors.toMap(InstructBindDetailSerial::getSerialNumber, y -> y, (s, a) -> s))// 将List根据Person类中的name属性收集为Map，key为name，value为Person对象，当后面对象name属性跟前者相同时，使用前者。
                        .values()    // 获取Map中的key
                        .stream()
                        .collect(Collectors.toList());

                List<Integer> nexts = instructBindDetailSerialList.stream().map(InstructBindDetailSerial::getSerialNumber).collect(Collectors.toList()).stream().distinct().collect(Collectors.toList());
                if (CollectionUtil.isNotEmpty(nexts)) {
                    sortString.add(nexts.stream().map(String::valueOf).collect(Collectors.joining("/"))); // 使用逗号作为分隔符
                }
            }
        }

        String sort = sortString.stream().map(String::valueOf).collect(Collectors.joining("/"));
        return sort;
    }

    @Override
    public BindMeasureQualityVo queryList(InstructBindQueryDto queryInstructBindDto) {


        CropInstructForm instructForm = cropInstructFormBiz.queryById(queryInstructBindDto.getInstructFormId());
        if (ObjectUtil.isEmpty(instructForm)) {
            throw new ServiceException("当前任务找不到或已被删除");
        }

        if (StrUtil.isBlank(queryInstructBindDto.getCloneId())) {
            throw new ServiceException("任务分配列表主键为传");
        }
        //任务分配id
        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(queryInstructBindDto.getCloneId());
        if (ObjectUtil.isEmpty(formAllocation)) {
            throw new ServiceException("当前任务分配找不到或已被删除");
        }
        String cropPlanId = instructForm.getProductCropPlanId();
        String articleNo = formAllocation.getArticleNo();

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(instructForm.getModelId())/*.colourArticleNoList(List.of(articleNo))*/.build());


        //查询裁剪计划裁次数据
        List<ProductCropPlanTimesDetailViewDto> timesDetailViewDtos = new ArrayList<>();
        if (articleNoIndexPartCode.getOrDefault(articleNo, PartCodeStatus.INDEX.getValue()).equals(formAllocation.getPartCode())) {
            //如果是A布种则不需要绑定对应的数据,
            //A布种件计划对应裁次id
            ProductCropPlanTimesDetailQueryDto cropPlanTimesDetailQueryDto = ProductCropPlanTimesDetailQueryDto
                    .builder()
                    .articleNo(articleNo)
                    .measures(queryInstructBindDto.getMeasures())
                    .cropPlanTimesId(queryInstructBindDto.getCropPlanTimesId()).build();
            timesDetailViewDtos = productCropPlanTimesDetailClient.queryList(cropPlanTimesDetailQueryDto);
        } else {
            //非A布种件计划对应裁次id
            ProductCropPlanTimesDetailQueryDto cropPlanTimesDetailQueryDto = ProductCropPlanTimesDetailQueryDto
                    .builder()
                    .cropPlanId(cropPlanId)
                    .articleNo(articleNo)
                    .measures(queryInstructBindDto.getMeasures())
                    .partCode(articleNoIndexPartCode.getOrDefault(articleNo, PartCodeStatus.INDEX.getValue())).build();
            timesDetailViewDtos = productCropPlanTimesDetailClient.queryList(cropPlanTimesDetailQueryDto);
        }

        if (ObjectUtil.isEmpty(timesDetailViewDtos) || timesDetailViewDtos.size() == 0) {
            throw new ServiceException("当前尺码在裁剪计划对应货号,A布种中找不到对应的数据");
        }
        List<CropPlanTimesDetailGetVo> timesDetailList = ProductCropPlanTimesMapper.INSTANCE.viewDeatail2get(timesDetailViewDtos);


        //绑定过集合(历史绑定件数)
        List<MeasureQualityVo> historyMeasureQualityVoList = new ArrayList<>();
        getHistoryMeasureQualityVoList(queryInstructBindDto, cropPlanId, historyMeasureQualityVoList);

        //查询需要过滤的顺序号
        HashMap<Integer, Integer> serialHashMap = new HashMap<>();
        getSerialHashMap(queryInstructBindDto, serialHashMap);


        List<MeasureQualityVo> sortNumberList = new ArrayList<>();

        //首次绑定
        if (CollectionUtil.isEmpty(historyMeasureQualityVoList)) {
            sortNumberList = getSortQuality(timesDetailList, serialHashMap);
        } else {

            //尺码已经绑定过的顺序号集合
            List<MeasureQualityVo> sortNumberListOld = historyMeasureQualityVoList.stream().sorted(Comparator.comparing(MeasureQualityVo::getSerialNumber)).toList();
            ;

            //获取当前尺码对应的数量
            List<MeasureQualityVo> sortNumberListLast = getSortQuality(timesDetailList, serialHashMap);

            sortNumberListLast.forEach(measureQualityVo -> {
                measureQualityVo.setQualityBind(0);
            });

            //拼装顺序号绑定数量，已绑定数量
            sortNumberListLast.forEach(measureQualityVo -> {
                sortNumberListOld.forEach(measureQualityVo1 -> {
                    if (measureQualityVo.getSerialNumber().equals(measureQualityVo1.getSerialNumber())) {
//                        int wait = measureQualityVo.getQualityPlan() - measureQualityVo1.getQualityBind();
                        //使用可绑定减去已经绑定的就好了
                        int wait = measureQualityVo.getQualityWait() - measureQualityVo1.getQualityBind();
                        measureQualityVo.setQualityWait(wait);
                        measureQualityVo.setQualityBind(measureQualityVo1.getQualityBind());
                    }
                });
            });

            sortNumberList = sortNumberListLast;
        }


        //不是主A布种，相同的顺序号数据需要合并
        if (!articleNoIndexPartCode.getOrDefault(instructForm.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(instructForm.getPartCode())) {
            Map<Integer, List<MeasureQualityVo>> serialNumberGroup = sortNumberList.stream().collect(Collectors.groupingBy(MeasureQualityVo::getSerialNumber, LinkedHashMap::new, Collectors.toList()));
            sortNumberList = serialNumberGroup.entrySet().stream().map(entry -> {
                MeasureQualityVo measureQualityVo = MeasureQualityVo.builder().build();
                measureQualityVo.setSerialNumber(entry.getKey());

                //非A顺序号合并处理
                measureQualityVo.setQualityPlan(entry.getValue().stream().filter(m -> m.getQualityPlan() != null).mapToInt(MeasureQualityVo::getQualityPlan).sum());
                measureQualityVo.setQualityWait(entry.getValue().stream().filter(m -> m.getQualityWait() != null).mapToInt(MeasureQualityVo::getQualityWait).sum());
                measureQualityVo.setQualityBind(entry.getValue().stream().filter(m -> m.getQualityBind() != null).mapToInt(MeasureQualityVo::getQualityBind).sum());

                return measureQualityVo;
            }).toList();
        }

        //获取尺码的可绑定件数
        Integer bindNumber = queryInstructSpreaderDetail(queryInstructBindDto);


        Integer qualityBindNumber = sortNumberList.stream().mapToInt(MeasureQualityVo::getQualityBind).sum();

        BindNumberVo bindNumberVo = BindNumberVo.builder().bindNumber(bindNumber).usedBindNumber(qualityBindNumber).build();

        sortNumberList = sortNumberList.stream().sorted(Comparator.comparing(MeasureQualityVo::getSerialNumber)).collect(Collectors.toList());
        return BindMeasureQualityVo.builder().measureQualityVoList(sortNumberList).bindNumberVo(bindNumberVo).build();
    }


    /**
     * 查询需要过滤的顺序号
     *
     * @param queryInstructBindDto
     * @param serialHashMap
     */
    private void getSerialHashMap(InstructBindQueryDto queryInstructBindDto, HashMap<Integer, Integer> serialHashMap) {
        CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(queryInstructBindDto.getInstructFormId());
        ProductCropPlanTimesQueryDto cropPlanTimesQueryDto = ProductCropPlanTimesQueryDto
                .builder()
                .cropPlanId(cropInstructForm.getProductCropPlanId())
                .articleNo(cropInstructForm.getArticleNo())
                .partCode(cropInstructForm.getPartCode())
                .stopUseStatus(Boolean.TRUE)
                .build();
        List<ProductCropPlanTimesViewDto> productCropPlanTimesStopUseList = productCropPlanTimesClient.queryList(cropPlanTimesQueryDto);

        //已经停用的顺序号不做处理数据
        if (CollUtil.isNotEmpty(productCropPlanTimesStopUseList)) {
            List<String> timesIdList = productCropPlanTimesStopUseList.stream().map(ProductCropPlanTimesViewDto::getId).toList();

            //查询是不是有停用的裁剪任务 --------> 主要是查询 历史已经绑定过的顺序号数量
            List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().cropPlanTimesIdList(timesIdList).build());
            if (CollUtil.isNotEmpty(cropInstructFormList)) {
                //历史停用的数据
                InstructBindDetailQueryDto bindDetailQueryDto = InstructBindDetailQueryDto.builder().measures(queryInstructBindDto.getMeasures()).instructFormIdList(cropInstructFormList.stream().map(CropInstructForm::getId).toList()).build();

                List<InstructBindDetail> instructBindDetails = instructBindDetailBiz.queryList(bindDetailQueryDto);
                if (CollUtil.isNotEmpty(instructBindDetails)) {
                    List<String> bindDetailIdList = instructBindDetails.stream().map(InstructBindDetail::getId).toList();

                    List<InstructBindDetailSerial> instructBindDetailSerials = instructBindDetailSerialBiz.queryList(InstructBindDetailSerialQueryDto.builder().instructBindDetailIdList(bindDetailIdList).build());
                    if (CollUtil.isNotEmpty(instructBindDetailSerials)) {
                        for (InstructBindDetailSerial instructBindDetailSerial : instructBindDetailSerials) {
                            serialHashMap.merge(instructBindDetailSerial.getSerialNumber(), instructBindDetailSerial.getQualityBind(), Integer::sum);
                        }
                    }
                }
            }
        }
    }

    /**
     * 绑定过集合(历史绑定件数)
     *
     * @param queryInstructBindDto
     * @param cropPlanId
     * @param historyMeasureQualityVoList
     */
    private void getHistoryMeasureQualityVoList(InstructBindQueryDto queryInstructBindDto, String cropPlanId, List<MeasureQualityVo> historyMeasureQualityVoList) {
        List<InstructBind> instructBindList = instructBindBiz.queryList(InstructBindQueryDto.builder().cropPlanId(cropPlanId).partCode(queryInstructBindDto.getPartCode()).build());

        if (CollectionUtil.isNotEmpty(instructBindList)) {

            //查询过滤掉停用的数据
            List<String> timesIdList = instructBindList.stream().map(InstructBind::getCropPlanTimesId).toList();
            List<ProductCropPlanTimesViewDto> cropPlanTimesViewDtos = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().idList(timesIdList).stopUseStatus(Boolean.FALSE).build());
            //未停用没数据直接返回
            if (CollUtil.isEmpty(cropPlanTimesViewDtos)) {
                return;
            }

            List<String> filterTimesIdList = cropPlanTimesViewDtos.stream().map(ProductCropPlanTimesViewDto::getId).toList();

            //过滤绑定的数据
            List<InstructBind> filterInstructBinds = instructBindList.stream().filter(instructBind -> filterTimesIdList.contains(instructBind.getCropPlanTimesId())).toList();
            //绑定过集合(历史绑定件数)
            List<InstructBindDetail> instructBindDetailList = instructBindDetailBiz.queryList(InstructBindDetailQueryDto.builder().instructBindIdList(filterInstructBinds.stream().map(InstructBind::getId).collect(Collectors.toList())).eqMeasures(queryInstructBindDto.getMeasures()).build());
            if (CollectionUtil.isNotEmpty(instructBindDetailList)) {
                List<InstructBindDetailSerial> instructBindDetailSerialList = instructBindDetailSerialBiz.queryList(InstructBindDetailSerialQueryDto.builder().instructBindDetailIdList(instructBindDetailList.stream().map(InstructBindDetail::getId).collect(Collectors.toList())).build());
                if (CollectionUtil.isNotEmpty(instructBindDetailSerialList)) {
                    Map<Integer, List<InstructBindDetailSerial>> map = instructBindDetailSerialList.stream().collect(Collectors.groupingBy(InstructBindDetailSerial::getSerialNumber));
                    map.forEach((serialNumber, detailSerials) -> {
                        int bindSum = detailSerials.stream().mapToInt(InstructBindDetailSerial::getQualityBind).sum();
                        int plan = detailSerials.get(0).getQualityPlan();
                        int wait = plan - bindSum;
                        historyMeasureQualityVoList.add(MeasureQualityVo.builder().serialNumber(serialNumber).qualityPlan(plan).qualityWait(wait).qualityBind(bindSum).build());
                    });
                }
            }
        }
    }


    /**
     * 获取尺码
     *
     * @param queryInstructBindDto
     * @return
     */
    public Integer queryInstructSpreaderDetail(InstructBindQueryDto queryInstructBindDto) {
        Integer bindNumber = null;

        InstructSpreaderDetail instructSpreaderDetail = instructSpreaderDetailBiz.queryByModel(InstructSpreaderDetailQueryDto.builder().id(queryInstructBindDto.getSpreaderDetailId()).bedNum(queryInstructBindDto.getBedNum()).build());
        if (ObjectUtil.isNotEmpty(instructSpreaderDetail)) {
            String measures = instructSpreaderDetail.getMeasures();
            if (ObjectUtil.isEmpty(measures)) {
                throw new ServiceException("尺码信息不存在");
            }
            String[] ms = measures.split("/");
            String mrs = Arrays.stream(ms).filter(s -> s.split("-")[0].contains(queryInstructBindDto.getMeasures())).toList().stream().findFirst().orElse("");
            if (ObjectUtil.isEmpty(mrs)) {
                throw new ServiceException("尺码信息不存在");
            }
            String[] sr = mrs.split("-");
            String markerProp = sr[1];
            if (ObjectUtil.isEmpty(markerProp)) {
                throw new ServiceException("尺码对应的唛架配比不存在");
            }
            bindNumber = Integer.valueOf(markerProp) * instructSpreaderDetail.getSpreaderStorey();
        }
        return bindNumber;
    }


    /**
     * 获取尺码对应的顺序号件数
     *
     * @param timesDetailList
     * @return
     */
    public List<MeasureQualityVo> getSortQuality(List<CropPlanTimesDetailGetVo> timesDetailList, HashMap<Integer, Integer> serialHashMap) {
        List<MeasureQualityVo> sortNumberListLast = new ArrayList<>();

        timesDetailList.stream().forEach(cropPlanTimesDetailGetVo -> {

            String sortQuality = cropPlanTimesDetailGetVo.getSortQuality();
            if (ObjectUtil.isEmpty(sortQuality)) {
                throw new ServiceException("裁剪计划获取顺序号为空");
            }
            String[] sqs = sortQuality.split(",");
            for (int i = 0; i < sqs.length; i++) {
                String[] sq = sqs[i].split(":");
                if (sq.length != 2) {
                    throw new ServiceException("顺序号对应的件数数据格式异常");
                }
                Integer sort = Integer.valueOf(sq[0]);
                Integer quality = Integer.valueOf(sq[1]);
                int wait = quality;

                if (CollUtil.isNotEmpty(serialHashMap)) {
                    //历史绑定过的件数
                    Integer historyBindNum = serialHashMap.get(sort);
                    if (historyBindNum != null) {
                        //可绑定件数 - 历史绑定过的件数
                        wait = wait - historyBindNum;
                    }

                }

                sortNumberListLast.add(MeasureQualityVo.builder().serialNumber(sort).qualityPlan(quality).qualityWait(wait).qualityBind(0).build());
            }
        });

        return sortNumberListLast.stream().sorted(Comparator.comparing(MeasureQualityVo::getSerialNumber)).collect(Collectors.toList());
    }


    /**
     * 获取主身布种代码
     *
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return productModelColourGroupClient.queryArticleNoIndexPartCode(queryDto);
    }


    /**
     * 创建裁剪拉布补裁菲票
     *
     * @param addDto 新增dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean createRestockPrint(InstructBindAddDto addDto) {
        // 查询裁剪任务分配
        InstructFormAllocation instructFormAllocation = instructFormAllocationBiz.queryById(addDto.getCropInstructFormAllocationId());

        InstructFormPrintCreateVo formPrintCreateVo = InstructFormPrintCreateVo.builder().build();
        formPrintCreateVo.setInstructFormId(instructFormAllocation.getInstructFormId());
        formPrintCreateVo.setBedNumber(addDto.getBedNum());
        formPrintCreateVo.setCropPlanTimesId(instructFormAllocation.getCropPlanTimesId());
        formPrintCreateVo.setCropInstructFormAllocationId(instructFormAllocation.getId());
        formPrintCreateVo.setButtonPrintType(1);

        return printCreateService.createRestockPrint(formPrintCreateVo);
    }
}
