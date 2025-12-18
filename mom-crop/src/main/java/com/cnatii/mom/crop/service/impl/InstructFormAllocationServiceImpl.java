package com.cnatii.mom.crop.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFormAllocationAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFromAllAddDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.common.enums.crop.*;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.InstructFormAllocationMapper;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailClothMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.CropInstructFormService;
import com.cnatii.mom.crop.service.InstructFormAllocationService;
import com.cnatii.mom.crop.service.InstructFormPrintService;
import com.cnatii.mom.crop.vo.output.Column;
import com.cnatii.mom.crop.vo.output.InstructFormAllocationGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailClothGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * <p>
 * 裁剪任务单分配表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-19
 */
@Service
@RequiredArgsConstructor
public class InstructFormAllocationServiceImpl implements InstructFormAllocationService {
    private final InstructFormAllocationBiz instructFormAllocationBiz;
    private final CropInstructFormBiz cropInstructFormBiz;
    private final ProductCropPlanTimesClient productCropPlanTimesClient;
    private final CropInstructFormService cropInstructFormService;
    private final InstructFromAllBiz instructFromAllBiz;
    private final InstructSpreaderDetailBiz instructSpreaderDetailBiz;
    private final ProductModelBomClient productModelBomClient;
    private final ProductCropPlanClient productCropPlanClient;
    private final InstructBindDetailSerialBiz instructBindDetailSerialBiz;
    private final ProductModelClient productModelClient;
    private final ClassMeteBiz classMeteBiz;
    private final ProductModelColourGroupClient productModelColourGroupClient;
    private final InstructSpreaderDetailClothBiz instructSpreaderDetailClothBiz;
    private final ProductModelWorkSchemeClient productModelWorkSchemeClient;
    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;
    @Resource
    private ProductCropPlanTimesDetailClient productCropPlanTimesDetailClient;
    @Resource
    private InstructFormPrintService instructFormPrintService;

