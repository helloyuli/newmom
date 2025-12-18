package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataProcessConfigClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.data.MaterialType;
import com.cnatii.mom.common.enums.data.ProcessType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.pdm.*;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.add.DevelopProblemItemAddDto;
import com.cnatii.mom.common.pdm.dto.add.NodeOperationRecordAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDevelopOrderGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import com.cnatii.mom.common.product.client.PreSampleMaterialManagementClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.event.ModelSamplingTaskCompleteEvent;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskProocessMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskBomService;
import com.cnatii.mom.pdm.service.ModelSamplingTaskProocessService;
import com.cnatii.mom.pdm.service.WorkTeamService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskProocessPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskProocessGetVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import com.cnatii.mom.pdm.vo.poi.EasyPoiModelPunchingTaskVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskProocessQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式打样任务流程配置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class ModelSamplingTaskProocessServiceImpl implements ModelSamplingTaskProocessService {

    @Resource
    private ModelSamplingTaskProocessBiz biz;

    @Resource
    private ModelSamplingTaskBiz taskBiz;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private SewingPickMaterialBiz sewingPickMaterialBiz;

    @Resource
    private ModelSamplingTaskAllocationBiz modelSamplingTaskAllocationBiz;

    @Resource
    private SeamingReportBiz seamingReportBiz;

    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;

    @Resource
    private WorkTeamService workTeamService;

    @Resource
    private ModelConfirmBiz modelConfirmBiz;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private DevelopProblemBiz developProblemBiz;

    @Resource
    private DevelopProblemItemBiz developProblemItemBiz;

    @Resource
    private DataProcessConfigClient dataProcessConfigClient;

    @Resource
    private NodeOperationRecordBiz nodeOperationRecordBiz;

    @Resource
    private ModelPrintEmbroideryBiz printEmbroideryBiz;

    @Resource
    private ModelSamplingTaskBomBiz modelSamplingTaskBomBiz;

    @Resource
    private ModelSamplingTaskEmbroideryBiz modelSamplingTaskEmbroideryBiz;

    @Resource
    private WorkTeamBiz workTeamBiz;

    @Resource
    private ModelSamplingTaskBomService modelSamplingTaskBomService;

    @Resource
    private ModelDetailBarcodeBiz modelDetailBarcodeBiz;

    @Resource
    private ApplicationEventPublisher eventPublisher;

    @Resource
    private ModelSamplingTaskQualityMeasureBiz modelSamplingTaskQualityMeasureBiz;

    @Resource
    private ModelDevelopOrderGroupBiz orderGroupBiz;

    @Resource
    private ModelBarcodeBiz modelBarcodeBiz;


    @Resource
    private PreSampleMaterialManagementClient preSampleMaterialManagementClient;


    private final String SEAMING_TYPE = "缝制";
    private final String MARKER_TYPE = "唛架";
    private final String DEVELOP_TYPE = "版师";
    private final String TRIM_TYPE = "裁剪";
    private final String MATERIAL_TYPE = "面料收货";
    private final String ACCESSORY_TYPE = "辅料收货";

    @Resource
    private DataDictionaryDetailClient dictDetailClient;

    /**
     * 提交完成
     *
     * @param putVo
     * @return
     */
    @Override
    public Boolean complete(ModelSamplingTaskProocessPutVo putVo) {

        //会存在多个页面没刷新点击完成，如果这样的话返回成功即可
        ModelSamplingTaskProocess samplingTaskProocess = biz.queryById(putVo.getId());

        ModelSamplingTaskProocessModifyDto taskProocessModifyDto = ModelSamplingTaskProocessModifyDto
                .builder()
                .id(putVo.getId())
                .modelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode())
                .uploadFile(putVo.getUploadFile()).updater(LoginHelper.getUserId()).updateName(LoginHelper.getNickname())
                .updateTime(LocalDateTime.now())
                .actualFinishTime(LocalDateTime.now())
                .confirmUserId(LoginHelper.getUserId())
                .confirmUserName(LoginHelper.getNickname())
                .build();

        Boolean updateFlg = biz.update(taskProocessModifyDto);

        //新增问题描述
        addProblemDescribe(putVo, samplingTaskProocess);

        //刷新打样任务当前流程节点
        refreshTaskProcessNode(putVo);


        return updateFlg;
    }

    private Boolean addProblemDescribe(ModelSamplingTaskProocessPutVo putVo, ModelSamplingTaskProocess samplingTaskProocess) {
        if (StrUtil.isBlank(putVo.getProblemDescribe())) {
            return Boolean.FALSE;
        }
        DevelopProblem developProblem = developProblemBiz.queryByModel(DevelopProblemQueryDto.builder().modelId(samplingTaskProocess.getModelId()).build());
        if (ObjectUtil.isEmpty(developProblem)) {
            ModelViewDto modelViewDto = productModelClient.queryById(samplingTaskProocess.getModelId());
            developProblem = DevelopProblem.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .modelId(samplingTaskProocess.getModelId())
                    .modelCode(samplingTaskProocess.getModelCode())
                    .brandId(modelViewDto.getBrandId())
                    .brandName(modelViewDto.getBrandName())
                    .styleClassifyId(modelViewDto.getStyleClassifyId())
                    .styleClassifyName(modelViewDto.getStyleClassifyName())
                    .quarterCode(modelViewDto.getQuarterDictionaryDetailCode())
                    .quarterName(modelViewDto.getQuarterDictionaryDetailName())
                    .stageCode(modelViewDto.getStageDictionaryDetailCode())
                    .stageName(modelViewDto.getStageDictionaryDetailName())
                    .reproduceTimes(modelViewDto.getReproduceTimes())
                    .build();
            developProblemBiz.save(developProblem);
        }
        if (StrUtil.isNotBlank(putVo.getProblemReasonCode())) {
            DataDictionaryDetailViewDto dictView = dictDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder()
                    .dictionaryCode(SelectDataSource.PROBLEM_REASON.getCode())
                    .dictCode(putVo.getProblemReasonCode()).build());
            if (dictView != null) {
                putVo.setProblemReasonName(dictView.getDictName());
            }
        }
        DevelopProblemItemAddDto problemItemAddDto = DevelopProblemItemAddDto.builder()
                .developProblemId(developProblem.getId())
                .dataProcessConfigId(samplingTaskProocess.getDataProcessConfigId())
                .problemDescribe(putVo.getProblemDescribe())
                .dataProcessConfigId(samplingTaskProocess.getDataProcessConfigId())
                .processName(samplingTaskProocess.getProcessName())
                .problemReasonCode(putVo.getProblemReasonCode())
                .problemReasonName(putVo.getProblemReasonName())
                .build();
        return developProblemItemBiz.add(problemItemAddDto);

    }

    /**
     * app提交完成任务节点状态
     *
     * @param putVo
     * @return
     */
    @Override
    public Boolean appComplete(ModelSamplingTaskProocessPutVo putVo) {
        ModelSamplingTask modelSamplingTask = getModelSamplingTask(putVo);
        String sampleingTaskId = putVo.getSampleingTaskId();
        //查询货号
        List<ModelColourGroupViewDto> groupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelId(modelSamplingTask.getModelId()).build());
        Map<String, ModelColourGroupViewDto> colourGroupViewDtoMap = groupViewDtos.stream().collect(Collectors.toMap(ModelColourGroupViewDto::getId, Function.identity()));

        String currentProcessNode = putVo.getCurrentProcessNode();
        ModelSamplingTaskProocessQueryDto samplingTaskProocessQueryDto = ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(sampleingTaskId).build();
        if (StrUtil.isNotBlank(currentProcessNode)) {
            samplingTaskProocessQueryDto.setDataProcessConfigIdList(Arrays.stream(currentProcessNode.split(",")).toList());
        } else {
            samplingTaskProocessQueryDto.setDataProcessConfigIdList(Arrays.stream(modelSamplingTask.getCurrentProcessNode().split(",")).toList());
        }
        List<ModelSamplingTaskProocess> samplingTaskProocessList = biz.queryList(samplingTaskProocessQueryDto);


        if (CollUtil.isEmpty(samplingTaskProocessList)) {
            throw new ServiceException("查询不到任务的流程配置");
        }


        //获取已经确认的货号
        Map<String, List<NodeOperationRecord>> nodeOperationRecordGroup = new HashMap<>();
        List<NodeOperationRecord> nodeOperationRecords = nodeOperationRecordBiz.queryList(NodeOperationRecordQueryDto
                .builder()
                .sampleingTaskId(sampleingTaskId)
                .taskProocessIdList(samplingTaskProocessList.stream().map(ModelSamplingTaskProocess::getDataProcessConfigId).distinct().toList())
                .build());
        if (CollUtil.isNotEmpty(nodeOperationRecords)) {
            Map<String, List<NodeOperationRecord>> nodeMap = nodeOperationRecords.stream().collect(Collectors.groupingBy(g -> g.getTaskProocessId() + "," + g.getSampleingTaskId(), Collectors.toList()));
            nodeOperationRecordGroup.putAll(nodeMap);
        }

        // 备注信息回填
        remark(putVo, samplingTaskProocessList);

        List<NodeOperationRecordAddDto> recordAddDtos = new ArrayList<>();

        //批量修改
        samplingTaskProocessList.forEach(samplingTaskProocess -> {

            HashSet<String> checkColorIdSet = new HashSet<>(putVo.getColorGroupIdList());
            if (nodeOperationRecordGroup.containsKey(samplingTaskProocess.getDataProcessConfigId() + "," + sampleingTaskId)) {
                List<NodeOperationRecord> operationRecords = nodeOperationRecordGroup.get(samplingTaskProocess.getDataProcessConfigId() + "," + sampleingTaskId);
                Set<String> colorIdSet = operationRecords.stream().map(NodeOperationRecord::getColorGroupId).collect(Collectors.toSet());
                checkColorIdSet.addAll(colorIdSet);
            }

            //流程确认状态设置
            if (checkColorIdSet.size() == colourGroupViewDtoMap.size()) {
                samplingTaskProocess.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
            } else {
                samplingTaskProocess.setModelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode());
            }

            //实际开始时间设置
            if (samplingTaskProocess.getActualStartTime() == null) {
                samplingTaskProocess.setActualStartTime(LocalDateTime.now());
            }

            samplingTaskProocess.setUploadFile(putVo.getUploadFile());
            samplingTaskProocess.setUpdater(LoginHelper.getUserId());
            samplingTaskProocess.setUpdateName(LoginHelper.getUsername());
            samplingTaskProocess.setUpdateTime(LocalDateTime.now());
            samplingTaskProocess.setActualFinishTime(LocalDateTime.now());


            //新增货号确认数据
            putVo.getColorGroupIdList().forEach(colorGroupId -> {

                ModelColourGroupViewDto colourGroupViewDto = colourGroupViewDtoMap.get(colorGroupId);

                NodeOperationRecordAddDto nodeOperationRecordAddDto = NodeOperationRecordAddDto.builder()
                        .sampleingTaskId(samplingTaskProocess.getSampleingTaskId())
                        .colorGroupId(colorGroupId)
                        .colourArticleNo(colourGroupViewDto.getColourArticleNo())
                        .colorGroupName(colourGroupViewDto.getColourDetails())
                        .taskProocessId(samplingTaskProocess.getDataProcessConfigId())
                        .taskProcessName(samplingTaskProocess.getProcessName())
                        .completionTime(LocalDateTime.now())
                        .modelId(putVo.getModelId())
//                        .dataProcessConfigId(sampleingTaskProocessGetVo.getDataProcessConfigId())
                        .build();
                recordAddDtos.add(nodeOperationRecordAddDto);
            });
        });
        biz.updateBatchById(samplingTaskProocessList);

        //新增确认节点
        nodeOperationRecordBiz.batchAdd(recordAddDtos);

        if (CollUtil.isNotEmpty(samplingTaskProocessList.stream().filter(f -> "版师".equals(f.getProcessName())).toList())) {
            //判断是否有印绣花
            List<ModelPrintEmbroidery> modelPrintEmbroideries = printEmbroideryBiz.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(modelSamplingTask.getModelId()).build());
            if (CollUtil.isEmpty(modelPrintEmbroideries)) {
                ModelSamplingTaskProocess taskProocess = biz.queryByModel(ModelSamplingTaskProocessQueryDto.builder()
                        .sampleingTaskId(sampleingTaskId).processName("印绣花").build());
                if (ObjectUtil.isNotEmpty(taskProocess)) {
                    ModelSamplingTaskProocess samplingTaskProocess = taskProocess.setOpenFlag(false);
                    biz.updateById(samplingTaskProocess);
                }
            }
            //判断是否有特殊工艺
            ModelViewDto modelViewDto = productModelClient.queryById(modelSamplingTask.getModelId());
            if (StrUtil.isBlank(modelViewDto.getSpecialProcess())) {
                ModelSamplingTaskProocess taskProocess = biz.queryByModel(ModelSamplingTaskProocessQueryDto.builder()
                        .sampleingTaskId(sampleingTaskId).processName("烫/膜/激光").build());
                if (ObjectUtil.isNotEmpty(taskProocess)) {
                    ModelSamplingTaskProocess samplingTaskProocess = taskProocess.setOpenFlag(false);
                    biz.updateById(samplingTaskProocess);
                }
            }
        }

        ModelSamplingTaskProocess samplingTaskProcess = samplingTaskProocessList.get(0);
