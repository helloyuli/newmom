package com.cnatii.mom.product.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.MaterialType;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.pdm.DevelopOrderStatus;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.client.*;
import com.cnatii.mom.common.pdm.dto.add.*;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.*;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfPrintViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.PreJobMapper;
import com.cnatii.mom.product.mapper.PrePlanConfPrintMapper;
import com.cnatii.mom.product.mapper.TableUpdateColumnLogMapper;
import com.cnatii.mom.product.service.PreJobService;
import com.cnatii.mom.product.service.PrePlanInspectService;
import com.cnatii.mom.product.service.TableUpdateColumnLogService;
import com.cnatii.mom.product.vo.output.TableUpdateColumnLogGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 产前任务 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Service
public class PreJobServiceImpl implements PreJobService {

    @Resource
    private PreJobBiz preJobBiz;

    @Resource
    private PrePlanConfPrintBiz prePlanConfPrintBiz;

    @Resource
    private PrePlanReportRecordBiz prePlanReportRecordBiz;

    @Resource
    private PrePlanSizeBiz prePlanSizeBiz;

    @Resource
    private PrePlanInspectBiz prePlanInspectBiz;

    @Resource
    private PreProductionSampleBiz preProductionSampleBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private PreSampleMaterialManagementBiz preSampleMaterialManagementBiz;

    @Resource
    private ModelBomBiz modelBomBiz;

    @Resource
    private ModelBomItemBiz modelBomItemBiz;

    @Resource
    private PdmModelSamplingTaskClient pdmModelSamplingTaskClient;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private ModelSizeBiz modelSizeBiz;
    @Resource
    private PdmModelSizeGroupClient pdmModelSizeGroupClient;
    @Resource
    private PdmModelSizeGroupDetailClient pdmModelSizeGroupDetailClient;
    @Resource
    private PdmModelPrintEmbroideryClient pdmModelPrintEmbroideryClient;
    @Resource
    private PdmModelPlushFillingClient pdmModelPlushFillingClient;
    @Resource
    private PdmModelPlushFillingDetailClient pdmModelPlushFillingDetailClient;
    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private SeamingReportClient seamingReportClient;

    @Resource
    private PrePlanInspectService prePlanInspectService;

    @Resource
    private TableUpdateColumnLogBiz tableUpdateColumnLogBiz;

    @Resource
    private TableUpdateColumnLogService tableUpdateColumnLogService;