    /**
     *
     */
    @Override
    public Boolean allocation(List<CropInstructFormAddDto> cropInstructFormAddDtoList, Boolean mergeInstructformAllStatus) {
        //校验加工方案是否已经制作
        List<String> modelIdList = cropInstructFormAddDtoList.stream().map(CropInstructFormAddDto::getModelId).distinct().toList();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        List<ModelWorkSchemeViewDto> workSchemeViewDtos = productModelWorkSchemeClient.queryList(ModelWorkSchemeQueryDto.builder()
                .modelIdList(modelIdList).build());
        //校验生成加工方案
        if (CollUtil.isEmpty(workSchemeViewDtos)) {
            throw new ServiceException(modelViewDtos.stream().map(ModelViewDto::getModelCode).collect(Collectors.joining(",")) + ",加工方案未制定,无法分配裁剪任务");
        }
        //查询款式货号
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList)/*
                .colourArticleNoList(cropInstructFormAddDtoList.stream().map(CropInstructFormAddDto::getArticleNo).toList())*/.build());
        //校验加工方案
        checkWorkScheme(cropInstructFormAddDtoList, modelColourGroupViewDtos, workSchemeViewDtos);
        //将货号按照款式+货号进行分组，判断是否是套装标识
        Map<String, ModelColourGroupViewDto> groupViewDtoMap = modelColourGroupViewDtos.stream().collect(Collectors.toMap(m -> m.getModelId() + "_" + m.getColourArticleNo(), Function.identity(), (k1, k2) -> k2));
        Map<String, List<ModelColourGroupViewDto>> OldArticleNoMap = modelColourGroupViewDtos.stream().collect(Collectors.groupingBy(m -> m.getModelId() + "_" + m.getOldArticleNo()));

        //新增校验-->修改过的顺序号          必须同时分配
        //查询顺序号是否有修改过的痕迹
        //查询工作指令单顺序号
        ProductCropPlanViewDto productCropPlanViewDto = productCropPlanClient.queryById(cropInstructFormAddDtoList.get(0).getProductCropPlanId());
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder().instructFormId(productCropPlanViewDto.getInstructFormId()).build());
        //过滤顺序号大于0的数据
        //货号/颜色/尺码/顺序号 ---> 都相同
        List<InstructFormCropSortViewDto> serialNumberListDtos = instructFormCropSortViewDtos
                .stream()
                .collect(Collectors.groupingBy(g -> g.getArticleNo() + "-" + g.getMeasures() + "-" + g.getSerialNumber(), Collectors.toList()))
                .entrySet().stream()
                .filter(entry -> entry.getValue().size() > 1)
                .flatMap(entry -> entry.getValue().stream()).toList();
        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).colourArticleNoList(cropInstructFormAddDtoList.stream().map(CropInstructFormAddDto::getArticleNo).distinct().toList()).build());

        //查询相同顺序号的裁次id，是否全部包含在分配里面
        if (CollUtil.isNotEmpty(serialNumberListDtos)) {
            List<ProductCropPlanTimesDetailViewDto> planTimesDetailViewDtoList = productCropPlanTimesDetailClient.queryList(ProductCropPlanTimesDetailQueryDto.builder().measuresList(serialNumberListDtos.stream().map(InstructFormCropSortViewDto::getMeasures).distinct().toList()).cropPlanId(cropInstructFormAddDtoList.get(0).getProductCropPlanId()).build());
            //重复的顺序号
            List<Integer> serialNumberList = serialNumberListDtos.stream().map(InstructFormCropSortViewDto::getSerialNumber).distinct().toList();
            //所有重复的顺序号+裁次
            HashMap<Integer, HashSet<String>> serialNumberAndTimesIdSet = getSerialNumberAndTimesIdSet(planTimesDetailViewDtoList, articleNoIndexPartCode, serialNumberList);
            //分配的顺序号+裁次id
            HashMap<Integer, HashSet<String>> allocationSerialNumberAndTimesIdSet = new HashMap<>();
            List<String> formTimesIdList = cropInstructFormAddDtoList.stream().map(CropInstructFormAddDto::getCropPlanTimesId).toList();
            List<ProductCropPlanTimesDetailViewDto> cropPlanTimesDetailViewDtos = planTimesDetailViewDtoList.stream()
                    .filter(planTimesDetail -> planTimesDetail.getPartCode().equals(articleNoIndexPartCode.getOrDefault(planTimesDetail.getArticleNo(), PartCodeStatus.INDEX.getValue()))
                            && formTimesIdList.contains(planTimesDetail.getCropPlanTimesId()))
                    .toList();
            if (CollUtil.isNotEmpty(cropPlanTimesDetailViewDtos)) {
                cropPlanTimesDetailViewDtos.forEach(planTimesDetail -> {
                    //已生成裁剪计划的顺序号
                    List<Integer> cropPlanSerialNumberList = Arrays.stream(planTimesDetail.getSortNumber().split("/")).map(Integer::parseInt).toList();
                    //遍历顺序号
                    for (Integer serialNumber : serialNumberList) {
                        if (cropPlanSerialNumberList.contains(serialNumber)) {
                            HashSet<String> timesIdSet = allocationSerialNumberAndTimesIdSet.get(serialNumber);
                            if (CollUtil.isEmpty(timesIdSet)) {
                                timesIdSet = new HashSet<>();
                            }
                            timesIdSet.add(planTimesDetail.getCropPlanTimesId());
                            allocationSerialNumberAndTimesIdSet.put(serialNumber, timesIdSet);
                        }
                    }
                });
                checkData(serialNumberAndTimesIdSet, allocationSerialNumberAndTimesIdSet);
            }
        }
        //映射拉布机
        Map<String, String> spreaderColumMap = getSpreaderColumMap();
        //拉布机
        String spreaderId = cropInstructFormAddDtoList.get(0).getSpreaderId();
        String spreaderName = spreaderColumMap.get(spreaderId);
        //查询设备
        Column workshopColumn = cropInstructFormService.queryPartCodeDevice(spreaderId);
        //查询裁剪任务单(如果当前分配的数据，不是未停用、待分配  就不能 分配)
        List<CropInstructForm> cropInstructForms = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().stopUseStatus(Boolean.FALSE).spreaderStatus(SpreaderStatus.WAITALLOCATION.getValue()).idList(cropInstructFormAddDtoList.stream().map(CropInstructFormAddDto::getId).toList()).build());
        if (CollUtil.isEmpty(cropInstructForms) || cropInstructForms.size() != cropInstructFormAddDtoList.size()) {
            throw new ServiceException("任务已分配,请刷新");
        }
        Map<String, CropInstructForm> formIdAndFormMap = cropInstructForms.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));
        //查询分配任务的裁剪计划
        List<ProductCropPlanTimesViewDto> cropPlanTimesViewDtos = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().idList(cropInstructFormAddDtoList.stream().map(CropInstructFormAddDto::getCropPlanTimesId).toList()).build());
        Map<String, Integer> timesIdAndStoreyMap = cropPlanTimesViewDtos.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, ProductCropPlanTimesViewDto::getCurrentStorey));        //查询分配任务的已分配层数
        Map<String, Integer> formIdAndAllocatedStoreyMap = getFormIdAndAllocatedStoreyMap(cropInstructFormAddDtoList.stream().map(CropInstructFormAddDto::getId).toList());
        //遍历选择的分配数据（校验分配层数、生成分配数据）
        List<InstructFormAllocationAddDto> allocationAddDtos = new ArrayList<>(cropInstructFormAddDtoList.size());
        cropInstructFormAddDtoList.forEach(cropInstructFormAddDto -> {
            //裁剪计划id
            CropInstructForm instructForm = getCropInstructForm(cropInstructFormAddDto, formIdAndFormMap, timesIdAndStoreyMap);

            //校验剩余层数是否小于分配层数
            Integer alreadyAllocatedStorey = getStorey(formIdAndAllocatedStoreyMap, cropInstructFormAddDto.getId());
            //计划总层数 - 历史已分配层数  校验  当前分配层数
            if (timesIdAndStoreyMap.get(instructForm.getCropPlanTimesId()) - alreadyAllocatedStorey < cropInstructFormAddDto.getResidueStorey()) {
                throw new ServiceException("剩余分配层数" + (timesIdAndStoreyMap.get(instructForm.getCropPlanTimesId()) - alreadyAllocatedStorey) + "小于分配层数" + cropInstructFormAddDto.getResidueStorey());
            }
            //分配数据新增校验
            InstructFormAllocationAddDto formAllocationAddDto = InstructFormAllocationAddDto
                    .builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .instructFormId(cropInstructFormAddDto.getId())
                    .allocatedStorey(cropInstructFormAddDto.getResidueStorey())
                    .modelId(instructForm.getModelId())
                    .modelCode(instructForm.getModelCode())
                    .productCropPlanId(instructForm.getProductCropPlanId())
                    .flowingId(instructForm.getFlowingId())
                    .cropPlanTimesId(instructForm.getCropPlanTimesId())
//                    .cropInstructFormAllId(cropInstructFormAddDto.getCropInstructFormAllId())
                    .spreaderId(spreaderId)
                    .spreaderName(spreaderName)
                    .workshopId(workshopColumn.getCode())
                    .workshopName(workshopColumn.getName())
                    .plannedStorey(timesIdAndStoreyMap.get(instructForm.getCropPlanTimesId()))
                    .cropStatus(CropStatus.WAITCROP.getValue().byteValue())
                    .spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue())
                    .ticketPrintStatus(TicketPrintStatus.UNPRINTED.getValue())
                    .separationPaper(cropInstructFormAddDto.getSeparationPaper())
                    .articleNo(instructForm.getArticleNo())
                    .partCode(instructForm.getPartCode())
                    .cropType(cropInstructFormAddDto.getCropType())
                    .build();
            allocationAddDtos.add(formAllocationAddDto);

            //校验是否是合裁(合裁 套装货号特殊处理，想不出来其他的，暂时先这样)
            allocationAddDtos.addAll(getInstructFormAllocationAddDto(instructForm, groupViewDtoMap, OldArticleNoMap, formAllocationAddDto));
            handleTime(cropInstructFormAddDto, formAllocationAddDto);
            //计划层数 - 历史分配数量  = 当前分配数量 （裁剪任务更改为已分配）
            if (timesIdAndStoreyMap.get(instructForm.getCropPlanTimesId()) - alreadyAllocatedStorey <= cropInstructFormAddDto.getResidueStorey()) {
                instructForm.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue());
                cropInstructFormBiz.updateById(instructForm);
            }
        });

        //获得所有款号
        //确定当前最大的裁次 ---->  确定当前款式最大的裁次
        Map<String, Integer> modelCodeMap = getModelCodeMap(cropInstructForms);
        //裁剪裁次
        //裁剪指令单生成
        AtomicLong atomicLong = new AtomicLong(System.currentTimeMillis());
        //兼容历史前端功能
        handle(mergeInstructformAllStatus, cropInstructForms, allocationAddDtos, atomicLong, modelCodeMap);
        //新增分配层数的任务
        return instructFormAllocationBiz.batchAdd(allocationAddDtos);
    }

    private static CropInstructForm getCropInstructForm(CropInstructFormAddDto cropInstructFormAddDto, Map<String, CropInstructForm> formIdAndFormMap, Map<String, Integer> timesIdAndStoreyMap) {
        CropInstructForm instructForm = formIdAndFormMap.get(cropInstructFormAddDto.getId());
        if (instructForm == null) {
            throw new ServiceException("裁剪任务单不存在,主键" + cropInstructFormAddDto.getId() + ",款号" + cropInstructFormAddDto.getModelCode() + ",任务id" + cropInstructFormAddDto.getFlowingId());
        }
        //校验计划层数是否小于分配层数
        if (timesIdAndStoreyMap.get(instructForm.getCropPlanTimesId()) < cropInstructFormAddDto.getResidueStorey()) {
            throw new ServiceException("裁剪任务单不存在,主键" + cropInstructFormAddDto.getId() + ",款号" + cropInstructFormAddDto.getModelCode() + ",任务id" + cropInstructFormAddDto.getFlowingId() + ",计划层数小于分配层数");
        }
        return instructForm;
    }

    private static Integer getStorey(Map<String, Integer> formIdAndAllocatedStoreyMap, String cropInstructFormAddDto) {
        Integer alreadyAllocatedStorey = formIdAndAllocatedStoreyMap.get(cropInstructFormAddDto);
        if (alreadyAllocatedStorey == null) {
            alreadyAllocatedStorey = 0;
        }
        return alreadyAllocatedStorey;
    }

    private static void handleTime(CropInstructFormAddDto cropInstructFormAddDto, InstructFormAllocationAddDto formAllocationAddDto) {
        //裁剪时间
        if (CollUtil.isNotEmpty(cropInstructFormAddDto.getCropTimeList())) {
            formAllocationAddDto.setCropStartTime(LocalDateTime.parse(cropInstructFormAddDto.getCropTimeList().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
            formAllocationAddDto.setCropEndTime(LocalDateTime.parse(cropInstructFormAddDto.getCropTimeList().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        }
        //拉布时间
        if (CollUtil.isNotEmpty(cropInstructFormAddDto.getSpreaderTimeList())) {
            formAllocationAddDto.setSpreaderStartTime(LocalDateTime.parse(cropInstructFormAddDto.getSpreaderTimeList().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
            formAllocationAddDto.setSpreaderEndTime(LocalDateTime.parse(cropInstructFormAddDto.getSpreaderTimeList().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        }
    }

    private Map<String, Integer> getModelCodeMap(List<CropInstructForm> cropInstructForms) {
        Map<String, Integer> modelCodeMap = new HashMap<>();
        List<InstructFromAll> instructFromAllList = instructFromAllBiz.queryList(InstructFromAllQueryDto.builder().modelCodeList(cropInstructForms.stream().map(CropInstructForm::getModelCode).distinct().toList()).build());
        if (CollUtil.isNotEmpty(instructFromAllList)) {
            modelCodeMap = instructFromAllList.stream().filter(i -> ObjectUtil.isNotEmpty(i.getCropTimes())).collect(Collectors.groupingBy(InstructFromAll::getModelId, Collectors.collectingAndThen(
                    Collectors.maxBy(Comparator.comparing(InstructFromAll::getCropTimes)), i -> i.filter(j -> j.getCropTimes() != null).map(InstructFromAll::getCropTimes).orElse(0)
            )));
        }
        return modelCodeMap;
    }

    private void handle(Boolean mergeInstructformAllStatus, List<CropInstructForm> cropInstructForms,
                        List<InstructFormAllocationAddDto> allocationAddDtos, AtomicLong atomicLong,
                        Map<String, Integer> finalModelCodeMap) {
        if (mergeInstructformAllStatus == null || mergeInstructformAllStatus) {
            //裁剪分配按照 款，布种，裁剪计划id分配数据
            Map<String, Map<String, List<CropInstructForm>>> modelIdGroup = cropInstructForms.stream()
                    .collect(Collectors.groupingBy(CropInstructForm::getModelId,
                            Collectors.groupingBy(g -> g.getArticleNo() + g.getPartCode() + g.getPartCodeMemo() + g.getProductCropPlanId(), Collectors.toList())));
            //遍历分组
            modelIdGroup.forEach((modelId, partCodeGroup) -> {
                //遍历分组
                partCodeGroup.forEach((partCodeAndPartCodeMemo, formList) -> {
                    CropInstructForm instructForm = formList.get(0);
                    InstructFormAllocationAddDto formAllocationAddDto = allocationAddDtos.get(0);
                    //处理新增裁剪指令单数据
                    handleAddFormAllAdd(formList, instructForm, atomicLong, finalModelCodeMap, formAllocationAddDto, allocationAddDtos);
                });
            });
        } else {
            cropInstructForms.forEach(instructForm -> {
                InstructFormAllocationAddDto formAllocationAddDto = allocationAddDtos.get(0);
                //处理新增裁剪指令单数据
                handleAddFormAllAdd(List.of(instructForm), instructForm, atomicLong, finalModelCodeMap, formAllocationAddDto, allocationAddDtos);
            });
        }
    }

    private List<InstructFormAllocationAddDto> getInstructFormAllocationAddDto(CropInstructForm instructForm, Map<String, ModelColourGroupViewDto> groupViewDtoMap,
                                                                               Map<String, List<ModelColourGroupViewDto>> OldArticleNoMap, InstructFormAllocationAddDto formAllocationAddDto) {
        List<InstructFormAllocationAddDto> allocationAddDtos = new ArrayList<>();
        if (StrUtil.isNotBlank(instructForm.getPartCodeMemo())) {
            //校验该货号是否是套装
            ModelColourGroupViewDto colourGroupViewDto = groupViewDtoMap.get(instructForm.getModelId() + "_" + instructForm.getArticleNo());
            if (StrUtil.isNotBlank(colourGroupViewDto.getSuit())) {
                //如果是套装标识，且是和裁数据，将另一个套装货号，加上布种，去查询对应的套装货号是否有这个布种，如果有，复制一个数据出来，且是完成的
                List<ModelColourGroupViewDto> colourGroupViewDtos = OldArticleNoMap.get(colourGroupViewDto.getModelId() + "_" + colourGroupViewDto.getOldArticleNo());
                List<ModelColourGroupViewDto> groupViewDtos = colourGroupViewDtos.stream().filter(f -> !f.getColourArticleNo().equals(instructForm.getArticleNo())).toList();
                //该货号是套装,查询合并裁剪的布种，是否是另外一个套装货号的数据，如果是，需要拆分
                List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder()
                        .modelId(instructForm.getModelId())
                        .articleNo(groupViewDtos.get(0).getColourArticleNo())
                        .partCode(instructForm.getPartCodeMemo()).build());
                if (CollUtil.isNotEmpty(bomViewDtoList)) {
                    InstructFormAllocationAddDto allocationAddDto = BeanUtil.copyProperties(formAllocationAddDto, InstructFormAllocationAddDto.class);
                    allocationAddDto.setId(null);
                    allocationAddDto.setMergeHostAllocationId(formAllocationAddDto.getId());
                    allocationAddDto.setArticleNo(groupViewDtos.get(0).getColourArticleNo());
                    allocationAddDto.setPartCode(instructForm.getPartCodeMemo());
                    allocationAddDto.setSpreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue());
                    allocationAddDto.setAllocatedStorey(0);
                    allocationAddDto.setPlannedStorey(0);
                    allocationAddDtos.add(allocationAddDto);
                }
            }
        }
        return allocationAddDtos;
    }

    private Map<String, Integer> getFormIdAndAllocatedStoreyMap(List<String> instructFormIdList) {
        Map<String, Integer> formIdAndAllocatedStoreyMap = getStringIntegerMap(instructFormIdList);
        return formIdAndAllocatedStoreyMap;
    }

    private Map<String, String> getSpreaderColumMap() {
        Map<String, String> spreaderColumMap = new HashMap<>();
        List<Column> spreaderColums = cropInstructFormService.queryDeviceList(null);
        if (CollUtil.isNotEmpty(spreaderColums)) {
            spreaderColumMap = spreaderColums.stream().collect(Collectors.toMap(Column::getCode, Column::getName));
        }
        return spreaderColumMap;
    }

    private void checkData(HashMap<Integer, HashSet<String>> serialNumberAndTimesIdSet, HashMap<Integer, HashSet<String>> allocationSerialNumberAndTimesIdSet) {
        HashSet<String> returnTimesIdSets = new HashSet<>();
        //遍历比较
        serialNumberAndTimesIdSet.forEach((serialNumber, timesIdSet) -> {
            HashSet<String> allocationTimesIdSet = allocationSerialNumberAndTimesIdSet.get(serialNumber);
            //比较当前分配的序号，和全部的序号相比，看看是否有遗漏的分配任务
            if (allocationTimesIdSet != null && timesIdSet.size() != allocationTimesIdSet.size()) {
                returnTimesIdSets.addAll(timesIdSet);
            }
        });

        if (CollUtil.isNotEmpty(returnTimesIdSets)) {
            List<CropInstructForm> cropInstructForms = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().cropPlanTimesIdList(new ArrayList<>(returnTimesIdSets)).build());
            if (CollUtil.isNotEmpty(cropInstructForms)) {
                throw new ServiceException(cropInstructForms.stream().map(m -> String.valueOf(m.getFlowingId())).collect(Collectors.joining("/")) + ",任务id有重复的顺序号需要同时分配");
            }
        }
    }

    private static HashMap<Integer, HashSet<String>> getSerialNumberAndTimesIdSet(List<ProductCropPlanTimesDetailViewDto> planTimesDetailViewDtoList, Map<String, String> articleNoIndexPartCode, List<Integer> serialNumberList) {
        HashMap<Integer, HashSet<String>> serialNumberAndTimesIdSet = new HashMap<>();
        planTimesDetailViewDtoList.stream()
                .filter(f -> f.getPartCode().equals(articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue())))
                .forEach(planTimesDetail -> {
                    //已生成裁剪计划的顺序号
                    List<Integer> cropPlanSerialNumberList = Arrays.stream(planTimesDetail.getSortNumber().split("/")).map(Integer::parseInt).toList();
                    //遍历顺序号
                    for (Integer serialNumber : serialNumberList) {
                        if (cropPlanSerialNumberList.contains(serialNumber)) {
                            HashSet<String> timesIdSet = serialNumberAndTimesIdSet.get(serialNumber);
                            if (CollUtil.isEmpty(timesIdSet)) {
                                timesIdSet = new HashSet<>();
                            }
                            timesIdSet.add(planTimesDetail.getCropPlanTimesId());
                            serialNumberAndTimesIdSet.put(serialNumber, timesIdSet);
                        }
                    }
                });
        return serialNumberAndTimesIdSet;
    }

    private void handleAddFormAllAdd(List<CropInstructForm> formList, CropInstructForm instructForm, AtomicLong atomicLong, Map<String, Integer> finalModelCodeMap, InstructFormAllocationAddDto formAllocationAddDto, List<InstructFormAllocationAddDto> allocationAddDtos) {
        InstructFromAllAddDto fromAllAddDto = InstructFromAllAddDto.builder().build();

        fromAllAddDto.setModelId(instructForm.getModelId());
        fromAllAddDto.setModelCode(instructForm.getModelCode());
        fromAllAddDto.setPartCode(instructForm.getPartCode());
        fromAllAddDto.setPartCodeMemo(instructForm.getPartCodeMemo());
        fromAllAddDto.setProductCropPlanId(instructForm.getProductCropPlanId());
        //裁剪指令单号 (先用时间戳生成)
        long andIncrement = atomicLong.getAndIncrement();
        fromAllAddDto.setCropInstructFormCode("CJZLD" + andIncrement);
//                fromAllAddDto.setCropPlanTimesId(instructForm.getCropPlanTimesId());
        fromAllAddDto.setTaskNum(String.valueOf(andIncrement));
        //裁次先默认都是1
        //裁次
        if (CollUtil.isNotEmpty(finalModelCodeMap)) {
            //裁次每次都按照当前款式下最高裁次 + 1
            Integer cropTimes = finalModelCodeMap.get(instructForm.getModelId());
            if (cropTimes != null) {
                fromAllAddDto.setCropTimes(cropTimes + 1);
            } else {
                fromAllAddDto.setCropTimes(1);
            }
        } else {
            fromAllAddDto.setCropTimes(1);
        }
        finalModelCodeMap.put(instructForm.getModelId(), fromAllAddDto.getCropTimes());

        fromAllAddDto.setJobNum(String.valueOf(formList.size()));

        fromAllAddDto.setWorkshopId(formAllocationAddDto.getWorkshopId());
        fromAllAddDto.setWorkshopName(formAllocationAddDto.getWorkshopName());
        fromAllAddDto.setSpreaderId(formAllocationAddDto.getSpreaderId());
        fromAllAddDto.setSpreaderName(formAllocationAddDto.getSpreaderName());

        //状态
        fromAllAddDto.setCropStatus(CropStatus.WAITCROP.getValue().byteValue());
        fromAllAddDto.setPickingStatus(PickingStatus.ONPICKING.getValue().byteValue());
        fromAllAddDto.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue());

        //时间
        fromAllAddDto.setSpreaderStartTime(formAllocationAddDto.getSpreaderStartTime());
        fromAllAddDto.setSpreaderEndTime(formAllocationAddDto.getSpreaderEndTime());
        fromAllAddDto.setCropStartTime(formAllocationAddDto.getCropStartTime());
        fromAllAddDto.setCropEndTime(formAllocationAddDto.getCropEndTime());

        //反更新裁剪任务分配的裁剪指令单id
        InstructFromAll instructFromAll = instructFromAllBiz.add(fromAllAddDto);
        if (instructFromAll != null) {
            List<String> formIdList = formList.stream().map(CropInstructForm::getId).toList();
            //id反更新
            allocationAddDtos.forEach(f -> {
                if (formIdList.contains(f.getInstructFormId())) {
                    f.setCropInstructFormAllId(instructFromAll.getId());
                }
            });
        }
    }

    private static void checkWorkScheme(List<CropInstructFormAddDto> cropInstructFormAddDtoList, List<ModelColourGroupViewDto> modelColourGroupViewDtos, List<ModelWorkSchemeViewDto> workSchemeViewDtos) {
        //过滤分配的任务数据
        List<String> articleNoList = cropInstructFormAddDtoList.stream().map(CropInstructFormAddDto::getArticleNo).toList();
        modelColourGroupViewDtos = modelColourGroupViewDtos.stream().filter(m -> articleNoList.contains(m.getColourArticleNo())).toList();
        Map<String, String> modelIdAndSuitMap = modelColourGroupViewDtos.stream().map(m -> {
            if (StrUtil.isBlank(m.getSuit())) {
                m.setSuit("");
            }
            return m;
        }).collect(Collectors.toMap(m -> m.getModelId() + m.getColourArticleNo(), ModelColourGroupViewDto::getSuit));

        //加工方案套装校验
        List<String> workSchemeSuitCheck = workSchemeViewDtos.stream().map(m -> {
            if (StrUtil.isBlank(m.getSuit())) {
                return m.getModelId() + "";
            }
            return m.getModelId() + m.getSuit();
        }).distinct().toList();

        cropInstructFormAddDtoList.forEach(f -> {
            String modelId = f.getModelId();
            String articleNo = f.getArticleNo();

            String suit = modelIdAndSuitMap.get(modelId + articleNo);
            if (!workSchemeSuitCheck.contains(modelId + suit)) {
                throw new ServiceException(f.getModelCode() + ",加工方案未制定,无法分配裁剪任务");
            }
        });
    }


    /**
     * 获取所有分配拉布机的裁剪任务单列表信息
     */
    @Override
    public List<InstructSpreaderGetVo> queryListSpreader(CropInstructFormQueryDto cropInstructFormQueryDto) {
        if (cropInstructFormQueryDto.getCropTimes() != null) {
            InstructFromAllQueryDto allQueryDto = InstructFromAllQueryDto
                    .builder()
                    .cropTimes(cropInstructFormQueryDto.getCropTimes())
                    .spreaderStatusList(Arrays.asList(SpreaderStatus.WAITSPREADER.getValue().byteValue(), SpreaderStatus.PARTSPREADER.getValue().byteValue()))
                    .build();
            List<InstructFromAll> instructFromAlls = instructFromAllBiz.queryList(allQueryDto);
            if (CollUtil.isNotEmpty(instructFromAlls)) {
                List<String> instructFromAllIdList = instructFromAlls.stream().map(InstructFromAll::getId).toList();
                cropInstructFormQueryDto.setCropInstructFormAllIdList(instructFromAllIdList);
            } else {
                //查询一个固定查不到即可
                cropInstructFormQueryDto.setCropInstructFormAllId("0");
            }
        }
        //获取裁剪任务单
        cropInstructFormQueryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.WAITSPREADER.getValue(), SpreaderStatus.PARTSPREADER.getValue()));

        //查询和裁剪任务关联的数据
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryListAndForm(cropInstructFormQueryDto);
        if (CollUtil.isEmpty(instructFormAllocations)) {
            return null;
        }
        //组装数据
        return getInstructSpreaderGetVos(instructFormAllocations);
    }

    /**
     * 查询裁剪任务单列表---> 部分完成、已完成(查询拉布记录)
     */
    @Override
    public PageInfo<InstructSpreaderGetVo> queryListRecordSpreaderPage(CropInstructFormQueryDto cropInstructFormQueryDto) {
        if (cropInstructFormQueryDto.getCropTimes() != null) {
            InstructFromAllQueryDto fromAllQueryDto = InstructFromAllQueryDto.builder().spreaderId(cropInstructFormQueryDto.getSpreaderId()).cropTimes(cropInstructFormQueryDto.getCropTimes()).build();
            List<InstructFromAll> instructFromAllList = instructFromAllBiz.queryList(fromAllQueryDto);
            if (CollUtil.isEmpty(instructFromAllList)) {
                return null;
            }
            List<String> instructFromAllIdList = instructFromAllList.stream().map(InstructFromAll::getId).toList();
            cropInstructFormQueryDto.setCropInstructFormAllIdList(instructFromAllIdList);
        }
        cropInstructFormQueryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.ONSPREADER.getValue(), SpreaderStatus.PARTSPREADER.getValue()));
        PageInfo<InstructFormAllocation> allocationPageInfo = instructFormAllocationBiz.querySelectPage(cropInstructFormQueryDto);
        if (ObjectUtil.isEmpty(allocationPageInfo)) {
            return null;
        }
        //组装数据
        List<InstructSpreaderGetVo> instructSpreaderGetVoList = getInstructSpreaderGetVos(allocationPageInfo.getList());
        //4、返回数据
        PageInfo<InstructSpreaderGetVo> voPageInfo = new PageInfo<>();
        BeanUtil.copyProperties(allocationPageInfo, voPageInfo);
        voPageInfo.setList(instructSpreaderGetVoList);
        return voPageInfo;
    }

    @Override
    public RestResult<List<InstructFormAllocationGetVo>> queryListPageList(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        //查询裁剪任务分配
        queryInit(queryCropCropInstructFormDto);
        PageInfo<InstructFormAllocation> dtoPageInfo = instructFormAllocationBiz.querySelectPage(queryCropCropInstructFormDto);
        if (dtoPageInfo == null) {
            return RestResult.success(null);
        }
        List<InstructFormAllocationGetVo> formAllocationGetVos = InstructFormAllocationMapper.INSTANCE.entityList2VoList(dtoPageInfo.getList());
        initListResult(formAllocationGetVos);
        Page page = PageMapper.INSTANCE.mapping(dtoPageInfo);
        return RestResult.success(formAllocationGetVos, page);
    }

    /**
     * 查询拉布机裁剪报表
     */
    @Override
    public List<JSONObject> querySpreaderReport() {
        //查询拉布机
        List<Column> columns = cropInstructFormService.queryDeviceList(null);
        HashSet<String> instructFormIdSet = new HashSet<>();
        //查询部分拉布的数据
        InstructFormAllocationQueryDto allocationQueryDto = InstructFormAllocationQueryDto
                .builder()
                .spreaderRealityStartTimeNullStatus(Boolean.FALSE)
                .neSpreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue())
                //查询60天以内的数据
                .startCreateTime(LocalDateTime.now().minusDays(90))
                .build();
        allocationQueryDto.setSortColumn("-spreaderRealityStartTime");
        //取前面三条数据
        allocationQueryDto.setLimitNum(3);
        List<InstructFormAllocation> partAllocationList = instructFormAllocationBiz.queryList(allocationQueryDto);
        Map<String, List<InstructFormAllocation>> partSpreaderGroup;
        if (CollUtil.isNotEmpty(partAllocationList)) {
            partSpreaderGroup = partAllocationList.stream().collect(Collectors.groupingBy(InstructFormAllocation::getSpreaderId));
            instructFormIdSet.addAll(partAllocationList.stream().map(InstructFormAllocation::getInstructFormId).collect(Collectors.toSet()));
        } else {
            partSpreaderGroup = new HashMap<>();
        }

        //查询待拉布数据
        List<InstructFormAllocation> waitAllocationList = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto
                .builder()
                .spreaderRealityStartTimeNullStatus(Boolean.TRUE)
                .spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue())
                //查询60天以内的数据
                .startCreateTime(LocalDateTime.now().minusDays(90))
                .build());
        Map<String, List<InstructFormAllocation>> waitSpreaderGroup;
        if (CollUtil.isNotEmpty(waitAllocationList)) {
            waitSpreaderGroup = waitAllocationList.stream().collect(Collectors.groupingBy(InstructFormAllocation::getSpreaderId));
            instructFormIdSet.addAll(waitAllocationList.stream().map(InstructFormAllocation::getInstructFormId).collect(Collectors.toSet()));
        } else {
            waitSpreaderGroup = new HashMap<>();
        }


        //查询任务数据
        Map<String, String> instructFormMap = new HashMap<>();
        if (CollUtil.isNotEmpty(instructFormIdSet)) {
            List<CropInstructForm> cropInstructForms = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdSet.stream().toList()).build());
            if (CollUtil.isNotEmpty(cropInstructForms)) {
                Map<String, String> map = cropInstructForms
                        .stream().peek(m -> {
                            //这里转换一下尺码
                            m.setMeasures(m.getSizeOrderNum().split(":")[0]);
                        }).collect(Collectors.toMap(CropInstructForm::getId, CropInstructForm::getMeasures));
                instructFormMap.putAll(map);
            }
        }
        List<JSONObject> spreaderReportList = new ArrayList<>();
        //遍历拉布机处理数据
        columns.forEach(m -> {
            JSONObject detailJSON = new JSONObject();
            //拉布机
            detailJSON.put("spreaderCode", m.getCode());
            detailJSON.put("spreaderName", m.getName());
            //进行中拉布任务
            List<InstructFormAllocation> partAllocations = partSpreaderGroup.get(m.getCode());
            if (CollUtil.isNotEmpty(partAllocations)) {
                if (partAllocations.size() > 3) {
                    partAllocations = partAllocations.subList(0, Math.min(partAllocationList.size(), 3));
                }
                //款号/任务id/布种/尺码(拉布开始时间)
                String partSpreaderJoin = partAllocations.stream().map(part -> {

                    instructFormMap.get(part.getInstructFormId());

                    return part.getModelCode() + "/"
                            + part.getFlowingId() + "/"
                            + instructFormMap.get(part.getInstructFormId()) + "/"
                            + part.getPartCode() + "/"
                            + part.getSpreaderRealityStartTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                }).collect(Collectors.joining(","));
                //进行中的拉布数据
                detailJSON.put("partSpreader", partSpreaderJoin);
            } else {
                detailJSON.put("partSpreader", "");
            }

            //等待拉布的任务
            List<InstructFormAllocation> waitFormAllocations = waitSpreaderGroup.get(m.getCode());
            if (CollUtil.isNotEmpty(waitFormAllocations)) {
                waitFormAllocations = waitFormAllocations.subList(0, Math.min(waitFormAllocations.size(), 3));
                //款号/任务id/布种/尺码
                String waitSpreaderJoin = waitFormAllocations.stream().map(part -> {
                    return part.getModelCode() + "/"
                            + part.getFlowingId() + "/"
                            + instructFormMap.get(part.getInstructFormId()) + "/"
                            + part.getPartCode();
                }).collect(Collectors.joining(","));
                detailJSON.put("waitSpreader", waitSpreaderJoin);
            } else {
                detailJSON.put("waitSpreader", "");
            }
            spreaderReportList.add(detailJSON);
        });
        return spreaderReportList;
    }

    /**
     * 查询拉布机分配明细
     */
    @Override
    public List<JSONObject> querySpreaderReportDetail(String param) {
        //解析查询参数 (拉布机)
        JSONObject paramJSON = JSON.parseObject(param);
        String spreaderCode = paramJSON.getString("spreaderCode");
        Integer waitSpreadeStatus = paramJSON.getInteger("waitSpreadeStatus");
        if (StrUtil.isBlank(spreaderCode) || waitSpreadeStatus == null) {
            throw new ServiceException("拉布机参数错误:spreaderCode,waitSpreadeStatus");
        }
        //查询待拉布数据
        InstructFormAllocationQueryDto allocationQueryDto = InstructFormAllocationQueryDto
                .builder()
                .spreaderId(spreaderCode)
                .limitNum(3)
                .build();
        //0:等待拉布 1-进行中
        if (waitSpreadeStatus == 0) {
            allocationQueryDto.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue());
            //为null
            allocationQueryDto.setSpreaderRealityStartTimeNullStatus(Boolean.TRUE);
        } else {
            //不为null
            allocationQueryDto.setSpreaderRealityStartTimeNullStatus(Boolean.FALSE);
            allocationQueryDto.setNeSpreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue());
        }
        List<InstructFormAllocation> detailAllocationList = instructFormAllocationBiz.queryList(allocationQueryDto);
        if (CollUtil.isEmpty(detailAllocationList)) {
            return null;
        }

        //查询任务数据
        Map<String, String> instructFormMap = new HashMap<>();
        List<CropInstructForm> cropInstructForms = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder()
                .idList(detailAllocationList.stream().map(InstructFormAllocation::getInstructFormId).distinct().collect(Collectors.toList())).build());
        if (CollUtil.isNotEmpty(cropInstructForms)) {
            Map<String, String> map = cropInstructForms
                    .stream().peek(m -> {
                        //这里转换一下尺码
                        m.setMeasures(m.getSizeOrderNum().split(":")[0]);
                    }).collect(Collectors.toMap(CropInstructForm::getId, CropInstructForm::getMeasures));
            instructFormMap.putAll(map);
        }
        //解析数据
        List<JSONObject> detailJSONList = new ArrayList<>();
        detailAllocationList.forEach(detailAllocation -> {
            JSONObject detailJSON = new JSONObject();
            detailJSONList.add(detailJSON);
            detailJSON.put("modelCode", detailAllocation.getModelCode());
            detailJSON.put("flowingId", detailAllocation.getFlowingId());
            detailJSON.put("articleNo", detailAllocation.getArticleNo());
            detailJSON.put("partCode", detailAllocation.getPartCode());
            detailJSON.put("measures", instructFormMap.get(detailAllocation.getInstructFormId()));
            detailJSON.put("spreaderRealityStartTime", detailAllocation.getSpreaderRealityStartTime());
            detailJSON.put("spreaderName", detailAllocation.getSpreaderName());
        });

        return detailJSONList;
    }


    /**
     * 拉布记录查询分包数据
     */
    @Override
    public List<InstructFormRelationViewDto> fenbaoBySameParam(InstructFormRelationQueryDto queryDto) {

        if (StrUtil.isBlank(queryDto.getInstructFormAllocationId())) {
            throw new ServiceException("裁剪任务分配id必填:instructFormAllocationId");
        }
        //查询裁剪任务
        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(queryDto.getInstructFormAllocationId());
        //查询裁剪任务管理裁剪指令单所有的任务
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto
                .builder()
                .cropInstructFormAllId(formAllocation.getCropInstructFormAllId())
                .build());
        queryDto.setInstructFormAllocationIdList(instructFormAllocations.stream().map(InstructFormAllocation::getId).toList());
        return instructFormPrintService.fenbaoBySameParam(queryDto);
    }


    private void initListResult(List<InstructFormAllocationGetVo> infoList) {
        ParamMap paramMap = getParamMap(infoList);
        if (paramMap == null) {
            return;
        }
        //填充已分配的拉布的数据
        for (InstructFormAllocationGetVo getVo : infoList) {

            //裁剪任务
            CropInstructForm instructForm = checkInstructForm(getVo, paramMap);
            if (instructForm == null) {
                continue;
            }

            //裁剪指令单号
            if (StrUtil.isNotBlank(getVo.getCropInstructFormAllId())) {
                getVo.setCropInstructFormAllCode(paramMap.fromAllIdAndCodeMap().get(instructForm.getCropInstructFormAllId()));
            }

            List<InstructSpreaderDetail> instructSpreaderDetailList = paramMap.spreaderDetailGroupByAllocationId().get(getVo.getId());
            //拉布详情
            initSpreaderDetail(getVo, instructSpreaderDetailList, paramMap);

            //款式信息
            ModelViewDto dto = paramMap.modelIdViewMap().get(instructForm.getModelId());
            setModelInfo(getVo, dto);

            //款式货号色域
            setColorInfo(getVo, paramMap, instructForm);

            //bom布种物料 ---> {"款式id+布种+货号":{"materialName":"" ,"materialCode":""}}  --> 款式id布种 组成唯一 查询 bom下面的物料
            setBomInfo(getVo, paramMap, instructForm);
            setStoreyNum(getVo, instructForm);

            setButtonStatus(getVo, instructForm);
            //分配班组
            String classData = paramMap.classMap().get(instructForm.getProductCropPlanId());
            getVo.setClassMete(classData);

            //当前任务计划层数
            setCurrentStorey(getVo, paramMap, instructForm);
            //查询已分配数量,做一个兼容，如果是以分配的，但是查询不出来的分配数据，默认分配了全部层数
            setStoreyInfo(getVo, paramMap, instructForm);
            //时间需要组装一下,前端需要
            setCropTimes(getVo);
            setSpreaderTimes(getVo);
            setCountry(getVo, paramMap, instructForm);
            setBatchName(getVo, paramMap, instructForm);

            getVo.setCropTaskCode(instructForm.getCropTaskCode());
            getVo.setSizeOrderNum(instructForm.getSizeOrderNum());
            getVo.setCropCode(instructForm.getCropCode());
            getVo.setTaskNum(instructForm.getTaskNum());
            getVo.setSizeMarker(instructForm.getSizeMarker());
            getVo.setUsedNumber(instructForm.getUsedNumber());
            //不是合并拆分任务，布种需要正常展示
            if (StrUtil.isBlank(getVo.getMergeHostAllocationId())) {
                getVo.setPartCode(instructForm.getPartCode());
                getVo.setPartCodeMemo(instructForm.getPartCodeMemo());
                getVo.setArticleNo(instructForm.getArticleNo());
                //处理布种及布种注释
                getVo.setShowPartCode(StrUtil.isNotBlank(instructForm.getPartCodeMemo()) ? instructForm.getPartCode() + "/" + instructForm.getPartCodeMemo() : instructForm.getPartCode());
            } else {
                getVo.setShowPartCode(getVo.getPartCode());
            }
            getVo.setSizeMarkerJoint(instructForm.getSizeMarkerJoint());
            getVo.setCropStatusName(CropStatus.getNameByCode(getVo.getCropStatus().intValue()));
            getVo.setPickingStatusName(PickingStatus.getNameByCode(instructForm.getTicketPrintStatus()));
            getVo.setSpreaderStatusName(SpreaderStatus.getNameByCode(getVo.getSpreaderStatus().intValue()));
//            getVo.setSubpackageName(subpackage);
            getVo.setTicketPrintStatusName(TicketPrintStatus.getNameByCode(getVo.getTicketPrintStatus()));
            getVo.setCropTypeName(getVo.getCropType() ? "补裁" : "常规裁剪");
            //菲票打印展示黄色
            setRowColorInfo(getVo);
        }
    }

    /**
     * 设定楼层信息
     *
     * @param getVo        获取vo
     * @param paramMap     参数图
     * @param instructForm 指示表格
     */
    private static void setStoreyInfo(InstructFormAllocationGetVo getVo, ParamMap paramMap, CropInstructForm instructForm) {
        Integer alreadyAllocatedStorey = getVo.getCurrentStorey();
        if (CollUtil.isNotEmpty(paramMap.formIdAndAllocatedStorey())) {
            alreadyAllocatedStorey = paramMap.formIdAndAllocatedStorey().get(instructForm.getId());
        }
        getVo.setAlreadyAllocatedStorey(alreadyAllocatedStorey);
        //计划层数 - 已分配层数 = 剩余层数
        getVo.setResidueStorey(getVo.getCurrentStorey() - alreadyAllocatedStorey);
    }

    /**
     * 设置行颜色信息
     *
     * @param getVo 获取vo
     */
    private static void setRowColorInfo(InstructFormAllocationGetVo getVo) {
        if (getVo.getSpreaderStatus().equals(SpreaderStatus.PARTSPREADER.getValue().byteValue())
                || getVo.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue())) {
            if (getVo.getTicketPrintStatus().equals(TicketPrintStatus.UNPRINTED.getValue())) {
                //前端固定位3，展示黄色
                getVo.setRowColorType(3);
            }
        }
    }

    /**
     * 设置批次名称
     *
     * @param getVo        获取vo
     * @param paramMap     参数图
     * @param instructForm 指示表格
     */
    private static void setBatchName(InstructFormAllocationGetVo getVo, ParamMap paramMap, CropInstructForm instructForm) {
        if (CollUtil.isNotEmpty(paramMap.cropPlanAndBatchMap())) {
            String batchName = paramMap.cropPlanAndBatchMap().get(instructForm.getProductCropPlanId());
            getVo.setBatchName(batchName);
        }
    }

    /**
     * 设定国家
     *
     * @param getVo        获取vo
     * @param paramMap     参数图
     * @param instructForm 指示表格
     */
    private static void setCountry(InstructFormAllocationGetVo getVo, ParamMap paramMap, CropInstructForm instructForm) {
        if (CollUtil.isNotEmpty(paramMap.cropPlanAndCountryMap())) {
            String countryNameJoint = paramMap.cropPlanAndCountryMap().get(instructForm.getProductCropPlanId());
            getVo.setCountry(countryNameJoint);
        }
    }

    /**
     * 设定撒布机时间
     *
     * @param getVo 获取vo
     */
    private static void setSpreaderTimes(InstructFormAllocationGetVo getVo) {
        List<String> spreaderTime = new ArrayList<>(2);
        if (getVo.getSpreaderStartTime() != null) {
            String spreaderStartTimeStr = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM, getVo.getSpreaderStartTime());
            spreaderTime.add(spreaderStartTimeStr);
        }
        if (getVo.getSpreaderEndTime() != null) {
            String spreaderEndTimeStr = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM, getVo.getSpreaderEndTime());
            spreaderTime.add(spreaderEndTimeStr);
        }
        getVo.setSpreaderTimeList(spreaderTime);
    }

    /**
     * 设定收割时间
     *
     * @param getVo 获取vo
     */
    private static void setCropTimes(InstructFormAllocationGetVo getVo) {
        List<String> cropTime = new ArrayList<>(2);
        if (getVo.getCropStartTime() != null) {
            String cropStartTimeStr = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM, getVo.getCropStartTime());
            cropTime.add(cropStartTimeStr);
        }
        if (getVo.getCropStartTime() != null) {
            String cropEndTimeStr = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM, getVo.getCropEndTime());
            cropTime.add(cropEndTimeStr);
        }
        getVo.setCropTimeList(cropTime);
    }

    /**
     * 设置当前楼层
     *
     * @param getVo        获取vo
     * @param paramMap     参数图
     * @param instructForm 指示表格
     */
    private static void setCurrentStorey(InstructFormAllocationGetVo getVo, ParamMap paramMap, CropInstructForm instructForm) {
        ProductCropPlanTimesViewDto cropPlanTimesViewDto = paramMap.planTimesViewDtoMap().get(instructForm.getCropPlanTimesId());
        if (ObjectUtil.isNotEmpty(cropPlanTimesViewDto)) {
            getVo.setCurrentStorey(cropPlanTimesViewDto.getCurrentStorey());
        } else {
            //这里计划层数应该不会等于0，如果裁剪计划那边查询不到就等于0，然后给列表展示，这样他们就知道那边数据被删除之类的了
            getVo.setCurrentStorey(0);
        }
    }

    /**
     * 设置按钮状态
     *
     * @param getVo        获取vo
     * @param instructForm 指示表格
     */
    private static void setButtonStatus(InstructFormAllocationGetVo getVo, CropInstructForm instructForm) {
        if (getVo.getCropType()) {
            if (SpreaderStatus.WAITSPREADER.getValue().equals(getVo.getSpreaderStatus().intValue())) {
                getVo.setBtnsStatus(4);
            } else if (SpreaderStatus.PARTSPREADER.getValue().equals(getVo.getSpreaderStatus().intValue())) {
                getVo.setBtnsStatus(6);
            } else {
                getVo.setBtnsStatus(5);
            }
        } else {
            if (SpreaderStatus.WAITSPREADER.getValue().equals(getVo.getSpreaderStatus().intValue())) {
                getVo.setBtnsStatus(PrintStatus.OFF.getValue());
            } else if (SpreaderStatus.PARTSPREADER.getValue().equals(getVo.getSpreaderStatus().intValue())) {
                //2 是 显示打印菲票显示按钮
                getVo.setBtnsStatus(SpreaderStatus.PARTSPREADER.getValue());
            } else {
                //2 是 显示打印菲票显示按钮
                getVo.setBtnsStatus(SpreaderStatus.ONSPREADER.getValue());
            }
        }
    }

    /**
     * 设定楼层数
     *
     * @param getVo        获取vo
     * @param instructForm 指示表格
     */
    private static void setStoreyNum(InstructFormAllocationGetVo getVo, CropInstructForm instructForm) {
        if (CommonStringUtils.isNotEmpty(instructForm.getSizeMarkerJoint())) {
            int storeyQuality = 0;
            for (String s : instructForm.getSizeMarkerJoint().split("/")) {
                storeyQuality += Integer.parseInt(s);
            }
            getVo.setStoreyQuality(storeyQuality);
        }
    }

    /**
     * 设置bom信息
     *
     * @param getVo        获取vo
     * @param paramMap     参数图
     * @param instructForm 指示表格
     */
    private static void setBomInfo(InstructFormAllocationGetVo getVo, ParamMap paramMap, CropInstructForm instructForm) {
        if (CollectionUtil.isNotEmpty(paramMap.mapHashMap())) {
            for (Map.Entry<String, HashMap<String, String>> entry : paramMap.mapHashMap().entrySet()) {
                //在bom那边也是这么组装的
                String item = instructForm.getModelId() + "-" + instructForm.getPartCode() + "-" + instructForm.getArticleNo();
                if (item.equals(entry.getKey())) {
                    for (Map.Entry<String, String> ent : entry.getValue().entrySet()) {
                        if (ent.getKey().equals("materialName")) {
                            getVo.setMaterialName(ent.getValue());
                        }
                        if (ent.getKey().equals("materialCode")) {
                            getVo.setMaterialCode(ent.getValue());
                        }
                        if (ent.getKey().equals("itemColour")) {
                            getVo.setItemColour(ent.getValue());
                        }
                    }
                }
            }
        }
    }

    /**
     * 设置颜色信息
     *
     * @param getVo        获取vo
     * @param paramMap     参数图
     * @param instructForm 指示表格
     */
    private static void setColorInfo(InstructFormAllocationGetVo getVo, ParamMap paramMap, CropInstructForm instructForm) {
        ModelColourGroupViewDto groupViewDto = paramMap.groupViewDtoMap().get(instructForm.getModelId() + "-" + instructForm.getArticleNo());
        if (ObjectUtil.isNotEmpty(groupViewDto)) {
            getVo.setColourDetails(groupViewDto.getColourDetails());
        }
    }

    /**
     * 设置模型信息
     *
     * @param getVo 获取vo
     * @param dto   到
     */
    private static void setModelInfo(InstructFormAllocationGetVo getVo, ModelViewDto dto) {
        if (!Objects.isNull(dto)) {
            getVo.setModelCode(dto.getModelCode());
            getVo.setStyleClassifyName(dto.getStyleClassifyName());
            getVo.setQuarterDictionaryDetailName(dto.getQuarterDictionaryDetailName());
            getVo.setStageDictionaryDetailName(dto.getStageDictionaryDetailName());
            if (CollectionUtil.isNotEmpty(dto.getImgUrlList())) {
                getVo.setImage(dto.getImgUrlList().get(0));
            }
        }
    }

    /**
     * 检查指示表
     *
     * @param getVo    获取vo
     * @param paramMap 参数图
     * @return {@link CropInstructForm }
     */
    private static CropInstructForm checkInstructForm(InstructFormAllocationGetVo getVo, ParamMap paramMap) {
        CropInstructForm instructForm = paramMap.instructFormMap().get(getVo.getInstructFormId());
        if (ObjectUtil.isEmpty(instructForm)) {
            return null;
        }
        return instructForm;
    }

    /**
     * 初始化拉布详情
     *
     * @param getVo                      获取vo
     * @param instructSpreaderDetailList 指示撒布机详细列表
     * @param paramMap                   参数图
     */
    private void initSpreaderDetail(InstructFormAllocationGetVo getVo, List<InstructSpreaderDetail> instructSpreaderDetailList, ParamMap paramMap) {
        if (CollUtil.isNotEmpty(instructSpreaderDetailList)) {
            Integer sumStorey = instructSpreaderDetailList.stream().map(InstructSpreaderDetail::getSpreaderStorey).reduce(Integer::sum).orElse(0);
            getVo.setSumStorey(sumStorey);

            //卷包数据
            List<InstructSpreaderDetailClothGetVo> instructSpreadearDetailClothList = new ArrayList<>();
            for (InstructSpreaderDetail instructSpreaderDetail : instructSpreaderDetailList) {
                List<InstructSpreaderDetailClothGetVo> spreaderDetailClothViewDtos = paramMap.clothBySpreaderDetailIdGroup().get(instructSpreaderDetail.getId());
                if (CollUtil.isNotEmpty(spreaderDetailClothViewDtos)) {
                    spreaderDetailClothViewDtos.forEach(f -> f.setBedNum(instructSpreaderDetail.getBedNum()));
                    instructSpreadearDetailClothList.addAll(spreaderDetailClothViewDtos);
                }
            }
            getVo.setToolTipTableList(instructSpreadearDetailClothList);
        }
    }

    /**
     * 获取参数映射
     *
     * @param infoList 信息列表
     * @return {@link ParamMap }
     */
    private ParamMap getParamMap(List<InstructFormAllocationGetVo> infoList) {
        //查询款式信息
        Map<String, ModelViewDto> modelIdViewMap = getViewDtoMap(infoList.stream().map(InstructFormAllocationGetVo::getModelId).distinct().toList());
        //查询裁剪任务
        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(infoList.stream().map(InstructFormAllocationGetVo::getInstructFormId).distinct().toList()).build());
        if (CollUtil.isEmpty(instructFormList)) {
            return null;
        }
        Map<String, CropInstructForm> instructFormMap = instructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));

        //裁剪指令单
        Map<String, String> fromAllIdAndCodeMap = new HashMap<>();
        List<String> cropInstructFormAllIdList = infoList.stream().map(InstructFormAllocationGetVo::getCropInstructFormAllId).filter(StrUtil::isNotBlank).toList();
        if (CollUtil.isNotEmpty(cropInstructFormAllIdList) && !cropInstructFormAllIdList.isEmpty()) {
            List<InstructFromAll> instructFromAlls = instructFromAllBiz.queryList(InstructFromAllQueryDto.builder().idList(cropInstructFormAllIdList.stream().distinct().toList()).build());
            fromAllIdAndCodeMap.putAll(instructFromAlls.stream().collect(Collectors.toMap(InstructFromAll::getId, InstructFromAll::getCropInstructFormCode)));
        }

        //查询货号颜色对应信息
        Map<String, ModelColourGroupViewDto> groupViewDtoMap = new HashMap<>();
        List<String> articleNoList = instructFormList.stream().map(CropInstructForm::getArticleNo).distinct().toList();
        List<String> cropPlanIdList = instructFormList.stream().map(CropInstructForm::getProductCropPlanId).distinct().toList();
        List<ModelColourGroupViewDto> modelColourGroupViewDtoList = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().colourArticleNoList(articleNoList).build());
        if (CollUtil.isNotEmpty(modelColourGroupViewDtoList)) {
            groupViewDtoMap = modelColourGroupViewDtoList.stream().collect(Collectors.toMap(m -> m.getModelId() + "-" + m.getColourArticleNo(), Function.identity()));
        }

        //查询裁剪班组分配
        Map<String, String> classMap = new HashMap<>();
        List<ClassMete> classList = classMeteBiz.list(new LambdaQueryWrapper<ClassMete>()
                .in(ClassMete::getCropPlanId, cropPlanIdList)
                .select(ClassMete::getCropPlanId, ClassMete::getDeptName));
        if (CollUtil.isNotEmpty(classList)) {
            classMap = classList.stream().collect(Collectors.toMap(ClassMete::getCropPlanId, ClassMete::getDeptName, (existing, replacement) -> existing));
        }

        //查询 bom对应的物料信息
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        instructFormList.stream().collect(Collectors.groupingBy(CropInstructForm::getModelId)).forEach((modelId, cropInstructForms) -> {
            //modelId + 布种列表
            modelIdPartCodeGroup.put(modelId, cropInstructForms.stream().map(CropInstructForm::getPartCode).distinct().collect(Collectors.toList()));
        });
        HashMap<String, HashMap<String, String>> mapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelIdList(instructFormList.stream().map(CropInstructForm::getModelId).distinct().toList()).articleNoList(articleNoList).modelBomInstructCondition(modelIdPartCodeGroup).build());

        //裁剪计划裁次信息
        Map<String, ProductCropPlanTimesViewDto> planTimesViewDtoMap = new HashMap<>();
        List<ProductCropPlanTimesViewDto> productCropPlanTimesViewDtoList = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().idList(instructFormList.stream().map(CropInstructForm::getCropPlanTimesId).toList()).build());
        if (CollUtil.isNotEmpty(productCropPlanTimesViewDtoList)) {
            planTimesViewDtoMap = productCropPlanTimesViewDtoList.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));
        }

        //拉布详情
        Map<String, List<InstructSpreaderDetail>> spreaderDetailGroupByAllocationId = new HashMap<>();
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto
                .builder().cropInstructFormAllocationIdList(infoList.stream().map(InstructFormAllocationGetVo::getId).toList()).instructFormIdList(instructFormList.stream().map(CropInstructForm::getId).toList())
                .build());

        //卷包数据
        Map<String, List<InstructSpreaderDetailClothGetVo>> clothBySpreaderDetailIdGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(instructSpreaderDetails)) {
            InstructSpreaderDetailClothQueryDto detailClothQueryDto = InstructSpreaderDetailClothQueryDto.builder().instructSpreaderDetailIdList(instructSpreaderDetails.stream().map(InstructSpreaderDetail::getId).toList()).instructFormIdList(instructFormList.stream().map(CropInstructForm::getId).toList()).build();
            detailClothQueryDto.setSortColumn("+instructSpreaderDetailId,+rollsNumber");
            List<InstructSpreaderDetailCloth> spreaderDetailCloths = instructSpreaderDetailClothBiz.queryList(detailClothQueryDto);
            if (CollUtil.isNotEmpty(spreaderDetailCloths)) {
                clothBySpreaderDetailIdGroup = InstructSpreaderDetailClothMapper.INSTANCE.entityList2VoList(spreaderDetailCloths).stream().collect(Collectors.groupingBy(InstructSpreaderDetailClothGetVo::getInstructSpreaderDetailId));
            }

            spreaderDetailGroupByAllocationId = instructSpreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId));
        }

        //国家信息
        HashMap<String, String> cropPlanAndCountryMap = productCropPlanClient.queryCountry(ProductCropPlanQueryDto.builder().idList(instructFormList.stream().map(CropInstructForm::getProductCropPlanId).toList()).build());
        //订单批次--唛架批次
        HashMap<String, String> cropPlanAndBatchMap = productCropPlanClient.queryBatch(ProductCropPlanQueryDto.builder().idList(instructFormList.stream().map(CropInstructForm::getProductCropPlanId).toList()).build());


        //裁剪任务分配更新
        Map<String, Integer> formIdAndAllocatedStorey = getStringIntegerMap(instructFormList.stream().map(CropInstructForm::getId).toList());
        return new ParamMap(modelIdViewMap, instructFormMap, fromAllIdAndCodeMap, groupViewDtoMap, classMap, mapHashMap, planTimesViewDtoMap, spreaderDetailGroupByAllocationId, clothBySpreaderDetailIdGroup, cropPlanAndCountryMap, cropPlanAndBatchMap, formIdAndAllocatedStorey);
    }
    private Map<String, Integer> getStringIntegerMap(List<String> instructFormList) {
        Map<String, Integer> formIdAndAllocatedStorey = new HashMap<>();
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().instructFormIdList(instructFormList).build());
        if (CollUtil.isNotEmpty(instructFormAllocations)) {
            formIdAndAllocatedStorey = instructFormAllocations.stream().collect(Collectors.groupingBy(InstructFormAllocation::getInstructFormId, Collectors.summingInt(InstructFormAllocation::getAllocatedStorey)));
        }
        return formIdAndAllocatedStorey;
    }
    private Map<String, ModelViewDto> getViewDtoMap(List<String> idList) {
        Map<String, ModelViewDto> modelIdViewMap = new HashMap<>();
        List<ModelViewDto> modelViewDtos = productModelClient.queryAllModelList(ModelQueryDto.builder().idList(idList).build());
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelIdViewMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }
        return modelIdViewMap;
    }
    private record ParamMap(Map<String, ModelViewDto> modelIdViewMap,
                            Map<String, CropInstructForm> instructFormMap,
                            Map<String, String> fromAllIdAndCodeMap,
                            Map<String, ModelColourGroupViewDto> groupViewDtoMap,
                            Map<String, String> classMap,
                            HashMap<String, HashMap<String, String>> mapHashMap,
                            Map<String, ProductCropPlanTimesViewDto> planTimesViewDtoMap,
                            Map<String, List<InstructSpreaderDetail>> spreaderDetailGroupByAllocationId,
                            Map<String, List<InstructSpreaderDetailClothGetVo>> clothBySpreaderDetailIdGroup,
                            HashMap<String, String> cropPlanAndCountryMap,
                            HashMap<String, String> cropPlanAndBatchMap,
                            Map<String, Integer> formIdAndAllocatedStorey) {
    }
    /**
     * 根据分配数据组装数据
     *
     * @param instructFormAllocations 分配数据列表
     * @return
     */
    private List<InstructSpreaderGetVo> getInstructSpreaderGetVos(List<InstructFormAllocation> instructFormAllocations) {
        //查询裁剪任务单
        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormAllocations.stream().map(InstructFormAllocation::getInstructFormId).toList()).build());
        Map<String, CropInstructForm> instructFormMap = instructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));
        //查询指令单
