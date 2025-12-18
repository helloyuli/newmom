package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.product.PreJobStatus;
import com.cnatii.mom.common.enums.product.TaskStatusEnum;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.PrePlanSizeViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.PrePlanSizeMapper;
import com.cnatii.mom.product.service.PrePlanSizeService;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 产前计划-尺码 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Service
@RequiredArgsConstructor
public class PrePlanSizeServiceImpl implements PrePlanSizeService {
    private final PrePlanSizeBiz biz;
    private final ModelSizeBiz modelSizeBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;
    private final PreJobBiz preJobBiz;
    private final PreProductionSampleBiz preProductionSampleBiz;
    private final ModelBiz modelBiz;
    private final PrePlanReportRecordBiz prePlanReportRecordBiz;


    /**
     * 查询预计划尺寸页面
     *
     * @param queryPrePlanSizeDto 查询预计划大小dto
     * @return {@link PageInfo }<{@link PrePlanSizeViewDto }>
     * @author lifuhao
     * @date 2024/10/15 17:27:26
     */
    @Override
    public PageInfo<PrePlanSizeViewDto> queryPrePlanSizePage(PrePlanSizeQueryDto queryPrePlanSizeDto) {


        return null;
    }

    /**
     * 查询列表
     *
     * @param queryPrePlanSizeDto 查询预计划大小dto
     * @return {@link List }<{@link PrePlanSize }>
     * @author lifuhao
     * @date 2024/10/15 18:28:33
     */
    @Override
    public List<PrePlanSize> queryList(PrePlanSizeQueryDto queryPrePlanSizeDto) {

        List<PrePlanSize> prePlanSizeList = new ArrayList<>();
        if (queryPrePlanSizeDto.getPlanId() == null && queryPrePlanSizeDto.getModelId()!= null){
            // 没有产前计划id 只有款式id 新增产前计划 款式尺码数据回写
            // 查询款式货号信息
            List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                    .modelId(queryPrePlanSizeDto.getModelId()).build());
            // 查询款式尺码信息
            List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder()
                    .modelId(queryPrePlanSizeDto.getModelId()).build());