//        // 判断未点击确认的色组
//        addNodeOperationRecord(putVo, sampleingTaskId, samplingTaskProcess.getDataProcessConfigId());


        //如果没有全部确认的色组,则不处理下一步数据
        if (!samplingTaskProcess.getModelTaskFlag().equals(SamplingTaskProocessStatus.COMPLETE.getCode())) {
            return true;
        }

        //取任意一个id给下面的方法使用
        putVo.setId(samplingTaskProcess.getId());

        return this.complete(putVo);
    }

    private ModelSamplingTask getModelSamplingTask(ModelSamplingTaskProocessPutVo putVo) {
        if (StrUtil.isBlank(putVo.getSampleingTaskId())) {
            throw new ServiceException("任务和流程节点不能为空");
        }
//        //查询任务拿出当前任务存在的流程节点
        ModelSamplingTask modelSamplingTask = taskBiz.queryById(putVo.getSampleingTaskId());
        if (Objects.isNull(modelSamplingTask)) {
            throw new ServiceException("打样任务不存在");
        }
        if (StrUtil.isBlank(modelSamplingTask.getModelId())) {
            throw new ServiceException("打样任务款式id为空");
        }
        if (CollUtil.isEmpty(putVo.getColorGroupIdList())) {
            throw new ServiceException("当前未选择货号:colorGroupIdList");
        }
        return modelSamplingTask;
    }

    private void remark(ModelSamplingTaskProocessPutVo putVo, List<ModelSamplingTaskProocess> samplingTaskProocessList) {
        if (StrUtil.isNotBlank(putVo.getMemo())) {
            // 回填进度跟踪表的面辅料备注信息
            List<ModelColourGroupModifyDto> modelColourGroupModifyDtoList = new ArrayList<>();
            if (CollUtil.isNotEmpty(samplingTaskProocessList)) {
                List<String> modelIdList = samplingTaskProocessList.stream().filter(s -> s.getProcessName().contains("面料") || s.getProcessName().contains("辅料")).map(ModelSamplingTaskProocess::getModelId).distinct().toList();
                if (CollUtil.isNotEmpty(modelIdList)) {
                    List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
                    Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap = new HashMap<>();
                    if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
                        modelColourGroupMap = modelColourGroupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId));
                    }
                    for (ModelSamplingTaskProocess modelSamplingTaskProocess : samplingTaskProocessList) {
                        if (modelColourGroupMap.containsKey(modelSamplingTaskProocess.getModelId())) {
                            for (ModelColourGroupViewDto modelColourGroupViewDto : modelColourGroupMap.get(modelSamplingTaskProocess.getModelId())) {
                                ModelColourGroupModifyDto modelColourGroupModifyDto = new ModelColourGroupModifyDto();
                                modelColourGroupModifyDto.setId(modelColourGroupViewDto.getId());
                                if (modelSamplingTaskProocess.getProcessName().contains("面料")) {
                                    modelColourGroupModifyDto.setFabricRemarks(putVo.getMemo());
                                } else if (modelSamplingTaskProocess.getProcessName().contains("辅料")) {
                                    modelColourGroupModifyDto.setAuxiliaryMaterialRemarks(putVo.getMemo());
                                }
                                modelColourGroupModifyDtoList.add(modelColourGroupModifyDto);
                            }
                        }
                    }
                }
            }
            if (CollUtil.isNotEmpty(modelColourGroupModifyDtoList)) {
                productModelColourGroupClient.updateBatchById(modelColourGroupModifyDtoList);
            }
        }
    }

    /**
     * 添加节点操作记录
     *
     * @param putVo              把vo
     * @param sampleingTaskId    采样任务id
     * @param currentProcessNode 当前流程节点
     * @author lifuhao
     * @date 2025/02/13 16:55:42
     */
    private void addNodeOperationRecord(ModelSamplingTaskProocessPutVo putVo, String sampleingTaskId, String currentProcessNode) {
        List<String> colorIdList = new ArrayList<>();
        Map<String, String> colorMap = new HashMap<>();
        if (CollUtil.isNotEmpty(putVo.getColorList())) {
            for (ObjectNode objectNode : putVo.getColorList()) {
                String colorId = objectNode.get("colorGroupId").asText();
                String colorGroupName = objectNode.get("colorGroupName").asText();
                colorIdList.add(colorId);
                colorMap.put(colorId, colorGroupName);
            }
        }
        ModelSamplingTaskProocess samplingTaskProcess = biz.queryById(currentProcessNode);
        if (samplingTaskProcess == null) {
            return;
        }
        if (CollUtil.isNotEmpty(colorIdList)) {
            List<NodeOperationRecord> nodeOperationRecords = nodeOperationRecordBiz.queryList(NodeOperationRecordQueryDto.builder()
                    .sampleingTaskId(sampleingTaskId).colorGroupIdList(colorIdList).taskProocessId(currentProcessNode).build());
            List<String> colorList = nodeOperationRecords.stream().map(NodeOperationRecord::getColorGroupId).toList();

            // 过滤出没有点击确认的色组
            List<String> needConfirmColorList = colorIdList.stream().filter(f -> !colorList.contains(f)).toList();
            if (CollUtil.isNotEmpty(needConfirmColorList)) {
                // 新增确认记录
                List<NodeOperationRecordAddDto> nodeOperationRecordList = new ArrayList<>();
                for (String colorId : needConfirmColorList) {
                    NodeOperationRecordAddDto n = new NodeOperationRecordAddDto();
                    n.setSampleingTaskId(sampleingTaskId);
                    n.setColorGroupId(colorId);
                    n.setColorGroupName(colorMap.getOrDefault(colorId, ""));
                    n.setCompletionTime(LocalDateTime.now());
                    n.setTaskProocessId(currentProcessNode);
                    n.setTaskProcessName(samplingTaskProcess.getProcessName());

                    nodeOperationRecordList.add(n);
                }
                if (CollUtil.isNotEmpty(nodeOperationRecordList)) {
                    nodeOperationRecordBiz.batchAdd(nodeOperationRecordList);
                }
            }
        }
    }


    /**
     * app确认完成查询提交的节点计划时间
     *
     * @param queryVo
     * @return
     */
    @Override
    public ModelSamplingTaskProocessGetVo queryComplete(ModelSamplingTaskProocessQueryVo queryVo) {
        String sampleingTaskId = queryVo.getSampleingTaskId();
        if (StrUtil.isBlank(sampleingTaskId)) {
            throw new ServiceException("任务不能为空");
        }
        //查询任务拿出当前任务存在的流程节点
        ModelSamplingTask modelSamplingTask = taskBiz.queryById(sampleingTaskId);

        ModelSamplingTaskProocess samplingTaskProocess = biz.queryByModel(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(sampleingTaskId).likeDefaultResponsibilityPersonId(LoginHelper.getUserId()).dataProcessConfigIdList(Arrays.stream(modelSamplingTask.getCurrentProcessNode().split(",")).toList()).build());
        if (ObjectUtil.isEmpty(samplingTaskProocess)) {
            throw new ServiceException("查询不到任务的流程配置");
        }
        //转换映射关系

        return ModelSamplingTaskProocessMapper.INSTANCE.entity2Vo(samplingTaskProocess);
    }

    /**
     * 根据任务查询流程配置节点
     *
     * @param queryModelSamplingTaskProocessVo
     * @return
     */
    @Override
    public Object queryTaskProocessNode(ModelSamplingTaskProocessQueryVo queryModelSamplingTaskProocessVo) {
        //校验任务id是否传入
        if (StrUtil.isBlank(queryModelSamplingTaskProocessVo.getSampleingTaskId())) {
            throw new ServiceException("任务不能为空");
        }
        List<ModelSamplingTaskProocess> samplingTaskProocessList = getSamplingTaskProocesses(queryModelSamplingTaskProocessVo);


        //查询任务
        ModelSamplingTask modelSamplingTask = taskBiz.queryById(queryModelSamplingTaskProocessVo.getSampleingTaskId());
        //查询款式
        ModelViewDto modelViewDto = productModelClient.queryById(modelSamplingTask.getModelId());


        ObjectNode createNode = JsonUtils.createJson();
        createNode.put("status", "finish");
        createNode.put("title", "创建任务");
        List<ObjectNode> createDescription = new ArrayList<>();
        createDescription.add(JsonUtils.createJson().put("name", "创建任务"));

        createDescription.add(JsonUtils.createJson().put("name", modelSamplingTask.getCreateName()));
        createDescription.add(JsonUtils.createJson().put("name", "创建时间").put("value", CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, modelSamplingTask.getCreateTime())));
        createDescription.add(JsonUtils.createJson().put("name", "跟单人").put("value", modelViewDto.getMerchandiserName()));
        createNode.putPOJO("description", createDescription);
        List<ObjectNode> objectNodes = new ArrayList<>();
        objectNodes.add(createNode);

        //将数据转换组装
        samplingTaskProocessList.forEach(f -> {
            ObjectNode node = JsonUtils.createJson();
            objectNodes.add(node);

            node.put("status", SamplingTaskProocessStatus.getStatusNameByCode(f.getModelTaskFlag()));
            node.put("title", f.getProcessName());

            //缝制校验(缝制分配、缝制分配已领料、缝制分配全部领料、完成)
            if (f.getProcessName().equals(SEAMING_TYPE)) {
                List<ModelSamplingTaskAllocation> taskAllocations = modelSamplingTaskAllocationBiz.queryList(ModelSamplingTaskAllocationQueryDto.builder().sampleingTaskId(f.getSampleingTaskId()).build());
                if (CollUtil.isEmpty(taskAllocations)) {
                    List<ObjectNode> description = new ArrayList<>();
                    description.add(JsonUtils.createJson().put("name", "待分配"));
                    description.add(JsonUtils.createJson().put("name", "上线时间").put("value", "待排产"));
                    node.putPOJO("description", description);
                } else {
                    LocalDate launchDate = getLaunchDate(f);
                    //查看缝制报工
                    int totalAuditQuantity = getTotalAuditQuantity(f);
                    //查询细码数量全部
                    int modelTotalQuantity = getModelTotalQuantity(modelSamplingTask);
                    //查询班组数据
                    String teamNamAndLeaderNameJoin = getTeamNamAndLeaderNameJoin(taskAllocations);
                    List<ObjectNode> description = new ArrayList<>();
                    description.add(JsonUtils.createJson().put("name", teamNamAndLeaderNameJoin));
                    description.add(JsonUtils.createJson().put("name", "上线时间").put("value", launchDate == null ? "" : launchDate.toString()));

                    //预计下线时间取班组计划天数最大的来计算
                    Optional<ModelSamplingTaskAllocation> taskAllocation = taskAllocations.stream().filter(fPlanDay -> fPlanDay.getPlanDays() != null).max(Comparator.comparing(ModelSamplingTaskAllocation::getPlanDays));
                    if (taskAllocation.isPresent() && launchDate != null) {
                        Integer planDays = taskAllocation.get().getPlanDays();
                        description.add(JsonUtils.createJson().put("name", "预计下线时间").put("value", launchDate.plusDays(planDays).toString()));
                    }
                    //缝制名称需要更新
                    if (totalAuditQuantity > 0) {
                        node.put("title", f.getProcessName() + "(" + totalAuditQuantity + "/" + modelTotalQuantity + ")");

                        //如果缝制报工审核数量大于 任务总数，计算预计下线时间、实际上线时间、实际下线时间
                        if (totalAuditQuantity >= modelTotalQuantity) {
                            handleTime(f, description);

                        }

                    }
                    node.putPOJO("description", description);

                }
            } else {
                //如果是印绣花，责任人为空，则将款式确认人填充印绣花
                handleYXH(f, modelSamplingTask);
                // 如果是面料收货 则不显示计划开始时间和计划完成时间
                if (MATERIAL_TYPE.equals(f.getProcessName())) {
                    List<ObjectNode> description = new ArrayList<>();
                    description.add(JsonUtils.createJson().put("name", f.getDefaultResponsibilityPersonName()));
                    description.add(JsonUtils.createJson().put("name", "实际完成时间").put("value", f.getActualFinishTime() != null ? CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, f.getActualFinishTime()) : ""));
                    node.putPOJO("description", description);
                } else {
                    List<ObjectNode> description = new ArrayList<>();
                    description.add(JsonUtils.createJson().put("name", f.getDefaultResponsibilityPersonName()));
                    //todo 计划开始时间和结束时间还未确定是 + 多少天还是干嘛，因为缝制、齐套是需要提前的
                    description.add(JsonUtils.createJson().put("name", "计划开始时间").put("value", CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, modelSamplingTask.getCreateTime().plusDays(f.getPlanBeginTime() != null ? f.getPlanBeginTime() : 0))));
                    description.add(JsonUtils.createJson().put("name", "计划完成时间").put("value", CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, modelSamplingTask.getCreateTime().plusDays(f.getPlanFinishTime() != null ? f.getPlanFinishTime() : 0))));
                    description.add(JsonUtils.createJson().put("name", "实际完成时间").put("value", f.getActualFinishTime() != null ? CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, f.getActualFinishTime()) : ""));
                    node.putPOJO("description", description);
                }
            }
        });

        ObjectNode endNode = JsonUtils.createJson();
        objectNodes.add(endNode);
        endNode.put("title", "完成");
        handleStatus(modelSamplingTask, endNode);


        return objectNodes;
    }

    private void handleTime(ModelSamplingTaskProocess f, List<ObjectNode> description) {
        SeamingReportQueryDto reportQueryDto = SeamingReportQueryDto.builder().sampleingTaskId(f.getSampleingTaskId()).reportStatus(SeamingReportStatus.ADOPT.getCode()).build();
        reportQueryDto.setSortColumn("+createTime");
        SeamingReport startSeamingReport = seamingReportBiz.queryByModel(reportQueryDto);
        if (startSeamingReport != null) {
            description.add(JsonUtils.createJson().put("name", "实际上线时间").put("value", CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, startSeamingReport.getCreateTime())));
        }
        reportQueryDto = SeamingReportQueryDto.builder().sampleingTaskId(f.getSampleingTaskId()).reportStatus(SeamingReportStatus.ADOPT.getCode()).build();
        reportQueryDto.setSortColumn("+createTime");
        SeamingReport endSeamingReport = seamingReportBiz.queryByModel(reportQueryDto);
        if (endSeamingReport != null) {
            description.add(JsonUtils.createJson().put("name", "实际下线时间").put("value", CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, endSeamingReport.getCreateTime())));
        }
    }

    private static void handleStatus(ModelSamplingTask modelSamplingTask, ObjectNode endNode) {
        if (modelSamplingTask.getSamplingStatus().equals(SamplingTaskStatus.COMPLETE.getCode())) {
            endNode.put("status", "finish");
        } else {
            endNode.put("status", "process");
        }
    }

    private void handleYXH(ModelSamplingTaskProocess f, ModelSamplingTask modelSamplingTask) {
        if ("印绣花".equals(f.getProcessName()) && StrUtil.isBlank(f.getDefaultResponsibilityPersonName())) {
            ModelConfirm modelConfirm = modelConfirmBiz.queryByModel(ModelConfirmQueryDto.builder().modelId(modelSamplingTask.getModelId()).confirmType(1).build());
            if (ObjectUtil.isNotEmpty(modelConfirm)) {
                f.setDefaultResponsibilityPersonName(modelConfirm.getCreateName());
            }
        }
    }

    private LocalDate getLaunchDate(ModelSamplingTaskProocess f) {
        //查询缝制领料
        SewingPickMaterialQueryDto materialQueryDto = SewingPickMaterialQueryDto.builder().sampleingTaskId(f.getSampleingTaskId()).build();
        //查询领料的第一条数据
        materialQueryDto.setSortColumn("+createTime");
        SewingPickMaterial pickMaterial = sewingPickMaterialBiz.queryByModel(materialQueryDto);
        LocalDate launchDate = null;
        if (ObjectUtil.isNotEmpty(pickMaterial)) {
            launchDate = pickMaterial.getCreateTime().toLocalDate();
        }
        return launchDate;
    }

    private String getTeamNamAndLeaderNameJoin(List<ModelSamplingTaskAllocation> taskAllocations) {
        List<WorkTeamGetVo> workTeamGetVos = workTeamService.queryList(WorkTeamQueryDto.builder().idList(taskAllocations.stream().map(ModelSamplingTaskAllocation::getWorkTeamId).collect(Collectors.toList())).build());
        String teamNamAndLeaderNameJoin = "";
        if (CollUtil.isNotEmpty(workTeamGetVos)) {
            teamNamAndLeaderNameJoin = workTeamGetVos.stream().map(m -> m.getTeamName() + "(" + m.getLeaderName() + ")").collect(Collectors.joining(","));
        }
        return teamNamAndLeaderNameJoin;
    }

    private int getModelTotalQuantity(ModelSamplingTask modelSamplingTask) {
        int modelTotalQuantity = 0;
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelId(modelSamplingTask.getModelId()).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)) {
            modelTotalQuantity = modelDetailSizes.stream().mapToInt(ModelDetailSize::getQuantity).sum();
        }
        return modelTotalQuantity;
    }

    private int getTotalAuditQuantity(ModelSamplingTaskProocess f) {
        int totalAuditQuantity = 0;
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().reportStatus(SeamingReportStatus.ADOPT.getCode()).sampleingTaskId(f.getSampleingTaskId()).build());
        if (CollUtil.isNotEmpty(seamingReports)) {
            totalAuditQuantity = seamingReports.stream().mapToInt(SeamingReport::getAuditQuantity).sum();
        }
        return totalAuditQuantity;
    }

    private List<ModelSamplingTaskProocess> getSamplingTaskProocesses(ModelSamplingTaskProocessQueryVo queryModelSamplingTaskProocessVo) {
        ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(queryModelSamplingTaskProocessVo.getSampleingTaskId()).build();
        proocessQueryDto.setOpenFlag(Boolean.TRUE);
        proocessQueryDto.setSortColumn("+sortNum");
        List<ModelSamplingTaskProocess> samplingTaskProocessList = biz.queryList(proocessQueryDto);
        if (CollUtil.isEmpty(samplingTaskProocessList)) {
            throw new ServiceException("当前任务没有启用的流程配置");
        }
        return samplingTaskProocessList;
    }


    @Override
    public Object taQueryTaskProocessNode(ModelSamplingTaskProocessQueryVo queryModelSamplingTaskProocessVo) {
        //校验任务id是否传入
        if (StrUtil.isBlank(queryModelSamplingTaskProocessVo.getSampleingTaskId())) {
            throw new ServiceException("任务不能为空");
        }

        List<ModelSamplingTaskProocess> samplingTaskProocessList = getSamplingTaskProocesses(queryModelSamplingTaskProocessVo);
        //查询任务
        ModelSamplingTask modelSamplingTask = taskBiz.queryById(queryModelSamplingTaskProocessVo.getSampleingTaskId());
        ObjectNode createNode = JsonUtils.createJson();
        createNode.put("status", "finish");
        createNode.put("title", "创建任务");
        List<ObjectNode> createDescription = new ArrayList<>();
        createDescription.add(JsonUtils.createJson().put("name", "创建任务"));

        createDescription.add(JsonUtils.createJson().put("name", modelSamplingTask.getCreateName()));
        createDescription.add(JsonUtils.createJson().put("name", "创建时间").put("value", CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, modelSamplingTask.getCreateTime())));
        List<ModelSamplingTaskProocess> taskProocesses = samplingTaskProocessList.stream().filter(f -> DataProcessConfigType.DEVELOP_ORDER.getCode().equals(f.getProcessCode())).toList();
        if (CollUtil.isNotEmpty(taskProocesses)) {
            createDescription.add(JsonUtils.createJson().put("name", "跟单人").put("value", taskProocesses.get(0).getDefaultResponsibilityPersonName()));
        } else {
            createDescription.add(JsonUtils.createJson().put("name", "跟单人").put("value", ""));
        }
        createNode.putPOJO("description", createDescription);
        List<ObjectNode> objectNodes = new ArrayList<>();
        objectNodes.add(createNode);

        samplingTaskProocessList = samplingTaskProocessList.stream().filter(f -> !DataProcessConfigType.DEVELOP_ORDER.getCode().equals(f.getProcessCode())).toList();
        //将数据转换组装
        samplingTaskProocessList.forEach(f -> {
            ObjectNode node = JsonUtils.createJson();
            objectNodes.add(node);

            node.put("status", SamplingTaskProocessStatus.getStatusNameByCode(f.getModelTaskFlag()));
            node.put("title", f.getProcessName());

            List<ObjectNode> description = new ArrayList<>();
            //使用确认用户名
            description.add(JsonUtils.createJson().put("name", StrUtil.isBlank(f.getConfirmUserName()) ? f.getDefaultResponsibilityPersonName() : f.getConfirmUserName()));
            //有交期数据
            description.add(JsonUtils.createJson().put("name", "计划开始时间").put("value", f.getPlanBeginDateTime() != null ? CommonDateUtils.parseDateToStr(f.getPlanBeginDateTime()) : ""));
            description.add(JsonUtils.createJson().put("name", "计划完成时间").put("value", f.getPlanFinishDateTime() != null ? CommonDateUtils.parseDateToStr(f.getPlanFinishDateTime()) : ""));
            description.add(JsonUtils.createJson().put("name", "实际完成时间").put("value", f.getActualFinishTime() != null ? CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, f.getActualFinishTime()) : ""));
            node.putPOJO("description", description);
        });

        ObjectNode endNode = JsonUtils.createJson();
        objectNodes.add(endNode);
        endNode.put("title", "完成");

        boolean anyMatch = samplingTaskProocessList.stream().anyMatch(f -> f.getModelTaskFlag().equals(SamplingTaskProocessStatus.COMPLETE.getCode()) && DataProcessConfigType.SIGN_FOR.getCode().equals(f.getProcessCode()));
        if (modelSamplingTask.getSamplingStatus().equals(SamplingTaskStatus.COMPLETE.getCode()) || anyMatch) {
            endNode.put("status", "finish");
        } else {
            endNode.put("status", "process");
        }


        return objectNodes;
    }


    /**
     * 更新打样任务流程配置
     *
     * @param modifyDtoList 更新数据
     * @return 返回结果
     */

    @Override
    public Boolean batchUpdate(List<ModelSamplingTaskProocessModifyDto> modifyDtoList) {
        //校验完成不能编辑
        Set<String> processesIdSet;
        List<ModelSamplingTaskProocess> modelSamplingTaskProocesses = biz.queryList(ModelSamplingTaskProocessQueryDto.builder().modelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode()).idList(modifyDtoList.stream().map(ModelSamplingTaskProocessModifyDto::getId).collect(Collectors.toList())).build());
        if (CollUtil.isNotEmpty(modelSamplingTaskProocesses)) {
            processesIdSet = modelSamplingTaskProocesses.stream().map(ModelSamplingTaskProocess::getId).collect(Collectors.toSet());
        } else {
            processesIdSet = new HashSet<>();
        }

        ModelSamplingTaskProocess samplingTaskProocess = biz.queryById(modifyDtoList.get(0).getId());
        ModelSamplingTask modelSamplingTask = taskBiz.queryById(samplingTaskProocess.getSampleingTaskId());

        //查询任务
        Map<String, String> accountIdAndNameMap = new HashMap<>();
        List<String> userIdList = modifyDtoList.stream().filter(f -> f.getResponsibilityPersonIdList() != null).flatMap(f -> f.getResponsibilityPersonIdList().stream()).toList();
        if (CollUtil.isNotEmpty(userIdList)) {
            List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
            accountIdAndNameMap.putAll(accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName)));
        }

        List<ModelSamplingTaskProocessModifyDto> proocessModifyDtos = new ArrayList<>();
        modifyDtoList.forEach(f -> {
            //完成的不做处理
            if (processesIdSet.contains(f.getId())) {
                return;
            }
            //默认责任人name
            if (CollUtil.isNotEmpty(f.getResponsibilityPersonIdList())) {
                //默认责任人id
                f.setDefaultResponsibilityPersonId(String.join(",", f.getResponsibilityPersonIdList()));
                String defaultResponsibilityPersonName = f.getResponsibilityPersonIdList().stream().map(accountIdAndNameMap::get).collect(Collectors.joining(","));
                f.setDefaultResponsibilityPersonName(defaultResponsibilityPersonName);
            } else {
                f.setDefaultResponsibilityPersonId("");
                f.setDefaultResponsibilityPersonName("");
            }
            proocessModifyDtos.add(f);
        });
        List<ModelSamplingTaskProocess> modelSamplingTaskProocessList = ModelSamplingTaskProocessMapper.INSTANCE.modifyDtoList2Entity(proocessModifyDtos);
        boolean updateFlg = biz.updateBatchById(modelSamplingTaskProocessList);

        ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).build();
        proocessQueryDto.setOpenFlag(Boolean.TRUE);
        proocessQueryDto.setNeModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
        proocessQueryDto.setSortColumn("+sortNum");
        List<ModelSamplingTaskProocess> taskProocessList = biz.queryList(proocessQueryDto);
        if (CollUtil.isEmpty(taskProocessList)) {
            modelSamplingTask.setCurrentProcessNode("");
            modelSamplingTask.setDefaultResponsibilityPersonId("");
        } else {
            setModelSamplingTask(taskProocessList, modelSamplingTask);
        }
        taskBiz.updateById(modelSamplingTask);


        return updateFlg;
    }

    private static void setModelSamplingTask(List<ModelSamplingTaskProocess> taskProocessList, ModelSamplingTask modelSamplingTask) {
        // 查找面料收货节点
        ModelSamplingTaskProocess mlshProcess = taskProocessList.stream()
                .filter(f -> Objects.equals(f.getProcessName(), NodeNameColorEnum.MLSH.getName())).findFirst().orElse(null);

        String currentProcessNode = modelSamplingTask.getCurrentProcessNode();
        Set<String> currentNodeIds = StrUtil.isNotBlank(currentProcessNode) ?
                Arrays.stream(currentProcessNode.split(",")).collect(Collectors.toSet()) : new HashSet<>();

        // 筛选出非面料收货节点
        List<ModelSamplingTaskProocess> nonMlshProcesses = taskProocessList.stream()
                .filter(f -> !Objects.equals(f.getProcessName(), NodeNameColorEnum.MLSH.getName()))
                .collect(Collectors.toList());

        ModelSamplingTaskProocess selectedProcess;
        String mlshConfigId = null;
        String mlshResponsibleId = null;

        // 如果存在面料收货节点且在当前流程中，同时还有其他节点
        if (mlshProcess != null && currentNodeIds.contains(mlshProcess.getDataProcessConfigId())
                && CollUtil.isNotEmpty(nonMlshProcesses)) {
            selectedProcess = nonMlshProcesses.get(0);
            mlshConfigId = mlshProcess.getDataProcessConfigId();
            mlshResponsibleId = mlshProcess.getDefaultResponsibilityPersonId();
        } else {
            // 否则选择第一个节点
            selectedProcess = taskProocessList.get(0);
        }


        // 相同顺序号的需要并行 所有这里要把当前相同顺序号的带过来并保存到当前流程节点
        List<ModelSamplingTaskProocess> eqSortNumList = taskProocessList.stream().filter(f -> f.getSortNum().equals(selectedProcess.getSortNum())).toList();
        if (CollUtil.isNotEmpty(eqSortNumList)) {
            Set<String> dataProcessConfigIdSet = eqSortNumList.stream().map(ModelSamplingTaskProocess::getDataProcessConfigId)
                    .filter(StrUtil::isNotBlank).collect(Collectors.toSet());
            // 添加面料收货节点配置ID（如果存在且不重复）
            if (StrUtil.isNotBlank(mlshConfigId)) {
                dataProcessConfigIdSet.add(mlshConfigId);
            }
            modelSamplingTask.setCurrentProcessNode(String.join(",", dataProcessConfigIdSet));
            // 处理责任人ID
            Set<String> responsibilityPersonIdSet = eqSortNumList.stream().map(ModelSamplingTaskProocess::getDefaultResponsibilityPersonId)
                    .filter(StrUtil::isNotBlank).flatMap(id -> Arrays.stream(id.split(","))).collect(Collectors.toSet());
            if (StrUtil.isNotBlank(mlshResponsibleId)) {
                responsibilityPersonIdSet.add(mlshResponsibleId);
            }
            modelSamplingTask.setDefaultResponsibilityPersonId(String.join(",", responsibilityPersonIdSet));
        } else {
            modelSamplingTask.setCurrentProcessNode(selectedProcess.getDataProcessConfigId());
            modelSamplingTask.setDefaultResponsibilityPersonId(selectedProcess.getDefaultResponsibilityPersonId());
        }
    }


    @Override
    public List<ModelSamplingTaskProocessGetVo> queryList(ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto) {
        queryModelSamplingTaskProocessDto.setSortColumn("+sortNum");
        //2、查询处理
        List<ModelSamplingTaskProocess> viewDtoList = biz.queryList(queryModelSamplingTaskProocessDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }

        //转换数据
        List<ModelSamplingTaskProocessGetVo> getVoList = ModelSamplingTaskProocessMapper.INSTANCE.entityList2VoList(viewDtoList);

//        List<ModelSamplingTask> modelSamplingTasks = taskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(viewDtoList.stream().map(ModelSamplingTaskProocess::getSampleingTaskId).distinct().collect(Collectors.toList())).build());
//        Map<String, ModelSamplingTask> modelSamplingTaskMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));

        //款式确认
        Map<String, List<ModelConfirm>> modelConfirmMap = new HashMap<>();
        List<String> modelIdList = getVoList.stream().map(ModelSamplingTaskProocessGetVo::getModelId).distinct().toList();
        if (CollUtil.isNotEmpty(modelIdList)) {
            //查询款式确认信息
            ModelConfirmQueryDto queryDto = ModelConfirmQueryDto.builder().modelIdList(modelIdList).confirmType(1).build();
            queryDto.setSortColumn("+modelId,-createTime");
            List<ModelConfirm> confirmViewDtos = modelConfirmBiz.queryList(queryDto);
            if (CollUtil.isNotEmpty(confirmViewDtos)) {
                modelConfirmMap = confirmViewDtos.stream().collect(Collectors.groupingBy(ModelConfirm::getModelId));
            }
        }


        //基础数据流程配置id
        Map<String, String> configIdMap;
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder().processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue()).build());
        if (CollUtil.isNotEmpty(processConfigViewDtos)) {
            configIdMap = processConfigViewDtos.stream().collect(Collectors.toMap(ProcessConfigViewDto::getId, ProcessConfigViewDto::getProcessName));
        } else {
            configIdMap = new HashMap<>();
        }


        Map<String, List<ModelConfirm>> finalModelConfirmMap = modelConfirmMap;
        Map<String, Long> modelColourGroupCountMap = new HashMap<>();
        getVoList.forEach(f -> {
            f.setKey(f.getId());
            f.setModelTaskFlagName(SamplingTaskProocessStatus.getNameByCode(f.getModelTaskFlag()));
            f.setResponsibilityPersonIdList(StrUtil.isBlank(f.getDefaultResponsibilityPersonId()) ? null : Arrays.stream(f.getDefaultResponsibilityPersonId().split(",")).collect(Collectors.toList()));
            f.setResponsibilityPersonNameList(StrUtil.isBlank(f.getDefaultResponsibilityPersonName()) ? null : Arrays.stream(f.getDefaultResponsibilityPersonName().split(",")).collect(Collectors.toList()));
            //款式确认同步印绣花的时候，已经做了特殊处理同步，这里只是做一个兼容，新数据不会走到这里面
            if ("印绣花".equals(f.getProcessName()) && StrUtil.isBlank(f.getDefaultResponsibilityPersonId()) && finalModelConfirmMap.containsKey(f.getModelId())) {
                ModelConfirm modelConfirm = finalModelConfirmMap.get(f.getModelId()).iterator().next();
                List<String> responsibilityPersonIdList = f.getResponsibilityPersonIdList();
                if (responsibilityPersonIdList == null) {
                    responsibilityPersonIdList = new ArrayList<>();
                }
                responsibilityPersonIdList.add(modelConfirm.getCreator());
                f.setResponsibilityPersonIdList(responsibilityPersonIdList);

                List<String> responsibilityPersonNameList = f.getResponsibilityPersonNameList();
                if (responsibilityPersonNameList == null) {
                    responsibilityPersonNameList = new ArrayList<>();
                }
                responsibilityPersonNameList.add(modelConfirm.getCreateName());
                f.setResponsibilityPersonNameList(responsibilityPersonNameList);
            }

//            ModelSamplingTask samplingTask = modelSamplingTaskMap.get(f.getSampleingTaskId());
            //如果已完成，不可编辑操作
            if (f.getModelTaskFlag().equals(SamplingTaskProocessStatus.COMPLETE.getCode())) {
                f.setBtnsStatus(3);
                f.setIsRowUnSelected(true);
            }

            //流程配置(写在循环里面即可,因为数据不多且不是每个都有)
            if (StrUtil.isNotBlank(f.getFrontProcessId())) {
                List<String> list = Arrays.stream(f.getFrontProcessId().split(",")).toList();
                String frontProcessIdName = list.stream().map(id -> configIdMap.getOrDefault(id, "")).collect(Collectors.joining(","));
                f.setFrontProcessIdName(frontProcessIdName);
                f.setFrontProcessIdList(list);
            }
        });


        return getVoList;
    }

    /**
     * 批量更新人员id
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/23 21:14:56
     */
    @Override
    public Boolean batchUpdatePersonId(ModelSamplingTaskProocessModifyDto modifyDto) {
        // 校验参数
        List<String> samplingTaskIdList = modifyDto.getModelSamplingTaskIdList();
        if (CollUtil.isEmpty(samplingTaskIdList)) {
            throw new ServiceException("请选择数据");
        }
        // 查询打样任务主键
        Map<String, ModelSamplingTask> modelSamplingTaskMap = getSamplingTaskMap(samplingTaskIdList);
        Map<String, ModelSamplingTaskProocess> proocessMap = new HashMap<>();
        Map<String, String> confirmMap = new HashMap<>();
        intiProcessMap(samplingTaskIdList, proocessMap, confirmMap);
        if (CollUtil.isEmpty(proocessMap)) {
            throw new ServiceException("版师流程节点都已完成无需设置");
        }

        // 查询版师信息
        AccountUserViewDto userById = accountUserClient.getUserById(modifyDto.getPatternMaker());
        if (userById == null) {
            throw new ServiceException("版师查询为空，请检查！");
        }

        List<ModelSamplingTaskProocess> updateList = new ArrayList<>();
        List<ModelSamplingTask> updateModelTaskList = new ArrayList<>();
        // 版师主键
        String userId = userById.getId();
        // 版师名称
        String userName = userById.getName();
        Set<String> modelIdSet = new HashSet<>();
        proocessMap.forEach((key, process) -> {
            process.setDefaultResponsibilityPersonId(userId);
            process.setDefaultResponsibilityPersonName(userName);
            confirmMap.put(process.getSampleingTaskId() + "-" + process.getDataProcessConfigId(), process.getDefaultResponsibilityPersonId());
            modelIdSet.add(process.getModelId());
            updateList.add(process);
            ModelSamplingTask modelSamplingTask = modelSamplingTaskMap.get(process.getSampleingTaskId());
            if (modelSamplingTask != null) {
                ModelSamplingTask updatedTask = buildUpdatedTaskWithResponsibility(modelSamplingTask, confirmMap);
                if (updatedTask != null) {
                    updateModelTaskList.add(updatedTask);
                }
            }
        });

        // 更新款式信息版师字段
        if (CollUtil.isNotEmpty(modelIdSet)) {
            productModelClient.updateBatch(modelIdSet.stream().map(id -> ModelModifyDto.builder().id(id).patternMaker(userId)
                    .patternMakerName(userName).build()).collect(Collectors.toList()));
        }

        if (CollUtil.isNotEmpty(updateList)) {
            biz.updateBatchById(updateList);
        }
        if (CollUtil.isEmpty(updateModelTaskList)) {
            throw new ServiceException("无数据更新");
        }

        return taskBiz.updateBatchById(updateModelTaskList);
    }

    /**
     *  获取打样任务信息
     *
     * @param samplingTaskIdList 打样任务id
     * @return {@link Map }<{@link String }, {@link ModelSamplingTask }>
     */
    private Map<String, ModelSamplingTask> getSamplingTaskMap(List<String> samplingTaskIdList) {
        List<ModelSamplingTask> modelSamplingTaskList = taskBiz.queryList(ModelSamplingTaskQueryDto.builder()
                .idList(samplingTaskIdList).build());
        if (CollUtil.isEmpty(modelSamplingTaskList)) {
            throw new ServiceException("打样任务查询为空，请检查！");
        }
        return modelSamplingTaskList.stream().collect(Collectors
                .toMap(ModelSamplingTask::getId, Function.identity()));
    }

    /**
     *  初始化流程节点信息
     *
     * @param samplingTaskIdList 打样任务id
     * @param proocessMap 流程节点信息
     * @param confirmMap 确认人信息
     */
    private void intiProcessMap(List<String> samplingTaskIdList, Map<String, ModelSamplingTaskProocess> proocessMap, Map<String, String> confirmMap) {
        List<ModelSamplingTaskProocess> proocessList = biz.queryList(ModelSamplingTaskProocessQueryDto
                .builder().sampleingTaskIdList(samplingTaskIdList).build());
        if (CollUtil.isEmpty(proocessList)) {
            throw new ServiceException("流程节点查询为空，请检查！");
        }
        for (ModelSamplingTaskProocess process : proocessList) {
            if (!Objects.equals(process.getModelTaskFlag(), SamplingTaskProocessStatus.COMPLETE.getCode()) &&
                    Objects.equals(NodeNameColorEnum.BS.getName(), process.getProcessName())) {
                proocessMap.put(process.getSampleingTaskId(), process);
            }

            String key = process.getSampleingTaskId() + "-" + process.getDataProcessConfigId();
            confirmMap.put(key, process.getDefaultResponsibilityPersonId());
        }
    }


    /**
     *  构建更新任务信息
     *
     * @param modelSamplingTask 打样任务
     * @param confirmMap 确认人信息
     * @return {@link ModelSamplingTask }
     */
    private ModelSamplingTask buildUpdatedTaskWithResponsibility(ModelSamplingTask modelSamplingTask,
                                                                 Map<String, String> confirmMap) {
        if (StrUtil.isBlank(modelSamplingTask.getCurrentProcessNode())) {
            return null;
        }

        Set<String> personId = new HashSet<>();
        // 处理节点列表
        List<String> nodeList = StrUtil.split(modelSamplingTask.getCurrentProcessNode(), ",");
        for (String node : nodeList) {
            String nodeKey = modelSamplingTask.getId() + "-" + node;
            String responsibilityPersonId = confirmMap.get(nodeKey);
            if (StrUtil.isNotBlank(responsibilityPersonId)) {
                personId.addAll(Set.of(responsibilityPersonId.split(",")));
            }
        }

        return ModelSamplingTask.builder().id(modelSamplingTask.getId())
                .defaultResponsibilityPersonId(String.join(",", personId)).build();
    }





    /**
     * 批量更新款式打样任务流程配置表
     *
     * @param putVo 把vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/04 09:54:04
     */
    @Override
    public Boolean batchComplete(ModelSamplingTaskProocessPutVo putVo) {
        //会存在多个页面没刷新点击完成，如果这样的话返回成功即可
        List<ModelSamplingTaskProocess> samplingTaskProocessList = biz.queryList(ModelSamplingTaskProocessQueryDto.builder().idList(putVo.getIdList()).id(putVo.getId()).build());

        // 备注信息回填
        remark(putVo, samplingTaskProocessList);

        List<ModelSamplingTaskProocess> updataList = new ArrayList<>();
        samplingTaskProocessList.forEach(f -> {
            f.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
            if (CollUtil.isNotEmpty(putVo.getUploadFileList())) {
                f.setUploadFile(putVo.getUploadFileList().get(0));
            }
            f.setUpdater(LoginHelper.getUserId());
            f.setUpdateName(LoginHelper.getNickname());
            f.setUpdateTime(LocalDateTime.now());
            f.setActualFinishTime(LocalDateTime.now());
            f.setConfirmUserId(LoginHelper.getUserId());
            f.setConfirmUserName(LoginHelper.getNickname());

            if ("版师".equals(f.getProcessName())) {
                if (putVo.getYxhOpenFlag() != null && !putVo.getYxhOpenFlag()) {
                    ModelSamplingTaskProocess modelSamplingTaskProocess = biz.queryByModel(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(f.getSampleingTaskId()).processName("印绣花").build());
                    if (ObjectUtil.isNotEmpty(modelSamplingTaskProocess)) {
                        modelSamplingTaskProocess.setOpenFlag(false);
                        updataList.add(modelSamplingTaskProocess);
                    }
                }
                if (putVo.getTmqOpenFlag() != null && !putVo.getTmqOpenFlag()) {
                    ModelSamplingTaskProocess modelSamplingTaskProocess = biz.queryByModel(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(f.getSampleingTaskId()).processName("烫/膜/激光").build());
                    if (ObjectUtil.isNotEmpty(modelSamplingTaskProocess)) {
                        modelSamplingTaskProocess.setOpenFlag(false);
                        updataList.add(modelSamplingTaskProocess);
                    }
                }
            }

        });

        // 批量更新流程配置
        biz.updateBatchById(updataList);

        Boolean updateFlg = biz.updateBatchById(samplingTaskProocessList);

        Map<String, List<String>> taskProcessMap = new HashMap<>();
        for (ModelSamplingTaskProocess taskProcess : samplingTaskProocessList) {
            //新增问题描述
            addProblemDescribe(putVo, taskProcess);

            putVo.setId(taskProcess.getId());
            //刷新打样任务当前流程节点
            refreshTaskProcessNode(putVo);

            // 发布流程完成事件
            publishModelSamplingTaskProcessCompleteMsg(taskProcess);
            String processName = taskProcess.getProcessName();
            if (Objects.equals(processName, MATERIAL_TYPE) || Objects.equals(processName, ACCESSORY_TYPE)) {
                String samplingTaskId = taskProcess.getSampleingTaskId();
                taskProcessMap.computeIfAbsent(samplingTaskId, k -> new ArrayList<>()).add(processName);
            }
        }

        // 更新打样任务对应的面料齐套状态和辅料齐套状态
        updateTaskMaterial(taskProcessMap);

        return updateFlg;
    }

    /**
     *  更新打样任务对应的面料齐套状态和辅料齐套状态
     *
     * @param taskProcessMap 节点
     */
    private void updateTaskMaterial(Map<String, List<String>> taskProcessMap) {
        if (CollUtil.isEmpty(taskProcessMap)) {
            return;
        }
        List<ModelSamplingTask> samplingTaskList = taskBiz.queryList(ModelSamplingTaskQueryDto
                .builder().idList(new ArrayList<>(taskProcessMap.keySet())).build());
        if (CollUtil.isEmpty(samplingTaskList)) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        List<ModelSamplingTask> updateList = new ArrayList<>();

        for (ModelSamplingTask task : samplingTaskList) {
            String taskId = task.getId();
            List<String> processTypes = taskProcessMap.get(taskId);
            if (CollUtil.isEmpty(processTypes)) {
                continue;
            }

            boolean updated = false;
            if (processTypes.contains(MATERIAL_TYPE)) {
                task.setFabricStatus(1);
                updated = true;
            }
            if (processTypes.contains(ACCESSORY_TYPE)) {
                task.setAccessoriesStatus(1);
                updated = true;
            }
            if (updated) {
                task.setKittingTime(now);
                updateList.add(task);
            }
        }

        if (CollUtil.isNotEmpty(updateList)) {
            taskBiz.updateBatchById(updateList);
        }
    }

    @Override
    public Boolean taBatchComplete(ModelSamplingTaskProocessPutVo putVo) {
        //会存在多个页面没刷新点击完成，如果这样的话返回成功即可
        List<ModelSamplingTaskProocess> samplingTaskProocessList = biz.queryList(ModelSamplingTaskProocessQueryDto.builder().idList(putVo.getIdList()).id(putVo.getId()).build());

//        List<ModelSamplingTaskProocess> updataList = new ArrayList<>();
        samplingTaskProocessList.forEach(f -> {
            f.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
            if (CollUtil.isNotEmpty(putVo.getUploadFileList())) {
                f.setUploadFile(putVo.getUploadFileList().get(0));
            }
            f.setUpdater(LoginHelper.getUserId());
            f.setUpdateName(LoginHelper.getNickname());
            f.setUpdateTime(LocalDateTime.now());
            f.setActualFinishTime(LocalDateTime.now());
            f.setConfirmUserId(LoginHelper.getUserId());
            f.setConfirmUserName(LoginHelper.getNickname());
            f.setMemo(putVo.getMemo());
        });

        Boolean updateFlg = biz.updateBatchById(samplingTaskProocessList);

        // 批量发布流程完成事件
        for (ModelSamplingTaskProocess taskProocess : samplingTaskProocessList) {
            publishModelSamplingTaskProcessCompleteMsg(taskProocess);
        }
        return updateFlg;
    }

    @Override
    public Boolean taComplete(ModelSamplingTaskProocessPutVo putVo) {
        //会存在多个页面没刷新点击完成，如果这样的话返回成功即可
        ModelSamplingTaskProocess samplingTaskProocess = biz.queryById(putVo.getId());

        ModelSamplingTaskProocessModifyDto taskProocessModifyDto = ModelSamplingTaskProocessModifyDto
                .builder()
                .id(putVo.getId())
                .modelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode())
                .uploadFile(putVo.getUploadFile()).updater(LoginHelper.getUserId()).updateName(LoginHelper.getNickname())
                .updateTime(LocalDateTime.now())
                .actualFinishTime(LocalDateTime.now())
                .confirmUserId(LoginHelper.getUserId())
                .confirmUserName(LoginHelper.getNickname())
                .memo(putVo.getMemo())
                .build();

        Boolean updateFlg = biz.update(taskProocessModifyDto);

        // 新查一次，确保取到最新数据
        ModelSamplingTaskProocess updatedProocess = biz.queryById(putVo.getId());
        publishModelSamplingTaskProcessCompleteMsg(updatedProocess);

        //新增问题描述