//        List<InstructFromAll> instructFromAllList = instructFromAllBiz.queryList(InstructFromAllQueryDto.builder().idList(instructFormAllocations.stream().map(InstructFormAllocation::getCropInstructFormAllId).toList()).build());

        //查询历史拉布详情
        Map<String, Integer> allocationIdAndSpreaderStoreyMap = new HashMap<>();
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationIdList(instructFormAllocations.stream().map(InstructFormAllocation::getId).toList()).build());
        if (CollUtil.isNotEmpty(instructSpreaderDetails)) {
            allocationIdAndSpreaderStoreyMap = instructSpreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getCropInstructFormAllocationId, Collectors.summingInt(InstructSpreaderDetail::getSpreaderStorey)));
        }
        //款式查询
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(instructFormAllocations.stream().map(InstructFormAllocation::getModelId).distinct().toList()).build());
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));

        //裁剪指令单查询
        List<InstructFromAll> instructFromAlls = instructFromAllBiz.queryList(InstructFromAllQueryDto.builder().idList(instructFormAllocations.stream().map(InstructFormAllocation::getCropInstructFormAllId).distinct().toList()).build());
        Map<String, InstructFromAll> instructFromAllMap = instructFromAlls.stream().collect(Collectors.toMap(InstructFromAll::getId, Function.identity()));

        //查询 bom对应的物料信息
        HashMap<String, HashMap<String, String>> colorHashMap = getMap(instructFormList);
        //拉布列表国家字段新增 {"裁剪计划主键":"国家名称"}
        List<String> productCropPlanIdList = instructFormList.stream().map(CropInstructForm::getProductCropPlanId).toList();
        HashMap<String, String> cropPlanIdAndCountryMap = productCropPlanClient.queryCountry(ProductCropPlanQueryDto.builder().idList(productCropPlanIdList).build());

        //查询裁剪计划裁次
        Map<String, ProductCropPlanTimesViewDto> planTimesViewDtoMap = new HashMap<>();
        List<ProductCropPlanTimesViewDto> planTimesViewDtos = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().idList(instructFormList.stream().map(CropInstructForm::getCropPlanTimesId).toList()).build());
        if (CollUtil.isNotEmpty(planTimesViewDtos)) {
            planTimesViewDtoMap = planTimesViewDtos.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));
        }
        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).colourArticleNoList(instructFormList.stream().map(CropInstructForm::getArticleNo).distinct().toList()).build());
        //过滤非A布种，然后查询手动绑定的顺序号
        Map<String, List<InstructBindDetailSerial>> instructBindDetailSerialGroup = getMap(instructFormList, articleNoIndexPartCode);
        List<InstructSpreaderGetVo> instructSpreaderGetVoList = new ArrayList<>(instructFormAllocations.size());
        //封装返回值
        Map<String, Integer> finalAllocationIdAndSpreaderStoreyMap = allocationIdAndSpreaderStoreyMap;
        Map<String, ProductCropPlanTimesViewDto> finalPlanTimesViewDtoMap = planTimesViewDtoMap;
        instructFormAllocations.forEach(formAllocation -> {
            //裁剪任务
            CropInstructForm instructForm = instructFormMap.get(formAllocation.getInstructFormId());
            //裁剪计划
            ProductCropPlanTimesViewDto cropPlanTimesViewDto = finalPlanTimesViewDtoMap.get(instructForm.getCropPlanTimesId());
            if (ObjectUtil.isNotEmpty(cropPlanTimesViewDto) && CollUtil.isNotEmpty(cropPlanTimesViewDto.getTimesDetailList())) {

                //计划数量分配
                BigDecimal sum = cropPlanTimesViewDto.getTimesDetailList().stream().map(productCropPlanTimesDetailViewDto -> BigDecimal.valueOf(productCropPlanTimesDetailViewDto.getSizeMarker()).multiply(BigDecimal.valueOf(productCropPlanTimesDetailViewDto.getCurrentStorey())).multiply(BigDecimal.valueOf(productCropPlanTimesDetailViewDto.getImageNum()))).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(3, RoundingMode.CEILING);
                BigDecimal userMarkeSum = cropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getUseMarker).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(3, RoundingMode.CEILING);
                String cm = cropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getMeasures).filter(StrUtil::isNotBlank).collect(Collectors.joining("/"));

                //拉布列表顺序号
                String sortNumber = getSortNumber(instructForm, articleNoIndexPartCode, cropPlanTimesViewDto, instructBindDetailSerialGroup);
                BigDecimal sumSize = cropPlanTimesViewDto.getTimesDetailList().stream().reduce(BigDecimal.ZERO, (x, y) -> x.add(new BigDecimal(y.getSizeMarker()).multiply(new BigDecimal(y.getCurrentStorey()))), BigDecimal::add);
                Integer waitNum = sum.subtract(sumSize).intValue();
                //已拉布层数
                Integer spreaderStoreySum = getStorey(finalAllocationIdAndSpreaderStoreyMap, formAllocation.getId());
                //国家
                String country = getCountry(cropPlanIdAndCountryMap, instructForm);
                //颜色
                String itemColour = getItemColour(colorHashMap, instructForm);
                ModelViewDto modelViewDto = modelViewDtoMap.get(formAllocation.getModelId());

                InstructSpreaderGetVo spreaderGetVo = InstructSpreaderGetVo
                        .builder()
                        .cropInstructFormAllocationId(formAllocation.getId())
                        .instructFormId(instructForm.getId())
                        .cropCode(instructForm.getCropCode())
                        .articleNo(formAllocation.getArticleNo())
                        .modelCode(instructForm.getModelCode())
                        .styleClassifyName(modelViewDto.getStyleClassifyName())
                        .quarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName())
                        .color(itemColour)
