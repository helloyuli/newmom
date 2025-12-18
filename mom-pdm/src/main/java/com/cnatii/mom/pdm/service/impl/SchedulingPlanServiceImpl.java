package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataStyleClassifyClient;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.enums.pdm.SamplingTaskProocessStatus;
import com.cnatii.mom.common.enums.pdm.SamplingTaskStatus;
import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanAddDto;
import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanItemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanItemViewDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.mapper.SchedulingPlanItemMapper;
import com.cnatii.mom.pdm.mapper.SchedulingPlanMapper;
import com.cnatii.mom.pdm.service.SchedulingPlanService;
import com.cnatii.mom.pdm.vo.input.SchedulingPlanPutVo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 排产计划主表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Service
@Slf4j
public class SchedulingPlanServiceImpl implements SchedulingPlanService {

    @Resource
    private SchedulingPlanBiz biz;

    @Resource
    private WorkTeamBiz workTeamBiz;

    @Resource
    private SchedulingPlanItemBiz schedulingPlanItemBiz;

    @Resource
    private DataStyleClassifyClient dataStyleClassifyClient;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private ModelSamplingTaskBiz taskBiz;

    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;

    @Resource
    private WorkTeamPersonBiz workTeamPersonBiz;

    @Resource
    private ProductModelColourGroupClient modelColourGroupClient;

    @Resource
    private SewingPickMaterialBiz sewingPickMaterialBiz;

    @Resource
    private ModelBarcodeBiz modelBarcodeBiz;

    @Resource
    private ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;

    @Resource
    private QuarterlyCapacityBiz quarterlyCapacityBiz;