//        addProblemDescribe(putVo, samplingTaskProocess);
        return updateFlg;
    }

    /**
     * 发布流程节点完成事件
     */
    private void publishModelSamplingTaskProcessCompleteMsg(ModelSamplingTaskProocess process) {
        try {
            eventPublisher.publishEvent(
                    new ModelSamplingTaskCompleteEvent(
                            this,
                            process.getModelId(),
                            process.getProcessCode(),
                            process.getProcessName(),
                            process.getConfirmUserId(),
                            process.getConfirmUserName(),
                            process.getActualStartTime(),
                            process.getActualFinishTime(),
                            process.getCompleteTeamId(),
                            process.getCompleteTeamName()
                    )
            );
        } catch (Exception e) {
            // 可选：记录日志，避免事件异常影响主流程
            // log.error("发布流程节点完成事件失败", e);
        }
    }

    /**
     * pc-pc-打版任务(版师)
     *
     * @param queriedVo2Dto 查询条件
     * @return {@link Boolean }
     */
    @Override
    public RestResult<List<JSONObject>> patternMakerPage(ModelSamplingTaskQueryDto queriedVo2Dto) {

        //查询基础流程配置
        List<String> dataProcessConfigIdList = getDataProcessConfigIdList(DataProcessConfigType.PATTERN_MAKER.getCode());
        //查询数据
        ModelSamplingTaskProocessQueryDto proocessQueryDto = getModelSamplingTaskProocessQueryDto(queriedVo2Dto, dataProcessConfigIdList);
        if (queriedVo2Dto.getSortColumn() != null) {
            //sql注入
            proocessQueryDto.setSortColumn(queriedVo2Dto.getSortColumn());
        }

        PageInfo<ModelSamplingTaskProocessViewDto> dtoPageInfo;
        if (queriedVo2Dto.getQuarterDictionaryDetailCode() != null
                || queriedVo2Dto.getBrandId() != null
                || queriedVo2Dto.getStageDictionaryDetailCode() != null
                || queriedVo2Dto.getDevelopOrderStatus() != null
                || queriedVo2Dto.getStyleClassifyName() != null
                || queriedVo2Dto.getLikeArticleNo() != null) {
            dtoPageInfo = biz.queryTaskAndProocessPage(proocessQueryDto);
        } else {
            dtoPageInfo = biz.queryModelSamplingTaskProocessPage(proocessQueryDto);
        }

        if (dtoPageInfo == null) {
            return RestResult.success(null);
        }
        //解析数据
        List<ModelSamplingTaskProocessViewDto> pageInfoList = dtoPageInfo.getList();

        List<JSONObject> returnList = getJsonObjects(pageInfoList);
        //返回处理
        Page page = PageMapper.INSTANCE.mapping(dtoPageInfo);
        return RestResult.success(returnList, page);
    }

    /**
     * 初始化返回数据
     *
     * @param pageInfoList 分页列表
     * @return {@link List }<{@link JSONObject }>
     */
    private List<JSONObject> getJsonObjects(List<ModelSamplingTaskProocessViewDto> pageInfoList) {
        List<JSONObject> returnList = getHandleReturnList(pageInfoList, null);

        returnList.forEach(f -> {
            //打版状态名称
            if (StrUtil.isBlank(f.getString("defaultResponsibilityPersonId")) && !Objects.equals(f.getByte("modelTaskFlag"), SamplingTaskProocessStatus.COMPLETE.getCode())) {
                //1-没有责任人
                f.put("processStatusName", "待分配");
                f.put("processStatus", "0");
                //编辑员工
                f.put("btnsStatus", "1");
            } else if (Objects.equals(f.getByte("modelTaskFlag"), SamplingTaskProocessStatus.COMPLETE.getCode())) {
                //2-已完成
                f.put("processStatusName", "已完成");
                f.put("processStatus", "2");
                //空
                f.put("btnsStatus", "3");
            } else {
                //3-已分配
                f.put("processStatusName", "已分配");
                f.put("processStatus", "1");
                //编辑员工、确认完成
                f.put("btnsStatus", "2");
            }
        });
        return returnList;
    }

    /**
     * 封装查询条件
     *
     * @param queriedVo2Dto           查询dto
     * @param dataProcessConfigIdList 流程配置id列表
     * @return {@link ModelSamplingTaskProocessQueryDto }
     */
    private ModelSamplingTaskProocessQueryDto getModelSamplingTaskProocessQueryDto(ModelSamplingTaskQueryDto queriedVo2Dto, List<String> dataProcessConfigIdList) {
        ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto
                .builder()
                .modelCode(queriedVo2Dto.getModelCode())
                .dataProcessConfigIdList(dataProcessConfigIdList)
                .index(queriedVo2Dto.getIndex())
                .size(queriedVo2Dto.getSize())
                .neModelTaskFlag(SamplingTaskProocessStatus.WAIT.getCode())
                .quarterDictionaryDetailCode(queriedVo2Dto.getQuarterDictionaryDetailCode())
                .brandId(queriedVo2Dto.getBrandId())
                .stageDictionaryDetailCode(queriedVo2Dto.getStageDictionaryDetailCode())
                .developOrderStatus(queriedVo2Dto.getDevelopOrderStatus())
                .openFlag(Boolean.TRUE)
                .styleClassifyName(queriedVo2Dto.getStyleClassifyName())
                .knitWovenCode(queriedVo2Dto.getKnitWovenDictionaryDetailCode())
                .businessPieceId(queriedVo2Dto.getBusinessPieceId())
                .likeArticleNo(queriedVo2Dto.getLikeArticleNo())
//                .modelTaskFlag(queriedVo2Dto.getModelTaskFlag())
                .build();

        if (queriedVo2Dto.getProcessStatus() != null) {
            switch (queriedVo2Dto.getProcessStatus()) {
                case 0: // 筛选未分配责任人的待办任务
                    proocessQueryDto.setModelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode());
                    proocessQueryDto.setIsBankDefaultResponsibilityPersonId(Boolean.TRUE);
                    break;
                case 1: // 筛选已分配责任人的待办任务
                    proocessQueryDto.setModelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode());
                    proocessQueryDto.setIsBankDefaultResponsibilityPersonId(Boolean.FALSE);
                    break;
                case 2: // 筛选已完成的任务
                    proocessQueryDto.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
                    break;
            }
        }
        return proocessQueryDto;
    }


    /**
     * 任务代办(其他任务)
     *
     * @param queriedVo2Dto 查询条件
     * @return {@link Boolean }
     */
    @Override
    public RestResult<List<JSONObject>> waitTaskPage(ModelSamplingTaskQueryDto queriedVo2Dto) {

        //查询代办任务
        ModelSamplingTaskProocessQueryDto proocessQueryDto = getWaitTaskModelSamplingTaskProocessQueryDto(queriedVo2Dto);

        PageInfo<ModelSamplingTaskProocessViewDto> dtoPageInfo;
        if (queriedVo2Dto.getQuarterDictionaryDetailCode() != null
                || queriedVo2Dto.getBrandId() != null
                || queriedVo2Dto.getStageDictionaryDetailCode() != null
                || queriedVo2Dto.getDevelopOrderStatus() != null
                || queriedVo2Dto.getStyleClassifyName() != null
                || StrUtil.isNotBlank(queriedVo2Dto.getLikeArticleNo())
        ) {
            //sql注入
            proocessQueryDto.setSortColumn(withTableAliasMulti(queriedVo2Dto.getSortColumn(), "a"));
            dtoPageInfo = biz.queryTaskAndProocessPage(proocessQueryDto);
        } else {
            //sql注入
            proocessQueryDto.setSortColumn(queriedVo2Dto.getSortColumn());
            dtoPageInfo = biz.queryModelSamplingTaskProocessPage(proocessQueryDto);
        }



        if (dtoPageInfo == null) {
            return RestResult.success(null);
        }
        //解析数据
        List<ModelSamplingTaskProocessViewDto> pageInfoList = dtoPageInfo.getList();

        List<JSONObject> returnList = getHandleReturnList(pageInfoList, null);

        //设置按钮状态 - 支持多种状态显示
        returnList.forEach(f -> {
            Byte modelTaskFlag = f.getByte("modelTaskFlag");
            if (Objects.equals(modelTaskFlag, SamplingTaskProocessStatus.COMPLETE.getCode())) {
                f.put("processStatusName", "已完成");
                f.put("btnsStatus", "2");
            } else if (Objects.equals(modelTaskFlag, SamplingTaskProocessStatus.HAVE.getCode())) {
                f.put("processStatusName", "进行中");
                f.put("btnsStatus", "1");
            } else if (Objects.equals(modelTaskFlag, SamplingTaskProocessStatus.CROP_HAVE.getCode())) {
                f.put("processStatusName", "裁剪中");
                f.put("btnsStatus", "1");
            } else {
                f.put("processStatusName", "待生产");
                f.put("btnsStatus", "1");
            }
        });


        //返回处理
        Page page = PageMapper.INSTANCE.mapping(dtoPageInfo);
        return RestResult.success(returnList, page);
    }

    private ModelSamplingTaskProocessQueryDto getWaitTaskModelSamplingTaskProocessQueryDto(ModelSamplingTaskQueryDto queriedVo2Dto) {
        //我的任务代办的流程需要去除对应的流程，剩余的就是需要展示的任务代办数据了
        //需固定流程编码，不排后期新增流程，排除这些必要的流程就是任务代办的流程数据
        List<String> neProcessCodeList = List.of(DataProcessConfigType.DEVELOP_ORDER.getCode(),
                DataProcessConfigType.PATTERN_MAKER.getCode(),
                DataProcessConfigType.MATING.getCode(),
                DataProcessConfigType.CROP.getCode(),
                DataProcessConfigType.KITTING.getCode(),
                DataProcessConfigType.SEWING.getCode(),
                DataProcessConfigType.SIGN_FOR.getCode());

        //先查询基础流程配置id
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto
                .builder()
                .processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue())
                .neProcessCodeList(neProcessCodeList)
                .build());

        if (CollUtil.isEmpty(processConfigViewDtos)) {
            throw new ServiceException("任务代办流程未设置");
        }
        //查询数据 - 支持completeStatus状态筛选
        ModelSamplingTaskProocessQueryDto.ModelSamplingTaskProocessQueryDtoBuilder builder = ModelSamplingTaskProocessQueryDto
                .builder()
                .dataProcessConfigIdList(processConfigViewDtos.stream().map(ProcessConfigViewDto::getId).toList())
                .index(queriedVo2Dto.getIndex())
                .size(queriedVo2Dto.getSize())
                .modelCode(queriedVo2Dto.getModelCode())
                .likeDefaultResponsibilityPersonId(queriedVo2Dto.getLikeDefaultResponsibilityPersonId())
                .quarterDictionaryDetailCode(queriedVo2Dto.getQuarterDictionaryDetailCode())
                .brandId(queriedVo2Dto.getBrandId())
                .stageDictionaryDetailCode(queriedVo2Dto.getStageDictionaryDetailCode())
                .developOrderStatus(queriedVo2Dto.getDevelopOrderStatus())
                .styleClassifyName(queriedVo2Dto.getStyleClassifyName())
                .openFlag(Boolean.TRUE)
                .knitWovenCode(queriedVo2Dto.getKnitWovenDictionaryDetailCode())
                .businessPieceId(queriedVo2Dto.getBusinessPieceId())
                .likeArticleNo(queriedVo2Dto.getLikeArticleNo());

        // 根据 completeStatus 构建查询条件
        if (queriedVo2Dto.getCompleteStatus() != null) {
            if (queriedVo2Dto.getCompleteStatus()) {
                // 查询已完成的任务
                builder.modelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode()); // 2
            } else {
                // 查询未完成的任务（排除已完成状态）
                builder.neModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode()); // 排除2
            }
        } else {
            // 查询进行中的任务（原有逻辑）
            builder.modelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode()); // 1
        }

        if (CollUtil.isNotEmpty(queriedVo2Dto.getTaskFlagConfirmDateList())){
            String startActualFinishTime = queriedVo2Dto.getTaskFlagConfirmDateList().get(0) + " 00:00:00";
            String endActualFinishTime = queriedVo2Dto.getTaskFlagConfirmDateList().get(1) + " 23:59:59";
            //任务确认查询时间转换
            builder.startActualFinishTime(DateUtil.parse(startActualFinishTime).toLocalDateTime());
            builder.endActualFinishTime(DateUtil.parse(endActualFinishTime).toLocalDateTime());
        }

        ModelSamplingTaskProocessQueryDto proocessQueryDto = builder.build();
        //sql注入
        proocessQueryDto.setSortColumn(queriedVo2Dto.getSortColumn());
        return proocessQueryDto;
    }

    /**
     * 获取处理返回列表
     *
     * @param sortColumn 列
     * @param alias      别名
     * @return {@link String }
     */
    private static String withTableAlias(String sortColumn, String alias) {
        if (sortColumn == null || sortColumn.isEmpty()) {
            return sortColumn;
        }

        String sign = "";
        if (sortColumn.startsWith("-") || sortColumn.startsWith("+")) {
            sign = sortColumn.substring(0, 1);
            sortColumn = sortColumn.substring(1);
        }

        return sign + alias + "." + sortColumn;
    }

    /**
     * 多列处理
     *
     * @param sortColumn 列
     * @param alias      别名
     * @return {@link String }
     */
    public static String withTableAliasMulti(String sortColumn, String alias) {
        if (sortColumn == null || sortColumn.isEmpty()) {
            return sortColumn;
        }

        return Arrays.stream(sortColumn.split(","))
                .map(s -> withTableAlias(s.trim(), alias))
                .collect(Collectors.joining(","));
    }

    /**
     * pc-配套管理
     *
     * @param queriedVo2Dto 查询条件
     * @return {@link Boolean }
     */
    @Override
    public RestResult<List<JSONObject>> matingPage(ModelSamplingTaskQueryDto queriedVo2Dto) {
        //先查询基础流程配置id
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto
                .builder()
                .processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue())
                .processCode(DataProcessConfigType.MATING.getCode())
                .build());
        if (CollUtil.isEmpty(processConfigViewDtos)) {
            throw new ServiceException("物料配套流程配置不存在");
        }
        //查询数据
        ProcessConfigViewDto configViewDto = processConfigViewDtos.get(0);
        ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto
                .builder()
                .modelCode(queriedVo2Dto.getModelCode())
                .dataProcessConfigId(configViewDto.getId())
                .index(queriedVo2Dto.getIndex())
                .size(queriedVo2Dto.getSize())
                .neModelTaskFlag(SamplingTaskProocessStatus.WAIT.getCode())
                .quarterDictionaryDetailCode(queriedVo2Dto.getQuarterDictionaryDetailCode())
                .brandId(queriedVo2Dto.getBrandId())
                .stageDictionaryDetailCode(queriedVo2Dto.getStageDictionaryDetailCode())
                .developOrderStatus(queriedVo2Dto.getDevelopOrderStatus())
                .modelTaskFlag(queriedVo2Dto.getModelTaskFlag())
                .openFlag(Boolean.TRUE)
                .businessPieceId(queriedVo2Dto.getBusinessPieceId())
                .knitWovenCode(queriedVo2Dto.getKnitWovenDictionaryDetailCode())
                .seriesName(queriedVo2Dto.getSeriesName())
                .likeArticleNo(queriedVo2Dto.getLikeArticleNo())
                .build();
        //排序
        //sql注入
        proocessQueryDto.setSortColumn(StrUtil.blankToDefault(queriedVo2Dto.getSortColumn(), "-c.create_time"));

        PageInfo<ModelSamplingTaskProocessViewDto> dtoPageInfo;
        if (queriedVo2Dto.getQuarterDictionaryDetailCode() != null
                || queriedVo2Dto.getBrandId() != null
                || queriedVo2Dto.getStageDictionaryDetailCode() != null
                || queriedVo2Dto.getDevelopOrderStatus() != null
                || StrUtil.isNotBlank(queriedVo2Dto.getLikeArticleNo())) {
            dtoPageInfo = biz.queryArticleNoTaskAndProcessPage(proocessQueryDto);
        } else {
            dtoPageInfo = biz.queryTaskAndOrderGroupPage(proocessQueryDto);
        }
        if (dtoPageInfo == null) {
            return RestResult.success(null);
        }
        //解析数据
        List<ModelSamplingTaskProocessViewDto> pageInfoList = dtoPageInfo.getList();
        List<JSONObject> returnList = getHandleReturnList(pageInfoList, true);

        //查询物料配套流程数据
        Map<String, List<ModelSamplingTaskBom>> taskIdBomGroup = getTaskBomList(pageInfoList);


        //查询齐套、裁剪 流程
        Map<String, List<ModelSamplingTaskProocess>> cropAndKittingProcessTaskGroup = getCropAndKittingProcessTaskGroup(proocessQueryDto, pageInfoList);

        //封样任务物料进度
        Map<String, ModelSamplingTask> samplingTaskMap  = new HashMap<>();
        Map<String, List<PreSampleMaterialManagementViewDto>> preMaterialGroup = new HashMap<>();
        handleFySampleMaterial(pageInfoList, samplingTaskMap, preMaterialGroup);

        //配套流程数据特殊处理
        returnList.forEach(f -> {
            fillData(f, taskIdBomGroup, cropAndKittingProcessTaskGroup,preMaterialGroup,samplingTaskMap);

        });

        //返回处理
        Page page = PageMapper.INSTANCE.mapping(dtoPageInfo);
        return RestResult.success(returnList, page);
    }

    private void handleFySampleMaterial(List<ModelSamplingTaskProocessViewDto> pageInfoList, Map<String, ModelSamplingTask> samplingTaskMap, Map<String, List<PreSampleMaterialManagementViewDto>> preMaterialGroup) {
        List<ModelSamplingTask> modelSamplingTasks = taskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getSampleingTaskId).distinct().collect(Collectors.toList())).build());
        samplingTaskMap.putAll(modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity())));

        //查询开发订单
        List<String> prreJobIdList = modelSamplingTasks.stream().map(ModelSamplingTask::getPreJobId).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isNotEmpty(prreJobIdList)){
            List<PreSampleMaterialManagementViewDto> managementViewDtos = preSampleMaterialManagementClient.queryList(PreSampleMaterialManagementQueryDto.builder().preJobIdList(prreJobIdList).build());
            if (CollUtil.isNotEmpty(managementViewDtos)){
                preMaterialGroup.putAll(managementViewDtos.stream().collect(Collectors.groupingBy(PreSampleMaterialManagementViewDto::getPreJobId)));
            }
        }
    }

    private static void fillData(JSONObject f, Map<String, List<ModelSamplingTaskBom>> taskIdBomGroup,
                                 Map<String, List<ModelSamplingTaskProocess>> cropAndKittingProcessTaskGroup,
                                 Map<String, List<PreSampleMaterialManagementViewDto>> preMaterialGroup,
                                 Map<String, ModelSamplingTask> samplingTaskMap) {

        ModelSamplingTask modelSamplingTask = samplingTaskMap.get(f.getString("sampleingTaskId"));
        if (StrUtil.isNotBlank(modelSamplingTask.getPreJobId())){
            //配套管理，封样物料配套进度
            handleCompleteProgressByPreSampleMaterial(f, preMaterialGroup, modelSamplingTask);
        }else {
            //查询bom
            List<ModelSamplingTaskBom> modelSamplingTaskBoms = taskIdBomGroup.get(f.getString("sampleingTaskId") + "-" + f.getString("articleNo"));
            //处理物料配套情况
            handleCompleteProgress(f, modelSamplingTaskBoms);
        }


        //删除不可选中的字段
        if (f.containsKey("isRowUnSelected")) {
            f.remove("isRowUnSelected");
        }
        //计划时间
        List<ModelSamplingTaskProocess> taskProocesses = cropAndKittingProcessTaskGroup.get(f.getString("sampleingTaskId"));
        if (CollUtil.isNotEmpty(taskProocesses)) {
            //裁剪计划开始时间
            taskProocesses.forEach(otherProcess -> {
                if (DataProcessConfigType.CROP.getCode().equals(otherProcess.getProcessCode())) {
                    //裁剪计划开始时间
                    f.put("cropStartTime", otherProcess.getPlanBeginDateTime());
                    //已完成不能再继续点击裁剪
                    if (otherProcess.getModelTaskFlag().equals(SamplingTaskProocessStatus.COMPLETE.getCode())) {
                        f.put("btnsStatus", "0");
                    } else if (otherProcess.getModelTaskFlag().equals(SamplingTaskProocessStatus.HAVE.getCode())) {
                        //1-开始裁剪(待裁剪需要设定为等待裁剪)
                        f.put("btnsStatus", "1");
                    } else if (otherProcess.getModelTaskFlag().equals(SamplingTaskProocessStatus.CROP_WAIT.getCode())) {
                        //1-取消裁剪(待裁剪才可以取消裁剪)
                        f.put("btnsStatus", "2");
                    }
                } else if (DataProcessConfigType.KITTING.getCode().equals(otherProcess.getProcessCode())) {
                    //齐套计划完成时间
                    f.put("kittingFinishTime", otherProcess.getPlanFinishTime());
                }
            });
            //没有裁剪数据直接不能操作裁剪和取消裁剪
            boolean anyMatch = taskProocesses.stream().allMatch(otherProcess -> DataProcessConfigType.CROP.getCode().equals(otherProcess.getProcessCode()));
            if (anyMatch) {
                f.put("btnsStatus", "0");
            }
        } else {
            //btnsStatus  开始裁剪  取消裁剪
            //0-空 没裁剪流程
            //1-开始裁剪
            //2-取消裁剪
            f.put("btnsStatus", "0");
        }
    }

    private static void handleCompleteProgressByPreSampleMaterial(JSONObject f, Map<String, List<PreSampleMaterialManagementViewDto>> preMaterialGroup, ModelSamplingTask modelSamplingTask) {
        List<PreSampleMaterialManagementViewDto> managementViewDtos = preMaterialGroup.get(modelSamplingTask.getPreJobId());


        f.put("totalCompleteProgress", "");
        f.put("zf01CompleteProgress", "");
        f.put("zf01CompleteDate", "");
        f.put("zf02CompleteProgress", "");
        f.put("zf02CompleteDate", "");
        if (CollUtil.isNotEmpty(managementViewDtos)) {

            //总数
            int totalCount = managementViewDtos.size();
            //面料数量
            long zf01Count = managementViewDtos.stream().filter(m -> MaterialType.ZF01.getCode().equals(m.getMaterialType())).count();
            //辅料数量
            long zf02Count = managementViewDtos.stream().filter(m -> MaterialType.ZF02.getCode().equals(m.getMaterialType())).count();
            AtomicInteger completeCount = new AtomicInteger(0);
            AtomicInteger zf01CompleteCount = new AtomicInteger(0);
            AtomicInteger zf02CompleteCount = new AtomicInteger(0);
            //过滤全部已完成的数据
            managementViewDtos.forEach(bomItem -> {
//                if (bomItem.getExpectedQty() != null && bomItem.getDeliveryQty() != null) {
//                }
                if (bomItem.getDeliveryDate() != null) {
                    completeCount.getAndIncrement();
                    if (MaterialType.ZF01.getCode().equals(bomItem.getMaterialType())) {
                        zf01CompleteCount.getAndIncrement();
                    } else {
                        zf02CompleteCount.getAndIncrement();
                    }
                }
            });
            //组装进度数据
            //总配套进度
            f.put("totalCompleteProgress", totalCount + "/" + completeCount.get());
            //面料配套进度
            f.put("zf01CompleteProgress", zf01Count + "/" + zf01CompleteCount.get());
            if (zf01Count == zf01CompleteCount.get() && zf01Count != 0) {
                LocalDate localDate = managementViewDtos
                        .stream()
                        .filter(filter -> MaterialType.ZF01.getCode().equals(filter.getMaterialType()) && filter.getDeliveryDate() != null)
                        .map(PreSampleMaterialManagementViewDto::getDeliveryDate).max(LocalDate::compareTo).orElse(null);
                f.put("zf01CompleteDate", localDate);
            }
            //辅料配套进度
            f.put("zf02CompleteProgress", zf02Count + "/" + zf02CompleteCount.get());
            if (zf02Count == zf02CompleteCount.get() && zf02Count != 0) {
                LocalDate localDate = managementViewDtos
                        .stream()
                        .filter(filter -> MaterialType.ZF02.getCode().equals(filter.getMaterialType()) && filter.getDeliveryDate() != null)
                        .map(PreSampleMaterialManagementViewDto::getDeliveryDate).max(LocalDate::compareTo).orElse(null);
                f.put("zf02CompleteDate", localDate);
            }
        }
    }

    private static void handleCompleteProgress(JSONObject f, List<ModelSamplingTaskBom> modelSamplingTaskBoms) {

        f.put("totalCompleteProgress", "");
        f.put("zf01CompleteProgress", "");
        f.put("zf01CompleteDate", "");
        f.put("zf02CompleteProgress", "");
        f.put("zf02CompleteDate", "");
        if (CollUtil.isNotEmpty(modelSamplingTaskBoms)) {


            //总数
            int totalCount = modelSamplingTaskBoms.size();
            //面料数量
            long zf01Count = modelSamplingTaskBoms.stream().filter(m -> MaterialType.ZF01.getName().equals(m.getBigCategoryName())).count();
            //辅料数量
            long zf02Count = modelSamplingTaskBoms.stream().filter(m -> MaterialType.ZF02.getName().equals(m.getBigCategoryName())).count();
            AtomicInteger completeCount = new AtomicInteger(0);
            AtomicInteger zf01CompleteCount = new AtomicInteger(0);
            AtomicInteger zf02CompleteCount = new AtomicInteger(0);
            //过滤全部已完成的数据
            modelSamplingTaskBoms.forEach(bomItem -> {
//                if (bomItem.getExpectedQty() != null && bomItem.getDeliveryQty() != null) {
//                }
                if (bomItem.getDeliveryDate() != null) {
                    completeCount.getAndIncrement();
                    if (MaterialType.ZF01.getName().equals(bomItem.getBigCategoryName())) {
                        zf01CompleteCount.getAndIncrement();
                    } else {
                        zf02CompleteCount.getAndIncrement();
                    }
                }
            });
            //组装进度数据
            //总配套进度
            f.put("totalCompleteProgress", totalCount + "/" + completeCount.get());
            //面料配套进度
            f.put("zf01CompleteProgress", zf01Count + "/" + zf01CompleteCount.get());
            if (zf01Count == zf01CompleteCount.get() && zf01Count != 0) {
                LocalDate localDate = modelSamplingTaskBoms
                        .stream()
                        .filter(filter -> MaterialType.ZF01.getName().equals(filter.getBigCategoryName()) && filter.getDeliveryDate() != null)
                        .map(ModelSamplingTaskBom::getDeliveryDate).max(LocalDate::compareTo).orElse(null);
                f.put("zf01CompleteDate", localDate);
            }
            //辅料配套进度
            f.put("zf02CompleteProgress", zf02Count + "/" + zf02CompleteCount.get());
            if (zf02Count == zf02CompleteCount.get() && zf02Count != 0) {
                LocalDate localDate = modelSamplingTaskBoms
                        .stream()
                        .filter(filter -> MaterialType.ZF02.getName().equals(filter.getBigCategoryName()) && filter.getDeliveryDate() != null)
                        .map(ModelSamplingTaskBom::getDeliveryDate).max(LocalDate::compareTo).orElse(null);
                f.put("zf02CompleteDate", localDate);
            }

        }
    }

    private Map<String, List<ModelSamplingTaskBom>> getTaskBomList(List<ModelSamplingTaskProocessViewDto> pageInfoList) {
        //查询物料bom库存配套进度
        Map<String, List<ModelSamplingTaskBom>> taskIdBomGroup;
        List<String> taskIdList = pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getSampleingTaskId).distinct().toList();
        List<ModelSamplingTaskBom> samplingTaskBoms = modelSamplingTaskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isNotEmpty(samplingTaskBoms)) {
            taskIdBomGroup = samplingTaskBoms.stream().collect(Collectors.groupingBy(bom -> bom.getSampleingTaskId() + "-" + bom.getArticleNo()));
        } else {
            taskIdBomGroup = new HashMap<>();
        }
        return taskIdBomGroup;
    }

    /**
     * 配套管理查询裁剪、齐套计划时间
     *
     * @param proocessQueryDto
     * @return
     */
    private Map<String, List<ModelSamplingTaskProocess>> getCropAndKittingProcessTaskGroup(ModelSamplingTaskProocessQueryDto proocessQueryDto, List<ModelSamplingTaskProocessViewDto> pageInfoList) {
        //先查询基础流程配置id
        List<ProcessConfigViewDto> cropConfig = dataProcessConfigClient.queryList(ProcessConfigQueryDto
                .builder()
                .processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue())
                .processCodeList(List.of(DataProcessConfigType.CROP.getCode(), DataProcessConfigType.KITTING.getCode()))
                .build());
        if (CollUtil.isEmpty(cropConfig)) {
            throw new ServiceException("未找到裁剪流程配置");
        }

        ModelSamplingTaskProocessQueryDto taskProocessQueryDto = ModelSamplingTaskProocessQueryDto
                .builder()
                .sampleingTaskIdList(pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getSampleingTaskId).distinct().collect(Collectors.toList()))
                .dataProcessConfigIdList(cropConfig.stream().map(ProcessConfigViewDto::getId).collect(Collectors.toList()))
                .build();
        proocessQueryDto.setSampleingTaskIdList(pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getSampleingTaskId).distinct().collect(Collectors.toList()));
        proocessQueryDto.setDataProcessConfigIdList(cropConfig.stream().map(ProcessConfigViewDto::getId).collect(Collectors.toList()));
        List<ModelSamplingTaskProocess> taskProocesses = biz.queryList(taskProocessQueryDto);
        if (CollUtil.isEmpty(taskProocesses)) {
            throw new ServiceException("未找到裁剪流程数据");
        }
        return taskProocesses.stream().collect(Collectors.groupingBy(ModelSamplingTaskProocess::getSampleingTaskId));
    }


    /**
     * pc-裁剪任务
     *
     * @param queriedVo2Dto 分页查询条件
     * @return {@link RestResult < List < JSONObject>>}
     */
    @Override
    public RestResult<List<JSONObject>> cropTaskPage(ModelSamplingTaskQueryDto queriedVo2Dto) {
        //先查询基础流程配置id
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto
                .builder()
                .processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue())
                .processCode(DataProcessConfigType.CROP.getCode())
                .build());
        if (CollUtil.isEmpty(processConfigViewDtos)) {
            throw new ServiceException("裁剪流程配置不存在");
        }
        //查询数据
        ProcessConfigViewDto configViewDto = processConfigViewDtos.get(0);
        ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto
                .builder()
                .modelCode(queriedVo2Dto.getModelCode())
                .dataProcessConfigId(configViewDto.getId())
                .index(queriedVo2Dto.getIndex())
                .size(queriedVo2Dto.getSize())
                .modelTaskFlag(queriedVo2Dto.getModelTaskFlag())
                .modelTaskFlagList(queriedVo2Dto.getModelTaskFlagList())
                .neModelTaskFlag(SamplingTaskProocessStatus.WAIT.getCode())
                .quarterDictionaryDetailCode(queriedVo2Dto.getQuarterDictionaryDetailCode())
                .brandId(queriedVo2Dto.getBrandId())
                .stageDictionaryDetailCode(queriedVo2Dto.getStageDictionaryDetailCode())
                .styleClassifyName(queriedVo2Dto.getStyleClassifyName())
                .developOrderStatus(queriedVo2Dto.getDevelopOrderStatus())
                .openFlag(Boolean.TRUE)
                .businessPieceId(queriedVo2Dto.getBusinessPieceId())
                .knitWovenCode(queriedVo2Dto.getKnitWovenDictionaryDetailCode())
                .likeArticleNo(queriedVo2Dto.getLikeArticleNo())
                .build();
        //排序
        //sql注入
        proocessQueryDto.setSortColumn(queriedVo2Dto.getSortColumn());

        PageInfo<ModelSamplingTaskProocessViewDto> dtoPageInfo;
        if (queriedVo2Dto.getQuarterDictionaryDetailCode() != null
                || queriedVo2Dto.getBrandId() != null
                || queriedVo2Dto.getStageDictionaryDetailCode() != null
                || queriedVo2Dto.getDevelopOrderStatus() != null
                || StrUtil.isNotBlank(queriedVo2Dto.getLikeArticleNo())) {
            dtoPageInfo = biz.queryTaskAndProocessPage(proocessQueryDto);
        } else {
            dtoPageInfo = biz.queryModelSamplingTaskProocessPage(proocessQueryDto);
        }
        if (dtoPageInfo == null) {
            return RestResult.success(null);
        }
        //解析数据
        List<ModelSamplingTaskProocessViewDto> pageInfoList = dtoPageInfo.getList();
        List<JSONObject> returnList = getHandleReturnList(pageInfoList, null);

        //查询裁剪班组
        List<String> taskIdList = pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getSampleingTaskId).toList();
        Map<String, String> teamMap;
        ModelSamplingTaskAllocationQueryDto allocationQueryDto = ModelSamplingTaskAllocationQueryDto.builder()
                .sampleingTaskIdList(taskIdList)
                .processCode(DataProcessConfigType.CROP.getCode())
                .build();

        // 如果传了部门ID，则增加班组筛选条件
        if (StrUtil.isNotBlank(queriedVo2Dto.getDeptId())) {
            allocationQueryDto.setWorkTeamId(queriedVo2Dto.getDeptId());
        }

        List<ModelSamplingTaskAllocation> samplingTaskAllocations = modelSamplingTaskAllocationBiz.queryList(allocationQueryDto);

        if (CollUtil.isNotEmpty(samplingTaskAllocations)) {
            teamMap = samplingTaskAllocations.stream().collect(Collectors.groupingBy(ModelSamplingTaskAllocation::getSampleingTaskId,
                    Collectors.mapping(ModelSamplingTaskAllocation::getWorkTeamName, Collectors.joining(","))));
        } else {
            teamMap = new HashMap<>();
        }

        //配套流程数据特殊处理
        returnList.forEach(f -> {
            //btnsStatus 1-部分完成  已完成  2-确认完成  3-空
            //裁剪状态名称(裁剪流程状态设置   1-待开始  2-已完成 3-带裁剪  4-裁剪中 (部分裁剪点击才进来))
            Byte modelTaskFlag = f.getByte("modelTaskFlag");
            if (SamplingTaskProocessStatus.HAVE.getCode().equals(modelTaskFlag)) {
                //1-待开始
                f.put("processStatusName", "待开始");
                f.put("processStatusName_color", "green");
                f.put("btnsStatus", "1");
            } else if (SamplingTaskProocessStatus.COMPLETE.getCode().equals(modelTaskFlag)) {
                //2-已完成
                f.put("processStatusName", "已完成");
                f.put("processStatusName_color", "");
                f.put("btnsStatus", "3");
            } else if (SamplingTaskProocessStatus.CROP_WAIT.getCode().equals(modelTaskFlag)) {
                //3-待裁剪
                f.put("processStatusName", "待裁剪");
                f.put("processStatusName_color", "cyan");
                f.put("btnsStatus", "1");
            } else if (SamplingTaskProocessStatus.CROP_HAVE.getCode().equals(modelTaskFlag)) {
                //4-裁剪中
                f.put("processStatusName", "裁剪中");
                f.put("processStatusName_color", "blue");
                f.put("btnsStatus", "2");
            }
            //分配班组
            String allocationTeamName = teamMap.get(f.getString("sampleingTaskId"));
            f.put("allocationTeamName", allocationTeamName);
            //完成班组(通用字段)
        });
        // 如果传了部门ID，则根据筛选后的分配记录过滤结果
        if (StrUtil.isNotBlank(queriedVo2Dto.getDeptId())) {
            Set<String> filteredTaskIds = samplingTaskAllocations.stream()
                    .map(ModelSamplingTaskAllocation::getSampleingTaskId)
                    .collect(Collectors.toSet());

            returnList = returnList.stream()
                    .filter(f -> filteredTaskIds.contains(f.getString("sampleingTaskId")))
                    .collect(Collectors.toList());
        }

        //返回处理
        Page page = PageMapper.INSTANCE.mapping(dtoPageInfo);
        return RestResult.success(returnList, page);
    }

    /**
     * pc-生产齐套
     *
     * @param queriedVo2Dto 分页查询条件
     * @return {@link RestResult < List < JSONObject>>}
     */
    @Override
    public RestResult<List<JSONObject>> kittingPage(ModelSamplingTaskQueryDto queriedVo2Dto) {

        //先查询基础流程配置id
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto
                .builder()
                .processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue())
                .processCode(DataProcessConfigType.KITTING.getCode())
                .build());
        if (CollUtil.isEmpty(processConfigViewDtos)) {
            throw new ServiceException("裁剪流程配置不存在");
        }
        //查询数据
        ProcessConfigViewDto configViewDto = processConfigViewDtos.get(0);
        ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto
                .builder()
                .modelCode(queriedVo2Dto.getModelCode())
                .dataProcessConfigId(configViewDto.getId())
                .index(queriedVo2Dto.getIndex())
                .size(queriedVo2Dto.getSize())
                .neModelTaskFlag(SamplingTaskProocessStatus.WAIT.getCode())
                .quarterDictionaryDetailCode(queriedVo2Dto.getQuarterDictionaryDetailCode())
                .brandId(queriedVo2Dto.getBrandId())
                .stageDictionaryDetailCode(queriedVo2Dto.getStageDictionaryDetailCode())
                .developOrderStatus(queriedVo2Dto.getDevelopOrderStatus())
                .modelTaskFlag(queriedVo2Dto.getModelTaskFlag())
                .openFlag(Boolean.TRUE)
                .businessPieceId(queriedVo2Dto.getBusinessPieceId())
                .knitWovenCode(queriedVo2Dto.getKnitWovenDictionaryDetailCode())
                .kittingStatus(queriedVo2Dto.getKittingStatus())
                .likeArticleNo(queriedVo2Dto.getLikeArticleNo())
                .build();


        PageInfo<ModelSamplingTaskProocessViewDto> dtoPageInfo;
        if (queriedVo2Dto.getQuarterDictionaryDetailCode() != null
                || queriedVo2Dto.getBrandId() != null
                || queriedVo2Dto.getStageDictionaryDetailCode() != null
                || queriedVo2Dto.getDevelopOrderStatus() != null) {
            //sql注入
            proocessQueryDto.setSortColumn(withTableAliasMulti(queriedVo2Dto.getSortColumn(), "a"));
            dtoPageInfo = biz.queryArticleNoTaskAndProcessPage(proocessQueryDto);
        } else {
            //sql注入
            proocessQueryDto.setSortColumn(StrUtil.blankToDefault(proocessQueryDto.getSortColumn(), "-c.create_time"));
            dtoPageInfo = biz.queryTaskAndOrderGroupPage(proocessQueryDto);
        }
        if (dtoPageInfo == null) {
            return RestResult.success(null);
        }
        //解析数据
        List<ModelSamplingTaskProocessViewDto> pageInfoList = dtoPageInfo.getList();
        List<JSONObject> returnList = getHandleReturnList(pageInfoList, null);


        //打版流程配置查询
        Map<String, ModelSamplingTaskProocess> patternMakerProocessMap = getPatternMakerProocessMap(pageInfoList);
        //查询物料任务配套情况
        Map<String, List<ModelSamplingTaskBom>> taskBomListMap = getTaskBomList(pageInfoList);

        //封样任务物料进度
        Map<String, ModelSamplingTask> samplingTaskMap  = new HashMap<>();
        Map<String, List<PreSampleMaterialManagementViewDto>> preMaterialGroup = new HashMap<>();
        handleFySampleMaterial(pageInfoList, samplingTaskMap, preMaterialGroup);

        //印绣花任务查询
        Map<String, List<ModelSamplingTaskEmbroidery>> taskEmbroideryMap;
        ModelSamplingTaskEmbroideryQueryDto embroideryQueryDto = ModelSamplingTaskEmbroideryQueryDto.builder()
                .sampleingTaskIdList(pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getSampleingTaskId).distinct().toList())
                .build();
        List<ModelSamplingTaskEmbroidery> taskEmbroideries = modelSamplingTaskEmbroideryBiz.queryList(embroideryQueryDto);
        if (CollUtil.isNotEmpty(taskEmbroideries)) {
            taskEmbroideryMap = taskEmbroideries.stream().collect(Collectors.groupingBy(embroidery -> embroidery.getSampleingTaskId() + "-" + embroidery.getArticleNo()));
        } else {
            taskEmbroideryMap = new HashMap<>();
        }


        returnList.forEach(f -> {
            //纸板完成时间  (打版任务完成时间)
            ModelSamplingTaskProocess samplingTaskProocess = patternMakerProocessMap.get(f.getString("sampleingTaskId"));
            f.put("patternMakerActualFinishTime", null);
            if (samplingTaskProocess != null) {
                f.put("patternMakerActualFinishTime", samplingTaskProocess.getActualFinishTime());
            }

            ModelSamplingTask modelSamplingTask = samplingTaskMap.get(f.getString("sampleingTaskId"));
            if (StrUtil.isNotBlank(modelSamplingTask.getPreJobId())){
                //配套管理，封样物料配套进度
                handleCompleteProgressByPreSampleMaterial(f, preMaterialGroup, modelSamplingTask);
            }else {
                //查询bom
                List<ModelSamplingTaskBom> modelSamplingTaskBoms = taskBomListMap.get(f.getString("sampleingTaskId") + "-" + f.getString("articleNo"));
                //处理物料配套情况(辅料进度\面料进度)
                handleCompleteProgress(f, modelSamplingTaskBoms);
            }

            //印绣花进度
            handleCompleteEmbroidery(f, taskEmbroideryMap);

            if (Objects.equals(f.getBoolean("developOrderKittingStatus"), true)) {
                f.put("isRowUnSelected", true);
            } else {
                f.put("isRowUnSelected", false);
            }

            //齐套状态按钮   1-确认齐套  2-空
            f.put("btnsStatus", "1");
            f.put("processStatusName", "待齐套");
            if (f.getBoolean("developOrderKittingStatus")) {
                f.put("btnsStatus", "2");
                f.put("processStatusName", "已齐套");
            }
        });

        //返回处理
        Page page = PageMapper.INSTANCE.mapping(dtoPageInfo);
        return RestResult.success(returnList, page);
    }

    private static void handleCompleteEmbroidery(JSONObject f, Map<String, List<ModelSamplingTaskEmbroidery>> taskEmbroideryMap) {

        f.put("completeEmbroiderieDate", "");
        List<ModelSamplingTaskEmbroidery> samplingTaskEmbroideries = taskEmbroideryMap.get(f.getString("sampleingTaskId") + "-" + f.getString("articleNo"));
        if (CollUtil.isNotEmpty(samplingTaskEmbroideries)) {
            //获取印绣花进度
            //总数
            int totalCount = samplingTaskEmbroideries.size();
            //面料数量
            long count = samplingTaskEmbroideries
                    .stream()
                    .filter(embroideries -> embroideries.getActualRecycleTime() != null).count();
            //最后回收时间
            if (totalCount == count) {
                LocalDate localDate = samplingTaskEmbroideries.stream().map(ModelSamplingTaskEmbroidery::getActualRecycleTime).filter(Objects::nonNull).max(LocalDate::compareTo).orElse(null);
                //印绣花(最后完成时间)
                f.put("completeEmbroiderieDate", localDate);
            }
        }
    }

    private Map<String, ModelSamplingTaskProocess> getPatternMakerProocessMap(List<ModelSamplingTaskProocessViewDto> pageInfoList) {
        Map<String, ModelSamplingTaskProocess> patternMakerProocessMap;
        ModelSamplingTaskProocessQueryDto taskQueryDto = ModelSamplingTaskProocessQueryDto
                .builder()
                .sampleingTaskIdList(pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getSampleingTaskId).collect(Collectors.toList()))
                .processCode(DataProcessConfigType.PATTERN_MAKER.getCode())
                .build();
        List<ModelSamplingTaskProocess> samplingTaskProocesses = biz.queryList(taskQueryDto);
        if (CollUtil.isNotEmpty(samplingTaskProocesses)) {
            patternMakerProocessMap = samplingTaskProocesses.stream().collect(Collectors.toMap(ModelSamplingTaskProocess::getSampleingTaskId, Function.identity()));
        } else {
            patternMakerProocessMap = new HashMap<>();
        }
        return patternMakerProocessMap;
    }

    /**
     * pc-缝制任务
     *
     * @param queriedVo2Dto 分页查询条件
     * @return {@link RestResult < List < JSONObject>>}
     */
    @Override
    public RestResult<List<JSONObject>> sewingPage(ModelSamplingTaskQueryDto queriedVo2Dto) {
        //先查询基础流程配置id
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto
                .builder()
                .processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue())
                .processCode(DataProcessConfigType.SEWING.getCode())
                .build());
        if (CollUtil.isEmpty(processConfigViewDtos)) {
            throw new ServiceException("裁剪流程配置不存在");
        }

        //查询数据
        ProcessConfigViewDto configViewDto = processConfigViewDtos.get(0);
        ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto
                .builder()
                .modelCode(queriedVo2Dto.getModelCode())
                .dataProcessConfigId(configViewDto.getId())
                .index(queriedVo2Dto.getIndex())
                .size(queriedVo2Dto.getSize())
                .neModelTaskFlag(SamplingTaskProocessStatus.WAIT.getCode())
                .quarterDictionaryDetailCode(queriedVo2Dto.getQuarterDictionaryDetailCode())
                .brandId(queriedVo2Dto.getBrandId())
                .stageDictionaryDetailCode(queriedVo2Dto.getStageDictionaryDetailCode())
                .developOrderStatus(queriedVo2Dto.getDevelopOrderStatus())
                .modelTaskFlag(queriedVo2Dto.getModelTaskFlag())
                .openFlag(Boolean.TRUE)
                .knitWovenCode(queriedVo2Dto.getKnitWovenDictionaryDetailCode())
                .businessPieceId(queriedVo2Dto.getBusinessPieceId())
                .likeArticleNo(queriedVo2Dto.getLikeArticleNo())
                .build();
        //排序
        //sql注入
        proocessQueryDto.setSortColumn(queriedVo2Dto.getSortColumn());

        PageInfo<ModelSamplingTaskProocessViewDto> dtoPageInfo;
        if (queriedVo2Dto.getQuarterDictionaryDetailCode() != null
                || queriedVo2Dto.getBrandId() != null
                || queriedVo2Dto.getStageDictionaryDetailCode() != null
                || queriedVo2Dto.getDevelopOrderStatus() != null
                || queriedVo2Dto.getLikeArticleNo() != null) {
            dtoPageInfo = biz.queryTaskAndProocessPage(proocessQueryDto);
        } else {
            dtoPageInfo = biz.queryModelSamplingTaskProocessPage(proocessQueryDto);
        }
        if (dtoPageInfo == null) {
            return RestResult.success(null);
        }
        //解析数据
        List<ModelSamplingTaskProocessViewDto> pageInfoList = dtoPageInfo.getList();

        //缝制报工人名称
        Map<String, Set<String>> seamingReportNameMap;
        Map<String, Integer> seamingReportQuantityMap;
        SeamingReportQueryDto reportQueryDto = SeamingReportQueryDto
                .builder()
                .reportStatus(SeamingReportStatus.ADOPT.getCode())
                .sampleingTaskIdList(pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getSampleingTaskId).collect(Collectors.toList()))
                .build();
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(reportQueryDto);
        if (CollUtil.isNotEmpty(seamingReports)) {
            seamingReportNameMap = seamingReports.stream().collect(Collectors.groupingBy(SeamingReport::getSampleingTaskId, Collectors.mapping(SeamingReport::getReportPersonName, Collectors.toSet())));
            seamingReportQuantityMap = seamingReports.stream().collect(Collectors.groupingBy(SeamingReport::getSampleingTaskId, Collectors.summingInt(SeamingReport::getAuditQuantity)));
        } else {
            seamingReportNameMap = new HashMap<>();
            seamingReportQuantityMap = new HashMap<>();
        }

        Map<String, Integer> samplingTaskQualityMeasuresMap = getSamplingTaskQualityMeasuresMap(pageInfoList);
        //查询缝制分配数据
        Map<String, String> sewingGroup = new HashMap<>();
        Map<String, List<ModelSamplingTaskAllocation>> allocationGroup = new HashMap<>();
        ModelSamplingTaskAllocationQueryDto taskAllocationQueryDto = ModelSamplingTaskAllocationQueryDto
                .builder()
                .processCode(DataProcessConfigType.SEWING.getCode())
                .build();

        List<ModelSamplingTaskAllocation> taskAllocations = modelSamplingTaskAllocationBiz.queryList(taskAllocationQueryDto);
        if (CollUtil.isNotEmpty(taskAllocations)) {
            Map<String, String> map = taskAllocations.stream()
                    .collect(Collectors.toMap(
                            ModelSamplingTaskAllocation::getSampleingTaskId,
                            ModelSamplingTaskAllocation::getSewingStageFlag,
                            (existing, replacement) -> existing // 保留第一个出现的值
                    ));
            sewingGroup.putAll(map);
            Map<String, List<ModelSamplingTaskAllocation>> map2 = taskAllocations.stream().collect(Collectors.groupingBy(ModelSamplingTaskAllocation::getSampleingTaskId));
            allocationGroup.putAll(map2);
        }

        List<JSONObject> returnList = getHandleReturnList(pageInfoList, null);
        //状态名称特殊处理
        returnList.forEach(f -> {
            //分配班组、分配员工
            f.put("workTeamNameJoin", "");
            f.put("teamPersonNameList", "");
            List<ModelSamplingTaskAllocation> samplingTaskAllocations = allocationGroup.get(f.getString("sampleingTaskId"));
            if (CollUtil.isNotEmpty(samplingTaskAllocations)) {
                String workTeamNameJoin = samplingTaskAllocations.stream().map(ModelSamplingTaskAllocation::getWorkTeamName).distinct().collect(Collectors.joining(","));
                f.put("workTeamNameJoin", workTeamNameJoin);
                //分配员工
                String teamPersonNameList = samplingTaskAllocations.stream().map(ModelSamplingTaskAllocation::getPersonName).collect(Collectors.joining(","));
                f.put("teamPersonNameList", String.join(",", teamPersonNameList));
            }

            //报工人
            f.put("seamingReportNameJoin", "");
            f.put("seamingReportQuantity", "");
            Set<String> seamingReportNameSet = seamingReportNameMap.get(f.getString("sampleingTaskId"));
            if (CollUtil.isNotEmpty(seamingReportNameSet)) {
                f.put("seamingReportNameJoin", String.join(",", seamingReportNameSet));
            }

            f.put("seamingReportQuantity", seamingReportQuantityMap.getOrDefault(f.getString("sampleingTaskId"), 0));

            //品检报工数量
            f.put("inspectionWorkHoursReport", "");
            Integer inspectionWorkHoursReport = samplingTaskQualityMeasuresMap.get(f.getString("sampleingTaskId"));
            f.put("inspectionWorkHoursReport", inspectionWorkHoursReport);
            //按钮状态
            //1-分配员工
            //2-编辑员工 开始生产
            //3-编辑员工 完成生产
            //4-空
            //缝制状态 未排产(未分配员工)  待生产(已分配员工，未开始生产) 生产中(点击开始生产) 已完成(点击完成生产)
            handleTaskSewingTaskFlagName(f, sewingGroup);

            // 按钮状态处理
            this.sewingPageBtnStatusHandel(sewingGroup, f);
        });

        Page page = PageMapper.INSTANCE.mapping(dtoPageInfo);
        return RestResult.success(returnList, page);
    }

    private Map<String, Integer> getSamplingTaskQualityMeasuresMap(List<ModelSamplingTaskProocessViewDto> pageInfoList) {
        Map<String, Integer> samplingTaskQualityMeasuresMap;
        ModelSamplingTaskQualityMeasureQueryDto measureQueryDto = ModelSamplingTaskQualityMeasureQueryDto.builder().sampleingTaskIdList(pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getSampleingTaskId).collect(Collectors.toList())).build();
        List<ModelSamplingTaskQualityMeasure> samplingTaskQualityMeasures = modelSamplingTaskQualityMeasureBiz.queryList(measureQueryDto);
        if (CollUtil.isNotEmpty(samplingTaskQualityMeasures)) {
            samplingTaskQualityMeasuresMap = samplingTaskQualityMeasures.stream()
                    .collect(Collectors.groupingBy(
                            ModelSamplingTaskQualityMeasure::getSampleingTaskId, // 按 sampleingTaskId 分组
                            Collectors.summingInt(e -> 1) // 统计每个分组中的数量
                    ));
        } else {
            samplingTaskQualityMeasuresMap = new HashMap<>();
        }
        return samplingTaskQualityMeasuresMap;
    }

    private static void handleTaskSewingTaskFlagName(JSONObject f, Map<String, String> sewingGroup) {
        String sewingGroupOrDefault = sewingGroup.getOrDefault(f.getString("sampleingTaskId"), "0");
        if (StrUtil.equals("0", sewingGroupOrDefault)) {
            f.put("modelTaskFlagName", "未排产");
        } else if (StrUtil.equals("1", sewingGroupOrDefault)) {
            f.put("modelTaskFlagName", "待生产");
            f.put("isRowUnSelected", false);
        } else if (StrUtil.equals("2", sewingGroupOrDefault)) {
            f.put("modelTaskFlagName", "生产中");
        } else if (StrUtil.equals("3", sewingGroupOrDefault)) {
            f.put("modelTaskFlagName", "已完成");
        }
    }

    private void sewingPageBtnStatusHandel(Map<String, String> sewingGroup, JSONObject f) {
        //任务状态 1-未确认、2-已确认
        String taskStatus = f.getString("taskStatus");
        //开发订单状态 1-正常、2-暂停、3-中止、4-急单、5-完成
        String developOrderStatus = f.getString("developOrderStatus");
        //缝制状态 未排产(未分配员工)  待生产(已分配员工，未开始生产) 生产中(点击开始生产) 已完成(点击完成生产)
        // 0-未排产 1-待生产 2-生产中 3-已完成
        String sewingGroupOrDefault = sewingGroup.getOrDefault(f.getString("sampleingTaskId"), "0");

        // 默认无按钮
        String btnsStatus = "0";

        // 缝制状态为3（已完成），无按钮
        if (StrUtil.equals("3", sewingGroupOrDefault)) {
            btnsStatus = "0"; // 已完成，无按钮
        } else if (StrUtil.equals("1", taskStatus)) {
            // 任务状态1-未确认
            if ((StrUtil.equals("1", developOrderStatus) || StrUtil.equals("4", developOrderStatus)) && StrUtil.equals("0", sewingGroupOrDefault)) {
                btnsStatus = "0"; // 未确认+正常/急单+未排产，无按钮
            }
        } else if (StrUtil.equals("2", taskStatus)) {
            btnsStatus = getBtnStatus(developOrderStatus, sewingGroupOrDefault, btnsStatus);
        }
        // 其余未覆盖情况，btnsStatus为0
        f.put("btnsStatus", btnsStatus);
    }

    private static String getBtnStatus(String developOrderStatus, String sewingGroupOrDefault, String btnsStatus) {
        // 任务状态2-已确认
        if ((StrUtil.equals("1", developOrderStatus) || StrUtil.equals("4", developOrderStatus))) {
            // 正常/急单
            if (StrUtil.equals("0", sewingGroupOrDefault)) {
                btnsStatus = "1"; // 分配员工 暂停 中止
            } else if (StrUtil.equals("1", sewingGroupOrDefault)) {
                btnsStatus = "2"; // 编辑员工 开始生产 暂停 中止
            } else if (StrUtil.equals("2", sewingGroupOrDefault)) {
                btnsStatus = "3"; // 编辑员工 完成生产 暂停 中止
            }
        } else if (StrUtil.equals("2", developOrderStatus)) {
            // 暂停
            if (StrUtil.equals("0", sewingGroupOrDefault)) {
                btnsStatus = "4"; // 分配员工 取消暂停
            } else if (StrUtil.equals("1", sewingGroupOrDefault) || StrUtil.equals("2", sewingGroupOrDefault)) {
                btnsStatus = "5"; // 编辑员工 取消暂停
            }
        } else if (StrUtil.equals("3", developOrderStatus)) {
            // 中止
            if (StrUtil.equals("0", sewingGroupOrDefault)) {
                btnsStatus = "6"; // 分配员工 取消中止
            } else if (StrUtil.equals("1", sewingGroupOrDefault) || StrUtil.equals("2", sewingGroupOrDefault)) {
                btnsStatus = "7"; // 编辑员工 取消中止
            }
        }
        return btnsStatus;
    }


    /**
     * 修改裁剪流程开始状态
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updateStartCropStatus(ModelSamplingTaskProocessModifyDto modifyDto) {

        //修改为待裁剪
        modifyDto.setModelTaskFlag(SamplingTaskProocessStatus.CROP_WAIT.getCode());
        List<ModelSamplingTaskProocess> samplingTaskProocesses = getModelSamplingTaskProocesses(modifyDto);
        samplingTaskProocesses.forEach(f -> {
            //开始裁剪时间开始时间设置
            f.setActualStartTime(LocalDateTime.now());
        });

        return biz.updateBatchById(samplingTaskProocesses);
    }

    /**
     * 修改裁剪流程结束状态
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updateEndCropStatus(ModelSamplingTaskProocessModifyDto modifyDto) {

        //修改为进行中
        modifyDto.setModelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode());
        List<ModelSamplingTaskProocess> samplingTaskProocesses = getModelSamplingTaskProocesses(modifyDto);

        return biz.updateBatchById(samplingTaskProocesses);
    }

    /**
     * 批量修改裁剪流程完成状态
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean completeCropStatus(ModelSamplingTaskProocessModifyDto modifyDto) {

        if (CollUtil.isEmpty(modifyDto.getCompleteTeamList())){
            throw new ServiceException("请选裁剪班组");
        }

        ModelSamplingTaskProocess taskProocess = ModelSamplingTaskProocess.builder()
                .confirmUserId(LoginHelper.getUserId())
                .confirmUserName(LoginHelper.getNickname())
                .id(modifyDto.getId())
                .modelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode())
                .actualFinishTime(LocalDateTime.now())
                .build();

        List<String> teamIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modifyDto.getAssistantTeamList())) {
            teamIdList.addAll(modifyDto.getAssistantTeamList());
        }
        if (CollUtil.isNotEmpty(modifyDto.getCompleteTeamList())) {
            teamIdList.addAll(modifyDto.getCompleteTeamList());
        }
        if (CollUtil.isNotEmpty(teamIdList)) {
            List<WorkTeam> workTeams = workTeamBiz.queryList(WorkTeamQueryDto.builder().idList(teamIdList).build());
            //裁剪流程确认人，
            taskProocess.setConfirmUserId(LoginHelper.getUserId());
            taskProocess.setConfirmUserName(LoginHelper.getNickname());
            //班组
            taskProocess.setCompleteTeamId(workTeams.stream().map(WorkTeam::getId).collect(Collectors.joining(",")));
            taskProocess.setCompleteTeamName(workTeams.stream().map(WorkTeam::getTeamName).collect(Collectors.joining(",")));
        }

        Boolean result = biz.updateById(taskProocess);

        // 发布流程节点完成事件（裁剪节点）
        ModelSamplingTaskProocess latestProocess = biz.queryById(modifyDto.getId());
        publishModelSamplingTaskProcessCompleteMsg(latestProocess);

        return result;
    }

    /**
     * 批量修改裁剪流程部分完成状态
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean partCompleteCropStatus(ModelSamplingTaskProocessModifyDto modifyDto) {
        ModelSamplingTaskProocess taskProocess = ModelSamplingTaskProocess.builder()
                .confirmUserId(LoginHelper.getUserId())
                .confirmUserName(LoginHelper.getNickname())
                .id(modifyDto.getId())
                .modelTaskFlag(SamplingTaskProocessStatus.CROP_HAVE.getCode())
                //实际开始时间
//                .actualStartTime(LocalDateTime.now())
                .memo(modifyDto.getMemo())
                .completeQuantity(modifyDto.getCompleteQuantity())
                .build();
        return biz.updateById(taskProocess);
    }

    /**
     * 齐套流程确认
     *
     * @param modifyDto 添加数据
     * @return
     */
    @Override
    public Boolean kittingCompleteConfirm(ModelSamplingTaskProocessModifyDto modifyDto) {
        // 查询对应的开发订单 -> 当前打样任务
        ModelDevelopOrderGroup developOrderGroup = orderGroupBiz.queryById(modifyDto.getDevelopOrderGroupId());
        if (developOrderGroup == null) {
            throw new ServiceException("开发订单不存在");
        }
        developOrderGroup.setKittingStatus(Boolean.TRUE);
        boolean updateById = orderGroupBiz.updateById(developOrderGroup);

        // 查询当前打样任务对应的开发订单
        List<ModelDevelopOrderGroup> developOrderGroupList = orderGroupBiz.queryList(ModelDevelopOrderGroupQueryDto.builder()
                .sampleingTaskId(modifyDto.getSampleingTaskId()).build());
        if (CollUtil.isEmpty(developOrderGroupList)) {
            return true;
        }

        // 看是否都已完成
        boolean isFinish = developOrderGroupList.stream().allMatch(ModelDevelopOrderGroup::getKittingStatus);
        if (isFinish) {
            ModelSamplingTask task = ModelSamplingTask
                    .builder()
                    .id(developOrderGroup.getSampleingTaskId())
                    .kittingStatus(Boolean.TRUE)
                    .kittingTime(LocalDateTime.now())
                    .build();
            ModelSamplingTaskProocess taskProocess = ModelSamplingTaskProocess.builder()
                    .confirmUserId(LoginHelper.getUserId())
                    .confirmUserName(LoginHelper.getNickname())
                    .actualFinishTime(LocalDateTime.now())
                    .id(modifyDto.getId())
                    .modelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode())
                    .build();
            taskBiz.updateById(task);
            biz.updateById(taskProocess);
        }

        return updateById;
    }

    /**
     * 批量-齐套流程确认
     *
     * @param modifyDto 添加数据
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean kittingCompleteBatchConfirm(ModelSamplingTaskProocessModifyDto modifyDto) {
        if (CollectionUtil.isEmpty(modifyDto.getDevelopOrderGroupIdList())) {
            throw new ServiceException("开发订单主键主键未传异常");
        }

        // 查询开发订单数据
        List<ModelDevelopOrderGroup> developOrderGroupList = orderGroupBiz.queryList(ModelDevelopOrderGroupQueryDto
                .builder().idList(modifyDto.getDevelopOrderGroupIdList()).build());
        if (CollectionUtil.isEmpty(developOrderGroupList)) {
            throw new ServiceException("开发订单数据不存在");
        }
        // 更新开发订单齐套状态
        boolean batchById = orderGroupBiz.updateBatchById(developOrderGroupList.stream().map(developOrderGroup -> ModelDevelopOrderGroup
                .builder().id(developOrderGroup.getId()).kittingStatus(Boolean.TRUE).build()).toList());

        // 更新打样任务
        List<String> sampleingTaskIdList = developOrderGroupList.stream()
                .map(ModelDevelopOrderGroup::getSampleingTaskId).distinct().toList();
        // 在查询一次数据源
        List<ModelDevelopOrderGroup> modelDevelopOrderGroupList = orderGroupBiz
                .queryList(ModelDevelopOrderGroupQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).build());
        if (CollUtil.isEmpty(modelDevelopOrderGroupList)) {
            throw new ServiceException("打样任务对应的开发订单数据不存在");
        }

        // 查询齐套的打样任务流程节点
        List<ModelSamplingTaskProocess> proocessList = biz.queryList(ModelSamplingTaskProocessQueryDto.builder()
                .sampleingTaskIdList(sampleingTaskIdList).processCode(DataProcessConfigType.KITTING.getCode()).build());
        if (CollUtil.isEmpty(proocessList) || proocessList.size() != sampleingTaskIdList.size()) {
            throw new ServiceException("齐套流程节点数据不存在, 流程数据异常;");
        }
        // 分组
        Map<String, String> samplingTaskProocesMap = proocessList.stream().collect(Collectors
                .toMap(ModelSamplingTaskProocess::getSampleingTaskId, ModelSamplingTaskProocess::getId, (key, value) -> key));

        List<ModelSamplingTask> taskList = new ArrayList<>();
        List<ModelSamplingTaskProocess> updateProocessList = new ArrayList<>();
        modelDevelopOrderGroupList.stream().collect(Collectors.groupingBy(ModelDevelopOrderGroup::getSampleingTaskId)).forEach((id, list) -> {
            if (list.stream().allMatch(ModelDevelopOrderGroup::getKittingStatus)) {
                ModelSamplingTask task = ModelSamplingTask
                        .builder()
                        .id(id)
                        .kittingStatus(Boolean.TRUE)
                        .kittingTime(LocalDateTime.now())
                        .build();
                taskList.add(task);
                if (samplingTaskProocesMap.containsKey(id)) {
                    ModelSamplingTaskProocess taskProcess = ModelSamplingTaskProocess.builder()
                            .confirmUserId(LoginHelper.getUserId())
                            .confirmUserName(LoginHelper.getNickname())
                            .actualFinishTime(LocalDateTime.now())
                            .id(samplingTaskProocesMap.get(id))
                            .modelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode())
                            .build();
                    updateProocessList.add(taskProcess);
                }
            }
        });
        if (CollUtil.isNotEmpty(taskList)) {
            taskBiz.updateBatchById(taskList);
        }
        if (CollUtil.isNotEmpty(updateProocessList)) {
            biz.updateBatchById(updateProocessList);
        }
        return batchById;
    }

    /**
     * 缝制任务开始生产、完成生产确认按钮
     *
     * @param modifyDto 添加数据
     * @return
     */
    @Override
    public Boolean sewingConfirm(ModelSamplingTaskProocessModifyDto modifyDto) {

        if (StrUtil.isBlank(modifyDto.getId())) {
            throw new ServiceException("流程主键未传异常");
        }

        ModelSamplingTaskProocess samplingTaskProocess = biz.queryById(modifyDto.getId());

        ModelSamplingTaskProocess taskProocess = ModelSamplingTaskProocess.builder()
                .id(modifyDto.getId())
                .build();

        //校验当前是什么状态设置
        //点击开始生产 校验一下开始时间是否有，没有就更改实际开始实际，有的话更改完成时间以及完成状态
        if (samplingTaskProocess.getModelTaskFlag().equals(SamplingTaskProocessStatus.CROP_WAIT.getCode())
                && samplingTaskProocess.getActualStartTime() == null) {
            taskProocess.setActualStartTime(LocalDateTime.now());
            taskProocess.setModelTaskFlag(SamplingTaskProocessStatus.CROP_HAVE.getCode());
        } else {
            taskProocess.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
            taskProocess.setActualFinishTime(LocalDateTime.now());
            taskProocess.setConfirmUserId(LoginHelper.getUserId());
            taskProocess.setConfirmUserName(LoginHelper.getNickname());
        }

        // 更新主流程状态
        Boolean result = biz.updateById(taskProocess);

        // 发布流程节点完成事件（缝制节点，支持开始/完成）
        ModelSamplingTaskProocess latestProocess = biz.queryById(modifyDto.getId());
        publishModelSamplingTaskProcessCompleteMsg(latestProocess);

        //更新缝制任务状态
        if (StrUtil.equals("1", modifyDto.getSewingStageFlag())) {
            // 查询并更新 ModelSamplingTaskAllocation 的 sewingStageFlag 为 2
            String sampleingTaskId = samplingTaskProocess.getSampleingTaskId();
            List<ModelSamplingTaskAllocation> allocations = modelSamplingTaskAllocationBiz.queryList(
                    ModelSamplingTaskAllocationQueryDto.builder()
                            .sampleingTaskId(sampleingTaskId)
                            .processCode(DataProcessConfigType.SEWING.getCode())
                            .build()
            );

            if (CollUtil.isNotEmpty(allocations)) {
                allocations.forEach(allocation -> allocation.setSewingStageFlag("2")); // 设置为状态 2
                modelSamplingTaskAllocationBiz.updateBatchById(allocations); // 批量更新
            }
        } else if (StrUtil.equals("2", modifyDto.getSewingStageFlag())) {
            // 查询并更新 ModelSamplingTaskAllocation 的 sewingStageFlag 为 2
            String sampleingTaskId = samplingTaskProocess.getSampleingTaskId();
            List<ModelSamplingTaskAllocation> allocations = modelSamplingTaskAllocationBiz.queryList(
                    ModelSamplingTaskAllocationQueryDto.builder()
                            .sampleingTaskId(sampleingTaskId)
                            .processCode(DataProcessConfigType.SEWING.getCode())
                            .build()
            );

            if (CollUtil.isNotEmpty(allocations)) {
                allocations.forEach(allocation -> allocation.setSewingStageFlag("3")); // 设置为状态 3
                modelSamplingTaskAllocationBiz.updateBatchById(allocations); // 批量更新
            }
        }

        return result;
    }


    @Override
    public RestResult<String> updatePatternMakerPersonId(ModelSamplingTaskProocessModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getModelSamplingTaskIdList())) {
            throw new ServiceException("请传入对应的任务主键");
        }
        String taskId = modifyDto.getModelSamplingTaskIdList().iterator().next();
        String processCode = DataProcessConfigType.PATTERN_MAKER.getCode();

        //修改订单人数据
        return updateDevelopPerson(modifyDto, taskId, processCode);
    }


    @Override
    public RestResult<String> updateDevelopOrderPersonId(ModelSamplingTaskProocessModifyDto modifyDto) {

        if (CollUtil.isEmpty(modifyDto.getModelSamplingTaskIdList())) {
            throw new ServiceException("请传入对应的任务主键");
        }
        String taskId = modifyDto.getModelSamplingTaskIdList().iterator().next();
        String processCode = DataProcessConfigType.DEVELOP_ORDER.getCode();

        //修改订单人数据
        return updateDevelopPerson(modifyDto, taskId, processCode);
    }


    /**
     * 批量更新（编辑员工）
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchUpdateMakerPerson(ModelSamplingTaskProocessModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getModelSamplingTaskIdList())) {
            throw new ServiceException("请传入对应的任务主键");
        }
        //修改打版人员数据
        String processCode = DataProcessConfigType.PATTERN_MAKER.getCode();
        for (String taskId : modifyDto.getModelSamplingTaskIdList()) {
            updateDevelopPerson(modifyDto, taskId, processCode);
        }
        return true;
    }

    /**
     * 编辑备注
     *
     * @param modifyDto 添加数据
     * @return
     */
    @Override
    public Boolean updateMemo(ModelSamplingTaskProocessModifyDto modifyDto) {

        return biz.updateById(ModelSamplingTaskProocess.builder().id(modifyDto.getId()).memo(modifyDto.getMemo()).build());
    }


    /**
     * 更新流程签收
     *
     * @param taskIdList
     */
    @Override
    public void updateSignFor(List<String> taskIdList) {

        //查询签收流程数据
        List<ModelSamplingTaskProocess> taskProocessList = biz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(taskIdList).processCode(DataProcessConfigType.SIGN_FOR.getCode()).build());
        if (CollUtil.isEmpty(taskProocessList)) {
            //查询不到流程不做处理
            return;
        }
        //查询任务样衣数据
        List<ModelDetailBarcode> modelDetailBarcodes = modelDetailBarcodeBiz.queryList(ModelDetailBarcodeQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        Map<String, List<ModelDetailBarcode>> taskBarcodeGroup = modelDetailBarcodes.stream().collect(Collectors.groupingBy(ModelDetailBarcode::getSampleingTaskId));

        //修改流程状态数据
        List<ModelSamplingTaskProocess> taskProocesses = new ArrayList<>();
        //修改任务
        List<ModelSamplingTask> taskList = new ArrayList<>();
        taskProocessList.forEach(f -> {
            //查询全部样衣数据
            List<ModelDetailBarcode> detailBarcodeList = taskBarcodeGroup.get(f.getSampleingTaskId());
            //入库数量
            long stockCount = detailBarcodeList.stream().filter(detailBarcode -> detailBarcode.getStockStuts()).count();
            if (f.getActualStartTime() == null && stockCount == detailBarcodeList.size()) {
                f.setActualStartTime(LocalDateTime.now());
                f.setActualFinishTime(LocalDateTime.now());
                f.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
                taskProocesses.add(f);
            } else if (stockCount == detailBarcodeList.size()) {
                f.setActualFinishTime(LocalDateTime.now());
                f.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
                taskProocesses.add(f);
                //已完成的任务数据
                taskList.add(ModelSamplingTask.builder().id(f.getSampleingTaskId()).samplingStatus(SamplingTaskStatus.COMPLETE.getCode()).build());
            } else if (stockCount < detailBarcodeList.size()) {
                f.setActualStartTime(LocalDateTime.now());
                f.setModelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode());
                taskProocesses.add(f);
            }
        });

        //更新签收状态
        if (CollUtil.isNotEmpty(taskProocesses)) {
            biz.updateBatchById(taskProocessList);
        }
        //修改任务完成
        if (CollUtil.isNotEmpty(taskList)) {
            taskBiz.updateBatchById(taskList);
        }

    }

    /**
     * pc-导出打版任务(版师)
     *
     * @param queriedVo2Dto 查询条件
     */
    @Override
    public void exportPatternMakerPage(ModelSamplingTaskQueryDto queriedVo2Dto, HttpServletResponse response) {
        if (StrUtil.isBlank(queriedVo2Dto.getBrandId()) || StrUtil.isBlank(queriedVo2Dto.getQuarterDictionaryDetailCode())) {
            throw new ServiceException("请选择季度和品牌查询条件");
        }

        // 查询流程节点
        List<String> dataProcessConfigIdList = getDataProcessConfigIdList(DataProcessConfigType.PATTERN_MAKER.getCode());
        ModelSamplingTaskProocessQueryDto proocessQueryDto = getModelSamplingTaskProocessQueryDto(queriedVo2Dto, dataProcessConfigIdList);

        // 查询
        List<ModelSamplingTaskProocessViewDto> taskProocessViewDtoList = biz.queryTaskAndProocessList(proocessQueryDto);
        if (CollUtil.isEmpty(taskProocessViewDtoList)) {
            throw new ServiceException("查询不出数据");
        }
        getJsonObjects(taskProocessViewDtoList);

        List<EasyPoiModelPunchingTaskVo> easyPoiModelPunchingTaskVos = getJsonObjects(taskProocessViewDtoList)
                .stream()
                .map(jsonObject -> JSONObject.parseObject(jsonObject.toJSONString(), EasyPoiModelPunchingTaskVo.class))
                .toList();

        ExcelUtil.exportExcel(easyPoiModelPunchingTaskVos, "打版任务导出", EasyPoiModelPunchingTaskVo.class, response);
    }

    /**
     * pc-齐套撤回
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     */
    @Override
    public Boolean kittingCompleteWithdraw(ModelSamplingTaskProocessModifyDto modifyDto) {
        // 查询开发订单
        ModelDevelopOrderGroup developOrderGroup = orderGroupBiz.queryById(modifyDto.getDevelopOrderGroupId());
        if (developOrderGroup == null) {
            throw new ServiceException("查询开发订单失败");
        }

        // 更改对应状态
        ModelDevelopOrderGroupModifyDto orderGroupModifyDto = ModelDevelopOrderGroupModifyDto.builder()
                .id(developOrderGroup.getId())
                .kittingStatus(false)
                .build();
        // 查找对应的打样任务流程节点
        ModelSamplingTaskProocess taskProocess = biz.queryById(modifyDto.getId());
        if (taskProocess != null) {
            biz.update(ModelSamplingTaskProocessModifyDto.builder()
                    .id(taskProocess.getId()).modelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode()).build());
        }


        return orderGroupBiz.update(orderGroupModifyDto);
    }

    /**
     * 批量开始裁剪
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchUpdateStartCropStatus(ModelSamplingTaskProocessModifyDto modifyDto) {
        // 校验输入参数
        if (CollUtil.isEmpty(modifyDto.getDevelopOrderGroupIdList())) {
            throw new ServiceException("开发订单组ID列表不能为空");
        }

        // 查询开发订单组信息
        List<ModelDevelopOrderGroup> developOrderGroupList = orderGroupBiz.queryList(
                ModelDevelopOrderGroupQueryDto.builder()
                        .idList(modifyDto.getDevelopOrderGroupIdList())
                        .build());
        if (CollUtil.isEmpty(developOrderGroupList)) {
            throw new ServiceException("未查询到对应的开发订单组信息");
        }

        List<String> taskIdList = developOrderGroupList.stream()
                .map(ModelDevelopOrderGroup::getSampleingTaskId).filter(StrUtil::isNotBlank).distinct().toList();

        if (CollUtil.isEmpty(taskIdList)) {
            throw new ServiceException("未提取到有效的任务ID列表");
        }

        // 查询并过滤裁剪任务状态为 "开始裁剪" 的记录
        List<ModelSamplingTaskProocess> updateTaskProcess = biz.queryList(
                ModelSamplingTaskProocessQueryDto.builder()
                        .sampleingTaskIdList(taskIdList).processCode(DataProcessConfigType.CROP.getCode())
                        .modelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode()).build());
        // 校验是否有需要更新的数据
        if (CollUtil.isEmpty(updateTaskProcess)) {
            throw new ServiceException("无数据可更新");
        }

        updateTaskProcess.forEach(taskProcess -> taskProcess.setModelTaskFlag(SamplingTaskProocessStatus.CROP_WAIT.getCode()));

        return biz.updateBatchById(updateTaskProcess);
    }

    /**
     * pc-撤销任务计进入上一个节点
     *
     * @param putVo
     * @return
     */
    @Override
    public boolean rollbackFrontProcess(ModelSamplingTaskProocessPutVo putVo) {
        ModelSamplingTaskProocess taskProcess = getModelSamplingTaskProocess(putVo);
        ModelSamplingTaskProocessQueryDto processQueryDto = ModelSamplingTaskProocessQueryDto.builder()
                .sampleingTaskId(taskProcess.getSampleingTaskId()).openFlag(Boolean.TRUE).build();
        processQueryDto.setSortColumn("+sortNum");
        List<ModelSamplingTaskProocess> modelSamplingTaskProcesses = biz.queryList(processQueryDto);
        if (CollUtil.isEmpty(modelSamplingTaskProcesses)) {
            throw new ServiceException("查询不到流程配置");
        }

        // 如果当前节点是面料收货的话，随时都能撤回
        if (checkMaterial(taskProcess)) {
            return biz.updateById(taskProcess.setModelTaskFlag(SamplingTaskProocessStatus.WAIT.getCode()));
        }

        // 检查后续已完成的流程节点
        List<String> completedProcessNames = modelSamplingTaskProcesses.stream()
                .filter(f -> taskProcess.getSortNum() < f.getSortNum() && checkModelTaskFlag(f))
                .map(ModelSamplingTaskProocess::getProcessName).limit(3).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(completedProcessNames)) {
            String processNames = String.join(",", completedProcessNames);
            throw new ServiceException(processNames + "流程节点已完成,不可回撤");
        }

        // 收集需要更新的流程节点
        List<ModelSamplingTaskProocess> arrayList = new ArrayList<>();
        arrayList.add(taskProcess);

        ModelSamplingTaskProocess fabricProcess = getModelSamplingTaskProocess(modelSamplingTaskProcesses, taskProcess, arrayList);
        // 添加面料收货流程（如果需要）
        if (fabricProcess != null && arrayList.stream().noneMatch(f -> f.getDataProcessConfigId()
                .equals(fabricProcess.getDataProcessConfigId()))) {
            arrayList.add(fabricProcess);
        }

        // 更新工序状态
        arrayList.forEach(f -> f.setModelTaskFlag(SamplingTaskProocessStatus.WAIT.getCode()));
        biz.updateBatchById(arrayList);

        // 删除确认数据
        List<NodeOperationRecord> operationRecords = nodeOperationRecordBiz.queryList(NodeOperationRecordQueryDto.builder()
                .sampleingTaskId(taskProcess.getSampleingTaskId())
                .taskProocessIdList(arrayList.stream().map(ModelSamplingTaskProocess::getDataProcessConfigId).toList())
                .build());
        nodeOperationRecordBiz.removeBatchByIds(operationRecords);

        // 更新任务节点
        ModelSamplingTask modelSamplingTask = new ModelSamplingTask();
        modelSamplingTask.setId(taskProcess.getSampleingTaskId());
        modelSamplingTask.setCurrentProcessNode(arrayList.stream()
                .map(ModelSamplingTaskProocess::getDataProcessConfigId)
                .collect(Collectors.joining(",")));

        // 处理责任人
        ModelViewDto modelViewDto = productModelClient.queryById(taskProcess.getModelId());
        Set<String> responsibilityPersonIds = new HashSet<>();
        for (ModelSamplingTaskProocess process : arrayList) {
            if (StrUtil.isBlank(process.getDefaultResponsibilityPersonId()) &&
                    "印绣花".equals(process.getProcessName()) && ObjectUtil.isNotEmpty(modelViewDto)) {
                process.setDefaultResponsibilityPersonId(modelViewDto.getMerchandiser());
                process.setDefaultResponsibilityPersonName(modelViewDto.getMerchandiserName());
            }
            if (StrUtil.isNotBlank(process.getDefaultResponsibilityPersonId())) {
                String[] ids = process.getDefaultResponsibilityPersonId().split(",");
                Collections.addAll(responsibilityPersonIds, ids);
            }
        }
        modelSamplingTask.setDefaultResponsibilityPersonId(String.join(",", responsibilityPersonIds));

        return taskBiz.updateById(modelSamplingTask);
    }

    /**
     * 校验面料收获流程节点
     *
     * @param taskProcess 流程节点
     * @return boolean
     */
    private boolean checkMaterial(ModelSamplingTaskProocess taskProcess) {
        if (!MATERIAL_TYPE.equals(taskProcess.getProcessName())) {
            return false;
        }
        // 查询对应打样任务
        ModelSamplingTask task = taskBiz.queryById(taskProcess.getSampleingTaskId());
        if (task == null) {
            throw new ServiceException("查询不到打样任务");
        }

        // 处理当前流程节点
        Set<String> currentProcessNodeSet = new LinkedHashSet<>();
        if (StrUtil.isNotBlank(task.getCurrentProcessNode())) {
            Collections.addAll(currentProcessNodeSet, task.getCurrentProcessNode().split(","));
        }
        currentProcessNodeSet.add(taskProcess.getDataProcessConfigId());
        task.setCurrentProcessNode(String.join(",", currentProcessNodeSet));

        // 处理责任人ID
        Set<String> responsibilityPersonIdSet = new LinkedHashSet<>();
        if (StrUtil.isNotBlank(task.getDefaultResponsibilityPersonId())) {
            Collections.addAll(responsibilityPersonIdSet, task.getDefaultResponsibilityPersonId().split(","));
        }
        if (StrUtil.isNotBlank(taskProcess.getDefaultResponsibilityPersonId())) {
            Collections.addAll(responsibilityPersonIdSet, taskProcess.getDefaultResponsibilityPersonId().split(","));
        }
        task.setDefaultResponsibilityPersonId(String.join(",", responsibilityPersonIdSet));
        return taskBiz.updateById(task);
    }

    private ModelSamplingTaskProocess getModelSamplingTaskProocess(List<ModelSamplingTaskProocess> modelSamplingTaskProcesses, ModelSamplingTaskProocess taskProcess, List<ModelSamplingTaskProocess> arrayList) {
        ModelSamplingTaskProocess fabricProcess = null;
        for (ModelSamplingTaskProocess process : modelSamplingTaskProcesses) {
            if (checkModelTaskFlag(process)) {
                continue;
            }
            if (MATERIAL_TYPE.equals(process.getProcessName())) {
                fabricProcess = process;
            }
            if (process.getSortNum().equals(taskProcess.getSortNum())) {
                arrayList.add(process);
            }
        }
        return fabricProcess;
    }

    /**
     * 获取打样流程节点
     *
     * @param putVo 修改数据
     * @return {@link ModelSamplingTaskProocess }
     */
    private ModelSamplingTaskProocess getModelSamplingTaskProocess(ModelSamplingTaskProocessPutVo putVo) {
        if (StrUtil.isBlank(putVo.getId())) {
            throw new ServiceException("行主键必填");
        }
        ModelSamplingTaskProocess taskProcess = biz.queryById(putVo.getId());
        if (taskProcess == null) {
            throw new ServiceException("查询不到任务流程");
        }
        if (!checkModelTaskFlag(taskProcess)) {
            throw new ServiceException("当前流程节点非已完成,不可回撤");
        }
        return taskProcess;
    }


    /**
     *  检查任务节点状态
     *
     * @param process 流程
     * @return boolean
     */
    private boolean checkModelTaskFlag(ModelSamplingTaskProocess process) {
        return Objects.equals(SamplingTaskProocessStatus.COMPLETE.getCode(), process.getModelTaskFlag());
    }

    /**
     * 添加问题描述
     *
     * @param putVo 修改数据
     * @return {@link Boolean }
     */
    @Override
    public Boolean addProcessProblemDescribe(ModelSamplingTaskProocessPutVo putVo) {
        if (StrUtil.isBlank(putVo.getProblemDescribe()) || StrUtil.isBlank(putVo.getId())) {
            throw new ServiceException("问题描述必填");
        }
        ModelSamplingTaskProocess samplingTaskProcess = biz.queryById(putVo.getId());
        if (samplingTaskProcess == null) {
            throw new ServiceException("查询不到任务流程");
        }

        return addProblemDescribe(putVo, samplingTaskProcess);
    }

    /**
     * 撤回进入上一节点
     * @param putVo
     * @return
     */
    @Override
    public boolean taRollbackFrontProcess(ModelSamplingTaskProocessPutVo putVo) {
        ModelSamplingTaskProocess taskProcess = getModelSamplingTaskProocess(putVo);
        ModelSamplingTaskProocess taskProocess = ModelSamplingTaskProocess.builder().id(taskProcess.getId()).modelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode()).build();
        return biz.updateById(taskProocess);
    }


    /**
     * (同安)我的任务代办导出
     * @param queriedVo2Dto 添加数据
     * @param response
     */
    @Override
    public void waitTaskExport(ModelSamplingTaskQueryDto queriedVo2Dto, HttpServletResponse response) {
        //阶段和季度必填
        if (StrUtil.isBlank(queriedVo2Dto.getStageDictionaryDetailCode()) || StrUtil.isBlank(queriedVo2Dto.getQuarterDictionaryDetailCode())){
            throw new ServiceException("阶段和季度不能为空");
        }

        //查询代办任务
        ModelSamplingTaskProocessQueryDto proocessQueryDto = getWaitTaskModelSamplingTaskProocessQueryDto(queriedVo2Dto);

        List<ModelSamplingTaskProocessViewDto> waitTaskList;
        if (queriedVo2Dto.getQuarterDictionaryDetailCode() != null
                || queriedVo2Dto.getBrandId() != null
                || queriedVo2Dto.getStageDictionaryDetailCode() != null
                || queriedVo2Dto.getDevelopOrderStatus() != null
                || queriedVo2Dto.getStyleClassifyName() != null
                || StrUtil.isNotBlank(queriedVo2Dto.getLikeArticleNo())
        ) {
            //sql注入
            proocessQueryDto.setSortColumn(withTableAliasMulti(queriedVo2Dto.getSortColumn(), "a"));
            waitTaskList = biz.queryTaskAndProocessList(proocessQueryDto);
        } else {
            //sql注入
            proocessQueryDto.setSortColumn(queriedVo2Dto.getSortColumn());
            List<ModelSamplingTaskProocess> samplingTaskProocesses = biz.queryList(proocessQueryDto);
            waitTaskList = ModelSamplingTaskProocessMapper.INSTANCE.entityList2ViewDtoList(samplingTaskProocesses);
        }

        if (CollUtil.isEmpty(waitTaskList)){
            throw new ServiceException("没有代办任务导出");
        }


        List<JSONObject> returnList = getHandleReturnList(waitTaskList, null);
        //设置按钮状态 - 支持多种状态显示
        returnList.forEach(f -> {
            Byte modelTaskFlag = f.getByte("modelTaskFlag");
            if (Objects.equals(modelTaskFlag, SamplingTaskProocessStatus.COMPLETE.getCode())) {
                f.put("processStatusName", "已完成");
                f.put("btnsStatus", "2");
            } else if (Objects.equals(modelTaskFlag, SamplingTaskProocessStatus.HAVE.getCode())) {
                f.put("processStatusName", "进行中");
                f.put("btnsStatus", "1");
            } else if (Objects.equals(modelTaskFlag, SamplingTaskProocessStatus.CROP_HAVE.getCode())) {
                f.put("processStatusName", "裁剪中");
                f.put("btnsStatus", "1");
            } else {
                f.put("processStatusName", "待生产");
                f.put("btnsStatus", "1");
            }
        });

        //获取表头
        List<ExcelExportEntity> headList = new ArrayList<>();
        headList.add(new ExcelExportEntity("款号", "modelCode"));
        headList.add(new ExcelExportEntity("货号", "articleNo"));
        headList.add(new ExcelExportEntity("订单状态", "developOrderStatusName"));
        headList.add(new ExcelExportEntity("季度", "quarterDetailName"));
        headList.add(new ExcelExportEntity("阶段", "stageDetailName"));
        headList.add(new ExcelExportEntity("针梭织", "knitWovenDictionaryDetailName"));
        headList.add(new ExcelExportEntity("业务板块", "businessPieceName"));
//        headList.add(new ExcelExportEntity("品名", "styleClassifyName"));
//        headList.add(new ExcelExportEntity("品牌", "brandName"));
        headList.add(new ExcelExportEntity("数量", "totalQuantity"));
        headList.add(new ExcelExportEntity("交期", "deliveryTime"));
        headList.add(new ExcelExportEntity("前置OK", "frontProcessCompleteName"));
        headList.add(new ExcelExportEntity("流程名称", "processName"));
        headList.add(new ExcelExportEntity("计划完成时间", "planFinishDateTime"));
        headList.add(new ExcelExportEntity("完成人", "confirmName"));
        headList.add(new ExcelExportEntity("完成时间", "confirmDate"));

        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, returnList);
            // 设置响应头
            String fileName = "任务代办导出" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