//                        .image(instructForm.getImage())
                        .partCode(formAllocation.getPartCode())
                        .showPartCode(StrUtil.isNotBlank(cropPlanTimesViewDto.getPartCodeMemo()) ? instructForm.getPartCode() + "/" + cropPlanTimesViewDto.getPartCodeMemo() : instructForm.getPartCode())
                        .fabricSpecs(cropPlanTimesViewDto.getFabricSpecs())
                        .partCode(cropPlanTimesViewDto.getPartCode())
                        .markerProp(cropPlanTimesViewDto.getMarkerProp())
                        .measures(cm)
                        .markerSum(userMarkeSum)
                        .yardSum(cropPlanTimesViewDto.getYardSum())
                        .plannedNum(sum)
                        .waitNum(waitNum)
                        //计划、实际
                        .plannedStorey(cropPlanTimesViewDto.getCurrentStorey())
                        .allocationStorey(formAllocation.getAllocatedStorey())
                        //已拉布
                        .residueStorey(formAllocation.getAllocatedStorey() - spreaderStoreySum)
                        .sortNumber(sortNumber)
                        .flowingId(instructForm.getFlowingId())
                        .country(country)
                        .build();

                InstructFromAll instructFromAll = instructFromAllMap.get(formAllocation.getCropInstructFormAllId());
                if (instructFromAll != null){
                    spreaderGetVo.setCropTimes(instructFromAll.getCropTimes());
                }

                //如果是合并裁剪拆分后的数据，这里展示的布种为拆分后的
                if (StrUtil.isNotBlank(formAllocation.getMergeHostAllocationId())) {
                    spreaderGetVo.setShowPartCode(formAllocation.getPartCode());
                }
                instructSpreaderGetVoList.add(spreaderGetVo);
            }
            //拿到指令单的裁次
