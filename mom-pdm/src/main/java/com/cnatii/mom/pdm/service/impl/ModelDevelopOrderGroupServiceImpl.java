package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataProcessConfigClient;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.data.PlanRemindTypeEnum;
import com.cnatii.mom.common.enums.pdm.PdmModelDetailSizeType;
import com.cnatii.mom.common.enums.pdm.SamplingTaskProocessStatus;
import com.cnatii.mom.common.enums.pdm.StockStatus;
import com.cnatii.mom.common.pdm.dto.add.*;
import com.cnatii.mom.common.pdm.dto.modify.ModelDevelopOrderGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.event.ModelDevelopOrderConfirmedEvent;
import com.cnatii.mom.pdm.service.ModelDevelopOrderGroupService;
import com.cnatii.mom.pdm.service.ModelSamplingTaskBomService;
import com.cnatii.mom.pdm.service.SampleClothingLocalService;
import com.cnatii.mom.pdm.utils.ModelDevelopOrderGroupQueryUtil;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetVo;
import com.cnatii.mom.pdm.vo.query.ModelDevelopOrderGroupDeliveryVo;
import com.cnatii.mom.pdm.vo.query.ModelDevelopOrderGroupQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 开发订单货号表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@AllArgsConstructor
@Service
public class ModelDevelopOrderGroupServiceImpl implements ModelDevelopOrderGroupService {
    @Resource
    private ModelDevelopOrderGroupBiz modelDevelopOrderGroupBiz;
    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;
    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;
    @Resource
    private ModelBarcodeBiz modelBarcodeBiz;
    @Resource
    private ModelDetailBarcodeBiz modelDetailBarcodeBiz;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private DataProcessConfigClient dataProcessConfigClient;
    @Resource
    private ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;
    @Resource
    private ProductModelBomClient productModelBomClient;
    @Resource
    private ModelSamplingTaskBomService modelSamplingTaskBomService;
    @Resource
    private ModelPrintEmbroideryBiz modelPrintEmbroideryBiz;
    @Resource
    private ModelSamplingTaskEmbroideryBiz modelSamplingTaskEmbroideryBiz;
    @Resource
    private ModelSamplingTaskBomBiz modelSamplingTaskBomBiz;
    @Resource
    private SampleClothingLocalBiz sampleClothingLocalBiz;
    @Resource
    private SampleClothingLocalService sampleClothingLocalService;
    @Resource
    private WarehouseLocalBiz warehouseLocalBiz;
    @Resource
    private ApplicationEventPublisher eventPublisher;
    @Resource
    private ModelDevelopOrderGroupQueryUtil modelDevelopOrderQueryGroupUtil;

    /**
     * 订单细码列表分页(按照尺码汇总查询)
     */
    @Override
    public PageInfo<JSONObject> measurePage(ModelDevelopOrderGroupQueryDto queryDto) {
        return modelDevelopOrderQueryGroupUtil.measurePage(queryDto);
    }

    /**
     * 批量确认开发订单货号表
     */
    @Override
    public Boolean batchConfirm(ModelDevelopOrderGroupModifyDto modifyDto) {
        //校验确认数据
        if (CollUtil.isEmpty(modifyDto.getIdList())) {
            throw new ServiceException("请选择要确认的数据");
        }
        //查询确认的数据是否存订单数量(校验)
        List<ModelDevelopOrderGroup> modelDevelopOrderGroups = getDevelopOrderGroupList(modifyDto);
        checkModelSizeQuantity(modelDevelopOrderGroups);

        //修改订单状态
        List<ModelDevelopOrderGroup> orderGroups = modelDevelopOrderGroups.stream().map(m -> ModelDevelopOrderGroup.builder().id(m.getId()).confirmStatus(Boolean.TRUE).build()).toList();
        modelDevelopOrderGroupBiz.updateBatchById(orderGroups);

        //查询全部订单看是否需要反修改任务状态
        List<String> sampleingTaskIdList = modelDevelopOrderGroups.stream().map(ModelDevelopOrderGroup::getSampleingTaskId).distinct().toList();
        List<ModelDevelopOrderGroup> developOrderGroups = modelDevelopOrderGroupBiz.queryList(ModelDevelopOrderGroupQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).build());

        //修改数据
        List<ModelSamplingTask> updateTaskList = new ArrayList<>(sampleingTaskIdList.size());