//            FileOutputStream outputStream = new FileOutputStream("D://124.xlsx");
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            try {
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter pw = response.getWriter();
                pw.write("导出文件异常！");
            } catch (IOException ex) {
            }

        }

    }


    /**
     * app 缝制任务开始生产
     *
     * @param modifyDto 添加数据
     * @return
     */
    @Override
    public Boolean sewingStartProduce(ModelSamplingTaskProocessModifyDto modifyDto) {

        ModelSamplingTaskProocessQueryDto taskProocess = ModelSamplingTaskProocessQueryDto.builder()
                .sampleingTaskId(modifyDto.getSampleingTaskId())
                .processCode(DataProcessConfigType.SEWING.getCode())
                .build();
        ModelSamplingTaskProocess samplingTaskProocess = biz.queryByModel(taskProocess);
        if (samplingTaskProocess == null) {
            throw new ServiceException("查询缝制流程配置查询不到");
        }

        if (taskProocess.getModelTaskFlag() != null) {
            return true;
        }

        ModelSamplingTaskProocess modelSamplingTaskProocess = ModelSamplingTaskProocess.builder()
                .id(samplingTaskProocess.getId()).modelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode())
                .actualStartTime(LocalDateTime.now())
                .modelTaskFlag(SamplingTaskProocessStatus.CROP_HAVE.getCode())
                .build();

        // 查询并更新 ModelSamplingTaskAllocation 的 sewingStageFlag 为 2
        String sampleingTaskId = samplingTaskProocess.getSampleingTaskId();
        List<ModelSamplingTaskAllocation> allocations = modelSamplingTaskAllocationBiz.queryList(
                ModelSamplingTaskAllocationQueryDto.builder()
                        .sampleingTaskId(sampleingTaskId)
                        .processCode(DataProcessConfigType.SEWING.getCode())
                        .build()
        );

        if (CollUtil.isNotEmpty(allocations)) {
            allocations.forEach(allocation -> allocation.setSewingStageFlag("2")); // 设置为状态 2
            modelSamplingTaskAllocationBiz.updateBatchById(allocations); // 批量更新
        }


        return biz.updateById(modelSamplingTaskProocess);
    }

    /**
     * 更新配套物料库存进度(同安)
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updateMatingProgress(ModelSamplingTaskProocessModifyDto modifyDto) {
        if (StrUtil.isBlank(modifyDto.getMaterialType()) && StrUtil.isBlank(modifyDto.getSampleingTaskId())) {
            throw new ServiceException("物料类型和任务id必填");
        }

        ModelSamplingTaskBomModifyDto bomModifyDto = ModelSamplingTaskBomModifyDto
                .builder()
                .sampleingTaskId(modifyDto.getSampleingTaskId())
                .bigCategoryCode(modifyDto.getMaterialType())
                .build();
        return modelSamplingTaskBomService.updateInventory(bomModifyDto);
    }

    private RestResult<String> updateDevelopPerson(ModelSamplingTaskProocessModifyDto modifyDto, String taskId, String processCode) {
        ModelSamplingTaskProocess samplingTaskProocess = biz.queryByModel(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(taskId).processCode(processCode).build());
        if (Objects.isNull(samplingTaskProocess)) {
            return RestResult.fail("该任务没有流程," + DataProcessConfigType.getNameByCode(processCode));
        }

        //查询用户
        List<AccountUserViewDto> userViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(modifyDto.getResponsibilityPersonIdList()).build());
        ModelSamplingTaskProocess taskProocess = ModelSamplingTaskProocess.builder()
                .id(samplingTaskProocess.getId())
                .defaultResponsibilityPersonId(userViewDtos.stream().map(AccountUserViewDto::getId).collect(Collectors.joining(",")))
                .defaultResponsibilityPersonName(userViewDtos.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")))
                .build();
        boolean updateFlag = biz.updateById(taskProocess);
        return RestResult.success(updateFlag ? "更新成功" : "更新失败");
    }

    /**
     * 刷新打样任务当前流程节点
     *
     * @param putVo
     */
    private void refreshTaskProcessNode(ModelSamplingTaskProocessPutVo putVo) {
        //查询会更新的流程配置
        ModelSamplingTaskProocess samplingTaskProocess = biz.queryById(putVo.getId());
        //查询全部流程配置，查询当前流程前面是全部已完成(全部已完成进入，打样任务无节点，否则进入下一节点)
        ModelSamplingTaskProocessQueryDto taskProocessQueryDto = ModelSamplingTaskProocessQueryDto.builder().build();
        taskProocessQueryDto.setSampleingTaskId(samplingTaskProocess.getSampleingTaskId());
        taskProocessQueryDto.setOpenFlag(Boolean.TRUE);
        taskProocessQueryDto.setNeModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
        taskProocessQueryDto.setGtSortNum(samplingTaskProocess.getSortNum());
        taskProocessQueryDto.setSortColumn("+sortNum");
        List<ModelSamplingTaskProocess> taskProocessList = biz.queryList(taskProocessQueryDto);
        //查询流程是否需要流转到下一个流程节点的

        ModelConfirm modelConfirm = modelConfirmBiz.queryByModel(ModelConfirmQueryDto.builder().modelId(samplingTaskProocess.getModelId()).confirmType(1).build());

        //直接全部完成
//        ModelSamplingTask samplingTask = ModelSamplingTask.builder().id(samplingTaskProocess.getSampleingTaskId()).currentProcessNode("").build();
        ModelSamplingTask samplingTask = taskBiz.queryById(samplingTaskProocess.getSampleingTaskId());
//        samplingTask.setCurrentProcessNode("");

        if (CollUtil.isNotEmpty(taskProocessList)) {
            //查询打样任务
//            ModelSamplingTask modelSamplingTask = taskBiz.queryById(samplingTaskProocess.getSampleingTaskId());
            //如果当前节点是任务节点的点击完成,则进入下一步骤
            if (samplingTask.getCurrentProcessNode().equals(samplingTaskProocess.getDataProcessConfigId())) {

                handleNextStepProccess(taskProocessQueryDto, samplingTask, modelConfirm);

            } else {


                ModelSamplingTaskProocess taskProocess = biz.queryByModel(ModelSamplingTaskProocessQueryDto.builder()
                        .sampleingTaskId(samplingTaskProocess.getSampleingTaskId())
                        .processName("面料收货")
                        .build());


                //可能是多个节点并行，需要删除其中一个
                List<String> DataProcessConfigIdList = Arrays.stream(samplingTask.getCurrentProcessNode().split(",")).collect(Collectors.toList());
                DataProcessConfigIdList.remove(samplingTaskProocess.getDataProcessConfigId());


                if (taskProocess != null && DataProcessConfigIdList.size() == 1 && DataProcessConfigIdList.contains(taskProocess.getDataProcessConfigId())) {
                    //如果只剩余一个面料收货则进入下一步
                    taskProocessQueryDto.setNeDataProcessConfigId(taskProocess.getDataProcessConfigId());

                    handleNextStepProccess(taskProocessQueryDto, samplingTask, modelConfirm);

                    samplingTask.setCurrentProcessNode(samplingTask.getCurrentProcessNode() + "," + taskProocess.getDataProcessConfigId());
                    //需要处理的用户id
                    String newDefPersonId = samplingTask.getDefaultResponsibilityPersonId() + "," + taskProocess.getDefaultResponsibilityPersonId();
                    //新处理数据
                    String handNewDefPersonId = Arrays.stream(newDefPersonId.split(",")).distinct().collect(Collectors.joining(","));
                    samplingTask.setDefaultResponsibilityPersonId(handNewDefPersonId);
                } else {
                    samplingTask.setCurrentProcessNode(String.join(",", DataProcessConfigIdList));
                }

            }
        }

        updateSamplingStatus(samplingTaskProocess, samplingTask);

        taskBiz.updateById(samplingTask);

    }

    private void handleNextStepProccess(ModelSamplingTaskProocessQueryDto taskProocessQueryDto, ModelSamplingTask samplingTask, ModelConfirm modelConfirm) {
        //查询下一个未完成的节点
        taskProocessQueryDto.setNeModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
        List<ModelSamplingTaskProocess> taskProocess = biz.queryList(taskProocessQueryDto);

        if (CollUtil.isNotEmpty(taskProocess)) {
            Integer sortNum = taskProocess.get(0).getSortNum();
            List<ModelSamplingTaskProocess> samplingTaskProocessList = taskProocess.stream().filter(f -> Objects.equals(f.getSortNum(), sortNum)).toList();
            //更新任务节点
            samplingTask.setCurrentProcessNode(samplingTaskProocessList.stream().map(ModelSamplingTaskProocess::getDataProcessConfigId).collect(Collectors.joining(",")));

            String defaultResponsibilityPersonId = samplingTaskProocessList.stream()
                    .map(m -> {
                        //印绣花 （更改为最新同步确认负责人会默认确认人，这里做一个兼容历史数据，历史数据的印绣花负责人还是空的）
                        if (StrUtil.isBlank(m.getDefaultResponsibilityPersonId()) && "印绣花".equals(m.getProcessName()) && ObjectUtil.isNotEmpty(modelConfirm)) {
                            m.setDefaultResponsibilityPersonId(modelConfirm.getCreator());
                            m.setDefaultResponsibilityPersonName(modelConfirm.getCreateName());
                        }
                        return m;
                    })
                    .filter(f -> StrUtil.isNotBlank(f.getDefaultResponsibilityPersonId()))
                    .map(m -> Arrays.stream(m.getDefaultResponsibilityPersonId().split(",")).collect(Collectors.toList()))
                    .flatMap(Collection::stream).distinct()
                    .collect(Collectors.joining(","));
            samplingTask.setDefaultResponsibilityPersonId(defaultResponsibilityPersonId);

            //查询款式
            ModelViewDto modelViewDto = productModelClient.queryById(samplingTask.getModelId());
            if (ObjectUtil.isNotEmpty(modelViewDto)) {
                samplingTaskProocessList.forEach(f -> {
                    f.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());
                    f.setBusinessPieceId(modelViewDto.getBusinessPieceId());
                });
            }

            //更新下一节点的实际开始时间（上一节点结束，下一节点开始）
            samplingTaskProocessList.forEach(f -> f.setActualStartTime(LocalDateTime.now()));
            biz.updateBatchById(samplingTaskProocessList);
        }
    }

    private void updateSamplingStatus(ModelSamplingTaskProocess samplingTaskProcess, ModelSamplingTask samplingTask) {
        //节点流程序号 = 版师  ： 状态（欠纸样）
        //版师 《= 节点流程序号《=唛架  ： 状态（待裁）
        //唛架 《 节点流程序号《=裁剪  ： 状态（待上衣）
        //其它不变：生产中（领料缝制）

        //欠纸样：版师未完成
        //待裁剪：版师完成后
        //待上线：裁剪完后待上线
        //生产中：分配了样衣工
        //已完成：缝制报工完成

//        欠纸样：开单员未完成到版师未完成
//        待排唛架：版师完成后唛架未完成
//        待裁剪：唛架完成后到裁剪未完成
//        待上线：裁剪完成后到样衣待领料缝制
//        生产中：领料缝制分配样衣工(班组长)
//        已完成：缝制报工完成。


        Map<String, List<ProcessConfigViewDto>> processConfigViewDtoMap = new HashMap<>();
        List<ProcessConfigViewDto> processConfigViewDos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder().processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue()).build());
        if (CollUtil.isNotEmpty(processConfigViewDos)) {
            processConfigViewDtoMap = processConfigViewDos.stream().collect(Collectors.groupingBy(ProcessConfigViewDto::getProcessName));
        }

        initSort(samplingTaskProcess, samplingTask, processConfigViewDtoMap);

        // 查询款条码是否分配样衣工  生产中：分配了样衣工
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().modelId(samplingTask.getModelId()).build());
        if (CollUtil.isNotEmpty(modelBarcodes)) {
            List<ModelBarcode> barcodeList = modelBarcodes.stream().filter(f -> ObjectUtil.isNotEmpty(f.getAssignEmployees())).toList();
            if (CollUtil.isNotEmpty(barcodeList)) {
                samplingTask.setSamplingStatus(SamplingTaskStatus.HAVE.getCode());
            }
        }

        List<ModelSamplingTaskProocess> modelSamplingTaskProcesses = biz.queryList(ModelSamplingTaskProocessQueryDto.builder()
                .sampleingTaskId(samplingTaskProcess.getSampleingTaskId()).openFlag(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(modelSamplingTaskProcesses)) {
            //查询任务是否有未完成的节点
            List<ModelSamplingTaskProocess> samplingTaskProcesses = modelSamplingTaskProcesses.stream().filter(f -> f.getModelTaskFlag().equals(SamplingTaskProocessStatus.HAVE.getCode())
                    || f.getModelTaskFlag().equals(SamplingTaskProocessStatus.WAIT.getCode())).toList();
            if (CollUtil.isEmpty(samplingTaskProcesses)) {
                // 没有则全部完成 打样任务更新为 已完成
                samplingTask.setSamplingStatus(SamplingTaskStatus.COMPLETE.getCode());
            }
        }
    }

    private void initSort(ModelSamplingTaskProocess samplingTaskProocess, ModelSamplingTask samplingTask, Map<String, List<ProcessConfigViewDto>> processConfigViewDtoMap) {
        if (samplingTaskProocess.getProcessName().equals(DEVELOP_TYPE)
                || samplingTaskProocess.getProcessName().equals(MARKER_TYPE)
                || samplingTaskProocess.getProcessName().equals(TRIM_TYPE)) {
            // 版师 顺序号
            Integer bsSort = 0;
            // 唛架 顺序号
            Integer mjSort = 0;
            // 裁剪 顺序号
            Integer cjSort = 0;
            if (processConfigViewDtoMap.containsKey(DEVELOP_TYPE)) {
                bsSort = processConfigViewDtoMap.get(DEVELOP_TYPE).get(0).getSortNum();
            }
            if (processConfigViewDtoMap.containsKey(MARKER_TYPE)) {
                mjSort = processConfigViewDtoMap.get(MARKER_TYPE).get(0).getSortNum();
            }
            processConfigViewDtoMap.getOrDefault(TRIM_TYPE, new ArrayList<>());
            if (processConfigViewDtoMap.containsKey(TRIM_TYPE)) {
                cjSort = processConfigViewDtoMap.get(TRIM_TYPE).get(0).getSortNum();
            }
//            if (Objects.equals(samplingTaskProocess.getSortNum(), bsSort)) {
//                samplingTask.setSamplingStatus(SamplingTaskStatus.WAIT.getCode());
//            } else if (samplingTaskProocess.getSortNum() > bsSort && samplingTaskProocess.getSortNum() <= mjSort) {
//                samplingTask.setSamplingStatus(SamplingTaskStatus.WAIT.getCode());
//            } else if (samplingTaskProocess.getSortNum() > mjSort && samplingTaskProocess.getSortNum() <= cjSort) {
//                samplingTask.setSamplingStatus(SamplingTaskStatus.WAITINGFORTHETOP.getCode());
//            }

            if (samplingTaskProocess.getSortNum() >= bsSort && samplingTaskProocess.getSortNum() < mjSort) {
                samplingTask.setSamplingStatus(SamplingTaskStatus.WAITINGFORTHESTAGE.getCode());
            } else if (samplingTaskProocess.getSortNum() >= mjSort && samplingTaskProocess.getSortNum() < cjSort) {
                samplingTask.setSamplingStatus(SamplingTaskStatus.WAIT.getCode());
            } else if (samplingTaskProocess.getSortNum() >= cjSort) {
                samplingTask.setSamplingStatus(SamplingTaskStatus.WAITINGFORTHETOP.getCode());
            }
        }
    }


    /**
     * 查询基础流程配置id
     *
     * @return
     */
    private List<String> getDataProcessConfigIdList(String processCode) {
        //先查询基础流程配置id
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder().processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue()).processCode(processCode).build());
        if (CollUtil.isEmpty(processConfigViewDtos)) {
            throw new ServiceException(ProcessType.SAMPLE_MAKING_PROCESS.getName() + "流程配置不存在");
        }
        return processConfigViewDtos.stream().map(ProcessConfigViewDto::getId).toList();
    }


    /**
     * 获取处理返回列表
     */
    private List<JSONObject> getHandleReturnList(List<ModelSamplingTaskProocessViewDto> pageInfoList, Boolean articleNoSign) {
        //查询打样流程任务
        List<String> taskIdList = pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getSampleingTaskId).distinct().toList();
        //查询打样任务
        List<ModelSamplingTask> taskList = taskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(taskIdList).build());
        Map<String, ModelSamplingTask> samplingTaskMap = taskList.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));

        //查询款式
        List<String> modelIdList = pageInfoList.stream().map(ModelSamplingTaskProocessViewDto::getModelId).distinct().toList();
        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));


        //查询细码数据
        Map<String, List<ModelDetailSize>> taskIdAndTotalGroup = getTaskIdAndTotalGroup(articleNoSign, taskIdList);

        // 查询款式色组数量
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupCountMap = getModelColourGroupCountMap(modelIdList);


        Map<String, List<ModelDevelopOrderGroup>> taskIdAndArticleNoGroup = new HashMap<>();
        List<ModelDevelopOrderGroup> developOrderGroups = orderGroupBiz.queryList(ModelDevelopOrderGroupQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isNotEmpty(developOrderGroups)){
            taskIdAndArticleNoGroup.putAll(developOrderGroups.stream().collect(Collectors.groupingBy(ModelDevelopOrderGroup::getSampleingTaskId)));
        }

        //查询前置流程是否完成
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder().processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue()).build());

        //查询流程配置，查询当前流程前置流程是什么(获取前置流程配置是否完成)
        Map<String, Byte> frontConfigMap = getFrontConfigMap(pageInfoList, processConfigViewDtos, taskIdList);


        List<JSONObject> returnList = new ArrayList<>();
        pageInfoList.forEach(f -> {
            //字段处理
            JSONObject object = new JSONObject();
            returnList.add(object);
            //查询任务
            ModelSamplingTask modelSamplingTask = getModelSamplingTask(f, samplingTaskMap);
            ModelViewDto modelViewDto = getModelViewDto(f, modelViewDtoMap);

            //任务id
            object.put("id", f.getId());
            //任务id
            object.put("sampleingTaskId", f.getSampleingTaskId());
            //流程配置
            object.put("processName", f.getProcessName());
            //流程配置
            object.put("dataProcessConfigId", f.getDataProcessConfigId());
            //款号
            object.put("modelCode", f.getModelCode());
            //款式id
            object.put("modelId", f.getModelId());
            //开发任务状态
            object.put("taskStatus", modelSamplingTask.getTaskStatus());
            //开发订单状态
            object.put("developOrderStatus", modelSamplingTask.getDevelopOrderStatus());
            // 货号
            object.put("articleNo", f.getArticleNo());
            //颜色
            object.put("colorName", f.getColorName());
            //开发订单主键
            object.put("developOrderGroupId", f.getDevelopOrderGroupId());

            if (f.getDevelopOrderKittingStatus() != null) {
                object.put("developOrderKittingStatus", f.getDevelopOrderKittingStatus());
            }

            //订单状态名称
            handleDevelopOrderStatusName(modelSamplingTask, object);
            //打样单号
            object.put("samplingTaskNo", modelSamplingTask.getSamplingTaskNo());
            //品名
            object.put("styleClassifyName", modelViewDto.getStyleClassifyName());
            //品牌
            object.put("brandName", modelViewDto.getBrandName());
            //季度
            object.put("quarterDetailName", modelViewDto.getQuarterDictionaryDetailName());
            //阶段
            object.put("stageDetailName", modelViewDto.getStageDictionaryDetailName() + Optional.ofNullable(modelSamplingTask.getFrequency()).filter(of -> of != null && --of > 0).map(om -> "(" + --om + ")").orElse(""));
            //系列
            object.put("seriesName", modelViewDto.getSeriesName());
            //主题
            object.put("topicName", modelViewDto.getTopicName());
            //交期
            object.put("deliveryTime", modelSamplingTask.getDeliveryTime());
            //分配员工
            object.put("defaultResponsibilityPersonName", f.getDefaultResponsibilityPersonName());
            //确认人
            object.put("confirmName", f.getConfirmUserName());
            //计划完成时间
            object.put("planFinishDateTime", f.getPlanFinishDateTime());
            //计划开始时间
            object.put("planBeginDateTime", f.getPlanBeginDateTime());
            //实际开始时间
            object.put("actualStartTime", f.getActualStartTime());
            //实际完成时间
            object.put("ActualFinishTime", f.getActualFinishTime());
            //完成时间
            object.put("confirmTime", f.getActualFinishTime());
            //完成时间（天）
            object.put("confirmDate", f.getActualFinishTime() == null ? null : f.getActualFinishTime().toLocalDate());
            //备注
            object.put("memo", f.getMemo());
            //生产线
            object.put("productLine", modelSamplingTask.getProductLine());
            //货号
            object.put("articleNo", modelSamplingTask.getArticleNo());
            // 数量按尺码展示，如 L-10,M-5
            String totalQuantityDisplay = getTotalQuantityDisplay(articleNoSign, f, taskIdAndTotalGroup);
            //数量
            object.put("totalQuantity", totalQuantityDisplay);
            //完成数量
            object.put("completeQuantity", f.getCompleteQuantity() == null ? 0 : f.getCompleteQuantity());
            //sku数

            List<ModelDevelopOrderGroup> developOrderGroupList = taskIdAndArticleNoGroup.get(f.getSampleingTaskId());
            object.put("skuNum", developOrderGroupList == null ? 0 : developOrderGroupList.size());
            if (StrUtil.isBlank(modelSamplingTask.getArticleNo()) && developOrderGroupList != null) {
                object.put("articleNo", developOrderGroupList.stream().map(ModelDevelopOrderGroup::getArticleNo).sorted().collect(Collectors.joining(",")));
            }

            //1-没有责任人
            object.put("defaultResponsibilityPersonId", f.getDefaultResponsibilityPersonId());
            //裁剪流程状态设置   1-待开始  2-已完成 3-带裁剪  4-裁剪中(其他照常)
            object.put("modelTaskFlag", f.getModelTaskFlag());
            //裁剪流程状态名设置   1-缝制中 2-缝制完成
//            if (1 == f.getModelTaskFlag()) {
//                object.put("modelTaskFlagName", "缝制中");
//            } else if (2 == f.getModelTaskFlag()) {
//                object.put("modelTaskFlagName", "缝制完成");
//            }
            //齐套状态
            object.put("kittingStatusName", f.getModelTaskFlag() != null && 1 == f.getModelTaskFlag() ? "待配套" : "已配套");
            object.put("kittingStatus", modelSamplingTask.getKittingStatus());
            //齐套完成时间
            object.put("kittingTime", modelSamplingTask.getKittingTime());
            //确认名称
            object.put("confirmUserName", f.getConfirmUserName());
            //完成班组(裁剪所用)
            object.put("completeTeamName", f.getCompleteTeamName());
            //完成班组ID(裁剪所用)
            object.put("completeTeamId", f.getCompleteTeamId());
            object.put("completeTeamList", f.getCompleteTeamId() == null ? null : f.getCompleteTeamId().split(","));
            // 业务板块ID
            object.put("businessPieceName", modelViewDto.getBusinessPieceName());
            // 针梭织
            object.put("knitWovenDictionaryDetailName", modelViewDto.getKnitWovenDictionaryDetailName());

            //不可选中批量编辑的行
            if (f.getModelTaskFlag().equals(SamplingTaskProocessStatus.COMPLETE.getCode())) {
                object.put("isRowUnSelected", true);
            }

            //前置流程是否完成
            object.put("frontProcessCompleteName", frontConfigMap.getOrDefault(f.getSampleingTaskId(), (byte) 0).equals(SamplingTaskProocessStatus.COMPLETE.getCode()) ? "前置完成" : "前置待完");
            object.put("createName", f.getCreateName());
            object.put("createTime", f.getCreateTime());
            object.put("updateName", f.getUpdateName());
            object.put("updateTime", f.getUpdateTime());
        });
        return returnList;
    }

    private static String getTotalQuantityDisplay(Boolean articleNoSign, ModelSamplingTaskProocessViewDto f, Map<String, List<ModelDetailSize>> taskIdAndTotalGroup) {
        String totalQuantityDisplay = "0";

        String sampleingTaskKey = getSampleingTaskKey(articleNoSign, f);
        List<ModelDetailSize> detailSizes = taskIdAndTotalGroup.get(sampleingTaskKey);
        if (CollUtil.isNotEmpty(detailSizes)) {
            LinkedHashMap<String, Integer> linkedHashMap = detailSizes.stream()
                    .filter(size -> size.getMeasure() != null && size.getQuantity() != null)
                    .collect(Collectors.groupingBy(ModelDetailSize::getMeasure, LinkedHashMap::new, Collectors.summingInt(ModelDetailSize::getQuantity)));
            totalQuantityDisplay = linkedHashMap.entrySet().stream().map(m -> m.getKey() + "-" + m.getValue()).collect(Collectors.joining(","));

//                totalQuantityDisplay = detailSizes.stream()
//                        .filter(size -> size.getMeasure() != null && size.getQuantity() != null)
//                        .map(size -> size.getMeasure() + "-" + size.getQuantity())
//                        .collect(Collectors.joining(","));
        }
        return totalQuantityDisplay;
    }

    private static String getSampleingTaskKey(Boolean articleNoSign, ModelSamplingTaskProocessViewDto f) {
        String sampleingTaskKey;
        if (articleNoSign != null && articleNoSign) {
            sampleingTaskKey = f.getSampleingTaskId() + "_" + f.getArticleNo();
        } else {
            sampleingTaskKey = f.getSampleingTaskId();
        }
        return sampleingTaskKey;
    }

    private static void handleDevelopOrderStatusName(ModelSamplingTask modelSamplingTask, JSONObject object) {
        if (modelSamplingTask.getDevelopOrderStatus() != null) {
            object.put("developOrderStatusName", DevelopOrderStatus.getNameByCode(modelSamplingTask.getDevelopOrderStatus()));
            object.put("developOrderStatusName_color", DevelopOrderStatus.getColorByCode(modelSamplingTask.getDevelopOrderStatus()));
        } else {
            object.put("developOrderStatusName", "");
            object.put("developOrderStatusName_color", "");
        }
    }

    private static ModelViewDto getModelViewDto(ModelSamplingTaskProocessViewDto f, Map<String, ModelViewDto> modelViewDtoMap) {
        ModelViewDto modelViewDto = modelViewDtoMap.get(f.getModelId());
        if (modelViewDto == null) {
            modelViewDto = ModelViewDto.builder().id(f.getModelId()).build();
        }
        return modelViewDto;
    }

    private static ModelSamplingTask getModelSamplingTask(ModelSamplingTaskProocessViewDto f, Map<String, ModelSamplingTask> samplingTaskMap) {
        ModelSamplingTask modelSamplingTask = samplingTaskMap.get(f.getSampleingTaskId());
        if (modelSamplingTask == null) {
            //建一个假类
            modelSamplingTask = ModelSamplingTask.builder().id(f.getSampleingTaskId()).build();
        }
        return modelSamplingTask;
    }

    private Map<String, List<ModelColourGroupViewDto>> getModelColourGroupCountMap(List<String> modelIdList) {
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupCountMap;
        List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(
                ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build()
        );
        if (CollUtil.isNotEmpty(colourGroupViewDtos)) {
            modelColourGroupCountMap = colourGroupViewDtos.stream()
                    .collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId, Collectors.toList()));
        } else {
            modelColourGroupCountMap = new HashMap<>();
        }
        return modelColourGroupCountMap;
    }

    /**
     * 获取细码表映射集合
     *
     * @param articleNoSign 货号标识
     * @param taskIdList    打样任务主键列表
     * @return {@link Map }<{@link String }, {@link List }<{@link ModelDetailSize }>>
     */
    private Map<String, List<ModelDetailSize>> getTaskIdAndTotalGroup(Boolean articleNoSign, List<String> taskIdList) {
        Map<String, List<ModelDetailSize>> taskIdAndTotalGroup;
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)) {
            if (articleNoSign != null && articleNoSign) {
                taskIdAndTotalGroup = modelDetailSizes.stream().collect(Collectors.groupingBy(size -> size.getSampleingTaskId() + "-" + size.getArticleNo()));
            } else {
                taskIdAndTotalGroup = modelDetailSizes.stream().collect(Collectors.groupingBy(ModelDetailSize::getSampleingTaskId));
            }
        } else {
            taskIdAndTotalGroup = new HashMap<>();
        }
        return taskIdAndTotalGroup;
    }

    private Map<String, Byte> getFrontConfigMap(List<ModelSamplingTaskProocessViewDto> pageInfoList, List<ProcessConfigViewDto> processConfigViewDtos, List<String> taskIdList) {
        Map<String, Byte> frontConfigMap = new HashMap<>();
        String processCode = pageInfoList.get(0).getProcessCode();
        ProcessConfigViewDto processConfigViewDto = processConfigViewDtos.stream().filter(f -> Objects.equals(f.getProcessCode(), processCode)).findFirst().orElse(null);
        if (processConfigViewDto != null) {
            ProcessConfigViewDto frontProcessConfig = processConfigViewDtos.stream()
                    .sorted(Comparator.comparing(ProcessConfigViewDto::getSortNum).reversed())
                    .filter(f -> f.getSortNum() < processConfigViewDto.getSortNum()).findFirst().orElse(null);
            if (frontProcessConfig != null) {
                List<ModelSamplingTaskProocess> samplingTaskProocessList = biz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(taskIdList).processCode(frontProcessConfig.getProcessCode()).build());
                if (CollUtil.isNotEmpty(samplingTaskProocessList)) {
                    Map<String, Byte> frontMap = samplingTaskProocessList.stream().collect(Collectors.toMap(ModelSamplingTaskProocess::getSampleingTaskId, ModelSamplingTaskProocess::getModelTaskFlag, (k1, k2) -> k1));
                    frontConfigMap.putAll(frontMap);
                }
            }
        }
        return frontConfigMap;
    }


    /**
     * 获取裁剪流程任务 并修改状态
     *
     * @param modifyDto
     * @return
     */
    private List<ModelSamplingTaskProocess> getModelSamplingTaskProocesses(ModelSamplingTaskProocessModifyDto modifyDto) {
        //查询当前行流程数据
        ModelSamplingTaskProocess samplingTaskProocess = biz.queryById(modifyDto.getId());
        //查询裁剪流程配置基础数据
        List<ModelSamplingTaskProocess> samplingTaskProocesses = biz.queryList(ModelSamplingTaskProocessQueryDto.builder()
                .sampleingTaskId(samplingTaskProocess.getSampleingTaskId())
                .processCode(DataProcessConfigType.CROP.getCode())
                .build());
        if (CollUtil.isEmpty(samplingTaskProocesses)) {
            throw new ServiceException("裁剪流程不存在");
        }
        samplingTaskProocesses.forEach(f -> {
            f.setModelTaskFlag(modifyDto.getModelTaskFlag());
        });
        return samplingTaskProocesses;
    }

}