//            Integer cropTimes = finalCropTimesFromAllIdMap.get(cropInstructForm1.getCropInstructFormAllId());
        });
        return instructSpreaderGetVoList;
    }
    private static String getSortNumber(CropInstructForm instructForm, Map<String, String> articleNoIndexPartCode, ProductCropPlanTimesViewDto cropPlanTimesViewDto, Map<String, List<InstructBindDetailSerial>> instructBindDetailSerialGroup) {
        String sortNumber = "";
        if (instructForm.getPartCode().equals(articleNoIndexPartCode.getOrDefault(instructForm.getArticleNo(), PartCodeStatus.INDEX.getValue()))) {
            //A布种查自身顺序号即可
            sortNumber = cropPlanTimesViewDto.getTimesDetailList()
                    .stream()
                    .map(ProductCropPlanTimesDetailViewDto::getSortNumber)
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.joining("/"));
        } else if (CollUtil.isNotEmpty(instructBindDetailSerialGroup)) {
            //其他步骤查询绑定数据
            List<InstructBindDetailSerial> instructBindDetailSerials = instructBindDetailSerialGroup.get(instructForm.getId());
            if (CollUtil.isNotEmpty(instructBindDetailSerials)) {
                sortNumber = instructBindDetailSerials.stream().map(m -> m.getSerialNumber().toString()).collect(Collectors.joining("/"));
            }
        }
        return sortNumber;
    }
    private static String getCountry(HashMap<String, String> cropPlanIdAndCountryMap, CropInstructForm instructForm) {
        String country = null;
        if (CollUtil.isNotEmpty(cropPlanIdAndCountryMap)) {
            country = cropPlanIdAndCountryMap.get(instructForm.getProductCropPlanId());
        }
        return country;
    }
    private static String getItemColour(HashMap<String, HashMap<String, String>> colorHashMap, CropInstructForm instructForm) {
        String itemColour = "";
        if (CollUtil.isNotEmpty(colorHashMap)) {
            HashMap<String, String> stringHashMap = colorHashMap.get(instructForm.getModelId() + "-" + instructForm.getPartCode() + "-" + instructForm.getArticleNo());
            if (stringHashMap != null) {
                itemColour = stringHashMap.get("itemColour");
            }
        }
        return itemColour;
    }
    private HashMap<String, HashMap<String, String>> getMap(List<CropInstructForm> instructFormList) {
        Map<String, List<CropInstructForm>> mapModleIdFormGroup = instructFormList.stream().collect(Collectors.groupingBy(CropInstructForm::getModelId));
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        for (Map.Entry<String, List<CropInstructForm>> entry : mapModleIdFormGroup.entrySet()) {
            List<String> partCodes = entry.getValue().stream().map(CropInstructForm::getPartCode).distinct().collect(Collectors.toList());
            //modelId + 布种列表
            modelIdPartCodeGroup.put(entry.getKey(), partCodes);
        }
        ModelBomQueryDto modelBomQueryDto = ModelBomQueryDto.builder()
                .modelIdList(instructFormList.stream().map(CropInstructForm::getModelId).distinct().toList())
                .articleNoList(instructFormList.stream().map(CropInstructForm::getArticleNo).distinct().toList())
                .modelBomInstructCondition(modelIdPartCodeGroup)
                .build();
        return productModelBomClient.queryModelBomInstructMap(modelBomQueryDto);
    }
    private Map<String, List<InstructBindDetailSerial>> getMap(List<CropInstructForm> instructFormList, Map<String, String> articleNoIndexPartCode) {
        List<String> cropInstructFormIdList = instructFormList
                .stream()
                .filter(f -> !f.getPartCode().equals(articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue())))
                .map(CropInstructForm::getId)
                .toList();
        Map<String, List<InstructBindDetailSerial>> instructBindDetailSerialGroup = new HashMap<>();

        if (CollUtil.isNotEmpty(cropInstructFormIdList) && !cropInstructFormIdList.isEmpty()) {
            InstructBindDetailSerialQueryDto serialQueryDto = InstructBindDetailSerialQueryDto.builder().instructFormIdList(cropInstructFormIdList).build();
            serialQueryDto.setSortColumn("+serialNumber");
            List<InstructBindDetailSerial> instructBindDetailSerials = instructBindDetailSerialBiz.queryList(serialQueryDto);
            if (CollUtil.isNotEmpty(instructBindDetailSerials)) {
                instructBindDetailSerialGroup = instructBindDetailSerials.stream().collect(Collectors.groupingBy(InstructBindDetailSerial::getInstructFormId));
            }
        }
        return instructBindDetailSerialGroup;
    }
    /**
     * 查询数据初始化,查询条件转换
     *
     * @param cropInstructFormQueryDto
     */
    private void queryInit(CropInstructFormQueryDto cropInstructFormQueryDto/*,InstructFormAllocationQueryDto formAllocationQueryDto*/) {
//        BeanUtil.copyProperties(cropInstructFormQueryDto,formAllocationQueryDto);
        // 条件查询，季度，阶段，品名
        //款式
        initModelParam(cropInstructFormQueryDto);
        //国家
        initCountryParam(cropInstructFormQueryDto);
        //唛架批次
        initBatchNoParam(cropInstructFormQueryDto);
        //班组
        initDeptParam(cropInstructFormQueryDto);
        cropInstructFormQueryDto.setSize(cropInstructFormQueryDto.getSize());
        cropInstructFormQueryDto.setIndex(cropInstructFormQueryDto.getIndex());
        if (cropInstructFormQueryDto.getTicketPrintStatus() != null && cropInstructFormQueryDto.getTicketPrintStatus().equals(TicketPrintStatus.UNPRINTED.getValue())) {
            cropInstructFormQueryDto.setSortColumn("+a.spreader_reality_end_time");
        }
        if (TicketPrintStatus.UNPRINTED.getValue().equals(cropInstructFormQueryDto.getTicketPrintStatus())) {
            cropInstructFormQueryDto.setTicketPrintStatus(null);
            cropInstructFormQueryDto.setTicketPrintStatusList(new ArrayList<>(Arrays.asList(TicketPrintStatus.UNPRINTED.getValue(), TicketPrintStatus.PARTIAL_PRINTING.getValue())));
        } else if (TicketPrintStatus.PARTIAL_PRINTING.getValue().equals(cropInstructFormQueryDto.getTicketPrintStatus())) {
            cropInstructFormQueryDto.setTicketPrintStatus(TicketPrintStatus.PRINT_ALL.getValue());
            cropInstructFormQueryDto.setSpreaderStatus(SpreaderStatus.PARTSPREADER.getValue());
        } else if (TicketPrintStatus.PRINT_ALL.getValue().equals(cropInstructFormQueryDto.getTicketPrintStatus())) {
            cropInstructFormQueryDto.setTicketPrintStatus(TicketPrintStatus.PRINT_ALL.getValue());
            cropInstructFormQueryDto.setSpreaderStatus(SpreaderStatus.ONSPREADER.getValue());
        }
        //未打菲、部分打菲优化
        //菲票打印中（未打菲/部分打菲）默认仅体现拉布实际完成时间24小时内的数据，其余数据若需要查询通过对应条件查询才能体现
        if (cropInstructFormQueryDto.getTicketPrintStatus() != null && (cropInstructFormQueryDto.getTicketPrintStatus().equals(TicketPrintStatus.UNPRINTED.getValue()) || cropInstructFormQueryDto.getTicketPrintStatus().equals(TicketPrintStatus.PARTIAL_PRINTING.getValue()))) {
            boolean allMatch = Stream.of(
                    StrUtil.isBlank(cropInstructFormQueryDto.getArticleNo()),
                    cropInstructFormQueryDto.getFlowingId() == null,
                    StrUtil.isBlank(cropInstructFormQueryDto.getCountry()),
                    StrUtil.isBlank(cropInstructFormQueryDto.getDeptId()),
                    StrUtil.isBlank(cropInstructFormQueryDto.getPartCode()),
                    StrUtil.isBlank(cropInstructFormQueryDto.getSpreaderId()),
                    StrUtil.isBlank(cropInstructFormQueryDto.getSizeOrderNum())
            ).allMatch(Boolean::booleanValue);
            if (allMatch) {
                cropInstructFormQueryDto.setSpreaderRealityEndTime(LocalDateTime.now());
            }
        }
    }
    private void initDeptParam(CropInstructFormQueryDto cropInstructFormQueryDto) {
        if (StrUtil.isNotBlank(cropInstructFormQueryDto.getDeptId())) {
            List<ClassMete> classMetes = classMeteBiz.queryList(ClassMeteQueryDto.builder().cropPlanIdList(cropInstructFormQueryDto.getProductCropPlanIdList()).eqDeptId(cropInstructFormQueryDto.getDeptId()).build());
            if (CollUtil.isEmpty(classMetes)) {
                throw new ServiceException("当前班组条件没数据");
            }
            cropInstructFormQueryDto.setProductCropPlanIdList(classMetes.stream().map(ClassMete::getCropPlanId).toList());
        }
    }
    private void initBatchNoParam(CropInstructFormQueryDto cropInstructFormQueryDto) {
        if (StrUtil.isNotBlank(cropInstructFormQueryDto.getBatchNo())) {
            List<String> cropPlanIdList = productCropPlanClient.queryPlanIdList(ProductCropPlanQueryDto.builder()
                    .modelIdList(cropInstructFormQueryDto.getModelIdList())
                    .country(cropInstructFormQueryDto.getCountry())
                    .batchNo(cropInstructFormQueryDto.getBatchNo()).build());
            if (CollUtil.isEmpty(cropPlanIdList)) {
                throw new ServiceException("当前订单批次查询不到工作令单、计划数据");
            }
            cropInstructFormQueryDto.setProductCropPlanIdList(cropPlanIdList);
        }
    }
    private void initCountryParam(CropInstructFormQueryDto cropInstructFormQueryDto) {
        if (StrUtil.isNotBlank(cropInstructFormQueryDto.getCountry())) {
            List<String> cropPlanIdList = productCropPlanClient.queryPlanIdByCountry(ProductCropPlanQueryDto.builder().country(cropInstructFormQueryDto.getCountry()).build());
            if (CollUtil.isEmpty(cropPlanIdList)) {
                throw new ServiceException("当前国家查询不到工作指令单、计划数据");
            }
            cropInstructFormQueryDto.setProductCropPlanIdList(cropPlanIdList);
        }
    }
    private void initModelParam(CropInstructFormQueryDto cropInstructFormQueryDto) {
        if (CommonStringUtils.isNotEmpty(cropInstructFormQueryDto.getQuarterDictionaryDetailCode())
                || CommonStringUtils.isNotEmpty(cropInstructFormQueryDto.getStageDictionaryDetailCode())
                || CommonStringUtils.isNotEmpty(cropInstructFormQueryDto.getStyleClassifyId())) {

            ModelQueryDto modelQueryDto = ModelQueryDto.builder()
                    .eqQuarterDictionaryDetailCode(cropInstructFormQueryDto.getQuarterDictionaryDetailCode())
                    .eqStageDictionaryDetailCode(cropInstructFormQueryDto.getStageDictionaryDetailCode())
                    .eqStyleClassifyId(cropInstructFormQueryDto.getStyleClassifyId())
                    .build();
            List<ModelViewDto> modelViewDtos = productModelClient.queryAllModelList(modelQueryDto);

            if (CollectionUtil.isEmpty(modelViewDtos)) {
                throw new ServiceException("当前季度、品名条件查询没款式数据");
            }
            List<String> modelIdList = modelViewDtos.stream().map(ModelViewDto::getId).toList();
            cropInstructFormQueryDto.setModelIdList(modelIdList);
        }
    }
    /**
     * 获取主身布种代码
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return productModelColourGroupClient.queryArticleNoIndexPartCode(queryDto);
    }
}