        //查询开发订单流程配置
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder().disableStatus(false).processCode(DataProcessConfigType.DEVELOP_ORDER.getCode()).build());
        if (CollUtil.isEmpty(processConfigViewDtos)) {
            throw new ServiceException("开发订单流程配置查询不到");
        }
        ProcessConfigViewDto processConfigViewDto = processConfigViewDtos.get(0);


        //查询打样任务流程配置
        List<ModelSamplingTaskProocess> modelSamplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).build());
        if (CollUtil.isEmpty(modelSamplingTaskProocesses)) {
            throw new ServiceException("打样任务流程配置查询不到");
        }

        //查询任务
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(sampleingTaskIdList).build());
        Map<String, ModelSamplingTask> samplingTaskMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));

        //修改流程
        String userId = LoginHelper.getUserId();
        String userName = LoginHelper.getNickname();
        List<ModelSamplingTaskProocess> taskProocessArrayList = new ArrayList<>(modelSamplingTaskProocesses.size());
        //流程分组
        Map<String, List<ModelSamplingTaskProocess>> processTaskGroup = modelSamplingTaskProocesses.stream().collect(Collectors.groupingBy(ModelSamplingTaskProocess::getSampleingTaskId));
        //处理比较是否需要放开打样任务，并且修改开发订单状态
        Map<String, List<ModelDevelopOrderGroup>> developOrderGroup = developOrderGroups.stream().collect(Collectors.groupingBy(ModelDevelopOrderGroup::getSampleingTaskId));
        developOrderGroup.forEach((taskId, developOrderGroupList) -> {
            //所有货号下确认之后才修改任务状态
            boolean allMatch = developOrderGroupList.stream().allMatch(ModelDevelopOrderGroup::getConfirmStatus);
            if (allMatch) {
                //修改开发订单状态
                ModelSamplingTask modelSamplingTask = ModelSamplingTask.builder()
                        .id(taskId)
                        //下面处理细码数据需要用到
                        .modelId(developOrderGroupList.get(0).getModelId())
                        .modelCode(developOrderGroupList.get(0).getModelCode())
                        .taskStatus(2).build();
                updateTaskList.add(modelSamplingTask);

                List<ModelSamplingTaskProocess> samplingTaskProocesses = processTaskGroup.get(taskId);
                if (CollUtil.isEmpty(samplingTaskProocesses)) {
                    throw new ServiceException("任务查询不不到启用的流程配置:" + modelSamplingTask.getSamplingTaskNo());
                }

                //开发订单流程配置
                ModelSamplingTaskProocess samplingTaskProocess = samplingTaskProocesses.stream().filter(m -> m.getDataProcessConfigId().equals(processConfigViewDto.getId())).findFirst().orElse(null);
                if (samplingTaskProocess == null) {
                    throw new ServiceException("任务查询不到开发订单流程配置:" + modelSamplingTask.getSamplingTaskNo());
                }
                //其他流程配置
                List<ModelSamplingTaskProocess> otherTaskProocessesList = samplingTaskProocesses.stream().filter(m -> !m.getDataProcessConfigId().equals(processConfigViewDto.getId())).toList();
                if (CollUtil.isEmpty(otherTaskProocessesList)) {
                    throw new ServiceException("任务查询不到其他流程配置:" + modelSamplingTask.getSamplingTaskNo());
                }

                //修改开发订单流程跟单人为当前确认人、修改流程配置开发订单为已完成状态
                samplingTaskProocess.setDefaultResponsibilityPersonId(userId);
                samplingTaskProocess.setDefaultResponsibilityPersonName(userName);
                samplingTaskProocess.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
                //实际完成时间
                samplingTaskProocess.setActualFinishTime(LocalDateTime.now());


                //确认人、确认时间
                samplingTaskProocess.setConfirmUserId(userId);
                samplingTaskProocess.setConfirmUserName(userName);
                samplingTaskProocess.setActualFinishTime(LocalDateTime.now());
                //查询任务
                ModelSamplingTask samplingTask = samplingTaskMap.get(taskId);
                //计划开始时间
                samplingTaskProocess.setPlanBeginDateTime(getLocalDate(samplingTaskProocess.getPlanBeginTime(), samplingTaskProocess.getPlanBeginType(), samplingTask));
                //计划结束时间
                samplingTaskProocess.setPlanFinishDateTime(getLocalDate(samplingTaskProocess.getPlanFinishTime(), samplingTaskProocess.getPlanFinishType(), samplingTask));

                //设置
                //修改其他流程配置为进行中
                otherTaskProocessesList.forEach(otherTaskProocess -> {
                    otherTaskProocess.setModelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode());
                    //计划开始时间
                    otherTaskProocess.setPlanBeginDateTime(getLocalDate(samplingTaskProocess.getPlanBeginTime(), samplingTaskProocess.getPlanBeginType(), samplingTask));
                    //计划结束时间
                    otherTaskProocess.setPlanFinishDateTime(getLocalDate(samplingTaskProocess.getPlanFinishTime(), samplingTaskProocess.getPlanFinishType(), samplingTask));
                });
                taskProocessArrayList.add(samplingTaskProocess);
                taskProocessArrayList.addAll(otherTaskProocessesList);
            }
        });

        //修改打样任务流程配置
        if (CollUtil.isNotEmpty(taskProocessArrayList)) {
            modelSamplingTaskProocessBiz.updateBatchById(taskProocessArrayList);
        }
        //修改打样任务状态
        if (CollUtil.isNotEmpty(updateTaskList)) {
            modelSamplingTaskBiz.updateBatchById(updateTaskList);
            handleSaveOrUpdateSample(updateTaskList);
        }

        // 同步确认日期到样衣进度表
        this.sampleClothingProgressOrderConfirmTime(userId, userName, modelDevelopOrderGroups);

        return true;
    }

    /**
     * 确认数据校验
     *
     * @param modelDevelopOrderGroups 确认数据
     */
    private void checkModelSizeQuantity(List<ModelDevelopOrderGroup> modelDevelopOrderGroups) {
        List<ModelDetailSize> developOrderDetails = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder()
                .sampleingTaskIdList(modelDevelopOrderGroups.stream().map(ModelDevelopOrderGroup::getSampleingTaskId).distinct().toList())
                .articleNoList(modelDevelopOrderGroups.stream().map(ModelDevelopOrderGroup::getArticleNo).distinct().toList())
                .build());
        if (CollUtil.isEmpty(developOrderDetails)) {
            throw new ServiceException("确认的数据查询不到细码订单数据");
        }
        Map<String, List<ModelDetailSize>> orderIdAndArticleGroup = developOrderDetails.stream().filter(m -> m.getQuantity() != null && m.getQuantity() > 0).collect(Collectors.groupingBy(g -> g.getSampleingTaskId() + "_" + g.getArticleNo()));
        if (modelDevelopOrderGroups.size() != orderIdAndArticleGroup.size()) {
            throw new ServiceException("确认数据有误,部分待确认货号没有订单信息");
        }
    }

    /**
     * 获取订单细码数据
     *
     * @param modifyDto 修改dto
     * @return {@link List }<{@link ModelDevelopOrderGroup }>
     */
    private List<ModelDevelopOrderGroup> getDevelopOrderGroupList(ModelDevelopOrderGroupModifyDto modifyDto) {
        // 查询订单细码任务数据
        List<ModelDevelopOrderGroup> orderGroups = modelDevelopOrderGroupBiz.queryList(
                ModelDevelopOrderGroupQueryDto.builder().idList(modifyDto.getIdList()).build());
        if (CollUtil.isEmpty(orderGroups)) {
            throw new ServiceException("查询不到订单细码任务数据");
        }

        boolean hasConfirmed = orderGroups.stream()
                .anyMatch(ModelDevelopOrderGroup::getConfirmStatus);
        if (hasConfirmed) {
            throw new ServiceException("含有已确认的订单细码任务数据");
        }

        return orderGroups;
    }


    /**
     * 同步批量确认开发订单货号表
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean ctBatchConfirm(ModelDevelopOrderGroupModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getIdList())) {
            throw new ServiceException("请选择要确认的数据");
        }
        List<ModelDevelopOrderGroup> developOrderGroupList = getDevelopOrderGroupList(modifyDto);
        checkModelSizeQuantity(developOrderGroupList);
        List<ModelDevelopOrderGroup> orderGroups = new ArrayList<>(developOrderGroupList.size());

        Set<String> samplingTaskIdSet = new HashSet<>();
        for (ModelDevelopOrderGroup group : developOrderGroupList) {
            ModelDevelopOrderGroup newGroup = new ModelDevelopOrderGroup();
            newGroup.setId(group.getId());
            newGroup.setConfirmStatus(Boolean.TRUE);
            orderGroups.add(newGroup);
            samplingTaskIdSet.add(group.getSampleingTaskId());
        }

        // 查询对应的打样任务
        List<String> samplingTaskIdList = new ArrayList<>(samplingTaskIdSet);
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder()
                .idList(samplingTaskIdList).build());
        List<ModelDetailSize> detailSizeList = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder()
                .sampleingTaskIdList(samplingTaskIdList).build());
        // 更新对应的打样任务细码数据
        if (CollUtil.isNotEmpty(detailSizeList) && CollUtil.isNotEmpty(modelSamplingTasks)) {
            List<String> articleNoList = detailSizeList.stream().map(ModelDetailSize::getArticleNo).distinct().toList();
            handleDetailBarcode(modelSamplingTasks, detailSizeList, articleNoList);
        }

        return modelDevelopOrderGroupBiz.updateBatchById(orderGroups);
    }

    /**
     * 更新样衣进度表 ：确认订单时间
     */
    private void sampleClothingProgressOrderConfirmTime(String userId, String userName, List<ModelDevelopOrderGroup> modelDevelopOrderGroups) {
        // 获取所有涉及的 modelId
        Set<String> modelIdSet = modelDevelopOrderGroups.stream()
                .map(ModelDevelopOrderGroup::getModelId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        LocalDateTime confirmContractDate = LocalDateTime.now();
        for (String modelId : modelIdSet) {
            eventPublisher.publishEvent(new ModelDevelopOrderConfirmedEvent(this, modelId, userId, userName, confirmContractDate));
        }
    }

    /**
     * 获取计划开始时间
     */
    private static LocalDate getLocalDate(Integer planBeginTime, Integer planBeginType, ModelSamplingTask samplingTask) {

        LocalDate dateTime = null;
        //设置计划开始时间
        if (planBeginTime != null && samplingTask != null) {
            //更新计划开始时间
            if (PlanRemindTypeEnum.CREATE_ORDRE_AFTER.getCode().equals(planBeginType)) {
                //创建订单后
                LocalDateTime localDateTime = samplingTask.getCreateTime().plusDays(planBeginTime);
                dateTime = localDateTime.toLocalDate();
            } else if (PlanRemindTypeEnum.PROCESS_DEVELOP_AFTER.getCode().equals(planBeginType)) {
                //流程开发后(订单确认当前时间)
                dateTime = LocalDate.now().plusDays(planBeginTime);
            } else if (PlanRemindTypeEnum.DELIVERY_TIME_BEFORE.getCode().equals(planBeginType)
                    && samplingTask.getDeliveryTime() != null) {
                //交期提前
                dateTime = samplingTask.getDeliveryTime().minusDays(planBeginTime);
            }
        }
        return dateTime;
    }

    @Override
    public void handleSyncRepeatTaskConfirmation(List<ModelSamplingTask> updateTaskList, List<String> filterArticleNos) {
        handleBomAndEmbroidery(updateTaskList, true, filterArticleNos);
    }

    /**
     * 1、修改打样任务状态
     * 2、修改开发订单状态
     * 3、修改二维码表(生成样衣码数据)
     *
     * @param updateTaskList 开发订单修改
     */
    @Override
    public void handleSaveOrUpdateSample(List<ModelSamplingTask> updateTaskList) {
        handleBomAndEmbroidery(updateTaskList, false, null);
    }

    /**
     * 处理开发订单数据
     */
    @Override
    public void handleDetailBarcode(List<ModelSamplingTask> updateTaskList, List<ModelDetailSize> detailSizeList, List<String> articleNoList) {
        //处理需要处理的货号任务数据
        Map<String, Map<String, List<ModelDetailSize>>> developOrderMap = detailSizeList.stream().collect(Collectors.groupingBy(ModelDetailSize::getSampleingTaskId, Collectors.groupingBy(g -> g.getArticleNo() + "-" + g.getMeasure())));
        //查询样衣码(条码数据)
        List<String> modelSamplingTaskIdList = updateTaskList.stream().map(ModelSamplingTask::getId).toList();
        //查询二维码进行比对删除 （现有的数据）
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().articleNoList(articleNoList).sampleingTaskIdList(modelSamplingTaskIdList).build());
        List<ModelDetailBarcode> modelDetailBarcodes = modelDetailBarcodeBiz.queryList(ModelDetailBarcodeQueryDto.builder().articleNoList(articleNoList).sampleingTaskIdList(modelSamplingTaskIdList).build());
        //款条码表 根据货号-尺码 分组
        Map<String, ModelBarcode> taskIdAndArticleNoAndMeasureMap = getTaskIdAndArticleNoAndMeasureMap(modelBarcodes);

        // 未入库的详情码数据
        Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroup = getModelDetailBarcodeGroup(modelDetailBarcodes);
        // 入库的详情码数据
        Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroupStore = getModelDetailBarcodeGroupStore(modelDetailBarcodes);
        //新增条码
        List<ModelBarcodeAddDto> barcodeAddDtos = new ArrayList<>();
        //新增样衣码
        List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList = new ArrayList<>();
        //删除不必要的样衣码
        List<String> delModelBarcodeIdList = new ArrayList<>();
        List<String> delModelDetailBarcodeIdList = new ArrayList<>();
        //比对数据
        List<String> datakeyList = new ArrayList<>();
        //遍历修改的开发订单
        updateTaskList.forEach(m -> {
            handleData(articleNoList, m, developOrderMap, modelDetailBarcodeGroup, modelDetailBarcodeGroupStore, datakeyList, taskIdAndArticleNoAndMeasureMap, barcodeAddDtos, delModelDetailBarcodeIdList, detailBarcodeAddDtoList);
        });


        // 数据库现存的款条码数据key 货号-尺寸
        List<String> keyList = taskIdAndArticleNoAndMeasureMap.keySet().stream().toList();
        // datakeyList 前端页面传过来的key  需要过滤下有没有没有传过来的 没有的话 就说明数量为0 要删除之前的款条码数据
        List<String> deletKeyList = keyList.stream().filter(f -> !datakeyList.contains(f)).toList();
        for (String s : deletKeyList) {
            ModelBarcode modelBarcode = taskIdAndArticleNoAndMeasureMap.get(s);
            // 如果下面存在没有入过库详情码的 可以直接删除   如果有入库 就不能删除
            if (!modelDetailBarcodeGroupStore.containsKey(modelBarcode.getId())) {
                delModelBarcodeIdList.add(modelBarcode.getId());
                if (modelDetailBarcodeGroup.containsKey(modelBarcode.getId())) {
                    List<ModelDetailBarcode> modelDetailBarcodes1 = modelDetailBarcodeGroup.get(modelBarcode.getId());
                    delModelDetailBarcodeIdList.addAll(modelDetailBarcodes1.stream().map(ModelDetailBarcode::getId).toList());
                }
            }
        }

        //新增款条码、样衣码数
        if (CollUtil.isNotEmpty(barcodeAddDtos) && !barcodeAddDtos.isEmpty()) {
            modelBarcodeBiz.batchAdd(barcodeAddDtos);
        }
        if (CollUtil.isNotEmpty(detailBarcodeAddDtoList) && !detailBarcodeAddDtoList.isEmpty()) {
            modelDetailBarcodeBiz.batchAdd(detailBarcodeAddDtoList);
        }
        //删除修改后的款条码样衣码数据
        if (CollUtil.isNotEmpty(delModelBarcodeIdList) && !delModelBarcodeIdList.isEmpty()) {
            modelBarcodeBiz.removeBatchByIds(delModelBarcodeIdList);
        }
        //删除修改后的样衣码数据
        if (CollUtil.isNotEmpty(delModelDetailBarcodeIdList) && !delModelDetailBarcodeIdList.isEmpty()) {
            modelDetailBarcodeBiz.removeBatchByIds(delModelDetailBarcodeIdList);
        }
    }

    private void handleData(List<String> articleNoList, ModelSamplingTask m, Map<String, Map<String, List<ModelDetailSize>>> developOrderMap, Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroup, Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroupStore, List<String> datakeyList, Map<String, ModelBarcode> taskIdAndArticleNoAndMeasureMap, List<ModelBarcodeAddDto> barcodeAddDtos, List<String> delModelDetailBarcodeIdList, List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList) {
        //没有不进行处理数据
        Map<String, List<ModelDetailSize>> modelDetailSizeMeasureMap = developOrderMap.get(m.getId());
        if (CollUtil.isEmpty(modelDetailSizeMeasureMap)) {
            //处理在库样衣细码数据，以及更新货号状态
            handleStockModelDetail(articleNoList, m, modelDetailBarcodeGroup, modelDetailBarcodeGroupStore);
            return;
        }

        //内部处理样衣编码数据
        List<ModelDetailBarcodeAddDto> modelDetailBarcodeAddDtos = new ArrayList<>();

        //查询样衣码
        modelDetailSizeMeasureMap.forEach((articleNoAndMeasure, modelDetailSizes) -> {
            String key = m.getId() + "-" + articleNoAndMeasure;
            datakeyList.add(key);

            //查询条码是否存在
            ModelBarcode modelBarcode = taskIdAndArticleNoAndMeasureMap.get(m.getId() + "-" + articleNoAndMeasure);
            //之前没新增生成过二维码,直接全量新增
            if (ObjectUtil.isEmpty(modelBarcode)) {
                //modelDetailSizes 这个里面包含多个尺码类型(多个尺码类型合并为一个款尺码条码)
                ModelDetailSize modelDetailSize = modelDetailSizes.get(0);
                //生成款条码数据
                ModelBarcodeAddDto barcodeAddDto = ModelBarcodeAddDto.builder().build();
                barcodeAddDtos.add(barcodeAddDto);
                BeanUtil.copyProperties(modelDetailSize, barcodeAddDto);
                barcodeAddDto.setCreator(null);
                barcodeAddDto.setCreateName(null);
                barcodeAddDto.setUpdater(null);
                barcodeAddDto.setUpdateName(null);
                barcodeAddDto.setUpdateTime(null);
                barcodeAddDto.setSampleingTaskId(m.getId());
                barcodeAddDto.setQuantity(modelDetailSizes.stream().mapToInt(ModelDetailSize::getQuantity).sum());
                //款条码id
                barcodeAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                //生成款详情码数据
                for (int i = 0; i < barcodeAddDto.getQuantity(); i++) {
                    ModelDetailBarcodeAddDto detailBarcodeAddDto = ModelDetailBarcodeAddDto.builder().build();
                    modelDetailBarcodeAddDtos.add(detailBarcodeAddDto);
                    BeanUtil.copyProperties(barcodeAddDto, detailBarcodeAddDto);
                    detailBarcodeAddDto.setQuantity(1);
                    detailBarcodeAddDto.setModelBarcodeId(barcodeAddDto.getId());
                    detailBarcodeAddDto.setSampleingTaskId(m.getId());
                    //尺码下的样衣排序
                    detailBarcodeAddDto.setMeasureSort(i + 1);
                }
            } else {

                int barcodeQuantity = modelBarcode.getQuantity();
                int detailSizeQuantity = modelDetailSizes.stream().mapToInt(ModelDetailSize::getQuantity).sum();
                //新的细码数量  -  老的细码数量
                int difference = detailSizeQuantity - barcodeQuantity;
                if (difference > 0) {

                    // 大于0 则需要新增详情码数据，并更新款条码的最新数量
                    modelBarcode.setQuantity(detailSizeQuantity);
                    modelBarcodeBiz.updateById(modelBarcode);
                    // 循环差值 新增详情码数据
                    for (int i = 0; i < difference; i++) {
                        ModelDetailBarcodeAddDto detailBarcodeAddDto = ModelDetailBarcodeAddDto.builder().build();
                        modelDetailBarcodeAddDtos.add(detailBarcodeAddDto);
                        BeanUtil.copyProperties(modelBarcode, detailBarcodeAddDto);
                        detailBarcodeAddDto.setModelBarcodeId(modelBarcode.getId());
                        detailBarcodeAddDto.setCreator(null);
                        detailBarcodeAddDto.setCreateName(null);
                        detailBarcodeAddDto.setUpdater(null);
                        detailBarcodeAddDto.setUpdateName(null);
                        detailBarcodeAddDto.setUpdateTime(null);
                        detailBarcodeAddDto.setQuantity(1);
                        detailBarcodeAddDto.setSampleingTaskId(m.getId());
                        //历史递增的样衣尺码顺序
                        detailBarcodeAddDto.setMeasureSort(modelBarcode.getQuantity() + i + 1);
                    }
                } else if (difference < 0) {
                    //difference 是负数 要先调整为正数
                    difference = Math.abs(difference);
                    // 差值小于0 需要删除详情码数据 并更新最新款条码数量
                    modelBarcode.setQuantity(detailSizeQuantity);
                    modelBarcodeBiz.updateById(modelBarcode);

                    if (modelDetailBarcodeGroup.containsKey(modelBarcode.getId())) {
                        List<ModelDetailBarcode> detailBarcodes = modelDetailBarcodeGroup.get(modelBarcode.getId());
                        // 随机删除没有入库的款详情码数据
                        int i = 1;
                        for (ModelDetailBarcode detailBarcode : detailBarcodes) {
                            if (i > difference) {
                                break;
                            }
                            delModelDetailBarcodeIdList.add(detailBarcode.getId());
                            i++;
                        }
                    }
                }
            }
        });

        //生成样衣码数据
        if (CollUtil.isNotEmpty(modelDetailBarcodeAddDtos)) {
            //样衣编号优化(按照款式来查询统计数据)
            //编号变更(递增)
            long totoalCount = modelDetailBarcodeBiz.totoalCount(ModelDetailBarcodeQueryDto.builder().modelCode(m.getModelCode()).build()) + 1;
            AtomicLong atomicCout = new AtomicLong(totoalCount);
            modelDetailBarcodeAddDtos.forEach(f -> f.setSampleNo(f.getModelCode() + String.format("%05d", atomicCout.getAndIncrement())));
            detailBarcodeAddDtoList.addAll(modelDetailBarcodeAddDtos);
        }
    }

    private static Map<String, List<ModelDetailBarcode>> getModelDetailBarcodeGroupStore(List<ModelDetailBarcode> modelDetailBarcodes) {
        Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroupStore;
        if (CollUtil.isNotEmpty(modelDetailBarcodes)) {
            modelDetailBarcodeGroupStore = modelDetailBarcodes.stream().filter(s -> (Boolean.TRUE).equals(s.getStockStuts())).collect(Collectors.groupingBy(ModelDetailBarcode::getModelBarcodeId));
        } else {
            modelDetailBarcodeGroupStore = new HashMap<>();
        }
        return modelDetailBarcodeGroupStore;
    }

    private static Map<String, List<ModelDetailBarcode>> getModelDetailBarcodeGroup(List<ModelDetailBarcode> modelDetailBarcodes) {
        Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroup;
        if (CollUtil.isNotEmpty(modelDetailBarcodes)) {
            modelDetailBarcodeGroup = modelDetailBarcodes.stream().filter(s -> (Boolean.FALSE).equals(s.getStockStuts())).collect(Collectors.groupingBy(ModelDetailBarcode::getModelBarcodeId));
        } else {
            modelDetailBarcodeGroup = new HashMap<>();
        }
        return modelDetailBarcodeGroup;
    }

    private static Map<String, ModelBarcode> getTaskIdAndArticleNoAndMeasureMap(List<ModelBarcode> modelBarcodes) {
        Map<String, ModelBarcode> taskIdAndArticleNoAndMeasureMap;
        if (CollUtil.isNotEmpty(modelBarcodes)) {
            taskIdAndArticleNoAndMeasureMap = modelBarcodes.stream().collect(Collectors.toMap(m -> m.getSampleingTaskId() + "-" + m.getArticleNo() + "-" + m.getMeasure(), Function.identity()));
        } else {
            taskIdAndArticleNoAndMeasureMap = new HashMap<>();
        }
        return taskIdAndArticleNoAndMeasureMap;
    }

    /**
     * 处理款条码数据
     */
    private void handleStockModelDetail(List<String> articleNoList, ModelSamplingTask m, Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroup, Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroupStore) {
        //删除历史的样衣码以及详情码数据
        List<String> deleteBarcodeId = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelDetailBarcodeGroup)) {
            //删除未入库的款条码以及详情码数据
            List<ModelDetailBarcode> detailBarcodeList = modelDetailBarcodeGroup.values().stream().flatMap(List::stream).toList();
            modelDetailBarcodeBiz.removeBatchByIds(detailBarcodeList);
            //需要删除的款条码数据
            deleteBarcodeId.addAll(modelDetailBarcodeGroup.keySet().stream().toList());
        }

        //已经入过库的数据
        List<ModelDetailSize> modelDetailSizes = new ArrayList<>();
        //修改款条码数据
        List<ModelBarcode> updateBarcodeList = new ArrayList<>();
        //新增数据
        if (CollUtil.isNotEmpty(modelDetailBarcodeGroupStore)) {
            Map<String, List<ModelDetailBarcode>> measureGroup = modelDetailBarcodeGroupStore.values().stream().flatMap(List::stream).collect(Collectors.groupingBy(ModelDetailBarcode::getMeasure));
            //如果细码数据被删除了，将这些数据插入进去，防止细码数据删除之后没数据，细码又有数据
            //新增细码数据
            measureGroup.forEach((measure, modelDetailBarcodeList) -> {
                ModelDetailBarcode detailBarcode = modelDetailBarcodeList.get(0);
                //新增数据
                modelDetailSizes.add(ModelDetailSize
                        .builder()
                        .colorGroupId(detailBarcode.getColorGroupId())
                        .modelId(detailBarcode.getModelId())
                        .modelCode(detailBarcode.getModelCode())
                        .measure(measure)
                        .measureType(PdmModelDetailSizeType.ROUTINE.getCode())
                        .sampleingTaskId(m.getId())
                        .articleNo(detailBarcode.getArticleNo())
                        .colorName(detailBarcode.getColorName())
                        .quantity(modelDetailBarcodeList.size())
                        .build());
                //不需要删除的条码数据
                deleteBarcodeId.remove(detailBarcode.getModelBarcodeId());

                //更新条码数据
                updateBarcodeList.add(ModelBarcode
                        .builder()
                        .id(detailBarcode.getModelBarcodeId())
                        .quantity(modelDetailSizes.size())
                        .build());

            });
        }
        //新增明细码数据
        if (CollUtil.isNotEmpty(modelDetailSizes)) {
            modelDetailSizeBiz.saveBatch(modelDetailSizes);
        }
        //删除条码数据
        if (CollUtil.isNotEmpty(deleteBarcodeId)) {
            modelBarcodeBiz.removeBatchByIds(deleteBarcodeId);
        }
        //更新条码数据
        if (CollUtil.isNotEmpty(updateBarcodeList)) {
            modelBarcodeBiz.updateBatchById(updateBarcodeList);
        }

        //更新任务货号状态(查询全部的数据，如果没有细码数据了，则将货号确认状态更改为未确认状态)
        //查询该开发订单的全部细码数据(这里没进来只有一条数据，不会说有多条的，这里去一个就可以)
        if (CollUtil.isEmpty(modelDetailSizes)) {
            //查询任务确认状态，将其更改未确认状态
            List<ModelDevelopOrderGroup> developOrderGroups = modelDevelopOrderGroupBiz.queryList(ModelDevelopOrderGroupQueryDto.builder().articleNoList(articleNoList).sampleingTaskId(m.getId()).build());
            developOrderGroups.forEach(f -> f.setConfirmStatus(Boolean.FALSE));
            modelDevelopOrderGroupBiz.updateBatchById(developOrderGroups);
        }
    }

    /**
     * 处理BOM、印绣花及条码数据
     * <p>
     * 该方法是开发订单确认后的核心处理逻辑，负责根据打样任务生成或更新BOM、印绣花、款条码和样衣码。
     *
     * @param updateTaskList   需要处理的打样任务列表。方法将基于这些任务的信息进行所有相关数据的生成和变更。
     * @param isSyncRepeatFlow 是否为同步复版任务流程的标志。此标志会改变印绣花数据的生成策略：
     *                         <ul>
     *                           <li>{@code true}: 同步复版流程。仅当任务是复版任务({@code repeatType=true})且备注为"带印花效果复版"时，才生成印绣花。</li>
     *                           <li>{@code false}: 常规确认流程。仅当任务不是复版任务时，才生成印绣花。</li>
     *                         </ul>
     */
    private void handleBomAndEmbroidery(List<ModelSamplingTask> updateTaskList, boolean isSyncRepeatFlow, List<String> filterArticleNos) {
        //查询该开发订单的全部细码数据
        List<ModelDetailSize> detailSizeList = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskIdList(updateTaskList.stream().map(ModelSamplingTask::getId).toList()).build());
        //需要处理的货号
        List<String> articleNoList = detailSizeList.stream().map(ModelDetailSize::getArticleNo).distinct().toList();

        //处理款条码以及样衣码数据
        handleDetailBarcode(updateTaskList, detailSizeList, articleNoList);

        //filterArticleNos = 不包含在这里面的货号不处理印绣花任务