    /**
     * 分页查询产前任务
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link PreJobViewDto }>
     */
    @Override
    public PageInfo<PreJobViewDto> queryPage(PreJobQueryDto queryDto) {

        PageInfo<PreJobViewDto> pageInfo = preJobBiz.queryPreJobPage(queryDto);
        if (pageInfo != null) {
            initListResult(pageInfo.getList());
        }
        return pageInfo;
    }

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link PreJobViewDto }
     */
    @Override
    public PreJobViewDto queryById(String id) {
        PreJob preJob = preJobBiz.queryById(id);
        PreJobViewDto preJobViewDto = PreJobMapper.INSTANCE.entity2ViewDto(preJob);
        initVoResult(preJobViewDto);
        return preJobViewDto;
    }

    @Override
    public PageInfo<PreJobViewDto> taQueryPage(PreJobQueryDto queryPreJobDto) {

        // 1.查询
        PageInfo<PreJobViewDto> pageInfo = preJobBiz.queryPreJobPage(queryPreJobDto);
        if (pageInfo == null){
            return null;
        }

        // 2.封装返回数据
        encapsulateReturnData(pageInfo);
        return pageInfo;
    }

    /**
     * 封装返回数据
     * @param pageInfo 查询结果
     */
    private void encapsulateReturnData(PageInfo<PreJobViewDto> pageInfo) {

        List<String> preJobIdList = pageInfo.getList().stream().map(PreJobViewDto::getId).toList();
        // 1.查询产前会任务尺码数据
        List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder()
                .preJobIdList(preJobIdList)
                .build());
        Map<String, List<PrePlanSize>> prePlanSizeMap = CollUtil.isEmpty(prePlanSizes) ? new HashMap<>() :
                prePlanSizes.stream().collect(Collectors.groupingBy(PrePlanSize::getPreJobId));

        // 2.查询产前会尺码报工记录表
        List<PrePlanReportRecord> prePlanReportRecords = prePlanReportRecordBiz.queryList(PrePlanReportRecordQueryDto.builder()
                .jobIdList(preJobIdList)
                .build());
        Map<String, Integer> prePlanReportRecordMap = CollUtil.isEmpty(prePlanReportRecords) ? new HashMap<>() :
                prePlanReportRecords.stream().collect(Collectors.groupingBy(PrePlanReportRecord::getJobId, Collectors.summingInt(PrePlanReportRecord::getReorptCount)));

        //查询产前任务报工记录表
        HashMap<String, Integer> preJobIdAndReportMap = seamingReportClient.querySeamingPreJonReport(SeamingReportQueryDto.builder().preJobIdList(preJobIdList).build());



        // 3.查询产前品检表
        List<PrePlanInspect> prePlanInspects = prePlanInspectBiz.queryList(PrePlanInspectQueryDto.builder()
                .preJobIdList(preJobIdList)
                .build());
        Map<String, List<PrePlanInspect>> prePlanInspectMap = CollUtil.isEmpty(prePlanInspects) ? new HashMap<>() :
                prePlanInspects.stream().collect(Collectors.groupingBy(PrePlanInspect::getPreJobId));


        // 4.封装数据返回
        for (PreJobViewDto preJobViewDto : pageInfo.getList()) {
            preJobViewDto.setTaskTypeName(TaskTypeEnum.getNameByCode(preJobViewDto.getTaskType()));
            preJobViewDto.setUrgentOrderStatusName(preJobViewDto.getUrgentOrderStatus() ? "急单" : "正常");
            preJobViewDto.setConfirmStatusName(preJobViewDto.getConfirmStatus() ? "已确认" : "未确认");

            // 产前任务尺码数据处理
            setTaskSize(preJobViewDto, prePlanSizeMap);

            // 完成数/完成进度
            if (preJobViewDto.getTaskType() != null && preJobViewDto.getTaskType().equals(TaskTypeEnum.FY.getCode())){
                preJobViewDto.setSumFinishJobCount(preJobIdAndReportMap.getOrDefault(preJobViewDto.getId(), 0));
            }else if(prePlanReportRecordMap.containsKey(preJobViewDto.getId())){
                preJobViewDto.setSumFinishJobCount(prePlanReportRecordMap.getOrDefault(preJobViewDto.getId(), 0));
            }
//            preJobViewDto.setSumFinishJobCount(0);
//            if (prePlanReportRecordMap.containsKey(preJobViewDto.getId())){
//                Integer reportCount = prePlanReportRecordMap.get(preJobViewDto.getId())
//                        .stream().map(PrePlanReportRecord::getReorptCount).reduce(Integer::sum).orElse(0);
//                preJobViewDto.setSumFinishJobCount(reportCount);
//            }

            // 质检结果
            if (prePlanInspectMap.containsKey(preJobViewDto.getId())){
                PrePlanInspect prePlanInspect = prePlanInspectMap.get(preJobViewDto.getId()).get(0);
                preJobViewDto.setInspectionResult(PrePlanInspectType.getNameByCode(prePlanInspect.getInternalInspecResult()));
            }
            // 按钮状态
            setBtnsStatus(preJobViewDto);
            preJobViewDto.setStatusName(PreJobStatus.getNameByCode(preJobViewDto.getStatus()));
        }
    }

    /**
     * 按钮状态
     * @param preJobViewDto
     */
    private static void setBtnsStatus(PreJobViewDto preJobViewDto) {
        if (preJobViewDto.getConfirmStatus()){
            preJobViewDto.setBtnsStatus(preJobViewDto.getUrgentOrderStatus() ? 2 : 3);
        }else {
            preJobViewDto.setBtnsStatus(preJobViewDto.getUrgentOrderStatus() ? 0 : 1);
        }
        if (PreJobStatus.COMPLETED.getCode().equals(preJobViewDto.getStatus())){
            preJobViewDto.setBtnsStatus(4);
        }
    }

    /**
     * 产前任务尺码数据处理
     * @param preJobViewDto
     * @param prePlanSizeMap
     */
    private static void setTaskSize(PreJobViewDto preJobViewDto, Map<String, List<PrePlanSize>> prePlanSizeMap) {
        if (prePlanSizeMap.containsKey(preJobViewDto.getId())){

            // 产前尺码回显
            List<PrePlanSize> prePlanSizeList = prePlanSizeMap.get(preJobViewDto.getId());

            prePlanSizeList = prePlanSizeList.stream()
                    .peek(prePlanSize -> prePlanSize.setSort(prePlanSize.getSort() != null ? prePlanSize.getSort() : 0))
                    .sorted(Comparator.comparingInt(PrePlanSize::getSort)).toList();

            List<Map<String, Object>> siezNumberMapList = new ArrayList<>();
            for (PrePlanSize prePlanSize : prePlanSizeList) {
                Map<String, Object> sizeMap = new HashMap<>();
                sizeMap.put("measure", prePlanSize.getMeasure());
                sizeMap.put("quantity", prePlanSize.getSumNum());
                siezNumberMapList.add(sizeMap);
            }
            preJobViewDto.setTaskSizeNumberMapList(siezNumberMapList);

            String taskSizeNumbers = prePlanSizeList
                    .stream()
                    .map(prePlanSize -> prePlanSize.getMeasure() + "-" + prePlanSize.getSumNum())
                    .collect(Collectors.joining(","));
            preJobViewDto.setTaskSizeNumbers(taskSizeNumbers);
            preJobViewDto.setSumJobCount(prePlanSizeMap.get(preJobViewDto.getId()).stream().map(PrePlanSize::getSumNum).reduce(Integer::sum).orElse(0));
        }
    }

    /**
     * 产前任务确认(同安)
     * @param preJobModifyDto 产前任务确认提交dto
     * @return
     */
    @Override
    public Boolean taPreTaskConfirmation(PreJobModifyDto preJobModifyDto) {

        // 单个任务确认
        if (StrUtil.isNotBlank(preJobModifyDto.getId())){
            preJobModifyDto.setIdList(List.of(preJobModifyDto.getId()));
        }
        // 1.参数校验
        if (CollUtil.isEmpty(preJobModifyDto.getIdList())){
            throw new ServiceException("参数有误 请联系管理员");
        }
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().idList(preJobModifyDto.getIdList()).build());
        if (CollUtil.isEmpty(preJobs)){
            throw new ServiceException("产前任务不存在");
        }
        List<String> jobNoList = preJobs.stream().filter(PreJob::getConfirmStatus).map(PreJob::getJobNo).distinct().toList();
        if (CollUtil.isNotEmpty(jobNoList)){
            throw new ServiceException("任务号：" + jobNoList + " 已确认 不能重复确认");
        }

        List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelIdList(preJobs.stream().map(PreJob::getModelId).toList()).build());
        // 获取BOM明细数据
        Map<String, List<ModelBomItem>> modelBomItemMap = getModelBomItemMap(preJobs);

        List<PreSampleMaterialManagementAddDto> addPreSampleMaterialManagementDtoList = new ArrayList<>();
        List<PreProductionSampleAddDto> preProductionSampleAddDtos = new ArrayList<>();
        Map<String, List<ModelBomItem>> finalModelBomItemMap = modelBomItemMap;
        List<String> syncTaskPreJobIdList = new ArrayList<>();
        List<PreJob> syncPreJobList = new ArrayList<>();
        List<TableUpdateColumnLogAddDto> columnLogAddDtos = new ArrayList<>();
        preJobs.forEach(preJob -> {

            //确认记录
            TableUpdateColumnLogAddDto columnLogAddDto = TableUpdateColumnLogAddDto.builder()
                    .businessId(preJob.getId())
                    .businessTable("PreJob")
                    .updateColumn("confirmStatus")
                    .updateBefore("未确认")
                    .updateAfter("已确认")
                    .build();
            columnLogAddDtos.add(columnLogAddDto);

            preJob.setConfirmStatus(Boolean.TRUE);
            preJob.setStatus(PreJobStatus.IN_PROGRESS.getCode());
            if (TaskTypeEnum.CCY.getCode().equals(preJob.getTaskType())){
                columnLogAddDto.setUpdateColumnName(TaskTypeEnum.CCY.getName() + "确认");

                // 产前样确认生成产前样技术表
                for (TaskNodeEnum value : TaskNodeEnum.values()) {
                    preProductionSampleAddDtos.add(PreProductionSampleAddDto.builder()
                            .tenantId(preJob.getTenantId())
                            .preJobId(preJob.getId())
                            .modelId(preJob.getModelId())
                            .articleNo(preJob.getArticleNo())
                            .taskStatus(TaskStatusEnum.TO_BE_ASSIGNED.getCode())
                            .tsakNode(value.getCode())
                            .build());
                }
            }else if (TaskTypeEnum.FY.getCode().equals(preJob.getTaskType())){
                columnLogAddDto.setUpdateColumnName(TaskTypeEnum.FY.getName() + "确认");

                // 1.封样确认后推送至开发订单，生成开发订单，开发订单阶段=封样，交期=需求日期；产前样不需要推送 同时按照开发订单的逻辑在其他页面生成对应数据；
                syncTaskPreJobIdList.add(preJob.getId());
                syncPreJobList.add(preJob);
                // 2.封样物料管理数据同时生成
                addPreSampleMaterialManagement(preJob, finalModelBomItemMap, modelBoms, addPreSampleMaterialManagementDtoList);
                //确认封样，生成开发订单更改状态
//                preJob.setStatus(PreJobStatus.IN_PROGRESS.getCode());

            }
        });

        //封样确认后推送至开发订单
        if (CollUtil.isNotEmpty(syncTaskPreJobIdList)){
            //校验是否有封样任务款式并新增
//            List<ModelSamplingTaskAddDto> samplingTaskAddDtos = handlePreJobSealedCheckAddModel(syncPreJobList);

//            List<ModelSamplingTaskAddDto> samplingTaskAddDtos = new ArrayList<>();
            List<ModelSamplingTaskAddDto> taskAddDtos = syncPreJobList.stream().map(m -> ModelSamplingTaskAddDto.builder()
                    .preJobId(m.getId())
                    .modelId(m.getModelId())
                    .build()).toList();
//            samplingTaskAddDtos.addAll(taskAddDtos);

            pdmModelSamplingTaskClient.preJobConfirmSyncTaskBatchAdd(taskAddDtos);
            //产前封样任务确认新增产前品检
            prePlanInspectService.taBatchAdd(PrePlanInspectAddDto.builder().preJobIdList(syncTaskPreJobIdList).build());
        }
        // 2.数据保存
        if (CollUtil.isNotEmpty(addPreSampleMaterialManagementDtoList)) {
            preSampleMaterialManagementBiz.batchAdd(addPreSampleMaterialManagementDtoList);
        }
        if (CollUtil.isNotEmpty(preProductionSampleAddDtos)){
            preProductionSampleBiz.batchAdd(preProductionSampleAddDtos);
        }
        if (CollUtil.isNotEmpty(preJobs)){
            preJobBiz.updateBatchById(preJobs);
        }
        //修改产前任务确认记录
        tableUpdateColumnLogBiz.batchAdd(columnLogAddDtos);

        return Boolean.TRUE;
    }

    /**
     * 校验是否有封样任务款式并新增
     * @param syncPreJobList
     * @return
     */
    private List<ModelSamplingTaskAddDto> handlePreJobSealedCheckAddModel(List<PreJob> syncPreJobList) {

        List<ModelSamplingTaskAddDto> samplingTaskAddDtos = new ArrayList<>();

        //查询基础数据字典
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).eqDictName("封样").build());
        if (CollUtil.isEmpty(dataDictionaryDetailViewDtos)){
            throw new ServiceException("封样阶段,基础数据字典不存在");
        }
        DataDictionaryDetailViewDto detailViewDto = dataDictionaryDetailViewDtos.get(0);

        //todo 查询封样数据
        //查询产前任务对应的款式(款 + 品牌 + 季度 + 品类 + (封样阶段)) 查询是否有，
        // 如没有则插入 （ 有则更新）
        Map<String, List<PreJob>> modelIdGroup = syncPreJobList.stream().collect(Collectors.groupingBy(PreJob::getModelId, Collectors.toList()));
        modelIdGroup.forEach((modelId,list) -> {
            PreJob preJob = list.get(0);
            Model model = modelBiz.queryByModel(ModelQueryDto.builder()
                    .modelCode(preJob.getModelCode())
                    .styleClassifyId(preJob.getStyleClassifyId())
                    .brandId(preJob.getBrandId())
                    .quarterDictionaryDetailCode(preJob.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailCode(detailViewDto.getDictCode())
                    .stageDictionaryDetailName(detailViewDto.getDictName())
                    .build());


            if (Objects.isNull(model)){

                //新增封样阶段的款式
                Model preModel = modelBiz.queryById(preJob.getModelId());
                //查询货号
                List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(preModel.getId()).build());
                //查询bom
                List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(preModel.getId()).build());
                //查询bomitem
                List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(preModel.getId()).build());
                //查询尺码
                List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelId(preModel.getId()).build());


                //查询款式尺寸表
                List<ModelSizeGroupViewDto> sizeGroupViewDtos = pdmModelSizeGroupClient.queryList(ModelSizeGroupQueryDto.builder().modelId(preModel.getId()).build());
                List<ModelSizeGroupDetailViewDto> modelSizeGroupDetailViewDtos = pdmModelSizeGroupDetailClient.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(preModel.getId()).build());
                //查询款式印绣花表
                List<ModelPrintEmbroideryViewDto> printEmbroideryViewDtos = pdmModelPrintEmbroideryClient.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(preModel.getId()).build());
                //查询款式充绒表
                List<ModelPlushFillingViewDto> modelPlushFillingViewDtos = pdmModelPlushFillingClient.queryList(ModelPlushFillingQueryDto.builder().modelId(preModel.getId()).build());
                List<ModelPlushFillingDetailViewDto> modelPlushFillingDetailViewDtos = pdmModelPlushFillingDetailClient.queryList(ModelPlushFillingDetailQueryDto.builder().modelId(preModel.getId()).build());


                Model newModel = BeanUtil.copyProperties(preModel, Model.class);
                //将大货阶段的款式，全部同步一份为封样阶段的数据
                newModel.setId(IdUtil.getSnowflakeNextIdStr());
                newModel.setDeliveryDate(preJob.getRequiredDate());
                newModel.setStageDictionaryDetailCode(detailViewDto.getDictCode());
                newModel.setStageDictionaryDetailName(detailViewDto.getDictName());
                modelBiz.save(newModel);

                //色域新增
                if (CollUtil.isNotEmpty(modelColourGroups)){
                    List<ModelColourGroup> newModelColourGroups = BeanUtil.copyToList(modelColourGroups, ModelColourGroup.class);
                    newModelColourGroups.forEach(f ->{
                        f.setId(IdUtil.getSnowflakeNextIdStr());
                        f.setModelId(newModel.getId());
                    });
                    modelColourGroupBiz.saveBatch(newModelColourGroups);

                    Map<String, ModelColourGroup> modelColourGroupMap = newModelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, Function.identity(), (k1, k2) -> k2));
                    //bom信息
                    if (CollUtil.isNotEmpty(modelBomList) && CollUtil.isNotEmpty(modelBomItems)){
                        List<ModelBom> newModelBoms = BeanUtil.copyToList(modelBomList, ModelBom.class);
                        List<ModelBomItem> newModelBomItems = BeanUtil.copyToList(modelBomItems, ModelBomItem.class);
                        Map<String, List<ModelBomItem>> bomIdGroup = newModelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));

                        //bom信息、bomitem信息处理
                        List<ModelBomItem> bomItemArrayList = new ArrayList<>(newModelBomItems.size());
                        newModelBoms.forEach(bom ->{
                            List<ModelBomItem> bomItems = bomIdGroup.get(bom.getId());
                            String articleNo = StrUtil.isNotBlank(bom.getColourArticleNo()) ? bom.getColourArticleNo() : bomItems.get(0).getColourArticleNo();

                            ModelColourGroup modelColourGroup = modelColourGroupMap.get(articleNo);

                            bom.setId(IdUtil.getSnowflakeNextIdStr());
                            bom.setModelId(newModel.getId());
                            bom.setColourArticleNo(modelColourGroup.getColourArticleNo());
                            bom.setModelColourGroupId(modelColourGroup.getId());

                            bomItems.forEach(bomItem -> {
                                bomItem.setId(IdUtil.getSnowflakeNextIdStr());
                                bomItem.setModelId(newModel.getId());
                                bomItem.setModelBomId(bom.getId());
                                bomItem.setColourArticleNo(modelColourGroup.getColourArticleNo());
                                bomItem.setModelColourGroupId(modelColourGroup.getId());
                            });
                            bomItemArrayList.addAll(bomItems);
                        });
                        modelBomBiz.saveBatch(newModelBoms);
                        modelBomItemBiz.saveBatch(bomItemArrayList);
                    }
                }

                //尺码
                if (CollUtil.isNotEmpty(modelSizes)){
                    List<ModelSize> newModelSizes = BeanUtil.copyToList(modelSizes, ModelSize.class);
                    newModelSizes.forEach(f ->{
                        f.setId(IdUtil.getSnowflakeNextIdStr());
                        f.setModelId(newModel.getId());
                    });
                    modelSizeBiz.saveBatch(newModelSizes);
                }

                //尺寸
                if (CollUtil.isNotEmpty(sizeGroupViewDtos) && CollUtil.isNotEmpty(modelSizeGroupDetailViewDtos)){
                    List<ModelSizeGroupAddDto> newModelSizeGroups = BeanUtil.copyToList(sizeGroupViewDtos, ModelSizeGroupAddDto.class);
                    List<ModelSizeGroupDetailAddDto> newModelSizeGroupDetails = BeanUtil.copyToList(modelSizeGroupDetailViewDtos, ModelSizeGroupDetailAddDto.class);

                    HashMap<String, String> sizeGroupMap = new HashMap<>();
                    newModelSizeGroups.forEach(f -> {
                        String snowflakeNextIdStr = IdUtil.getSnowflakeNextIdStr();
                        sizeGroupMap.put(f.getId(),snowflakeNextIdStr);
                        f.setId(snowflakeNextIdStr);
                    });
                    newModelSizeGroupDetails.forEach(f ->{
                        f.setModelSizeGroupId(sizeGroupMap.get(f.getModelSizeGroupId()));
                    });
                    pdmModelSizeGroupClient.batchAdd(newModelSizeGroups);
                    pdmModelSizeGroupDetailClient.batchAdd(newModelSizeGroupDetails);
                }

                //印绣花
                if (CollUtil.isNotEmpty(printEmbroideryViewDtos)){
                    List<ModelPrintEmbroideryAddDto> newModelPrintEmbroideryAddDtos = BeanUtil.copyToList(printEmbroideryViewDtos, ModelPrintEmbroideryAddDto.class);
                    newModelPrintEmbroideryAddDtos.forEach(f -> {
                        f.setModelId(newModel.getId());
                    });
                    pdmModelPrintEmbroideryClient.batchAdd(newModelPrintEmbroideryAddDtos);
                }
                //充绒数据
                if (CollUtil.isNotEmpty(modelPlushFillingViewDtos) && CollUtil.isNotEmpty(modelPlushFillingDetailViewDtos)){
                    List<ModelPlushFillingAddDto> newModelPlushFillings = BeanUtil.copyToList(modelPlushFillingViewDtos, ModelPlushFillingAddDto.class);
                    List<ModelPlushFillingDetailAddDto> newModelPlushFillingDetails = BeanUtil.copyToList(modelPlushFillingDetailViewDtos, ModelPlushFillingDetailAddDto.class);
                    HashMap<String, String> plushFillingMap = new HashMap<>();
                    newModelPlushFillings.forEach(f ->{
                        String snowflakeNextIdStr = IdUtil.getSnowflakeNextIdStr();
                        plushFillingMap.put(f.getId(),snowflakeNextIdStr);
                        f.setId(snowflakeNextIdStr);
                    });
                    newModelPlushFillingDetails.forEach(f ->{
                        f.setPlushFillingId(plushFillingMap.get(f.getPlushFillingId()));
                    });
                    pdmModelPlushFillingClient.batchAdd(newModelPlushFillings);
                    pdmModelPlushFillingDetailClient.batchAdd(newModelPlushFillingDetails);
                }



                List<ModelSamplingTaskAddDto> taskAddDtos = list.stream().map(m -> ModelSamplingTaskAddDto.builder()
                        .preJobId(m.getId())
                        .modelId(newModel.getId())
                        .build()).toList();
                samplingTaskAddDtos.addAll(taskAddDtos);
            }else {
                List<ModelSamplingTaskAddDto> taskAddDtos = list.stream().map(m -> ModelSamplingTaskAddDto.builder()
                        .preJobId(m.getId())
                        .modelId(model.getId())
                        .build()).toList();
                samplingTaskAddDtos.addAll(taskAddDtos);
            }
        });
        return samplingTaskAddDtos;
    }

    /**
     * 根据封样产前任务 生成封样物料管理数据
     * @param preJob 产前任务
     * @param finalModelBomItemMap bom明细
     * @param modelBoms // BOM数据
     * @param addPreSampleMaterialManagementDtoList 封样物料管理数据
     */
    private static void addPreSampleMaterialManagement(PreJob preJob, Map<String, List<ModelBomItem>> finalModelBomItemMap, List<ModelBom> modelBoms, List<PreSampleMaterialManagementAddDto> addPreSampleMaterialManagementDtoList) {
        if (finalModelBomItemMap.containsKey(preJob.getModelId() + "-" + preJob.getArticleNo())) {
            List<String> modelBomIdList = finalModelBomItemMap.get(preJob.getModelId() + "-" + preJob.getArticleNo())
                    .stream()
                    .map(ModelBomItem::getModelBomId).distinct().toList();

            List<ModelBom> modelBomList = modelBoms.stream().filter(modelBom -> modelBomIdList.contains(modelBom.getId())).toList();
            modelBomList.forEach(modelBom -> {
                PreSampleMaterialManagementAddDto managementAddDto = PreSampleMaterialManagementAddDto.builder()
                        .tenantId(preJob.getTenantId())
                        .preJobId(preJob.getId())
                        .modelBomId(modelBom.getId())
                        .modelId(modelBom.getModelId())
                        .articleNo(preJob.getArticleNo())
                        .partCode(modelBom.getPartCode())
                        .usedPart(modelBom.getUsedPart())
                        .materialType(modelBom.getBigCategoryCode())
                        .materialCode(modelBom.getMaterialCode())
                        .materialName(modelBom.getMaterialName())
                        .materialColor(preJob.getColor())
                        .amountUsed(modelBom.getOneAmountUsed())
                        .unit(modelBom.getUnit())
                        .build();
                if (modelBom.getOneAmountUsed() != null){
                    managementAddDto.setOneAmountUsed(modelBom.getOneAmountUsed() + modelBom.getUnit());
                }
                addPreSampleMaterialManagementDtoList.add(managementAddDto);

            });
        }
    }

    /**
     * 获取BOM明细数据
     * @param preJobs
     * @return
     */
    private Map<String, List<ModelBomItem>> getModelBomItemMap(List<PreJob> preJobs) {
        Map<String, List<ModelBomItem>> modelBomItemMap = new HashMap<>();
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelIdList(preJobs.stream().map(PreJob::getModelId).toList())
                .colourArticleNoList(preJobs.stream().map(PreJob::getArticleNo).distinct().toList()).build());
        if (CollUtil.isNotEmpty(modelBomItems)){
            modelBomItemMap = modelBomItems.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getColourArticleNo()));
        }
        return modelBomItemMap;
    }

    /**
     * 新增产前品检分页查询产前任务信息 (同安)
     * @param preJobQueryDto
     * @return
     */
    @Override
    public PageInfo<PreJobViewDto> taAddInspectPage(PreJobQueryDto preJobQueryDto) {
        preJobQueryDto.setTenantId(LoginHelper.getTenantId());
        PageInfo<PreJobViewDto> pageInfoList = preJobBiz.queryAddInspectPage(preJobQueryDto);
        if (pageInfoList == null){
            return null;
        }
        // 封装返回数据
        encapsulateReturnData(pageInfoList);
        return pageInfoList;
    }

    /**
     * 更新产前任务(同安)
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean taUpdate(PreJobModifyDto modifyDto) {
        if (modifyDto.getId()!= null){
            modifyDto.setIdList(List.of(modifyDto.getId()));
        }

        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        //字段编辑更新记录
        List<TableUpdateColumnLogAddDto> columnLogAddDtoList = new ArrayList<>();


        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().idList(modifyDto.getIdList()).build());
        List<String> preJobIdList = new ArrayList<>();
        for (PreJob preJob : preJobs) {
            // 如果封样修改 需同时更新款式打样相关的状态和交期
            if (TaskTypeEnum.FY.getCode().equals(preJob.getTaskType())){
                preJobIdList.add(preJob.getId());
            }

            UpdateWrapper<PreJob> preJobUpdateWrapper = new UpdateWrapper<>();
            preJobUpdateWrapper.eq("id", preJob.getId());
            AtomicBoolean isUpdateBoolean = new AtomicBoolean(false);


            handleRequiredDate(modifyDto, preJob, columnLogAddDtoList, preJobUpdateWrapper, isUpdateBoolean);

            handleUrgentOrderStatus(modifyDto, preJob, columnLogAddDtoList, preJobUpdateWrapper, isUpdateBoolean);

            if (isUpdateBoolean.get()){
                boolean update = preJobBiz.update(preJobUpdateWrapper);
                atomicBoolean.set(update);
            }
        }

        // 更新打样任务
        if (CollUtil.isNotEmpty(preJobIdList)){
            List<ModelSamplingTaskViewDto> modelSamplingTaskViewDtos = pdmModelSamplingTaskClient
                    .queryList(ModelSamplingTaskQueryDto.builder().preJobIdList(preJobIdList).build());
            if (CollUtil.isNotEmpty(modelSamplingTaskViewDtos)) {
                List<ModelSamplingTaskModifyDto> modelSamplingTaskModifyDtos = new ArrayList<>();
                for (ModelSamplingTaskViewDto modelSamplingTaskViewDto : modelSamplingTaskViewDtos) {

                    ModelSamplingTaskModifyDto taskModifyDto = ModelSamplingTaskModifyDto.builder()
                            .id(modelSamplingTaskViewDto.getId())
                            .deliveryTime(modifyDto.getRequiredDate())
                            .urgentSign(modifyDto.getUrgentOrderStatus())
                            .build();

                    if (modifyDto.getUrgentOrderStatus() != null){
                        taskModifyDto.setDevelopOrderStatus( modifyDto.getUrgentOrderStatus() ? DevelopOrderStatus.URGENT_ORDER.getCode() : DevelopOrderStatus.NORMAL.getCode());
                    }
                    modelSamplingTaskModifyDtos.add(taskModifyDto);
                }
                if (CollUtil.isNotEmpty(modelSamplingTaskModifyDtos)) {
                    pdmModelSamplingTaskClient.updateBatchById(modelSamplingTaskModifyDtos);
                }
            }
        }

        if (CollUtil.isNotEmpty(columnLogAddDtoList)){
            tableUpdateColumnLogBiz.batchAdd(columnLogAddDtoList);
        }
        return atomicBoolean.get();
    }

    private static void handleUrgentOrderStatus(PreJobModifyDto modifyDto, PreJob preJob, List<TableUpdateColumnLogAddDto> columnLogAddDtoList, UpdateWrapper<PreJob> preJobUpdateWrapper, AtomicBoolean isUpdateBoolean) {
        if (modifyDto.getUrgentOrderStatus() != null){
            String updateColumnName = "急单状态";
            String updateColumn = "urgentOrderStatus";
            columnLogAddDtoList.add(TableUpdateColumnLogAddDto.builder()
                    .businessId(preJob.getId())
                    .businessTable("PreJob")
                    .updateColumn(updateColumn)
                    .updateColumnName(updateColumnName)
                    .updateBefore(preJob.getUrgentOrderStatus() ? "急单" : "正常")
                    .updateAfter(modifyDto.getUrgentOrderStatus() ? "急单" : "正常")
                    .build());
            preJobUpdateWrapper.set("urgent_order_status", modifyDto.getUrgentOrderStatus());
            isUpdateBoolean.set(true);

            preJob.setUrgentOrderStatus(modifyDto.getUrgentOrderStatus());
        }
    }

    private static void handleRequiredDate(PreJobModifyDto modifyDto, PreJob preJob, List<TableUpdateColumnLogAddDto> columnLogAddDtoList, UpdateWrapper<PreJob> preJobUpdateWrapper, AtomicBoolean isUpdateBoolean) {
        if (modifyDto.getRequiredDate() != null){
            String updateBeforeRequiredDate = getUpdateContent(preJob.getRequiredDate());
            String updateAfterRequiredDate = getUpdateContent(modifyDto.getRequiredDate());
            if(!Objects.equals(updateBeforeRequiredDate, updateAfterRequiredDate)){
                String updateColumnName = "需求日期";
                String updateColumn = "requiredDate";

                columnLogAddDtoList.add(TableUpdateColumnLogAddDto.builder()
                        .businessId(preJob.getId())
                        .businessTable("PreJob")
                        .updateColumn(updateColumn)
                        .updateColumnName(updateColumnName)
                        .updateBefore(updateBeforeRequiredDate)
                        .updateAfter(updateAfterRequiredDate)
                        .build());
                preJobUpdateWrapper.set("required_date", modifyDto.getRequiredDate());
                isUpdateBoolean.set(true);
            }
            preJob.setRequiredDate(modifyDto.getRequiredDate());
        }
    }

    @Override
    public Boolean updatePrePlanSize(String param) {

        //转换数据
        JSONObject parseObject = JSON.parseObject(param);
        //校验参数
        if (!parseObject.containsKey("id") || !parseObject.containsKey("sizeList")) {
            throw new ServiceException("参数错误");
        }

        //获取参数
        String preJobId = parseObject.getString("id");
        JSONArray sizeList = parseObject.getJSONArray("sizeList");

        // 查询已经存在的产前尺码数据
        List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().preJobId(parseObject.getString("id")).build());
        Map<String, PrePlanSize> planSizeMap = CollUtil.isEmpty(prePlanSizes) ? new HashMap<>() :
                prePlanSizes.stream().collect(Collectors.toMap(PrePlanSize::getMeasure, Function.identity()));

        // 查询已经报工的尺码数据
        Map<String, List<PrePlanReportRecord>> prePlanSizeRecordMap = Collections.emptyMap();
        List<String> reportMeasureList = Collections.emptyList();
        List<PrePlanReportRecord> prePlanReportRecords = prePlanReportRecordBiz.queryList(PrePlanReportRecordQueryDto.builder().jobId(preJobId).build());
        if (CollUtil.isNotEmpty(prePlanReportRecords)) {
            // 一次遍历同时完成分组和提取sizeId
            Set<String> sizeIdSet = new HashSet<>();
            prePlanSizeRecordMap = prePlanReportRecords.stream()
                    .peek(record -> sizeIdSet.add(record.getPlanSizeId()))
                    .collect(Collectors.groupingBy(PrePlanReportRecord::getPlanSizeId));

            List<String> sizeIdList = new ArrayList<>(sizeIdSet);
            List<PrePlanSize> prePlanSizeList = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().idList(sizeIdList).build());

            if (CollUtil.isNotEmpty(prePlanSizeList)) {
                reportMeasureList = prePlanSizeList.stream().map(PrePlanSize::getMeasure).distinct().toList();
            }
        }


        // 查询产前任务数据
        PreJob preJob = preJobBiz.queryById(preJobId);

        //尺码排序
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelId(preJob.getModelId()).build());
        Map<String, Integer> sizeSortMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelSizes)){
            sizeSortMap.putAll(modelSizes.stream().collect(Collectors.toMap(m -> m.getModelId() + "," + m.getDataSizeName(), ModelSize::getSort, (v1, v2) -> v1)));
        }


        List<PrePlanSizeAddDto> addPrePlanSizeDtoList = new ArrayList<>();
        List<PrePlanSize> updatePrePlanSizeList = new ArrayList<>();
        List<String> nodeleteSizeList = new ArrayList<>();
        HashSet<String> measureSet = new HashSet<>();
        // 遍历尺码数据
        traverseSizeData(sizeList, measureSet, planSizeMap, prePlanSizeRecordMap, preJob, updatePrePlanSizeList, 
                nodeleteSizeList, preJobId, sizeSortMap, addPrePlanSizeDtoList, reportMeasureList);

        // 过滤要删除的数据
        List<PrePlanSize> deleteList = prePlanSizes.stream().filter(prePlanSize -> !nodeleteSizeList.contains(prePlanSize.getId())).toList();
        if (CollUtil.isNotEmpty(deleteList)){
            UpdateWrapper<PrePlanSize> updateWrapper = new UpdateWrapper<>();
            updateWrapper.set("del_flag", Boolean.TRUE);
            updateWrapper.in("id", deleteList.stream().map(PrePlanSize::getId).toList());
            prePlanSizeBiz.update(updateWrapper);
        }

        if (CollUtil.isNotEmpty(addPrePlanSizeDtoList)){
            prePlanSizeBiz.batchAdd(addPrePlanSizeDtoList);
        }
        if (CollUtil.isNotEmpty(updatePrePlanSizeList)){
            prePlanSizeBiz.updateBatchById(updatePrePlanSizeList);
        }


        //更新之前的任务数量字符串
        String sizeUpdateBefore = CollUtil.isEmpty(prePlanSizes) ? "" : prePlanSizes.stream().sorted(Comparator.comparing(PrePlanSize::getMeasure)).map(m -> m.getMeasure() + "-" + m.getSumNum()).collect(Collectors.joining(","));
        //产前任务数量新增、修改增加记录数据
        handleUpdateAddSizeAddColumnLog(preJobId,sizeUpdateBefore);

        preJobBiz.updateById(preJob);
        return Boolean.TRUE;
    }

    /**
     * 产前任务数量新增、修改增加记录数据
     * @param preJobId
     * @param sizeUpdateBefore
     */
    private void handleUpdateAddSizeAddColumnLog(String preJobId, String sizeUpdateBefore) {
        // 查询已经存在的产前尺码数据
        String sizeUpdateAfter = null;
        List<PrePlanSize> afterPrePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().preJobId(preJobId).build());
        if (CollUtil.isNotEmpty(afterPrePlanSizes)) {
            sizeUpdateAfter = afterPrePlanSizes.stream().sorted(Comparator.comparing(PrePlanSize::getMeasure)).map(m -> m.getMeasure() + "-" + m.getSumNum()).collect(Collectors.joining(","));
        }
        String updateBeforeSize = getUpdateContent(sizeUpdateBefore);
        String updateAfterSize = getUpdateContent(sizeUpdateAfter);
        if(!Objects.equals(updateBeforeSize, updateAfterSize)){
            tableUpdateColumnLogBiz.add(TableUpdateColumnLogAddDto.builder()
                    .businessId(preJobId)
                    .businessTable("PreJob")
                    .updateColumn("PrePlanSize.sumNum")
                    .updateColumnName("任务数量")
                    .updateBefore(updateBeforeSize)
                    .updateAfter(updateAfterSize)
                    .build());
        }
    }

    @Override
    public List<TableUpdateColumnLogGetVo> queryUpdateColumnLogList(PreJobQueryDto preJobQueryDto) {


        if (StrUtil.isBlank(preJobQueryDto.getId())){
            throw new ServiceException("请选择要查询的记录");
        }


        TableUpdateColumnLogQueryDto logQueryDto = TableUpdateColumnLogQueryDto.builder()
                .businessId(preJobQueryDto.getId())
                .businessTable("PreJob")
                .build();
        logQueryDto.setSortColumn("+id");


      return tableUpdateColumnLogService.queryUpdateColumnLogList(logQueryDto);

    }

    /**
     * 遍历尺码数据
     * @param sizeList
     * @param measureSet
     * @param planSizeMap
     * @param prePlanSizeRecordMap
     * @param preJob
     * @param updatePrePlanSizeList
     * @param nodeleteSizeList
     * @param preJobId
     * @param sizeSortMap
     * @param addPrePlanSizeDtoList
     * @param reportMeasureList
     */
    private void traverseSizeData(JSONArray sizeList, HashSet<String> measureSet, Map<String, PrePlanSize> planSizeMap,
                                         Map<String, List<PrePlanReportRecord>> prePlanSizeRecordMap, PreJob preJob, List<PrePlanSize> updatePrePlanSizeList,
                                         List<String> nodeleteSizeList, String preJobId, Map<String, Integer> sizeSortMap, 
                                         List<PrePlanSizeAddDto> addPrePlanSizeDtoList, List<String> reportMeasureList) {
        if (CollUtil.isEmpty(sizeList)) {
           return;
        }
        for (int i = 0; i < sizeList.size(); i++) {
            JSONObject size = sizeList.getJSONObject(i);
            String measure = size.getString("measure");
            int quantity = size.getInteger("quantity");
            if (StrUtil.isBlank(measure)) {
                throw new ServiceException("尺码必填");
            }
            measureSet.add(measure);
            if (planSizeMap.containsKey(measure)) {
                // 如果存在则更新尺码数量
                PrePlanSize prePlanSize = planSizeMap.get(measure);

                // 校验 编辑的数量不能小于已经报工的数量
                Integer reportCount = 0;
                if (prePlanSizeRecordMap.containsKey(prePlanSize.getId())){
                    List<PrePlanReportRecord> prePlanReportRecordList = prePlanSizeRecordMap.get(prePlanSize.getId());
                    reportCount = prePlanReportRecordList.stream().map(PrePlanReportRecord::getReorptCount).reduce(Integer::sum).orElse(0);
                    if (reportCount > quantity){
                        throw new ServiceException("当前类型尺码数量不能小于已经报工的数量");
                    }
                }

                // 更改产前任务状态
                if (quantity > prePlanSize.getSumNum() && reportCount == 0){
                    preJob.setStatus(PreJobStatus.TO_BEGIN.getCode());
                }else if (quantity > prePlanSize.getSumNum() && reportCount > 0){
                    preJob.setStatus(PreJobStatus.IN_PROGRESS.getCode());
                }
                prePlanSize.setSumNum(quantity);
                updatePrePlanSizeList.add(prePlanSize);

                //过滤不需要删除的数据
                nodeleteSizeList.add(prePlanSize.getId());
            } else {
                //新增产前尺码数据
                PrePlanSizeAddDto prePlanSizeAddDto = PrePlanSizeAddDto
                        .builder()
                        .preJobId(preJobId)
                        .modelId(preJob.getModelId())
                        .articleNo(preJob.getArticleNo())
                        .colorDetail(preJob.getColor())
                        .measure(measure)
                        .sort(sizeSortMap.getOrDefault(preJob.getModelId() + "," + measure,0))
                        .sumNum(quantity)
                        .build();

                addPrePlanSizeDtoList.add(prePlanSizeAddDto);
            }
        }

        //  更改产前任务状态
        updateStatus(preJob, addPrePlanSizeDtoList, reportMeasureList);

        //校验多个尺码重复添加
        verifyData(sizeList, measureSet, reportMeasureList);
    }

    /**
     * 校验多个尺码重复添加 及是否报工
     * @param sizeList
     * @param measureSet
     * @param reportMeasureList
     */
    private static void verifyData(JSONArray sizeList, HashSet<String> measureSet, List<String> reportMeasureList) {
        if (measureSet.size() != sizeList.size()) {
            throw new ServiceException("重复尺码添加");
        }
        // 校验已报工的尺码数据 不能删除
        List<String> sizelist = reportMeasureList.stream().filter(measure -> !measureSet.contains(measure)).toList();
        if (CollUtil.isNotEmpty(sizelist)){
            throw new ServiceException("尺码:"+StringUtils.join(sizelist,",")+" 已报工，不能删除");
        }
    }

    /**
     * 更改产前任务状态
     * @param preJob
     * @param addPrePlanSizeDtoList
     * @param reportMeasureList
     */
    private static void updateStatus(PreJob preJob, List<PrePlanSizeAddDto> addPrePlanSizeDtoList, List<String> reportMeasureList) {
        if (CollUtil.isNotEmpty(addPrePlanSizeDtoList) && CollUtil.isNotEmpty(reportMeasureList)){
            preJob.setStatus(PreJobStatus.IN_PROGRESS.getCode());
        }else if (CollUtil.isNotEmpty(addPrePlanSizeDtoList) && CollUtil.isEmpty(reportMeasureList)){
            preJob.setStatus(PreJobStatus.TO_BEGIN.getCode());
        }
    }


    /**
     * 初始化vo结果
     *
     * @param preJobViewDto 作业前查看dto
     */
    private void initVoResult(PreJobViewDto preJobViewDto){
        if (preJobViewDto != null) {
            //菲票列表
            List<PrePlanConfPrint> prePlanConfPrints = prePlanConfPrintBiz.queryList(PrePlanConfPrintQueryDto.builder().jobId(preJobViewDto.getId()).build());
            List<PrePlanConfPrintViewDto> printList = PrePlanConfPrintMapper.INSTANCE.entityList2ViewDtoList(prePlanConfPrints);
            if (CollUtil.isNotEmpty(printList)) {
                List<String> planSizeIdList = printList.stream().map(PrePlanConfPrintViewDto::getPlanSizeId).distinct().toList();
                List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().idList(planSizeIdList).build());
                Map<String, PrePlanSize> prePlanMap = null;
                if (CollUtil.isNotEmpty(prePlanSizes)) {
                    prePlanMap = prePlanSizes.stream().collect(Collectors.toMap(PrePlanSize::getId, Function.identity()));
                }

                for (PrePlanConfPrintViewDto prePlanConfPrintViewDto : printList) {
                    if (CollUtil.isNotEmpty(prePlanMap) && prePlanMap.containsKey(prePlanConfPrintViewDto.getPlanSizeId())) {
                        PrePlanSize prePlanSize = prePlanMap.get(prePlanConfPrintViewDto.getPlanSizeId());
                        prePlanConfPrintViewDto.setMeasure(prePlanSize.getMeasure());
                        prePlanConfPrintViewDto.setColor(prePlanSize.getColorDetail());
                        prePlanConfPrintViewDto.setModelCode(preJobViewDto.getModelCode());
                        prePlanConfPrintViewDto.setStyleClassifyName(preJobViewDto.getStyleClassifyName());
                        prePlanConfPrintViewDto.setQuarterDictionaryDetailName(preJobViewDto.getQuarterDictionaryDetailName());
                        prePlanConfPrintViewDto.setBrandName(preJobViewDto.getBrandName());
                        prePlanConfPrintViewDto.setQrCode(ScanCodeType.CQ.getCode() + prePlanConfPrintViewDto.getId());
                    }
                }
                preJobViewDto.setPrintList(printList);
            }
        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void initListResult(List<PreJobViewDto> list){
        if (CollUtil.isNotEmpty(list)) {

            List<String> jobIdList = list.stream().map(PreJobViewDto::getId).toList();

            List<PrePlanConfPrint> prePlanConfPrints = prePlanConfPrintBiz.queryList(PrePlanConfPrintQueryDto.builder().jobIdList(jobIdList).build());
            Map<String, List<PrePlanConfPrint>> jobMap = null;
            if (CollUtil.isNotEmpty(prePlanConfPrints)) {
                jobMap = prePlanConfPrints.stream().collect(Collectors.groupingBy(PrePlanConfPrint::getJobId));
            }

            List<PrePlanReportRecord> reportRecordList = prePlanReportRecordBiz.queryList(PrePlanReportRecordQueryDto.builder().jobIdList(jobIdList).build());
            Map<String, List<PrePlanReportRecord>> reportRecordMap = null;
            if (CollUtil.isNotEmpty(reportRecordList)) {
                reportRecordMap = reportRecordList.stream().collect(Collectors.groupingBy(PrePlanReportRecord::getJobId));
            }

            for (PreJobViewDto preJobViewDto : list) {
                preJobViewDto.setStatusName(PreJobStatus.getNameByCode(preJobViewDto.getStatus()));
                int sumCount = 0;
                int sumFinishCount = 0;
                if (CollUtil.isNotEmpty(jobMap) && jobMap.containsKey(preJobViewDto.getId())) {
                    sumCount = jobMap.get(preJobViewDto.getId()).stream().mapToInt(PrePlanConfPrint::getQuantity).sum();
                }
                if (CollUtil.isNotEmpty(reportRecordMap) && reportRecordMap.containsKey(preJobViewDto.getId())) {
                    sumFinishCount = reportRecordMap.get(preJobViewDto.getId()).stream().mapToInt(PrePlanReportRecord::getReorptCount).sum();
                }
                preJobViewDto.setSumJobCount(sumCount);
                preJobViewDto.setSumFinishJobCount(sumFinishCount);
                preJobViewDto.setFinishRate(sumCount == 0 ? BigDecimal.ZERO : new BigDecimal(sumFinishCount).divide(new BigDecimal(sumCount), 2, RoundingMode.HALF_UP));
            }
        }
    }


    private static String getUpdateContent(Object updateContent) {
        return updateContent == null ? "" : updateContent.toString();
    }

    private static BigDecimal getUpdateBigDecimalContent(BigDecimal updateContent) {
        return updateContent == null ? BigDecimal.ZERO : updateContent;
    }
}