            if (CollUtil.isNotEmpty(modelSizes)){
                for (ModelSize modelSize : modelSizes) {
                    for (ModelColourGroup modelColourGroup : modelColourGroupList) {
                        PrePlanSize prePlanSize = new PrePlanSize();
                        prePlanSize.setArticleNo(modelColourGroup.getColourArticleNo());
                        prePlanSize.setColorDetail(modelColourGroup.getColourDetails());
                        prePlanSize.setMeasure(modelSize.getDataSizeName());
                        prePlanSize.setModelId(modelSize.getModelId());
                        prePlanSizeList.add(prePlanSize);
                    }
                }
            }
        }

        if (queryPrePlanSizeDto.getPlanId() != null){
            // 有产前计划 走正常产前计划的尺码内容
            prePlanSizeList = biz.queryList(queryPrePlanSizeDto);

        }
        return prePlanSizeList;
    }

    /**
     * APP-分页查询产前尺码报工列表 (同安)
     *
     * @param queryPrePlanSizeDto 分页查询产前尺码报工列表 vo
     * @return
     */
    @Override
    public PageInfo<PrePlanSizeViewDto> queryPrePlanSizeReportPage(PrePlanSizeQueryDto queryPrePlanSizeDto) {
        // 0.查询条件封装 款号品名组合字段查询
        if (querycriteria(queryPrePlanSizeDto)) {
            return null;
        }

        // 1.查询当前登录人的产前样技术分配数据
        List<PreProductionSample> preProductionSamples = preProductionSampleBiz.queryList(PreProductionSampleQueryDto.builder()
                /*.likeAssigneePeoples(LoginHelper.getUserId())*/.modelIdList(queryPrePlanSizeDto.getModelIdList()).build());
        if (CollUtil.isEmpty(preProductionSamples)) {
            return null;
        }

        // 3.获取产前任务信息
        List<String> preJobIdList = new ArrayList<>();
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().idList(preProductionSamples.stream().map(PreProductionSample::getPreJobId).distinct().toList()).status(PreJobStatus.COMPLETED.getCode()).build());
        Map<String, PreJob> preJobMap = new HashMap<>();
        if (CollUtil.isEmpty(preJobs)) {
            return null;
        }
        preJobMap = preJobs.stream().collect(Collectors.toMap(PreJob::getId, Function.identity()));
        preJobIdList = preJobs.stream().map(PreJob::getId).distinct().toList();

        // 2.获取款式信息交期键值对
        Map<String, LocalDate> modelDeliveryDateMap = getModelDeliveryDateMap(preProductionSamples);

        // 4.查询报工记录
        Map<String, List<PrePlanReportRecord>> prePlanReportRecordMap = getPrePlanReportRecordMap(preJobIdList);

        // 5.查询产前任务尺码数据
        PageInfo<PrePlanSizeViewDto> prePlanSizeViewDtoPageInfo = biz.queryPrePlanSizePage(PrePlanSizeQueryDto.builder().preJobIdList(preJobIdList).build());
        if (prePlanSizeViewDtoPageInfo == null) {
            return new PageInfo<>(new ArrayList<>());
        }
        // 6.处理返回数据
        processData(prePlanSizeViewDtoPageInfo, preJobMap, modelDeliveryDateMap, prePlanReportRecordMap);
        return prePlanSizeViewDtoPageInfo;
    }

    /**
     * 查询条件封装
     * @param queryPrePlanSizeDto 请求参数
     * @return
     */
    private boolean querycriteria(PrePlanSizeQueryDto queryPrePlanSizeDto) {
        if (StrUtil.isNotBlank(queryPrePlanSizeDto.getModelCodeClassifyName())){
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().likeModelCode(queryPrePlanSizeDto.getModelCodeClassifyName()).build());
            if (CollUtil.isEmpty(models)){
                models = modelBiz.queryList(ModelQueryDto.builder().styleClassifyName(queryPrePlanSizeDto.getModelCodeClassifyName()).build());
            }
            if (CollUtil.isEmpty(models)){
                return true;
            }
            queryPrePlanSizeDto.setModelIdList(models.stream().map(Model::getId).toList());
        }
        return false;
    }

    /**
     * 处理返回数据
     * @param prePlanSizeViewDtoPageInfo
     * @param preJobMap
     * @param modelDeliveryDateMap
     * @param prePlanReportRecordMap
     */
    private static void processData(PageInfo<PrePlanSizeViewDto> prePlanSizeViewDtoPageInfo, Map<String, PreJob> preJobMap, Map<String, LocalDate> modelDeliveryDateMap, Map<String, List<PrePlanReportRecord>> prePlanReportRecordMap) {
        for (PrePlanSizeViewDto prePlanSizeViewDto : prePlanSizeViewDtoPageInfo.getList()) {
            if (preJobMap.containsKey(prePlanSizeViewDto.getPreJobId())){
                PreJob preJob = preJobMap.get(prePlanSizeViewDto.getPreJobId());
                prePlanSizeViewDto.setModelCode(preJob.getModelCode());
                prePlanSizeViewDto.setStyleClassifyName(preJob.getStyleClassifyName());
                prePlanSizeViewDto.setBrandName(preJob.getBrandName());
                prePlanSizeViewDto.setColor(preJob.getColor());
                prePlanSizeViewDto.setStageDictionaryDetailName(preJob.getStageDictionaryDetailName());
                prePlanSizeViewDto.setJobNo(preJob.getJobNo());
                prePlanSizeViewDto.setDeliveryDate(modelDeliveryDateMap.getOrDefault(prePlanSizeViewDto.getModelId(), null));
                prePlanSizeViewDto.setQuarterDictionaryDetailName(preJob.getQuarterDictionaryDetailName());
                if (prePlanReportRecordMap.containsKey(prePlanSizeViewDto.getPreJobId() + "-" + prePlanSizeViewDto.getId())){
                    Integer reportCount = prePlanReportRecordMap.get(prePlanSizeViewDto.getPreJobId() + "-" + prePlanSizeViewDto.getId()).stream().map(PrePlanReportRecord::getReorptCount).reduce(Integer::sum).orElse(0);
                    prePlanSizeViewDto.setReorptCount(reportCount);
                }else {
                    prePlanSizeViewDto.setReorptCount(0);
                }
            }
        }
    }

    /**
     * 查询报工记录
     * @param preJobIdList 产前任务id列表
     * @return
     */
    private Map<String, List<PrePlanReportRecord>> getPrePlanReportRecordMap(List<String> preJobIdList) {
        Map<String, List<PrePlanReportRecord>> prePlanReportRecordMap = new HashMap<>();
        List<PrePlanReportRecord> prePlanReportRecords = prePlanReportRecordBiz.queryList(PrePlanReportRecordQueryDto.builder().jobIdList(preJobIdList).build());
        if (CollUtil.isNotEmpty(prePlanReportRecords)){
            prePlanReportRecordMap = prePlanReportRecords.stream().collect(Collectors.groupingBy(s -> s.getJobId() + "-" + s.getPlanSizeId()));
        }
        return prePlanReportRecordMap;
    }

    /**
     * 获取款式信息交期键值对
     * @param preProductionSamples
     * @return
     */
    private Map<String, LocalDate> getModelDeliveryDateMap(List<PreProductionSample> preProductionSamples) {
        List<String> modelIdList = preProductionSamples.stream().map(PreProductionSample::getModelId).distinct().toList();
        Map<String, LocalDate> modelDeliveryDateMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelIdList)){
            modelDeliveryDateMap = modelBiz.queryList(ModelQueryDto.builder()
                            .idList(preProductionSamples.stream().map(PreProductionSample::getModelId).distinct().toList())
                            .build())
                    .stream()
                    .filter(model -> model.getDeliveryDate() != null)
                    .collect(Collectors.toMap(Model::getId, Model::getDeliveryDate));
        }
        return modelDeliveryDateMap;
    }
}