    /**
     * 根据查询pdm排产计划
     *
     * @param querySchedulingPlanDto 查询dto
     * @return {@link List }<{@link SchedulingPlan }>
     */
    @Override
    public List<SchedulingPlanViewDto> querySchedulePlanList(SchedulingPlanQueryDto querySchedulingPlanDto) {
        WorkTeamQueryDto workTeamQueryDto = WorkTeamQueryDto.builder().idList(querySchedulingPlanDto.getWorkTeamIdList()).build();
        workTeamQueryDto.setSortColumn("+team_no");
        List<WorkTeam> workTeamList = workTeamBiz.queryList(workTeamQueryDto);
        if (CollUtil.isEmpty(workTeamList)) {
            return null;
        }

        List<String> workTeamIdList = workTeamList.stream().map(WorkTeam::getId).toList();

        // 查询生产计划主表
        List<SchedulingPlan> schedulingPlanList = biz.queryList(SchedulingPlanQueryDto.builder().workTeamIdList(workTeamIdList).build());
        // 转换
        List<SchedulingPlanViewDto> schedulingPlanViewDtoList = SchedulingPlanMapper.INSTANCE.entityList2ViewDtoList(schedulingPlanList);

        Map<String, List<SchedulingPlanItem>> schedulingPlanItemGroup = new HashMap<>();
        Map<String, SchedulingPlanViewDto> schedulingPlanMap = new HashMap<>();
        Map<String, DataStyleClassifyViewDto> styleClassifyViewDtoMap = new HashMap<>();
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        Map<String, List<ModelBarcode>> modelBarcodeMap = new HashMap<>();
        Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProocessMap = new HashMap<>();
        Map<String, List<WorkTeamPerson>> workTeamPersonGroup = new HashMap<>();
        Map<String, ModelSamplingTask> modelSamplingTaskMap = new HashMap<>();
        if (CollUtil.isNotEmpty(schedulingPlanList)) {
            schedulingPlanMap = schedulingPlanViewDtoList.stream().collect(Collectors
                    .toMap(SchedulingPlanViewDto::getWorkTeamId, Function.identity(), (existing, replacement) -> existing));
            // 查询明细表
            List<String> schedulingPlanIdList = schedulingPlanList.stream().map(SchedulingPlan::getId).distinct().toList();
            List<LocalDate> planLaunchDateList = querySchedulingPlanDto.getPlanLaunchDateList();
            SchedulingPlanItemQueryDto planItemQueryDto = SchedulingPlanItemQueryDto
                    .builder()
                    .schedulingPlanIdList(schedulingPlanIdList)
                    .samplingTaskId(querySchedulingPlanDto.getSamplingTaskId())
                    .quarterDictionaryDetailCodeList(querySchedulingPlanDto.getQuarterDictionaryDetailCodeList())
                    .stageDictionaryDetailCodeList(querySchedulingPlanDto.getStageDictionaryDetailCodeList())
                    .brandIdList(querySchedulingPlanDto.getBrandIdList())
                    .build();
            //按照 实际上线、计划上线时间
            timeFrame(planLaunchDateList, planItemQueryDto);

            // 交期不为空
            if (initDeliveryDateList(querySchedulingPlanDto, planItemQueryDto)) {
                return null;
            }
            List<SchedulingPlanItem> schedulingPlanItemList = schedulingPlanItemBiz.queryList(planItemQueryDto);
            dataQuery(schedulingPlanItemList, schedulingPlanItemGroup, styleClassifyViewDtoMap,
                    modelViewDtoMap, modelBarcodeMap, modelSamplingTaskProocessMap);
            if (CollUtil.isNotEmpty(schedulingPlanItemList)) {
                List<String> samplingTaskIdList = schedulingPlanItemList.stream().map(SchedulingPlanItem::getSamplingTaskId).distinct().toList();
                List<ModelSamplingTask> samplingTaskList = taskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(samplingTaskIdList).build());
                if (CollUtil.isNotEmpty(samplingTaskList)) {
                    modelSamplingTaskMap = taskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(samplingTaskIdList).build())
                            .stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));
                }
            }

        }
        // 查询班组人数
        List<WorkTeamPerson> workTeamPersonList = workTeamPersonBiz
                .queryList(WorkTeamPersonQueryDto.builder().workTeamIdList(workTeamIdList).build());
        if (CollUtil.isNotEmpty(workTeamPersonList)) {
            workTeamPersonGroup.putAll(workTeamPersonList.stream().collect(Collectors.groupingBy(WorkTeamPerson::getWorkTeamId)));
        }
        List<SchedulingPlanViewDto> result = new ArrayList<>();
        for (WorkTeam workTeam : workTeamList) {
            // 获取当前排产计划
            SchedulingPlanViewDto schedulingPlanViewDto = schedulingPlanMap.get(workTeam.getId());
            if (schedulingPlanViewDto != null) {
                List<SchedulingPlanItem> schedulingPlanItemList = schedulingPlanItemGroup.get(schedulingPlanViewDto.getId());
                if (CollUtil.isNotEmpty(schedulingPlanItemList)) {
                    List<SchedulingPlanItemViewDto> itemViewDtoList = SchedulingPlanItemMapper.INSTANCE.entityList2ViewDtoList(schedulingPlanItemList);
                    detailHandle(itemViewDtoList, modelViewDtoMap, styleClassifyViewDtoMap,
                            schedulingPlanViewDto, modelBarcodeMap, modelSamplingTaskProocessMap, modelSamplingTaskMap);
                }
            } else {
                // 创建新的视图对象并初始化基本信息
                schedulingPlanViewDto = new SchedulingPlanViewDto();
                schedulingPlanViewDto.setWorkTeamCode(workTeam.getTeamNo());
                schedulingPlanViewDto.setWorkTeamName(workTeam.getTeamName());
                schedulingPlanViewDto.setWorkTeamId(workTeam.getId());
            }
            List<WorkTeamPerson> teamPersonList = workTeamPersonGroup.get(workTeam.getId());
            if (CollUtil.isNotEmpty(teamPersonList)) {
                schedulingPlanViewDto.setPersonNum(teamPersonList.size());
                schedulingPlanViewDto.setLeader(teamPersonList.stream()
                        .filter(WorkTeamPerson::getLeaderFlag)
                        .map(WorkTeamPerson::getPersonName)
                        .collect(Collectors.joining(",")));
            }
            result.add(schedulingPlanViewDto);
        }
        return result;
    }

    private boolean initDeliveryDateList(SchedulingPlanQueryDto querySchedulingPlanDto, SchedulingPlanItemQueryDto planItemQueryDto) {
        if (CollUtil.isNotEmpty(querySchedulingPlanDto.getDeliveryDateList())) {
            ModelQueryDto modelQueryDto = ModelQueryDto.builder().build();
            modelQueryDto.setStartDeliveryDate(CollUtil.isNotEmpty(querySchedulingPlanDto.getDeliveryDateList())
                    ? querySchedulingPlanDto.getDeliveryDateList().get(0) : null);
            modelQueryDto.setEndDeliveryDate(CollUtil.isNotEmpty(querySchedulingPlanDto.getDeliveryDateList())
                    ? querySchedulingPlanDto.getDeliveryDateList().get(1) : null);

            List<ModelViewDto> modelViewDtoList = modelClient.queryList(modelQueryDto);
            if (CollUtil.isEmpty(modelViewDtoList)) {
                return true;
            }
            List<String> modelIdList = modelViewDtoList.stream().map(ModelViewDto::getId).toList();
            planItemQueryDto.setModelIdList(modelIdList);
        }
        return false;
    }


    /**
     * 处理排产计划明细列表初始化
     *
     * @param itemViewDtoList         排产明细列表
     * @param modelViewDtoMap         款式mao
     * @param styleClassifyViewDtoMap 品类map
     */
    private void detailHandle(List<SchedulingPlanItemViewDto> itemViewDtoList,
                              Map<String, ModelViewDto> modelViewDtoMap,
                              Map<String, DataStyleClassifyViewDto> styleClassifyViewDtoMap,
                              SchedulingPlanViewDto schedulingPlanViewDto,
                              Map<String, List<ModelBarcode>> modelBarcodeMap,
                              Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProocessMap,
                              Map<String, ModelSamplingTask> modelSamplingTaskMap) {
        if (CollUtil.isNotEmpty(itemViewDtoList)) {

            //明细排序(款有实际上线日期就拿实际上线日期去和其他款计划日期比较，如果其他款也有实际上线日期就那就都用实际上线日期，没有实际上线日期的就拿计划上线日期比较)
            try {
                //实际上线实际或者计划上线时间按理有一个必填的,这里抛个异常
                itemViewDtoList = itemViewDtoList.stream().map(m -> {
                    if (m.getRealityLaunchDate() != null){
                        m.setSortDate(m.getRealityLaunchDate());
                    }else if (m.getPlanLaunchDate() != null){
                        m.setSortDate(m.getPlanLaunchDate());
                    }
                    return m;
                }).sorted(Comparator.comparing(SchedulingPlanItemViewDto::getSortDate)).toList();
            } catch (Exception ignored) {
            }

            AtomicInteger totalSkuNum = new AtomicInteger();
            AtomicInteger planTotalNum = new AtomicInteger();
            itemViewDtoList.forEach(planItem -> {
                ModelViewDto viewDto = modelViewDtoMap.get(planItem.getModelId());
                if (viewDto != null) {
                    planItem.setDeliveryDate(viewDto.getDeliveryDate());
                    planItem.setModelCode(viewDto.getModelCode());
                    planItem.setBrandName(viewDto.getBrandName());
                    planItem.setQuarterDictionaryDetailName(viewDto.getQuarterDictionaryDetailName());
                    planItem.setStageDictionaryDetailName(viewDto.getStageDictionaryDetailName());
                }
                DataStyleClassifyViewDto classifyViewDto = styleClassifyViewDtoMap.get(planItem.getStyleClassifyId());
                if (classifyViewDto != null) {
                    planItem.setStyleClassifyName(classifyViewDto.getName());
                    planItem.setDailyProduction(classifyViewDto.getDailyProduction());
                }

                // 实际上线日期 = 缝制分配员工时间正序取第一个
                String key = planItem.getModelId() + "-" + planItem.getSamplingTaskId();
                if (modelBarcodeMap.containsKey(key)){
                    List<ModelBarcode> modelBarcodes = modelBarcodeMap.get(key);
                    ModelBarcode modelBarcode = modelBarcodes.stream().sorted(Comparator.comparing(ModelBarcode::getAllocateTime)).findFirst().get();
                    planItem.setRealityLaunchDate(LocalDate.from(modelBarcode.getAllocateTime()));
                }
                // 实际下线日期 = 打样任务流程节点 "缝制" 的实际结束完成时间
                if (modelSamplingTaskProocessMap.containsKey(key)){
                    List<ModelSamplingTaskProocess> modelSamplingTaskProcesses = modelSamplingTaskProocessMap.get(key);
                    List<ModelSamplingTaskProocess> samplingTaskProocessList = modelSamplingTaskProcesses.stream().filter(s -> "缝制".equals(s.getProcessName())).collect(Collectors.toList());
                    if (CollUtil.isNotEmpty(samplingTaskProocessList)){
                        ModelSamplingTaskProocess modelSamplingTaskProocess = samplingTaskProocessList.get(0);
                        if (modelSamplingTaskProocess.getActualFinishTime() != null){
                            planItem.setRealityOfflineDate(LocalDate.from(modelSamplingTaskProocess.getActualFinishTime()));
                        }
                    }
                }

                ModelSamplingTask modelSamplingTask = modelSamplingTaskMap.get(planItem.getSamplingTaskId());
                if (modelSamplingTask != null) {
                    if (SamplingTaskStatus.COMPLETE.getCode().equals(modelSamplingTask.getSamplingStatus())) {
                        planItem.setRowColorType(2);
                    }
                    if (SamplingTaskStatus.HAVE.getCode().equals(modelSamplingTask.getSamplingStatus())) {
                        planItem.setRowColorType(6);
                    }
                }

                totalSkuNum.addAndGet(planItem.getSkuNum());
                planTotalNum.addAndGet(planItem.getNumber());
            });
            schedulingPlanViewDto.setTotalSkuNum(totalSkuNum.get());
            schedulingPlanViewDto.setPlanTotalNum(planTotalNum.get());
            schedulingPlanViewDto.setPlanModelNum(itemViewDtoList.size());
            // 排序后在返回
            schedulingPlanViewDto.setSchedulingPlanItemList(itemViewDtoList.stream().sorted(Comparator.comparing(SchedulingPlanItemViewDto::getPlanLaunchDate)).toList());
        }
    }

    /**
     * 查询数据处理
     *
     * @param schedulingPlanItemList  排产计划明细列表
     * @param schedulingPlanItemGroup 排产计划明细map
     * @param styleClassifyViewDtoMap 品类map
     * @param modelViewDtoMap         款式map
     */
    private void dataQuery(List<SchedulingPlanItem> schedulingPlanItemList,
                           Map<String, List<SchedulingPlanItem>> schedulingPlanItemGroup,
                           Map<String, DataStyleClassifyViewDto> styleClassifyViewDtoMap,
                           Map<String, ModelViewDto> modelViewDtoMap,
                           Map<String, List<ModelBarcode>> modelBarcodeMap,
                           Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProocessMap
    ) {
        if (CollUtil.isNotEmpty(schedulingPlanItemList)) {
            schedulingPlanItemGroup.putAll(schedulingPlanItemList.stream().collect(Collectors.groupingBy(SchedulingPlanItem::getSchedulingPlanId)));
            getModelMap(schedulingPlanItemList, styleClassifyViewDtoMap, modelViewDtoMap,modelBarcodeMap,modelSamplingTaskProocessMap);
        }
    }

    /**
     * 获取款式map集合
     *
     * @param schedulingPlanItemList  排产明细列表
     * @param styleClassifyViewDtoMap 品类map
     * @param modelViewDtoMap         款式map
     */
    private void getModelMap(List<SchedulingPlanItem> schedulingPlanItemList,
                             Map<String, DataStyleClassifyViewDto> styleClassifyViewDtoMap,
                             Map<String, ModelViewDto> modelViewDtoMap,
                             Map<String, List<ModelBarcode>> modelBarcodeMap,
                             Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProocessMap) {
        // 提取打样任务主键和品类主键
        Set<String> styleClassifyIdSet = new HashSet<>();
        Set<String> modelIdSet = new HashSet<>();
        Set<String> samplingTaskIdSet = new HashSet<>();
        for (SchedulingPlanItem planItem : schedulingPlanItemList) {
            styleClassifyIdSet.add(planItem.getStyleClassifyId());
            modelIdSet.add(planItem.getModelId());
            samplingTaskIdSet.add(planItem.getSamplingTaskId());
        }

        // 查询
        List<String> styleClassifyIdList = new ArrayList<>(styleClassifyIdSet);
        List<String> modelIdList = new ArrayList<>(modelIdSet);
        List<String> samplingTaskIdList = new ArrayList<>(samplingTaskIdSet);
        List<DataStyleClassifyViewDto> styleClassifyViewDtoList = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto
                .builder().idList(styleClassifyIdList).build());
        List<ModelViewDto> modelViewDtoList = modelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isNotEmpty(styleClassifyViewDtoList)) {
            styleClassifyViewDtoMap.putAll(styleClassifyViewDtoList.stream().collect(Collectors
                    .toMap(DataStyleClassifyViewDto::getId, Function.identity())));
        }
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            modelViewDtoMap.putAll(modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity())));
        }

        // 获取打样任务款条码数据
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder()
                .modelIdList(modelIdList).sampleingTaskIdList(samplingTaskIdList).build());
        if (CollUtil.isNotEmpty(modelBarcodes)){
            modelBarcodeMap.putAll(modelBarcodes.stream().filter(s -> s.getAllocateTime() != null)
                    .collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getSampleingTaskId())));
        }

        // 获取打样任务已经完成流程节点配置
        List<ModelSamplingTaskProocess> modelSamplingTaskProcesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder()
                .modelIdList(modelIdList)
                .sampleingTaskIdList(samplingTaskIdList)
                .modelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode())
                .build());
        if (CollUtil.isNotEmpty(modelSamplingTaskProcesses)){
            modelSamplingTaskProocessMap.putAll(modelSamplingTaskProcesses.stream()
                    .collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getSampleingTaskId())));
        }


    }

    /**
     * 设置查询时间范围
     *
     * @param planLaunchDateList 时间范围
     * @param planItemQueryDto   查询dto
     */
    private void timeFrame(List<LocalDate> planLaunchDateList, SchedulingPlanItemQueryDto planItemQueryDto) {
        if (CollUtil.isNotEmpty(planLaunchDateList) && planLaunchDateList.size() == 2) {
            planItemQueryDto.setStartPlanLaunchDate(planLaunchDateList.get(0));
            planItemQueryDto.setEndPlanLaunchDate(planLaunchDateList.get(1));
        } else {
            // 获取当前时间
            LocalDate today = LocalDate.now();
            int currentDay = today.getDayOfWeek().getValue();
            int daysToNextMonday = (8 - currentDay) % 7;

            // 生成下周一到下周六
            LocalDate startPlanLaunchDate = today.plusDays(daysToNextMonday);
            LocalDate endPlanLaunchDate = startPlanLaunchDate.plusDays(5);
            planItemQueryDto.setStartPlanLaunchDate(startPlanLaunchDate);
            planItemQueryDto.setEndPlanLaunchDate(endPlanLaunchDate);
        }
    }


    /**
     * 保存排产计划明细
     *
     * @param addDto 新增dto
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean createSchedulePlan(SchedulingPlanAddDto addDto) {
        List<LocalDate> planLaunchDateList = addDto.getPlanLaunchDateList();

        if (CollUtil.isEmpty(planLaunchDateList)) {
            throw new ServiceException("请选择排产日期");
        }

        // 查询班组
        WorkTeam workTeam = workTeamBiz.queryById(addDto.getWorkTeamId());
        if (Optional.ofNullable(workTeam).isEmpty()) {
            throw new ServiceException("无班组信息");
        }

        // 查询打样任务
        ModelSamplingTask modelSamplingTask = taskBiz.queryById(addDto.getSamplingTaskId());
        if (Optional.ofNullable(modelSamplingTask).isEmpty()) {
            throw new ServiceException("无打样任务信息");
        }

        // 查询是否已经排产和领料
        checkSchedule(modelSamplingTask);

        // 查询基础数据品类
        ModelViewDto modelViewDto = modelClient.queryById(modelSamplingTask.getModelId());
        if (modelViewDto == null ) {
            throw new ServiceException("款式信息查询不到");
        }
        if ( modelViewDto.getDeliveryDate() == null){
            throw new ServiceException("该任务款式交期为空");
        }
        BigDecimal estimatedCapacity = getEstimatedCapacity(modelViewDto);


        int total = getTotal(modelViewDto.getModelId());

        // 查询班组对应人数
        int personTotal = getPersonTotal(workTeam.getId());

        List<ModelColourGroupViewDto> modelColourGroupViewDtos = modelColourGroupClient
                .queryList(ModelColourGroupQueryDto.builder().modelId(modelViewDto.getId()).build());
        int skuNum = CollUtil.isNotEmpty(modelColourGroupViewDtos) ? modelColourGroupViewDtos.size() : 0;

        // 查询排产计划主表
        SchedulingPlan schedulingPlan = getSchedulingPlan(addDto, workTeam);

        // 查询排产计划明细
        LocalDate planLaunchDate = getPlanLaunchDate(schedulingPlan.getId(), planLaunchDateList);
        // 计划日产量
        BigDecimal planDailyOutput = estimatedCapacity.multiply(BigDecimal.valueOf(personTotal)) ;
        // 计划天数
        int planDays = BigDecimal.valueOf(total).divide(planDailyOutput, 0, RoundingMode.UP).intValue();

        SchedulingPlanItemAddDto schedulingPlanItemAddDto = new SchedulingPlanItemAddDto();
        schedulingPlanItemAddDto.setSchedulingPlanId(schedulingPlan.getId());
        schedulingPlanItemAddDto.setSamplingTaskId(modelSamplingTask.getId());
        schedulingPlanItemAddDto.setModelId(modelViewDto.getModelId());
        schedulingPlanItemAddDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
        schedulingPlanItemAddDto.setStageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode());
        schedulingPlanItemAddDto.setBrandId(modelViewDto.getBrandId());
        schedulingPlanItemAddDto.setWorkTeamId(addDto.getWorkTeamId());
        schedulingPlanItemAddDto.setStyleClassifyId(modelViewDto.getStyleClassifyId());
        schedulingPlanItemAddDto.setSkuNum(skuNum);
        schedulingPlanItemAddDto.setNumber(total);
        schedulingPlanItemAddDto.setPlanLaunchDate(planLaunchDate);
        schedulingPlanItemAddDto.setPlanTargetNum(planDailyOutput);
        schedulingPlanItemAddDto.setPlanDays(planDays);
        schedulingPlanItemAddDto.setPlanOfflineDate(planLaunchDate.plusDays(planDays));

        Boolean add = schedulingPlanItemBiz.add(schedulingPlanItemAddDto);
        Boolean updateSchedule = updateSchedule(schedulingPlan, planLaunchDate);
        Boolean updateSamplingTask = taskBiz.update(ModelSamplingTaskModifyDto.builder().id(modelSamplingTask.getId()).schedulingStatus(Boolean.TRUE).build());
        return add && updateSchedule && updateSamplingTask;
    }

    /**
     *  获取品类信息
     *
     * @param modelViewDto 模型视图dto
     * @return {@link DataStyleClassifyViewDto }
     */
    private BigDecimal getEstimatedCapacity(ModelViewDto modelViewDto) {
        DataStyleClassifyViewDto classifyViewDto = dataStyleClassifyClient.queryById(modelViewDto.getStyleClassifyId());
        if (Optional.ofNullable(classifyViewDto).isEmpty()) {
            throw new ServiceException("查询不到品类数据");
        }
        String styleCategoryCode = classifyViewDto.getStyleCategoryCode();
        if (StrUtil.isBlank(styleCategoryCode)) {
//            throw new ServiceException("此款式对应的款式分类信息查询不到");
            throw new ServiceException("款式属性信息查不到");
        }

        QuarterlyCapacity quarterlyCapacity = quarterlyCapacityBiz.queryByModel(QuarterlyCapacityQueryDto.builder()
                .stageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode())
                .quarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode())
                .styleCategoryCode(styleCategoryCode).build());
        if (Optional.ofNullable(quarterlyCapacity).isEmpty() || quarterlyCapacity.getEstimatedCapacity() == null) {
            throw new ServiceException("季度产能查询不到数据");
        }
        return quarterlyCapacity.getEstimatedCapacity();
    }

    /**
     * @param schedulingPlan 计划排产主表信息
     * @param planLaunchDate 计划上线日期
     * @return {@link Boolean }
     */
    private Boolean updateSchedule(SchedulingPlan schedulingPlan, LocalDate planLaunchDate) {
        SchedulingPlanModifyDto planModifyDto = SchedulingPlanModifyDto
                .builder()
                .id(schedulingPlan.getId())
                .lastStatus(Boolean.TRUE)
                .plantRefreshTime(LocalDate.now())
                .build();
        LocalDate originalEndTime = schedulingPlan.getPlantEndTime();
        if (originalEndTime == null || originalEndTime.isBefore(planLaunchDate)) {
            planModifyDto.setPlantEndTime(planLaunchDate);
        }
        return biz.update(planModifyDto);
    }

    /**
     * 获取排产计划主表数据
     *
     * @param addDto   新增dto
     * @param workTeam 班组
     * @return {@link String }
     */
    private SchedulingPlan getSchedulingPlan(SchedulingPlanAddDto addDto, WorkTeam workTeam) {
        SchedulingPlan schedulingPlan = biz
                .queryByModel(SchedulingPlanQueryDto.builder().workTeamId(addDto.getWorkTeamId()).build());
        String schedulingPlanId;
        if (Optional.ofNullable(schedulingPlan).isEmpty()) {
            SchedulingPlanAddDto schedulingPlanAddDto = SchedulingPlanAddDto.builder()
                    .workTeamCode(workTeam.getTeamNo())
                    .workTeamName(workTeam.getTeamName())
                    .workTeamId(addDto.getWorkTeamId())
                    .plantStartTime(LocalDate.now())
                    .build();
            schedulingPlanId = biz.add(schedulingPlanAddDto);
            schedulingPlan = SchedulingPlanMapper.INSTANCE.addDto2Entity(schedulingPlanAddDto);
            schedulingPlan.setId(schedulingPlanId);
        }

        return schedulingPlan;
    }

    /**
     * 获取计划上线日期
     *
     * @param schedulingPlanId   计划主键
     * @param planLaunchDateList 计划启动日期列表
     * @return {@link LocalDate }
     */
    private LocalDate getPlanLaunchDate(String schedulingPlanId, List<LocalDate> planLaunchDateList) {
        SchedulingPlanItemQueryDto schedulingPlanItemQueryDto = SchedulingPlanItemQueryDto
                .builder()
                .schedulingPlanId(schedulingPlanId)
                .startPlanLaunchDate(planLaunchDateList.get(0))
                .endPlanLaunchDate(planLaunchDateList.get(1))
                .build();
        schedulingPlanItemQueryDto.setSortColumn("+create_time");
        List<SchedulingPlanItem> schedulingPlanItemList = schedulingPlanItemBiz.queryList(schedulingPlanItemQueryDto);
        LocalDate planLaunchDate = planLaunchDateList.get(0);
        if (CollUtil.isNotEmpty(schedulingPlanItemList)) {
            planLaunchDate = schedulingPlanItemList.get(schedulingPlanItemList.size() - 1).getPlanOfflineDate();
        }
        return planLaunchDate;
    }

    /**
     * 获取对应班组人员数量
     *
     * @param workTeamId 班组主键
     * @return int
     */
    private int getPersonTotal(String workTeamId) {
        List<WorkTeamPerson> workTeamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().workTeamId(workTeamId).build());
        if (CollUtil.isEmpty(workTeamPersonList)) {
            throw new ServiceException("该班组没有维护人数");
        }

        return workTeamPersonList.size();
    }

    /**
     * 获取开发数量
     *
     * @param modelId 款式主键
     * @return int
     */
    private int getTotal(String modelId) {
        List<ModelDetailSize> modelDetailSizeList = modelDetailSizeBiz
                .queryList(ModelDetailSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelDetailSizeList)) {
            throw new ServiceException("该款式未维护细码表数据");
        }
        return modelDetailSizeList.stream()
                .map(ModelDetailSize::getQuantity)
                .filter(Objects::nonNull)
                .mapToInt(Integer::intValue)
                .sum();
    }

    /**
     * 校验排产
     *
     * @param modelSamplingTask 模型打样任务
     */
    private void checkSchedule(ModelSamplingTask modelSamplingTask) {
        SchedulingPlanItemQueryDto planItemQueryDto = SchedulingPlanItemQueryDto
                .builder()
                .samplingTaskId(modelSamplingTask.getId())
                .build();
        SchedulingPlanItem schedulingPlanItem = schedulingPlanItemBiz.queryByModel(planItemQueryDto);
        if (Optional.ofNullable(schedulingPlanItem).isPresent()) {
            throw new ServiceException("该任务已经排产");
        }

        // 查询领料表
        SewingPickMaterial sewingPickMaterial = sewingPickMaterialBiz.queryByModel(SewingPickMaterialQueryDto
                .builder()
                .sampleingTaskId(modelSamplingTask.getId())
                .build());
        if (Optional.ofNullable(sewingPickMaterial).isPresent()) {
            throw new ServiceException("该任务已经缝制领料");
        }

    }

    /**
     * @param putSchedulingPlanVo 更新vo
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchDeleteDateList(SchedulingPlanPutVo putSchedulingPlanVo) {
        List<LocalDate> planLaunchDateList = putSchedulingPlanVo.getPlanLaunchDateList();
        if (CollUtil.isEmpty(planLaunchDateList) || planLaunchDateList.size() != 2) {
            throw new ServiceException("请选择要删除的日期");
        }

        // 查询主表信息
        List<SchedulingPlan> schedulingPlanList = biz.queryList(
                SchedulingPlanQueryDto.builder().workTeamIdList(putSchedulingPlanVo.getWorkTeamIdList()).build());
        if (CollUtil.isEmpty(schedulingPlanList)) {
            throw new ServiceException("无数据删除");
        }

        List<String> schedulingPlanIdList = schedulingPlanList.stream().map(SchedulingPlan::getId).distinct().toList();
        SchedulingPlanItemQueryDto planItemQueryDto = SchedulingPlanItemQueryDto.builder()
                .schedulingPlanIdList(schedulingPlanIdList).startPlanLaunchDate(planLaunchDateList.get(0))
                .endPlanLaunchDate(planLaunchDateList.get(1)).build();

        List<SchedulingPlanItem> schedulingPlanItemList = schedulingPlanItemBiz.queryList(planItemQueryDto);
        if (CollUtil.isEmpty(schedulingPlanItemList)) {
            throw new ServiceException("无数据删除");
        }

        List<String> taskIdList = schedulingPlanItemList.stream()
                .map(SchedulingPlanItem::getSamplingTaskId).distinct().toList();
        List<ModelSamplingTask> modelSamplingTasks = taskBiz.queryList(
                ModelSamplingTaskQueryDto.builder().idList(taskIdList).build());
        if (CollUtil.isEmpty(modelSamplingTasks)) {
            // 如果没有相关任务，直接删除排产明细
            return schedulingPlanItemBiz.removeBatchByIds(schedulingPlanItemList);
        }

        List<ModelSamplingTask> tasksToUpdate = modelSamplingTasks.stream()
                .filter(ModelSamplingTask::getSchedulingStatus)
                .peek(task -> task.setSchedulingStatus(Boolean.FALSE)).toList();

        // 筛选出可以删除的任务ID
        List<String> deletableTaskIds = modelSamplingTasks.stream()
                .filter(task -> !SamplingTaskStatus.HAVE.getCode().equals(task.getSamplingStatus()) &&
                        !SamplingTaskStatus.COMPLETE.getCode().equals(task.getSamplingStatus()))
                .map(ModelSamplingTask::getId)
                .toList();

        // 批量更新打样任务状态
        if (CollUtil.isNotEmpty(tasksToUpdate)) {
            taskBiz.updateBatchById(tasksToUpdate);
        }

        // 筛选需要删除的排产明细
        List<SchedulingPlanItem> deletePlanItemList = schedulingPlanItemList.stream()
                .filter(item -> deletableTaskIds.contains(item.getSamplingTaskId())).toList();

        if (CollUtil.isEmpty(deletePlanItemList)) {
            throw new ServiceException("无数据删除, 说明对应的打样任务都已上线");
        }

        return schedulingPlanItemBiz.removeBatchByIds(deletePlanItemList);
    }

    /**
     * 根据条件导出pdm排产计划
     *
     * @param querySchedulingPlanDto 查询dto
     * @param response               回答
     */
    @Override
    public void exportSchedule(SchedulingPlanQueryDto querySchedulingPlanDto, HttpServletResponse response) {
        List<LocalDate> planLaunchDateList = querySchedulingPlanDto.getPlanLaunchDateList();
        if (CollUtil.isEmpty(planLaunchDateList) || planLaunchDateList.size() != 2) {
            throw new ServiceException("请选择日期");
        }

        // 查询组别
        List<WorkTeam> workTeamList = workTeamBiz.queryList(WorkTeamQueryDto.builder().idList(querySchedulingPlanDto.getWorkTeamIdList()).build());
        if (CollUtil.isEmpty(workTeamList)) {
            throw new ServiceException("组别查询为空");
        }
        List<String> workTeamIdList = workTeamList.stream().map(WorkTeam::getId).distinct().toList();
        Map<String, String> workTeamMap = workTeamList.stream().collect(Collectors.toMap(WorkTeam::getId, WorkTeam::getTeamName));

        //查询班组人数
        Map<String, Map<String, Object>> workTeamPersonMap = getWorkTeamPersonMap(workTeamIdList);
        // 查询主表
        List<SchedulingPlan> schedulingPlans = biz.queryList(SchedulingPlanQueryDto.builder().workTeamIdList(workTeamIdList).build());
        if (CollUtil.isEmpty(schedulingPlans)) {
            throw new ServiceException("无数据导出");
        }

        SchedulingPlanItemQueryDto queryDto = SchedulingPlanItemQueryDto
                .builder()
                .samplingTaskId(querySchedulingPlanDto.getSamplingTaskId())
                .schedulingPlanIdList(schedulingPlans.stream().map(SchedulingPlan::getId).distinct().toList())
                .startPlanLaunchDate(planLaunchDateList.get(0))
                .endPlanLaunchDate(planLaunchDateList.get(1))
                .build();
        List<SchedulingPlanItem> schedulingPlanItemList = schedulingPlanItemBiz.queryList(queryDto);
        if (CollUtil.isEmpty(schedulingPlanItemList)) {
            throw new ServiceException("查询不到排产明细数据");
        }

        // 提取必要ID
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        Map<String, DataStyleClassifyViewDto> styleClassifyViewDtoMap = new HashMap<>();
        Map<String, List<ModelBarcode>> modelBarcodeMap = new HashMap<>();
        Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProocessMap = new HashMap<>();
        getModelMap(schedulingPlanItemList, styleClassifyViewDtoMap, modelViewDtoMap,modelBarcodeMap,modelSamplingTaskProocessMap);


        // 获取表头
        List<ExcelExportEntity> headList = new ArrayList<>();
        getHeader(headList);

        List<Map<String, Object>> dataList = new ArrayList<>();
        for (SchedulingPlanItem schedulingPlanItem : schedulingPlanItemList) {
            Map<String, Object> map = new HashMap<>();
            map.put("workTeamName", workTeamMap.getOrDefault(schedulingPlanItem.getWorkTeamId(), ""));
            Map<String, Object> psonMap = workTeamPersonMap.get(schedulingPlanItem.getWorkTeamId());
            map.put("leader", psonMap.getOrDefault("leader", ""));
            map.put("personNum", psonMap.getOrDefault("count", ""));
            map.put("skuNum", schedulingPlanItem.getSkuNum());
            map.put("number", schedulingPlanItem.getNumber());
            map.put("planTargetNum", schedulingPlanItem.getPlanTargetNum());
            map.put("planDays", schedulingPlanItem.getPlanDays());
            map.put("planLaunchDate", schedulingPlanItem.getPlanLaunchDate());
            map.put("planOfflineDate", schedulingPlanItem.getPlanOfflineDate());
            map.put("realityLaunchDate", schedulingPlanItem.getRealityLaunchDate());
            map.put("realityOfflineDate", schedulingPlanItem.getRealityOfflineDate());

            ModelViewDto modelViewDto = modelViewDtoMap.get(schedulingPlanItem.getModelId());
            if (modelViewDto != null) {
                map.put("modelCode", modelViewDto.getModelCode());
                map.put("brandName", modelViewDto.getBrandName());
                map.put("stageDictionaryDetailName", modelViewDto.getStageDictionaryDetailName());
                map.put("quarterDictionaryDetailName", modelViewDto.getQuarterDictionaryDetailName());
                map.put("deliveryDate", modelViewDto.getDeliveryDate());
            }

            DataStyleClassifyViewDto dataStyleClassifyViewDto = styleClassifyViewDtoMap.get(schedulingPlanItem.getStyleClassifyId());
            if (dataStyleClassifyViewDto != null) {
                map.put("styleClassifyName", dataStyleClassifyViewDto.getName());
                map.put("dailyProduction", dataStyleClassifyViewDto.getDailyProduction());
            }
            dataList.add(map);
        }

        //导出数据
        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, dataList);
            // 设置响应头
            String fileName = "pdm计划导出" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }


    }

    /**
     * 获取班组人数Map
     *
     * @param workTeamIdList 班组主键列表
     * @return {@link Map }<{@link String }, {@link Map }<{@link String }, {@link Object }>>
     */
    private Map<String, Map<String, Object>> getWorkTeamPersonMap(List<String> workTeamIdList) {
        List<WorkTeamPerson> workTeamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().workTeamIdList(workTeamIdList).build());
        Map<String, Map<String, Object>> workTeamPersonMap = new HashMap<>();
        if (CollUtil.isNotEmpty(workTeamPersonList)) {
            workTeamPersonMap = workTeamPersonList.stream().collect(Collectors.groupingBy(WorkTeamPerson::getWorkTeamId, Collectors.collectingAndThen(
                    Collectors.toList(),
                    members -> {
                        // 组长
                        String leader = members
                                .stream()
                                .filter(WorkTeamPerson::getLeaderFlag)
                                .map(WorkTeamPerson::getPersonName)
                                .collect(Collectors.joining(","));

                        //  统计人数
                        int count = members.size();
                        return Map.of("leader", leader, "count", count);
                    }
            )));
        }
        return workTeamPersonMap;
    }

    /**
     * 封装表头
     *
     * @param headList 表头列表
     */
    private void getHeader(List<ExcelExportEntity> headList) {
        ExcelExportEntity excelExportEntity = new ExcelExportEntity("班组", "workTeamName");
        excelExportEntity.setMergeVertical(true);
        headList.add(excelExportEntity);
        excelExportEntity = new ExcelExportEntity("组长", "leader");
        excelExportEntity.setMergeVertical(true);
        headList.add(excelExportEntity);
        excelExportEntity = new ExcelExportEntity("人数", "personNum");
        excelExportEntity.setMergeVertical(true);
        headList.add(excelExportEntity);
        headList.add(new ExcelExportEntity("品牌", "brandName"));
        headList.add(new ExcelExportEntity("阶段", "stageDictionaryDetailName"));
        headList.add(new ExcelExportEntity("季度", "quarterDictionaryDetailName"));
        headList.add(new ExcelExportEntity("款号", "modelCode"));
        headList.add(new ExcelExportEntity("SKU", "skuNum"));
        headList.add(new ExcelExportEntity("总数", "number"));
        headList.add(new ExcelExportEntity("人均产能", "dailyProduction"));
        headList.add(new ExcelExportEntity("计划目标产量", "planTargetNum"));
        headList.add(new ExcelExportEntity("计划天数", "planDays"));
        headList.add(new ExcelExportEntity("计划上线日期", "planLaunchDate"));
        headList.add(new ExcelExportEntity("计划下线日期", "planOfflineDate"));
        headList.add(new ExcelExportEntity("交期", "deliveryDate"));
        headList.add(new ExcelExportEntity("实际上线日期", "realityLaunchDate"));
        headList.add(new ExcelExportEntity("实际下线日期", "realityOfflineDate"));
    }
}