//        if(!isSyncRepeatFlow  && CollUtil.isEmpty(filterArticleNos) && CollUtil.isNotEmpty(articleNoList)){
//            filterArticleNos = articleNoList;
//        }

        //处理bom和印绣花数据
        //新增打样任务bom
        List<ModelSamplingTaskBomAddDto> taskBomAddDtos = new ArrayList<>();
        //印绣花数据
        List<ModelSamplingTaskEmbroideryAddDto> printEmbroideryList = new ArrayList<>();
        //查询bom数据
        Map<String, List<ModelBomViewDto>> modelIdBomGroup;
        List<ModelBomViewDto> modelBomViewDtos = productModelBomClient.queryList(ModelBomQueryDto.builder().modelIdList(updateTaskList.stream().map(ModelSamplingTask::getModelId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(modelBomViewDtos)) {
            modelIdBomGroup = modelBomViewDtos.stream().collect(Collectors.groupingBy(ModelBomViewDto::getModelId));
        } else {
            modelIdBomGroup = new HashMap<>();
        }
        //查询款式
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(updateTaskList.stream().map(ModelSamplingTask::getModelId).distinct().toList()).build());
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));

        //查询开发款式印绣花数据
        Map<String, List<ModelPrintEmbroidery>> modelPrintEmbroideryGroup;
        List<ModelPrintEmbroidery> modelPrintEmbroideries = modelPrintEmbroideryBiz.queryList(ModelPrintEmbroideryQueryDto.builder().modelIdList(updateTaskList.stream().map(ModelSamplingTask::getModelId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(modelPrintEmbroideries)) {
            modelPrintEmbroideryGroup = modelPrintEmbroideries.stream().filter(f -> StrUtil.isNotBlank(f.getPartCode())).collect(Collectors.groupingBy(ModelPrintEmbroidery::getModelId));
        } else {
            modelPrintEmbroideryGroup = new HashMap<>();
        }


        //查询任务历史的bom数据
        Set<String> taskBomKeySet = getTaskBomKeySet(updateTaskList);


        //查询任务印绣花数据
        Set<String> taskEmbroideryKeySet = getEmbroideryKeySet(updateTaskList);

        //遍历修改的开发订单
//        List<String> finalFilterArticleNos = filterArticleNos;
        updateTaskList.forEach(m -> {
            //款式印绣花数据
            Map<String, List<ModelPrintEmbroidery>> partCodeAndColorEmbroideryGroup = getColorEmbroideryGroup(m, modelPrintEmbroideryGroup);

            ModelViewDto modelViewDto = modelViewDtoMap.get(m.getModelId());
            //查询bom（处理打样任务bom、印绣花数据）
            List<ModelBomViewDto> bomViewDtoList = modelIdBomGroup.get(m.getModelId());
            if (CollUtil.isNotEmpty(bomViewDtoList)) {
                bomViewDtoList.forEach(f -> {
                    List<ModelBomItemViewDto> modelBomItemList = f.getModelBomItemList();
                    for (ModelBomItemViewDto itemViewDto : modelBomItemList) {

                        String bomKey = m.getId() +
                                "_" + itemViewDto.getColourArticleNo() +
                                "_" + f.getMaterialCode() +
                                "_" + f.getMaterialName() +
                                "_" + f.getPartCode() +
                                "_" + f.getUsedPart();
                        if (taskBomKeySet.contains(bomKey)) {
                            //如果已存在历史bom,进行处理数据
                            continue;
                        }

                        //打样任务bom新增
                        ModelSamplingTaskBomAddDto taskBomAddDto = ModelSamplingTaskBomAddDto.builder().build();
                        //封样任务不需要设置物料
                        if (StrUtil.isBlank(m.getPreJobId())){
                            taskBomAddDtos.add(taskBomAddDto);
                        }
                        BeanUtil.copyProperties(f, taskBomAddDto);
                        taskBomAddDto.setCreator(null);
                        taskBomAddDto.setCreateName(null);
                        taskBomAddDto.setUpdater(null);
                        taskBomAddDto.setUpdateName(null);
                        taskBomAddDto.setUpdateTime(null);
                        taskBomAddDto.setSampleingTaskId(m.getId());
                        taskBomAddDto.setModelId(m.getModelId());
                        taskBomAddDto.setModelCode(m.getModelCode());
                        taskBomAddDto.setColorGroupId(itemViewDto.getModelColourGroupId());
                        taskBomAddDto.setArticleNo(itemViewDto.getColourArticleNo());
                        taskBomAddDto.setColorName(itemViewDto.getColourDetails());
                        taskBomAddDto.setItemColor(itemViewDto.getItemColour());
                        taskBomAddDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                        taskBomAddDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
                        taskBomAddDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                        taskBomAddDto.setStageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode());
                        taskBomAddDto.setBrandId(modelViewDto.getBrandId());
                        taskBomAddDto.setBrandName(modelViewDto.getBrandName());
                        taskBomAddDto.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());
                        taskBomAddDto.setKnitWovenName(modelViewDto.getKnitWovenDictionaryDetailName());
                        taskBomAddDto.setFabricFinish(f.getFabricFinish());
                        taskBomAddDto.setFabricFunctionality(f.getFabricFunctionality());

                        //汇总查询
                        String combinationSummary = taskBomAddDto.getMaterialCode() +
                                "_" + taskBomAddDto.getMaterialName() +
                                "_" + taskBomAddDto.getItemColor() +
                                "_" + taskBomAddDto.getFabricFunctionality()
                                + "_" + taskBomAddDto.getFabricFinish() +
                                "_" + modelViewDto.getStageDictionaryDetailCode() +
                                "-" + modelViewDto.getQuarterDictionaryDetailCode() +
                                "-" + f.getCustomerId();
                        taskBomAddDto.setCombinationSummary(combinationSummary);

                        // 判断是否需要生成印绣花数据
//                        boolean shouldGenerateEmbroidery = isShouldGenerateEmbroidery(isSyncRepeatFlow, m);

                        //生成印绣花数据（有需要印绣花的数据）(复版不可以生成印绣花任务)
                        if (!isSyncRepeatFlow && partCodeAndColorEmbroideryGroup.containsKey(taskBomAddDto.getPartCode()) && StrUtil.isNotBlank(taskBomAddDto.getPartCode())) {
                            //获取处理印绣花数据
                            getModelSamplingTaskEmbroideryAddDto(taskEmbroideryKeySet, printEmbroideryList, m, partCodeAndColorEmbroideryGroup, taskBomAddDto, modelViewDto/*, finalFilterArticleNos*/);
                        }
                    }
                });
            }
        });
        //bom数据
        if (CollUtil.isNotEmpty(taskBomAddDtos) ) {
            modelSamplingTaskBomService.batchAdd(taskBomAddDtos);
        }
        //印绣花数据
        if (CollUtil.isNotEmpty(printEmbroideryList)) {
            modelSamplingTaskEmbroideryBiz.batchAdd(printEmbroideryList);
        }
    }

//    private static boolean isShouldGenerateEmbroidery(boolean isSyncRepeatFlow, ModelSamplingTask m) {
//        boolean shouldGenerateEmbroidery = false;
//        if (isSyncRepeatFlow) {
//            //只要是复版就不新增印绣花
//            shouldGenerateEmbroidery = true;
//            // 对于同步复版任务流程，仅当备注为"带印花效果复版"时才生成
////            if (ObjUtil.equals(m.getRepeatType(), true) && "带印花效果复版".equals(m.getRepeatTypeMemo())) {
////                shouldGenerateEmbroidery = true;
////            }
//        } else {
//            // 对于其他流程（如批量确认），仅当任务不是复版任务时才生成印绣花
//            if (!ObjUtil.equals(m.getRepeatType(), true)) {
//                shouldGenerateEmbroidery = true;
//            }
//        }
//        return shouldGenerateEmbroidery;
//    }

    private static Map<String, List<ModelPrintEmbroidery>> getColorEmbroideryGroup(ModelSamplingTask m, Map<String, List<ModelPrintEmbroidery>> modelPrintEmbroideryGroup) {
        Map<String, List<ModelPrintEmbroidery>> partCodeAndColorEmbroideryGroup;
        List<ModelPrintEmbroidery> printEmbroideries = modelPrintEmbroideryGroup.get(m.getModelId());
        if (CollUtil.isNotEmpty(printEmbroideries)) {
            partCodeAndColorEmbroideryGroup = printEmbroideries.stream().collect(Collectors.groupingBy(ModelPrintEmbroidery::getPartCode));
        } else {
            partCodeAndColorEmbroideryGroup = new HashMap<>();
        }
        return partCodeAndColorEmbroideryGroup;
    }

    private Set<String> getEmbroideryKeySet(List<ModelSamplingTask> updateTaskList) {
        Set<String> taskEmbroideryKeySet;
        List<ModelSamplingTaskEmbroidery> samplingTaskEmbroideries = modelSamplingTaskEmbroideryBiz.queryList(ModelSamplingTaskEmbroideryQueryDto.builder().sampleingTaskIdList(updateTaskList.stream().map(ModelSamplingTask::getId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(samplingTaskEmbroideries)) {
            taskEmbroideryKeySet = samplingTaskEmbroideries.stream().map(m ->
                    m.getSampleingTaskId() +
                            "_" + m.getArticleNo() +
                            "_" + m.getMaterialCode() +
                            "_" + m.getMaterialName() +
                            "_" + m.getPartCode() +
                            "_" + m.getPrintEmbroideryNo() +
                            "_" + m.getPrintEmbroiderySpecification()
            ).collect(Collectors.toSet());
        } else {
            taskEmbroideryKeySet = new HashSet<>();
        }
        return taskEmbroideryKeySet;
    }

    private Set<String> getTaskBomKeySet(List<ModelSamplingTask> updateTaskList) {
        Set<String> taskBomKeySet;
        List<ModelSamplingTaskBom> modelSamplingTaskBoms = modelSamplingTaskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder().sampleingTaskIdList(updateTaskList.stream().map(ModelSamplingTask::getId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(modelSamplingTaskBoms)) {
            taskBomKeySet = modelSamplingTaskBoms.stream().map(m ->
                    m.getSampleingTaskId() +
                            "_" + m.getArticleNo() +
                            "_" + m.getMaterialCode() +
                            "_" + m.getMaterialName() +
                            "_" + m.getPartCode() +
                            "_" + m.getUsedPart()
            ).collect(Collectors.toSet());
        } else {
            taskBomKeySet = new HashSet<>();
        }
        return taskBomKeySet;
    }

    /**
     * 获取印绣花数据
     */
    private void getModelSamplingTaskEmbroideryAddDto(Set<String> taskEmbroideryKeySet, List<ModelSamplingTaskEmbroideryAddDto> printEmbroideryList,
                                                      ModelSamplingTask m,
                                                      Map<String, List<ModelPrintEmbroidery>> modelPrintEmbroideryGroup,
                                                      ModelSamplingTaskBomAddDto taskBomAddDto,
                                                      ModelViewDto modelViewDto/*, List<String> filterArticleNos*/) {
        List<ModelPrintEmbroidery> embroideries = modelPrintEmbroideryGroup.get(taskBomAddDto.getPartCode());
        //印绣花数据
        for (ModelPrintEmbroidery printEmbroidery : embroideries) {
            ModelSamplingTaskEmbroideryAddDto embroideryAddDto = ModelSamplingTaskEmbroideryAddDto
                    .builder()
                    .sampleingTaskId(m.getId())
                    .modelId(m.getModelId())
                    .modelCode(m.getModelCode())
                    .colorGroupId(taskBomAddDto.getColorGroupId())
                    .articleNo(taskBomAddDto.getArticleNo())
                    .colorName(taskBomAddDto.getColorName())
                    .materialId(taskBomAddDto.getMaterialId())
                    .materialCode(taskBomAddDto.getMaterialCode())
                    .materialName(taskBomAddDto.getMaterialName())
                    .itemColor(taskBomAddDto.getItemColor())
                    .bigCategoryCode(taskBomAddDto.getBigCategoryCode())
                    .bigCategoryName(taskBomAddDto.getBigCategoryName())
                    .printEmbroideryType(printEmbroidery.getPrintEmbroideryType())
                    .printEmbroideryNo(printEmbroidery.getPrintEmbroideryNo())
                    .printEmbroiderySpecification(printEmbroidery.getPrintEmbroiderySpecification())
                    .printEmbroiderySize(printEmbroidery.getPrintEmbroiderySize())
                    .usePart(printEmbroidery.getUsePart())
                    .partCode(printEmbroidery.getPartCode())
                    .unit(printEmbroidery.getUnit())
                    .number(printEmbroidery.getNumber())
                    .customerName(printEmbroidery.getCustomerName())
                    .temperature(printEmbroidery.getTemperature())
                    .quarterDictionaryDetailName(taskBomAddDto.getQuarterDictionaryDetailName())
                    .quarterDictionaryDetailCode(taskBomAddDto.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailName(taskBomAddDto.getStageDictionaryDetailName())
                    .stageDictionaryDetailCode(taskBomAddDto.getStageDictionaryDetailCode())
                    .brandId(taskBomAddDto.getBrandId())
                    .brandName(taskBomAddDto.getBrandName())
                    .knitWovenCode(taskBomAddDto.getKnitWovenCode())
                    .knitWovenName(taskBomAddDto.getKnitWovenName())
                    .seriesId(modelViewDto.getSeriesId())
                    .seriesName(modelViewDto.getSeriesName())
                    .businessPieceId(modelViewDto.getBusinessPieceId())
                    .businessPieceName(modelViewDto.getBusinessPieceName())
                    .productLine(modelViewDto.getProductLine())
                    .repeatType(m.getRepeatType())
                    .build();


            // 如果需要根据货号过滤，并且当前货号不在过滤列表内，则跳过
//            if (CollUtil.isNotEmpty(filterArticleNos) && !filterArticleNos.contains(embroideryAddDto.getArticleNo())) {
//                continue;
//            }

            //历史有的数据不做新增
            String embroideryKey = embroideryAddDto.getSampleingTaskId() +
                    "_" + embroideryAddDto.getArticleNo() +
                    "_" + embroideryAddDto.getMaterialCode() +
                    "_" + embroideryAddDto.getMaterialName() +
                    "_" + embroideryAddDto.getPartCode() +
                    "_" + embroideryAddDto.getPrintEmbroideryNo() +
                    "_" + embroideryAddDto.getPrintEmbroiderySpecification();
            if (!taskEmbroideryKeySet.contains(embroideryKey)) {
                printEmbroideryList.add(embroideryAddDto);
                taskEmbroideryKeySet.add(embroideryKey);
            }
        }
    }

    /**
     * 按照尺码分类-编辑细码数据
     */
    @Override
    public Boolean updateDetailSize(String param) {
        //转换数据
        JSONObject parseObject = JSON.parseObject(param);
        //校验参数
        if (!parseObject.containsKey("id") || !parseObject.containsKey("sizeType") || !parseObject.containsKey("sizeList")) {
            throw new ServiceException("参数错误");
        }

        //获取参数
        String id = parseObject.getString("id");
        String sizeType = parseObject.getString("sizeType");
        JSONArray sizeList = parseObject.getJSONArray("sizeList");
        //更新
        List<ModelDetailSize> updateDetailSizes = new ArrayList<>();
        //新增
        List<ModelDetailSize> addDetailSizes = new ArrayList<>();
        //查询分类数据
        ModelDevelopOrderGroup developOrderGroup = modelDevelopOrderGroupBiz.queryById(id);
        //查询细码数据
        Map<String, ModelDetailSize> detailSizeMap;
        //需要删除的细码数据
        List<String> deleteDetailList;
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder()
                .colorGroupId(developOrderGroup.getColorGroupId())
                .sampleingTaskId(developOrderGroup.getSampleingTaskId())
                .measureType(sizeType)
                .build());
        if (CollUtil.isNotEmpty(modelDetailSizes)) {
            //这里不校验重复key，有重复的就说明有问题
            detailSizeMap = modelDetailSizes.stream().collect(Collectors.toMap(ModelDetailSize::getMeasure, Function.identity()));
            //支持已确认的细码删除，当传入空的sizeList时删除全部细码
            deleteDetailList = modelDetailSizes.stream().map(ModelDetailSize::getId).collect(Collectors.toList());
        } else {
            detailSizeMap = new HashMap<>();
            deleteDetailList = new ArrayList<>();
        }

        HashSet<String> measureSet = new HashSet<>();
        if (CollUtil.isNotEmpty(sizeList)) {
            for (int i = 0; i < sizeList.size(); i++) {

                JSONObject size = sizeList.getJSONObject(i);
                String measure = size.getString("measure");
                if (StrUtil.isBlank(measure)) {
                    throw new ServiceException("尺码必填");
                }

                measureSet.add(size.getString("measure"));
                if (detailSizeMap.containsKey(size.getString("measure"))) {
                    ModelDetailSize modelDetailSize = detailSizeMap.get(size.getString("measure"));
                    //当已存在的尺码数量大于 修改的数量 如果已经确认的，只允许增，不允许少
                    int quantity = Objects.isNull(size.getInteger("quantity")) ? 0 : size.getInteger("quantity");
                    if (quantity > 20) {
                        throw new ServiceException("当前类型尺码数量不能大于20");
                    }
                    modelDetailSize.setQuantity(quantity);
                    updateDetailSizes.add(modelDetailSize);
                    //过滤不需要删除的数据
                    deleteDetailList.remove(modelDetailSize.getId());
                } else {
                    //新增细码数据
                    ModelDetailSize modelDetailSizeAdd = ModelDetailSize
                            .builder()
                            .colorGroupId(developOrderGroup.getColorGroupId())
                            .colorName(developOrderGroup.getColorName())
                            .articleNo(developOrderGroup.getArticleNo())
                            .measure(size.getString("measure"))
                            .modelId(developOrderGroup.getModelId())
                            .modelCode(developOrderGroup.getModelCode())
                            .quantity(Objects.isNull(size.getInteger("quantity")) ? 0 : size.getInteger("quantity"))
                            .sampleingTaskId(developOrderGroup.getSampleingTaskId())
                            .measureType(sizeType)
                            .build();

                    if (modelDetailSizeAdd.getQuantity() > 20) {
                        throw new ServiceException("当前类型尺码数量不能大于20");
                    }

                    addDetailSizes.add(modelDetailSizeAdd);
                }
            }
            //校验多个尺码重复添加
            if (measureSet.size() != sizeList.size()) {
                throw new ServiceException("重复尺码添加");
            }
        }
        //批量新增处理
        handleBatchAddOrUpdateDetail(deleteDetailList, updateDetailSizes, addDetailSizes, developOrderGroup);


        return true;
    }

    private void handleBatchAddOrUpdateDetail(List<String> deleteDetailList, List<ModelDetailSize> updateDetailSizes, List<ModelDetailSize> addDetailSizes, ModelDevelopOrderGroup developOrderGroup) {
        //删除尺码数据
        if (CollUtil.isNotEmpty(deleteDetailList)) {
            modelDetailSizeBiz.removeBatchByIds(deleteDetailList);
        }
        if (CollUtil.isNotEmpty(updateDetailSizes)) {
            modelDetailSizeBiz.updateBatchById(updateDetailSizes);
        }
        if (CollUtil.isNotEmpty(addDetailSizes)) {
            modelDetailSizeBiz.saveBatch(addDetailSizes);
        }

        developOrderGroup.setUpdateTime(LocalDateTime.now());
        //更新细码更新人(实施想要更新时间)
        modelDevelopOrderGroupBiz.updateById(developOrderGroup);

        //查询任务
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(developOrderGroup.getSampleingTaskId());
        //任务已经确认过(需要更新款条码以及样衣码数据)
        if (modelSamplingTask.getTaskStatus() != null && modelSamplingTask.getTaskStatus() == 2 && developOrderGroup.getConfirmStatus()) {
            //查询该开发订单的全部细码数据
            List<ModelDetailSize> detailSizeList = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().articleNo(developOrderGroup.getArticleNo()).sampleingTaskId(developOrderGroup.getSampleingTaskId()).build());
            //处理款条码以及样衣码数据
            handleDetailBarcode(List.of(modelSamplingTask), detailSizeList, List.of(developOrderGroup.getArticleNo()));
        }
    }

    /**
     * 导出开发订单货号表
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    @Override
    public void exportDevelopOrderGroup(ModelDevelopOrderGroupQueryDto queryDto, HttpServletResponse response) {
        modelDevelopOrderQueryGroupUtil.exportDevelopOrderGroup(queryDto, response);
    }

    /**
     * 新增开发订单
     *
     * @param addDto 新增dto
     * @return 是否成功
     */
    @Override
    public Boolean addModelDevelopOrderGroup(ModelDevelopOrderGroupAddDto addDto) {
        ModelViewDto modelViewDto = productModelClient.queryById(addDto.getModelId());
        if (modelViewDto == null) {
            throw new ServiceException("没有查询到款式数据");
        }
        addDto.setSeriesName(modelViewDto.getSeriesName());
        addDto.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());
        addDto.setBusinessPieceId(modelViewDto.getBusinessPieceId());
        addDto.setProductLine(modelViewDto.getProductLine());
        return modelDevelopOrderGroupBiz.add(addDto);
    }

    /**
     * 测量发货
     *
     * @param deliveryVo 测量发货vo
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void measureDelivery(ModelDevelopOrderGroupDeliveryVo deliveryVo) {
        // 1. 参数校验和数据准备
        DeliveryContext context = validateAndPrepareDelivery(deliveryVo);

        // 2. 批量入库
        boolean stockSuccess = processStockIn(context);
        if (!stockSuccess) {
            throw new ServiceException("入库失败");
        }

        // 3. 批量出库
        boolean stockOutSuccess = processStockOut(context);
        if (!stockOutSuccess) {
            throw new ServiceException("出库失败");
        }
    }

    /**
     * 查询尺码分组列表
     *
     * @param queryVo 查询参数
     * @return 尺码分组列表
     */
    @Override
    public List<ModelSamplingTaskQualityMeasureGetVo> querySizeGroupListBatch(ModelDevelopOrderGroupQueryVo queryVo) {
        return modelDevelopOrderQueryGroupUtil.querySizeGroupListBatch(queryVo);
    }


    /**
     * 校验参数并准备发货上下文
     *
     * @param deliveryVo 发货参数
     * @return 发货上下文，如果无需处理则返回null
     */
    private DeliveryContext validateAndPrepareDelivery(ModelDevelopOrderGroupDeliveryVo deliveryVo) {
        // 查询订单数据
        List<ModelDevelopOrderGroup> developOrderGroups = modelDevelopOrderGroupBiz.listByIds(deliveryVo.getIdList());
        if (CollectionUtil.isEmpty(developOrderGroups)) {
            throw new ServiceException("没有查询到数据");
        }

        // 校验订单确认状态
        long confirmedCount = developOrderGroups.stream()
                .filter(ModelDevelopOrderGroup::getConfirmStatus)
                .count();
        if (confirmedCount == 0) {
            throw new ServiceException("有未确认状态的订单");
        }

        // 查询库位信息
        WarehouseLocal warehouseLocal = warehouseLocalBiz.queryById(deliveryVo.getLocalId());
        if (warehouseLocal == null) {
            throw new ServiceException("没有查询到库位信息");
        }

        // 提取已确认的订单
        List<ModelDevelopOrderGroup> confirmedGroups = developOrderGroups.stream()
                .filter(ModelDevelopOrderGroup::getConfirmStatus)
                .toList();
        if (confirmedGroups.isEmpty()) {
            throw new ServiceException("没有确认状态的订单");
        }

        // 收集查询条件
        DeliveryContext context = new DeliveryContext();
        context.setWarehouseLocal(warehouseLocal);

        Set<String> sampleingTaskIds = new HashSet<>();
        Set<String> articleNos = new HashSet<>();
        Set<String> modelIds = new HashSet<>();

        confirmedGroups.forEach(group -> {
            Optional.ofNullable(group.getSampleingTaskId()).ifPresent(sampleingTaskIds::add);
            Optional.ofNullable(group.getArticleNo()).ifPresent(articleNos::add);
            Optional.ofNullable(group.getModelId()).ifPresent(modelIds::add);
        });

        // 批量查询条码数据
        List<ModelDetailBarcode> allModelDetailBarcodeList = modelDetailBarcodeBiz.queryList(
                ModelDetailBarcodeQueryDto.builder()
                        .sampleingTaskIdList(new ArrayList<>(sampleingTaskIds))
                        .articleNoList(new ArrayList<>(articleNos))
                        .modelIdList(new ArrayList<>(modelIds))
                        .build()
        );
        if (CollUtil.isEmpty(allModelDetailBarcodeList)) {
            throw new ServiceException("没有可送出的样衣");
        }

        // 提取样衣编号并查询库存状态
        List<String> sampleNoList = allModelDetailBarcodeList.stream()
                .map(ModelDetailBarcode::getSampleNo)
                .distinct()
                .toList();

        List<SampleClothingLocal> sampleClothingLocals = sampleClothingLocalBiz.queryList(
                SampleClothingLocalQueryDto.builder()
                        .sampleNoList(sampleNoList)
                        .build()
        );

        // 找出需要入库的条码（未在库存中的）
        Set<String> hasOptSampleNoSet = sampleClothingLocals.stream()
                .map(SampleClothingLocal::getSampleNo)
                .collect(Collectors.toSet());

        List<ModelDetailBarcode> targetModelDetailBarcodeList = allModelDetailBarcodeList.stream()
                .filter(f -> !hasOptSampleNoSet.contains(f.getSampleNo()))
                .toList();
        if (CollUtil.isEmpty(targetModelDetailBarcodeList)) {
            throw new ServiceException("没有可送出的样衣");
        }

        context.setTargetModelDetailBarcodeList(targetModelDetailBarcodeList);
        return context;
    }

    /**
     * 处理入库操作
     *
     * @param context 发货上下文
     * @return 是否成功
     */
    private boolean processStockIn(DeliveryContext context) {
        // 构建入库数据
        List<SampleClothingLocalPostVo> allPostVos = context.getTargetModelDetailBarcodeList().stream()
                .map(tm -> SampleClothingLocalPostVo.builder()
                        .localCode(context.getWarehouseLocal().getLocalCode())
                        .sampleNo(tm.getSampleNo())
                        .modelId(tm.getModelId())
                        .modelCode(tm.getModelCode())
                        .status(StockStatus.STOCK.getCode())
                        .build())
                .toList();
        if (CollUtil.isEmpty(allPostVos)) {
            return false;
        }

        // 执行批量入库
        Boolean stockFlg = sampleClothingLocalService.batchAdd(allPostVos);
        if (!stockFlg) {
            throw new ServiceException("入库失败");
        }

        // 校验入库结果
        List<SampleClothingLocal> stockSampleClothingLocals = sampleClothingLocalBiz.queryList(
                SampleClothingLocalQueryDto.builder()
                        .sampleNoList(context.getTargetModelDetailBarcodeList().stream()
                                .map(ModelDetailBarcode::getSampleNo)
                                .toList())
                        .status(StockStatus.STOCK.getCode())
                        .build()
        );

        if (CollUtil.isEmpty(stockSampleClothingLocals) ||
                stockSampleClothingLocals.size() != context.getTargetModelDetailBarcodeList().size()) {
            throw new ServiceException("入库失败");
        }

        context.setStockSampleClothingLocals(stockSampleClothingLocals);
        return true;
    }

    /**
     * 处理出库操作
     *
     * @param context 发货上下文
     * @return 是否成功
     */
    private boolean processStockOut(DeliveryContext context) {
        // 构建出库数据ID列表
        List<String> stockIds = context.getStockSampleClothingLocals().stream()
                .map(SampleClothingLocal::getId)
                .toList();
        if (CollUtil.isEmpty(stockIds)) {
            return false;
        }

        // 执行出库操作
        SampleClothingLocalPutVo putVo = SampleClothingLocalPutVo.builder()
                .idList(stockIds)
                .status(StockStatus.OUTBOUND.getCode())
                .memo("送出-出库")
                .build();
        return sampleClothingLocalService.inventoryDetailsOpera(putVo);
    }

    /**
     * 发货操作上下文数据
     */
    @Data
    private static class DeliveryContext {
        private WarehouseLocal warehouseLocal;
        private List<ModelDetailBarcode> targetModelDetailBarcodeList;
        private List<SampleClothingLocal> stockSampleClothingLocals;
    }
}
