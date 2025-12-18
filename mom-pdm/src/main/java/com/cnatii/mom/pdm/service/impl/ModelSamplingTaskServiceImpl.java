package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.*;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataBusinessPieceClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataProcessConfigClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataBusinessPieceViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.common.enums.data.*;
import com.cnatii.mom.common.enums.pdm.*;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.add.*;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmModelDetailSizeDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmModelRepeatProgressDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmQueryDetailSizeDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmQueryStyleRepeatDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.event.ModelSamplingTaskCreatedEvent;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskProocessMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.*;
import com.cnatii.mom.pdm.vo.input.EasyPoiProgressTrackingVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskChaseOrderPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskProocessPutVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskPutVo;
import com.cnatii.mom.pdm.vo.output.Column;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskProocessGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskReportVo;
import com.cnatii.mom.pdm.vo.query.ModelDetailSizeQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskRepeatSyncTaskVo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * <p>
 * 款式打样任务表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class ModelSamplingTaskServiceImpl implements ModelSamplingTaskService {

    private static final Map<String, String> STAGE_MAPPING = new HashMap<>();
    private static final Map<String, String> REVERSE_STAGE_MAPPING = new HashMap<>();

    static {
        STAGE_MAPPING.put("销样", "二选");
        STAGE_MAPPING.put("二选", "一选");
        STAGE_MAPPING.put("一选", "首样");
        STAGE_MAPPING.put("技转", "销样");

        // 初始化反向映射
        REVERSE_STAGE_MAPPING.put("二选", "销样");
        REVERSE_STAGE_MAPPING.put("一选", "二选");
        REVERSE_STAGE_MAPPING.put("首样", "一选");
        REVERSE_STAGE_MAPPING.put("销样", "技转");
    }

    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Resource
    private ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;

    @Resource
    private ModelSamplingTaskProocessService modelSamplingTaskProocessService;

    @Resource
    private ModelSamplingTaskAllocationBiz modelSamplingTaskAllocationBiz;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private DataProcessConfigClient dataProcessConfigClient;
    @Resource
    private ModelConfirmBiz modelConfirmBiz;
    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;
    @Resource
    private ModelSamplingTaskBomService modelSamplingTaskBomService;

    @Resource
    private SeamingReportBiz seamingReportBiz;

    @Resource
    private ModelBarcodeBiz modelBarcodeBiz;

    @Resource
    private ModelSizeGroupService modelSizeGroupService;

    @Resource
    private ModelDetailSizeService modelDetailSizeService;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private ModelPrintEmbroideryService modelPrintEmbroideryService;

    @Resource
    private NodeOperationRecordBiz nodeOperationRecordBiz;

    @Resource
    private ModelDevelopOrderGroupBiz modelDevelopOrderGroupBiz;

    @Resource
    private ApplicationEventPublisher eventPublisher;

    @Resource
    private ModelDevelopOrderGroupService modelDevelopOrderGroupService;

    @Resource
    private ModelSamplingTaskQualityMeasureBiz modelSamplingTaskQualityMeasureBiz;

    @Resource
    private AccountUserClient userClient;

    @Resource
    private ModelSamplingTaskBomBiz modelSamplingTaskBomBiz;
    @Resource
    private ModelSamplingTaskEmbroideryBiz modelSamplingTaskEmbroideryBiz;

    @Resource
    private ThirdEScmClient thirdEScmClient;

    @Resource
    private DataBrandClient dataBrandClient;
    @Resource
    private DataBusinessPieceClient dataBusinessPieceClient;


    private final String CROPPING = "裁剪";
    @Qualifier("com.cnatii.mom.common.product.client.ProductModelSizeClient")
    @Autowired
    private ProductModelSizeClient productModelSizeClient;


    @Resource
    private PreJobClient preJobClient;

    @Resource
    private PrePlanSizeClient prePlanSizeClient;

    @Resource
    private ProductModelColourGroupClient modelColourGroupClient;

    @Resource
    private ModelPackageInfoClient modelPackageInfoClient;

    @Resource
    private PreSampleMaterialManagementClient preSampleMaterialManagementClient;

    /**
     * 新增样衣任务,根据款id
     *
     * @param modelId
     */
    @Override
    public void saveByModelId(String modelId, Boolean chaseOrder, String sampleingTaskId) {

        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryByModel(ModelSamplingTaskQueryDto.builder().modelId(modelId).chaseOrder(chaseOrder).id(sampleingTaskId).build());
        //当前款 已经生成了样衣任务,不需要再生成
        // 如果不是追单 继续校验
        if (!chaseOrder) {
            if (ObjectUtil.isNotEmpty(modelSamplingTask)) {
                return;
            }
        }
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);

        ModelSamplingTaskAddDto taskAddDto = ModelSamplingTaskAddDto.builder().build();

        if (sampleingTaskId != null) {
            taskAddDto.setId(sampleingTaskId);
        } else {
            taskAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        }
        taskAddDto.setModelId(modelId);
        taskAddDto.setModelCode(modelViewDto.getModelCode());
        taskAddDto.setCurrentProcessNode("");

        //打样任务编号
        int totoalCount = modelSamplingTaskBiz.totoalCount(ModelSamplingTaskQueryDto.builder().build()) + 1;
        taskAddDto.setSamplingTaskNo("DT" + String.format("%05d", totoalCount));

        //打样任务状态(0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣)
        taskAddDto.setSamplingStatus(SamplingTaskStatus.PREPARE.getCode());
        taskAddDto.setKittingStatus(Boolean.FALSE);
        taskAddDto.setCurrentProcessNode("");
        taskAddDto.setChaseOrder(chaseOrder);
        //确认状态
        taskAddDto.setTaskStatus(2);
        //特殊处理后续查询防止跨模块
        taskAddDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
        taskAddDto.setStageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode());
        taskAddDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
        taskAddDto.setBrandId(modelViewDto.getBrandId());
        taskAddDto.setProductLine(modelViewDto.getProductLine());
        taskAddDto.setReproduceTimes(modelViewDto.getReproduceTimes());
        modelSamplingTaskBiz.add(taskAddDto);

        handleUpdateTaskDetailSize(modelId, chaseOrder, sampleingTaskId, taskAddDto);

        //新增打样任务流程配置表
        ProcessConfigQueryDto queryDto = ProcessConfigQueryDto.builder().build();
        queryDto.setSortColumn("+sortNum");
        queryDto.setDisableStatus(Boolean.FALSE);
        queryDto.setProcessType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue());
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(queryDto);
        if (CollUtil.isNotEmpty(processConfigViewDtos)) {

            //流程配置数据
            List<ModelSamplingTaskProocessAddDto> proocessAddDtos = processConfigViewDtos.stream().map(m -> {
                ModelSamplingTaskProocessAddDto proocessAddDto = BeanUtil.copyProperties(m, ModelSamplingTaskProocessAddDto.class);
                proocessAddDto.setModelId(modelViewDto.getId());
                proocessAddDto.setModelCode(modelViewDto.getModelCode());
                proocessAddDto.setSampleingTaskId(taskAddDto.getId());
                proocessAddDto.setDataProcessConfigId(m.getId());
                proocessAddDto.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());
                proocessAddDto.setBusinessPieceId(modelViewDto.getBusinessPieceId());
                proocessAddDto.setSeriesName(modelViewDto.getSeriesName());

                //印绣花负责人是款式确认人
                assignResponsibilityPerson(proocessAddDto, m, modelViewDto);

                handleSetPlanFinishDateTime(m, modelViewDto, proocessAddDto);


                proocessAddDto.setCreator(null);
                proocessAddDto.setCreateName(null);
                proocessAddDto.setUpdater(null);
                proocessAddDto.setUpdateName(null);
                proocessAddDto.setUpdateTime(null);
                return proocessAddDto;
            }).toList();
            //新增同步流程配置数据
            modelSamplingTaskProocessBiz.batchAdd(proocessAddDtos);
            updateTaskResponsibilityPerson(proocessAddDtos, taskAddDto);
//            handleUpdateTaskDefaultResponsibilityPerson(processConfigViewDtos, taskAddDto, modelViewDto);
        }

    }

    /**
     * 打样任务设置默认处理人
     *
     * @param processedDos 流程配置数据
     * @param taskAddDto   样衣任务
     */
    private void updateTaskResponsibilityPerson(List<ModelSamplingTaskProocessAddDto> processedDos, ModelSamplingTaskAddDto taskAddDto) {
        if (CollUtil.isEmpty(processedDos)) {
            return;
        }
        // 找出启用状态下sortNum最小的流程节点
        ModelSamplingTaskProocessAddDto firstProcess = processedDos.stream().filter(ModelSamplingTaskProocessAddDto::getOpenFlag)
                .min(Comparator.comparing(ModelSamplingTaskProocessAddDto::getSortNum)).orElse(null);
        if (firstProcess == null) {
            return;
        }
        List<ModelSamplingTaskProocessAddDto> targetProcesses = processedDos.stream()
                .filter(process -> process.getOpenFlag() && Objects.equals(process.getSortNum(), firstProcess.getSortNum())).toList();
        if (CollUtil.isEmpty(targetProcesses)) {
            return;
        }
        Set<String> personIdSet = new LinkedHashSet<>();
        Set<String> processNodeSet = new LinkedHashSet<>();
        for (ModelSamplingTaskProocessAddDto process : targetProcesses) {
            if (StrUtil.isNotBlank(process.getDefaultResponsibilityPersonId())) {
                personIdSet.addAll(Arrays.stream(process.getDefaultResponsibilityPersonId().split(",")).toList());
            }
            processNodeSet.add(process.getDataProcessConfigId());
        }
        ModelSamplingTask samplingTask = ModelSamplingTask.builder().id(taskAddDto.getId()).build();
        if (CollUtil.isNotEmpty(personIdSet)) {
            samplingTask.setDefaultResponsibilityPersonId(StringUtils.join(personIdSet, ","));
        }
        if (CollUtil.isNotEmpty(processNodeSet)) {
            samplingTask.setCurrentProcessNode(StringUtils.join(processNodeSet, ","));
        }

        modelSamplingTaskBiz.updateById(samplingTask);
    }

    private void handleUpdateTaskDetailSize(String modelId, Boolean chaseOrder, String sampleingTaskId, ModelSamplingTaskAddDto taskAddDto) {
        if (sampleingTaskId == null) {
            // 细码表打样任务id回填
            List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelId(modelId).chaseOrder(chaseOrder).build());
            if (CollUtil.isNotEmpty(modelDetailSizes)) {
                modelDetailSizes.forEach(m -> {
                    m.setSampleingTaskId(taskAddDto.getId());
                });
                modelDetailSizeBiz.updateBatchById(modelDetailSizes);
            }

            // 款条码码表打样任务id回填
            List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().modelId(modelId).chaseOrder(chaseOrder).build());
            if (CollUtil.isNotEmpty(modelBarcodes)) {
                modelBarcodes.forEach(m -> {
                    m.setSampleingTaskId(taskAddDto.getId());
                });
                modelBarcodeBiz.updateBatchById(modelBarcodes);
            }
        }
    }

    private static void handleSetPlanFinishDateTime(ProcessConfigViewDto m, ModelViewDto modelViewDto, ModelSamplingTaskProocessAddDto proocessAddDto) {
        if (modelViewDto.getDeliveryDate() != null) {
            if (m.getPlanBeginTime() != null) {
                proocessAddDto.setPlanBeginDateTime(modelViewDto.getDeliveryDate().minusDays(m.getPlanBeginTime()));
            }
            if (m.getPlanFinishTime() != null) {
                proocessAddDto.setPlanFinishDateTime(modelViewDto.getDeliveryDate().minusDays(m.getPlanFinishTime()));
            }
        }
    }

    private void handleUpdateTaskDefaultResponsibilityPerson(List<ProcessConfigViewDto> processConfigViewDtos, ModelSamplingTaskAddDto taskAddDto, ModelViewDto modelViewDto) {
        // 相同顺序号的需要并行
        Optional<ProcessConfigViewDto> configViewDto = processConfigViewDtos.stream().filter(ProcessConfigViewDto::getOpenFlag).findFirst();
        List<ProcessConfigViewDto> processConfigViewDtoList = processConfigViewDtos.stream().filter(f -> Objects.equals(f.getSortNum(), configViewDto.get().getSortNum())).toList();

        List<String> defaultResponsibilityPersonIdList = processConfigViewDtoList.stream().map(ProcessConfigViewDto::getDefaultResponsibilityPersonId).filter(StrUtil::isNotBlank).distinct().toList();
        List<String> currentProcessNodeList = processConfigViewDtoList.stream().map(ProcessConfigViewDto::getId).distinct().toList();
        ModelSamplingTask samplingTask = ModelSamplingTask.builder().id(taskAddDto.getId()).build();
        // 当前节点负责人列表
        if (CollUtil.isNotEmpty(defaultResponsibilityPersonIdList)) {
            samplingTask.setDefaultResponsibilityPersonId(StringUtils.join(defaultResponsibilityPersonIdList, ","));
        }
        // 当前操作节点列表
        if (CollUtil.isNotEmpty(currentProcessNodeList)) {
            samplingTask.setCurrentProcessNode(StringUtils.join(currentProcessNodeList, ","));
        }
        //如果是其他类型（跟单员、版师 则从款式那边获取对应的默认责任人数据）
        ProcessConfigViewDto processConfigViewDto = processConfigViewDtoList.get(0);
        if (StrUtil.isBlank(processConfigViewDto.getDefaultResponsibilityPersonId())) {
            if (processConfigViewDto.getDefaultResponsibilityType().equals((byte) 1)) {
                samplingTask.setDefaultResponsibilityPersonId(modelViewDto.getMerchandiser());
            } else if (processConfigViewDto.getDefaultResponsibilityType().equals((byte) 2)) {
                samplingTask.setDefaultResponsibilityPersonId(modelViewDto.getPatternMaker());
            }
        }
        modelSamplingTaskBiz.updateById(samplingTask);
    }

    @Override
    public void saveDevelopOrder(ModelSamplingTaskChaseOrderPostVo putVo) {
        String modelId = putVo.getModelId();
        LocalDate deliveryTime = putVo.getDeliveryTime();
        Boolean chaseOrder = putVo.getChaseOrder();
        String sampleingTaskId = putVo.getId();
        Boolean repeatType = putVo.getRepeatType();
        //开发订单新增校验
        developOrderAddCheck(putVo, deliveryTime, chaseOrder, modelId);

        //校验是否重复新增任务
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryByModel(ModelSamplingTaskQueryDto.builder().modelId(modelId).chaseOrder(chaseOrder).id(sampleingTaskId).build());
        //当前款 已经生成了样衣任务,不需要再生成
        if (ObjectUtil.isNotEmpty(modelSamplingTask)) {
            return;
        }
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);

        ModelSamplingTaskAddDto taskAddDto = ModelSamplingTaskAddDto.builder().build();
        if (putVo.getId() != null) {
            taskAddDto.setId(putVo.getId());
        } else {
            taskAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        }
        taskAddDto.setModelId(modelId);
        taskAddDto.setModelCode(modelViewDto.getModelCode());
        taskAddDto.setCurrentProcessNode("");
        //打样任务编号
        int totoalCount = modelSamplingTaskBiz.totoalCount(ModelSamplingTaskQueryDto.builder().build()) + 1;
        taskAddDto.setSamplingTaskNo("DT" + String.format("%05d", totoalCount));
        //打样任务状态(0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣)
//        taskAddDto.setSamplingStatus(SamplingTaskStatus.PREPARE.getCode());
        taskAddDto.setKittingStatus(Boolean.FALSE);
        taskAddDto.setChaseOrder(chaseOrder);
        taskAddDto.setRepeatType(repeatType);
        taskAddDto.setRepeatTypeMemo(putVo.getRepeatTypeMemo());
        taskAddDto.setSamplingStatus(SamplingTaskStatus.PREPARE.getCode());
        //订单开发状态
        taskAddDto.setDevelopOrderStatus(DevelopOrderStatus.NORMAL.getCode());
        taskAddDto.setReproduceTimes(modelViewDto.getReproduceTimes());
        //急单
        if (chaseOrder != null && chaseOrder) {
            taskAddDto.setDevelopOrderStatus(DevelopOrderStatus.URGENT_ORDER.getCode());
        }
        taskAddDto.setDeliveryTime(deliveryTime);
        //阶段次数
        int frequency = 1;
        if (putVo.getFrequency() != null && putVo.getFrequency() > 0) {
            frequency = putVo.getFrequency();
        } else if (putVo.getSyncStatus() == null || !putVo.getSyncStatus() || CharSequenceUtil.isNotBlank(putVo.getRepeatTypeMemo())) {
            frequency = modelSamplingTaskBiz.totoalCount(ModelSamplingTaskQueryDto.builder().modelId(modelId).delFlag(false).build()) + 1;
        }
        taskAddDto.setFrequency(frequency);
        //特殊处理后续查询防止跨模块
        taskAddDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
        taskAddDto.setStageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode());
        taskAddDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
        taskAddDto.setBrandId(modelViewDto.getBrandId());
        //任务确认(从复版 新增开发订单过来的数据默认已确认完成)
        taskAddDto.setTaskStatus(putVo.getTaskStatus() != null ? putVo.getTaskStatus() : 1);
        taskAddDto.setUrgentSign(modelViewDto.getUrgentFlag());
        taskAddDto.setProductLine(modelViewDto.getProductLine());
        modelSamplingTaskBiz.add(taskAddDto);
        //新增打样任务之后 要同步生成打样任务bom和印绣花数据
        modelSamplingTaskBomService.syncTaskBom(ModelSamplingTaskBomModifyDto.builder().sampleingTaskId(taskAddDto.getId()).modelId(modelId).build());
        //新增打样任务流程配置表
        ProcessConfigQueryDto queryDto = ProcessConfigQueryDto.builder().build();
        queryDto.setSortColumn("+sortNum");
        queryDto.setDisableStatus(Boolean.FALSE);
        queryDto.setProcessType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue());
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(queryDto);
        handleAddSamplingTaskProocess(putVo, processConfigViewDtos, modelViewDto, taskAddDto);
    }

    private void developOrderAddCheck(ModelSamplingTaskChaseOrderPostVo putVo, LocalDate deliveryTime, Boolean chaseOrder, String modelId) {
        //注：如果不是走款式同步过来的数据，需要校验是否急单或者交期
        if (putVo.getSyncStatus() == null || !putVo.getSyncStatus()) {
            if (deliveryTime == null || chaseOrder == null) {
                throw new ServiceException("请选择是否急单和交期");
            }
        }

        //复版校验订单细码是否确认
        //又不要了
//        if (putVo.getRepeatType() != null && putVo.getRepeatType() && putVo.getRepeatTypeMemo() == null){
//            List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().taskStatus(2).modelId(modelId).build());
//            if (CollUtil.isEmpty(modelSamplingTasks)){
//                throw new ServiceException("请确认被复版款订单细码是否确认");
//            }
//        }
    }

    private void handleAddSamplingTaskProocess(ModelSamplingTaskChaseOrderPostVo putVo, List<ProcessConfigViewDto> processConfigViewDtos, ModelViewDto modelViewDto, ModelSamplingTaskAddDto taskAddDto) {
        if (CollUtil.isNotEmpty(processConfigViewDtos)) {

            //流程配置数据
            List<ModelSamplingTaskProocessAddDto> proocessAddDtos = processConfigViewDtos.stream().map(m -> {
                ModelSamplingTaskProocessAddDto proocessAddDto = BeanUtil.copyProperties(m, ModelSamplingTaskProocessAddDto.class);
                proocessAddDto.setModelId(modelViewDto.getId());
                proocessAddDto.setModelCode(modelViewDto.getModelCode());
                proocessAddDto.setSampleingTaskId(taskAddDto.getId());
                proocessAddDto.setDataProcessConfigId(m.getId());
                proocessAddDto.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());
                proocessAddDto.setBusinessPieceId(modelViewDto.getBusinessPieceId());
                proocessAddDto.setSeriesName(modelViewDto.getSeriesName());
                proocessAddDto.setDefaultResponsibilityPersonId(m.getDefaultResponsibilityPersonId() == null ? "" : m.getDefaultResponsibilityPersonId());
                proocessAddDto.setDefaultResponsibilityPersonName(m.getDefaultResponsibilityPersonName() == null ? "" : m.getDefaultResponsibilityPersonName());

                // 长汀逻辑，开单和版师取对应的款式信息的跟单员和版式
                assignResponsibilityPerson(proocessAddDto, m, modelViewDto);


                proocessAddDto.setCreator(null);
                proocessAddDto.setCreateName(null);
                proocessAddDto.setUpdater(null);
                proocessAddDto.setUpdateName(null);
                proocessAddDto.setUpdateTime(null);

                //计划开始时间
                proocessAddDto.setPlanBeginDateTime(getLocalDate(proocessAddDto.getPlanBeginTime(), proocessAddDto.getPlanBeginType(), taskAddDto));
                //计划结束时间
                proocessAddDto.setPlanFinishDateTime(getLocalDate(proocessAddDto.getPlanFinishTime(), proocessAddDto.getPlanFinishType(), taskAddDto));

                //校验同步状态，如果是三方同步过来的，这里默认不确认，只有 复版、新增开发订单的时候这里才会默认确认数据
                if (putVo.getSyncStatus() == null || !putVo.getSyncStatus() || (putVo.getRepeatType() != null && putVo.getRepeatType())) {
                    if (DataProcessConfigType.DEVELOP_ORDER.getCode().equals(proocessAddDto.getProcessCode())) {
                        proocessAddDto.setDefaultResponsibilityPersonId(LoginHelper.getUserId());
                        proocessAddDto.setDefaultResponsibilityPersonName(LoginHelper.getNickname());
                        proocessAddDto.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
                        //实际完成时间
                        //开发订单实际开始时间(同步|新增过来就是实际开始时间)
                        proocessAddDto.setActualFinishTime(LocalDateTime.now());

                        //确认人、确认时间
                        proocessAddDto.setConfirmUserId(LoginHelper.getUserId());
                        proocessAddDto.setConfirmUserName(LoginHelper.getUserId());
                        proocessAddDto.setActualFinishTime(LocalDateTime.now());
                    } else {
                        proocessAddDto.setModelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode());
                    }
                }

                return proocessAddDto;
            }).toList();
            //新增同步流程配置数据
            modelSamplingTaskProocessBiz.batchAdd(proocessAddDtos);
            updateTaskResponsibilityPerson(proocessAddDtos, taskAddDto);
        }
    }


    /**
     * 分配跟单员
     *
     * @param processAddDto 同步流程配置数据
     * @param m             流程配置数据
     * @param modelViewDto  模型信息
     */
    private void assignResponsibilityPerson(ModelSamplingTaskProocessAddDto processAddDto,
                                            ProcessConfigViewDto m,
                                            ModelViewDto modelViewDto) {
        if (StrUtil.isNotBlank(processAddDto.getDefaultResponsibilityPersonId())) {
            return;
        }
        String processName = m.getProcessName();
        switch (processName) {
            case "开单":
            case "印绣花":
                String merchandiser = modelViewDto.getMerchandiser();
                if (StrUtil.isNotBlank(merchandiser)) {
                    processAddDto.setDefaultResponsibilityPersonId(merchandiser);
                    processAddDto.setDefaultResponsibilityPersonName(modelViewDto.getMerchandiserName());
                }
                break;
            case "版师":
                String patternMaker = modelViewDto.getPatternMaker();
                if (StrUtil.isNotBlank(patternMaker)) {
                    processAddDto.setDefaultResponsibilityPersonId(patternMaker);
                    processAddDto.setDefaultResponsibilityPersonName(modelViewDto.getPatternMakerName());
                }
                break;
            default:
                break;
        }
    }


    /**
     * 分页查询款式打样任务表列表
     *
     * @param queryModelSamplingTaskVo
     * @return
     */
    @Override
    public RestResult<List<ModelSamplingTaskGetVo>> queryModelSamplingTaskPage(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        //款条码--通过扫码进来的数据
        if (initModelId(queryModelSamplingTaskVo)) {
            return null;
        }

        //查询款式分类数据
        if (initModelInfo(queryModelSamplingTaskVo)) {
            return RestResult.success(null);
        }

        //1、信息转换处理
        ModelSamplingTaskQueryDto queryModelSamplingTaskDto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);

        //2、查询处理
        PageInfo<ModelSamplingTaskViewDto> pageInfo = modelSamplingTaskBiz.queryModelSamplingTaskPage(queryModelSamplingTaskDto);
        if (pageInfo == null) {
            return RestResult.success(null);
        }


        List<ModelSamplingTaskGetVo> getVoList = ModelSamplingTaskMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        initListResult(getVoList);

        //裁剪配套时间获取
        List<ProcessConfigViewDto> configViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder().processName(CROPPING).build());
        if (CollUtil.isNotEmpty(configViewDtos)) {
            //裁剪主键
            ProcessConfigViewDto configViewDto = configViewDtos.iterator().next();
            List<ModelSamplingTaskProocess> samplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().openFlag(Boolean.TRUE).dataProcessConfigId(configViewDto.getId()).sampleingTaskIdList(getVoList.stream().map(ModelSamplingTaskGetVo::getId).toList()).build());
            //比对任务流程配置 的裁剪计划开始时间
            if (CollUtil.isNotEmpty(samplingTaskProocesses)) {
                Map<String, Integer> taskIdAndPlanBeginTimeMap = samplingTaskProocesses.stream().collect(Collectors.toMap(ModelSamplingTaskProocess::getSampleingTaskId, ModelSamplingTaskProocess::getPlanBeginTime));
                getVoList.forEach(m -> {
                    Integer planBeginTime = taskIdAndPlanBeginTimeMap.get(m.getId());
                    if (planBeginTime != null) {
                        m.setCropStartTime(m.getCreateTime().plusDays(planBeginTime).toLocalDate());
                    }
                });
            }

        }


        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @Override
    public RestResult<List<ModelSamplingTaskGetVo>> taNotCompletePage(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        queryModelSamplingTaskVo.setNeSamplingStatus(SamplingTaskStatus.COMPLETE.getCode());
        return taDevelopOrderPage(queryModelSamplingTaskVo);
    }

    /**
     * 获取任务列表
     *
     * @param taskDto
     * @return
     */
    @Override
    public PageInfo<ModelSamplingTaskViewDto> taTaskPage(ModelSamplingTaskQueryDto taskDto) {
        if (taskDto != null) {
            taskDto.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
            taskDto.setProcessCode(DataProcessConfigType.DEVELOP_ORDER.getCode());
        }
        // 优化后代码
        if (StrUtil.isEmpty(taskDto.getStyleClassifyName())) {
            taskDto.setStyleClassifyName(null);
        }
        if (StrUtil.isEmpty(taskDto.getModelCode())) {
            taskDto.setModelCode(null);
        }
        //1.查询样衣任务信息
        PageInfo<ModelSamplingTaskViewDto> pageInfo = modelSamplingTaskBiz.queryProcessCompleteTaskPage(taskDto);
        if (pageInfo == null || CollectionUtil.isEmpty(pageInfo.getList())) {
            return pageInfo;
        }

        //2.循环获取款式信息并过滤
        for (ModelSamplingTaskViewDto taskViewDto : pageInfo.getList()) {

            // 查询款式信息
            ModelViewDto modelViewDto = productModelClient.queryById(taskViewDto.getModelId());
            if (modelViewDto != null) {
                taskViewDto.setImgUrlList(modelViewDto.getImgUrlList());
                taskViewDto.setBrandName(modelViewDto.getBrandName());
                taskViewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                taskViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName() + Optional.ofNullable(taskViewDto.getFrequency()).filter(of -> of != null && --of > 0).map(om -> "(" + --om + ")").orElse(""));
                taskViewDto.setSuitFlag(modelViewDto.getSuitFlag());
                List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder()
                        .modelId(modelViewDto.getId())
                        .sampleingTaskId(taskViewDto.getId())
                        .build());

                if (CollUtil.isNotEmpty(modelDetailSizes)) {
                    taskViewDto.setTotalNum(modelDetailSizes.stream().mapToInt(ModelDetailSize::getQuantity).sum());
                } else {
                    taskViewDto.setTotalNum(0);
                }
            }

            List<ModelSamplingTaskAllocation> taskAllocations = modelSamplingTaskAllocationBiz
                    .queryList(ModelSamplingTaskAllocationQueryDto.builder()
                            .sampleingTaskId(taskViewDto.getId())
                            .processCode(DataProcessConfigType.SEWING.getCode())
                            .build());
            if (CollUtil.isNotEmpty(taskAllocations)) {
                taskViewDto.setPersonNameList(taskAllocations.stream().map(ModelSamplingTaskAllocation::getPersonName)
                        .collect(Collectors.joining(",")));
            }

            taskViewDto.setSampleingTaskId(taskViewDto.getId());

        }

        return pageInfo;
    }

    /**
     * 查询款式任务阶段数据
     *
     * @param queryVo
     * @return
     */
    @Override
    public List<JSONObject> queryModelTaskStage(ModelSamplingTaskQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getModelId())) {
            throw new ServiceException("款式主键必填");
        }

        //查询款式数据
        ModelViewDto modelViewDto = productModelClient.queryById(queryVo.getModelId());

        //查询任务
        ModelSamplingTaskQueryDto taskQueryDto = ModelSamplingTaskQueryDto.builder().modelId(queryVo.getModelId()).build();
        taskQueryDto.setSortColumn("+frequency");
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(taskQueryDto);
        if (CollUtil.isEmpty(modelSamplingTasks)) {
            return null;
        }

        //循环处理，返回的任务数据
        List<JSONObject> returnJSON = new ArrayList<>();
        JSONObject totalJson = new JSONObject();
        returnJSON.add(totalJson);
        totalJson.put("key", IdUtil.getSnowflakeNextIdStr());
        totalJson.put("id", null);
        totalJson.put("modelId", modelViewDto.getId());
        totalJson.put("sampleingTaskId", null);
        //阶段拼接(款式阶段+次数)
        totalJson.put("stageDictionaryDetailName", modelViewDto.getStageDictionaryDetailName() + "(合计)");

        modelSamplingTasks.forEach(modelSamplingTask -> {
            JSONObject json = new JSONObject();
            returnJSON.add(json);

            json.put("key", IdUtil.getSnowflakeNextIdStr());
            json.put("id", modelSamplingTask.getId());
            json.put("modelId", modelSamplingTask.getModelId());
            json.put("sampleingTaskId", modelSamplingTask.getId());
            //阶段拼接(款式阶段+次数)
            json.put("stageDictionaryDetailName", modelViewDto.getStageDictionaryDetailName() + Optional.ofNullable(modelSamplingTask.getFrequency())
                    .filter(freq -> --freq > 0)
                    .map(freq -> "(" + (freq - 1) + ")")
                    .orElse(""));
        });


        return returnJSON;
    }

    @Override
    public RestResult<List<ModelSamplingTaskGetVo>> taDevelopOrderPage(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        //款条码--通过扫码进来的数据
        if (initModelId(queryModelSamplingTaskVo)) {
            return null;
        }

        //查询款式分类数据
        if (initModelInfo(queryModelSamplingTaskVo)) {
            return RestResult.success(null);
        }

        //1、信息转换处理
        ModelSamplingTaskQueryDto queryModelSamplingTaskDto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);

        //2、查询处理
        PageInfo<ModelSamplingTaskViewDto> pageInfo = modelSamplingTaskBiz.queryModelSamplingTaskPage(queryModelSamplingTaskDto);
        if (pageInfo == null) {
            return RestResult.success(null);
        }


        List<ModelSamplingTaskGetVo> getVoList = ModelSamplingTaskMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        initListResult(getVoList);

        //查询版师与开发订单跟单人
        Map<String, List<ModelSamplingTaskProocess>> processGroup;
        ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto
                .builder()
                .sampleingTaskIdList(getVoList.stream().map(ModelSamplingTaskGetVo::getId).toList())
                .processCodeList(Arrays.asList(DataProcessConfigType.DEVELOP_ORDER.getCode(), DataProcessConfigType.PATTERN_MAKER.getCode()))
                .build();
        List<ModelSamplingTaskProocess> taskProocesses = modelSamplingTaskProocessBiz.queryList(proocessQueryDto);
        if (CollUtil.isNotEmpty(taskProocesses)) {
            processGroup = taskProocesses.stream().collect(Collectors.groupingBy(ModelSamplingTaskProocess::getSampleingTaskId));
        } else {
            processGroup = new HashMap<>();
        }


        //btnsStatus 设置
        getVoList.forEach(m -> {

            m.setSampleingTaskId(m.getId());
            //阶段次数组装
            m.setStageDictionaryDetailName(m.getStageDictionaryDetailName() + Optional.ofNullable(m.getFrequency()).filter(of -> of != null && --of > 0).map(om -> "(" + --om + ")").orElse(""));
//            m.setUrgentFlag(m.getChaseOrder());
            m.setUrgentSignName(m.getUrgentSign() ? "是" : "否");

            //状态
            m.setTaskStatusName(m.getTaskStatus() == 1 ? "待确定" : "已确定");
            //订单状态
            m.setDevelopOrderStatusName(DevelopOrderStatus.getNameByCode(m.getDevelopOrderStatus()));

            //跟单人、版师
            handleSetPatternMakerName(m, processGroup);


            //按钮状态
            handleBtnsStatus(m);
        });
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    private static void handleSetPatternMakerName(ModelSamplingTaskGetVo m, Map<String, List<ModelSamplingTaskProocess>> processGroup) {
        List<ModelSamplingTaskProocess> processList = processGroup.get(m.getId());
        if (CollUtil.isNotEmpty(processList)) {
            processList.forEach(process -> {
                if (process.getProcessCode().equals(DataProcessConfigType.PATTERN_MAKER.getCode())) {
                    //版师
                    m.setPatternMakerName(process.getDefaultResponsibilityPersonName());
                } else {
                    //跟单人
                    m.setMerchandiserName(process.getDefaultResponsibilityPersonName());
                }
            });
        }
    }

    private static void handleBtnsStatus(ModelSamplingTaskGetVo m) {
        m.setBtnsStatus("1");
        if (m.getTaskStatus() == 1 && m.getDevelopOrderStatus().equals(DevelopOrderStatus.NORMAL.getCode())) {
            m.setBtnsStatus("1");
        } else if (m.getTaskStatus() == 2
                && (m.getDevelopOrderStatus().equals(DevelopOrderStatus.NORMAL.getCode())
                || m.getDevelopOrderStatus().equals(DevelopOrderStatus.URGENT_ORDER.getCode()))) {
            m.setBtnsStatus("2");
        } else if (m.getTaskStatus() == 2
                && m.getDevelopOrderStatus().equals(DevelopOrderStatus.PAUSE.getCode())) {
            m.setBtnsStatus("3");
        } else if (m.getTaskStatus() == 2
                && m.getDevelopOrderStatus().equals(DevelopOrderStatus.DISCONTINUE.getCode())) {
            m.setBtnsStatus("4");
        } else if (m.getDevelopOrderStatus().equals(DevelopOrderStatus.COMPLETE.getCode())) {
            m.setBtnsStatus("1");
        }
    }


    /**
     * 初始化模型信息
     *
     * @param queryModelSamplingTaskVo 查询模型采样任务vo
     * @return boolean
     */
    private boolean initModelInfo(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getStyleClassifyId())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getBrandId())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getStageDictionaryDetailCode())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getKnitWovenDictionaryDetailCode())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getUdClothingDictionaryDetailCode())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getBusinessPieceId())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getSeriesId())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getTopicId())
                || queryModelSamplingTaskVo.getReproduceFlag() != null) {

            ModelQueryDto modelQueryDto = ModelQueryDto.builder()
                    .modelCode(queryModelSamplingTaskVo.getModelCode())
                    .eqStyleClassifyId(queryModelSamplingTaskVo.getStyleClassifyId())
                    .eqBrandId(queryModelSamplingTaskVo.getBrandId())
                    .eqQuarterDictionaryDetailCode(queryModelSamplingTaskVo.getQuarterDictionaryDetailCode())
                    .eqStageDictionaryDetailCode(queryModelSamplingTaskVo.getStageDictionaryDetailCode())
                    .eqKnitWovenDictionaryDetailCode(queryModelSamplingTaskVo.getKnitWovenDictionaryDetailCode())
                    .eqUdClothingDictionaryDetailCode(queryModelSamplingTaskVo.getUdClothingDictionaryDetailCode())
                    .businessPieceId(queryModelSamplingTaskVo.getBusinessPieceId())
                    .seriesId(queryModelSamplingTaskVo.getSeriesId())
                    .topicId(queryModelSamplingTaskVo.getTopicId())
                    .reproduceFlag(queryModelSamplingTaskVo.getReproduceFlag())
                    .build();
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(modelQueryDto);
            if (CollUtil.isEmpty(modelViewDtos)) {
                return true;
            }
            queryModelSamplingTaskVo.setModelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList());

            queryModelSamplingTaskVo.setModelCode(null);
        }
        return false;
    }

    /**
     * 初始化模型id
     *
     * @param queryModelSamplingTaskVo 查询模型采样任务vo
     * @return boolean
     */
    private boolean initModelId(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelBarcodeId())) {
            ModelBarcode modelBarcode = modelBarcodeBiz.queryById(queryModelSamplingTaskVo.getModelBarcodeId());
            if (Objects.isNull(modelBarcode)) {
                return true;
            }

            queryModelSamplingTaskVo.setModelId(modelBarcode.getModelId());
            queryModelSamplingTaskVo.setId(modelBarcode.getSampleingTaskId());
        }
        return false;
    }

    /**
     * 查询分页统计
     *
     * @param queryModelSamplingTaskVo
     * @return
     */
    @Override
    public RestResult<Object> pageAllCount(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        //款条码--通过扫码进来的数据
        if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelBarcodeId())) {
            ModelBarcode modelBarcode = modelBarcodeBiz.queryById(queryModelSamplingTaskVo.getModelBarcodeId());
            if (Objects.isNull(modelBarcode)) {
                return null;
            }
            queryModelSamplingTaskVo.setModelId(modelBarcode.getModelId());
        }

        //分页统计
        List<ObjectNode> totalList = new ArrayList<>(3);
        QueryWrapper<ModelSamplingTask> taskQueryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelId())) {
            taskQueryWrapper.eq("model_id", queryModelSamplingTaskVo.getModelId());
        }
        if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelCode())) {
            taskQueryWrapper.eq("model_code", queryModelSamplingTaskVo.getModelCode());
        }
        long totalCount = modelSamplingTaskBiz.count(taskQueryWrapper);
        long preepare = 0;
        long wait = 0;
        long have = 0;
        if (totalCount != 0) {
            taskQueryWrapper = new QueryWrapper<>();
            if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelId())) {
                taskQueryWrapper.eq("model_id", queryModelSamplingTaskVo.getModelId());
            }
            if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelCode())) {
                taskQueryWrapper.eq("model_code", queryModelSamplingTaskVo.getModelCode());
            }
            taskQueryWrapper.eq("sampling_status", SamplingTaskStatus.PREPARE.getCode());
            preepare = modelSamplingTaskBiz.count(taskQueryWrapper);

            taskQueryWrapper = new QueryWrapper<>();
            if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelId())) {
                taskQueryWrapper.eq("model_id", queryModelSamplingTaskVo.getModelId());
            }
            if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelCode())) {
                taskQueryWrapper.eq("model_code", queryModelSamplingTaskVo.getModelCode());
            }
            taskQueryWrapper.eq("sampling_status", SamplingTaskStatus.WAIT.getCode());
            wait = modelSamplingTaskBiz.count(taskQueryWrapper);

            taskQueryWrapper = new QueryWrapper<>();
            if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelId())) {
                taskQueryWrapper.eq("model_id", queryModelSamplingTaskVo.getModelId());
            }
            if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelCode())) {
                taskQueryWrapper.eq("model_code", queryModelSamplingTaskVo.getModelCode());
            }
            taskQueryWrapper.eq("sampling_status", SamplingTaskStatus.HAVE.getCode());
            have = modelSamplingTaskBiz.count(taskQueryWrapper);
        }
        ObjectNode node = JsonUtils.createJson();
        node.put("title", "全部");
        node.put("number", totalCount);
        node.put("status", "");
        totalList.add(node);
        node = JsonUtils.createJson();
        node.put("title", "准备中");
        node.put("number", preepare);
        node.put("status", SamplingTaskStatus.PREPARE.getCode());
        totalList.add(node);
        node = JsonUtils.createJson();
        node.put("title", "待生产");
        node.put("number", wait);
        node.put("status", SamplingTaskStatus.WAIT.getCode());
        totalList.add(node);
        node = JsonUtils.createJson();
        node.put("title", "生产中");
        node.put("number", have);
        node.put("status", SamplingTaskStatus.HAVE.getCode());
        totalList.add(node);

        return RestResult.success(totalList);
    }


    /**
     * 我的代办-任务列表
     *
     * @param queryModelSamplingTaskVo
     * @return
     */
    @Override
    public RestResult<List<ModelSamplingTaskGetVo>> mySamplingTaskPage(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        //款条码--通过扫码进来的数据
        if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelBarcodeId())) {
            ModelBarcode modelBarcode = modelBarcodeBiz.queryById(queryModelSamplingTaskVo.getModelBarcodeId());
            if (Objects.isNull(modelBarcode)) {
                return null;
            }

            queryModelSamplingTaskVo.setModelId(modelBarcode.getModelId());
        }

        //查询款式分类数据
        if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getStyleClassifyName())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getBrandId())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getStageDictionaryDetailCode())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getLikeModelCode())) {

            ModelQueryDto modelQueryDto = ModelQueryDto.builder()
                    .likeModelCode(queryModelSamplingTaskVo.getLikeModelCode())
                    .eqStyleClassifyName(queryModelSamplingTaskVo.getStyleClassifyName())
                    .eqBrandId(queryModelSamplingTaskVo.getBrandId())
                    .eqQuarterDictionaryDetailCode(queryModelSamplingTaskVo.getQuarterDictionaryDetailCode())
                    .eqStageDictionaryDetailCode(queryModelSamplingTaskVo.getStageDictionaryDetailCode()).build();
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(modelQueryDto);
            if (CollUtil.isEmpty(modelViewDtos)) {
                return RestResult.success(null);
            }
            queryModelSamplingTaskVo.setModelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList());
            queryModelSamplingTaskVo.setModelCode(null);
        }


        //查询列表数据
        ModelSamplingTaskQueryDto samplingTaskQueryDto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);

        //我的代办只生成生产中的任务
        samplingTaskQueryDto.setNeSamplingStatus(SamplingTaskStatus.COMPLETE.getCode());
        samplingTaskQueryDto.setIsNotBankCurrentProcessNode(Boolean.TRUE);

        PageInfo<ModelSamplingTaskViewDto> pageInfo = getModelSamplingTaskViewDtoPageInfo(queryModelSamplingTaskVo, samplingTaskQueryDto);


        if (pageInfo == null) {
            return RestResult.success(null);
        }

        List<ModelSamplingTaskGetVo> getVoList = ModelSamplingTaskMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        initListResult(getVoList);


        //判断流程是否为空
        List<String> processNodeList = getVoList.stream().map(m -> Arrays.stream(m.getCurrentProcessNode().split(",")).collect(Collectors.toList())).flatMap(Collection::stream).distinct().toList();
        List<ModelSamplingTaskProocess> samplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(getVoList.stream().map(ModelSamplingTaskGetVo::getId).toList()).dataProcessConfigIdList(processNodeList).build());

        Map<String, String> samplingTaskProocessMap = getSamplingTaskProocessMap(samplingTaskProocesses);

        // 获取款式色组信息
        List<String> modelIdList = getVoList.stream().map(ModelSamplingTaskGetVo::getModelId).distinct().toList();
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap = getModelColourGroupMap(modelIdList);

        // 获取pdm款式细码表数据
        Map<String, List<ModelDetailSize>> modelDetailSizeMap = getModelDetailSizeMap(modelIdList);


        //获取pdm对应的节点数据
        List<NodeOperationRecord> nodeOperationRecords = nodeOperationRecordBiz.queryList(NodeOperationRecordQueryDto.builder()
                .sampleingTaskIdList(getVoList.stream().map(ModelSamplingTaskGetVo::getId).toList())
                .taskProocessIdList(processNodeList)
                .build());

        Map<String, NodeOperationRecord> nodeOperationRecordMap = new HashMap<>();
        if (CollUtil.isNotEmpty(nodeOperationRecords)) {
            Map<String, NodeOperationRecord> map = nodeOperationRecords.stream()
                    .collect(Collectors.toMap(m -> m.getSampleingTaskId() + "," + m.getTaskProocessId() + "," + m.getColorGroupId(), Function.identity(), (k1, k2) -> k1));
            nodeOperationRecordMap.putAll(map);
        }


        getVoList.forEach(getVo -> {
            if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getCurrentProcessNode())) {
                //如果是对应的查询节点，按照节点名称显示
                getVo.setCurrentProcessNode(queryModelSamplingTaskVo.getCurrentProcessNode());
                getVo.setCurrentProcessNodeName(samplingTaskProocessMap.get(getVo.getId() + "_" + getVo.getCurrentProcessNode()));
            } else {
                //如果是全部的状态，则显示全部
                String currentProcessNodeName = Arrays.stream(getVo.getCurrentProcessNode().split(",")).map(m -> samplingTaskProocessMap.getOrDefault(getVo.getId() + "_" + m, "")).collect(Collectors.joining(","));
                getVo.setCurrentProcessNodeName(currentProcessNodeName);

            }

            //这里做一下转接，避免如果是查询已完成的，如果id重复前端会崩，这边就是使用流程id了
            if (queryModelSamplingTaskVo.getCompleteStatus() != null && queryModelSamplingTaskVo.getCompleteStatus() && StrUtil.isNotBlank(getVo.getProcessId())) {
                getVo.setId(getVo.getProcessId());
            }

            List<JSONObject> objectNodeList = getObjectNodeList(getVo, modelColourGroupMap, modelDetailSizeMap, nodeOperationRecordMap);
            // 色组信息
            getVo.setColorList(objectNodeList);
            getVo.setCurrentProcessNodeNameColor(NodeNameColorEnum.getCodeByName(getVo.getCurrentProcessNodeName()));
        });

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    private static List<JSONObject> getObjectNodeList(ModelSamplingTaskGetVo getVo,
                                                      Map<String, List<ModelColourGroupViewDto>> finalModelColourGroupMap,
                                                      Map<String, List<ModelDetailSize>> finalModelDetailSizeMap,
                                                      Map<String, NodeOperationRecord> nodeOperationRecordMap) {
        List<JSONObject> objectNodeList = new ArrayList<>();
        if (finalModelColourGroupMap.containsKey(getVo.getModelId())) {
            List<ModelColourGroupViewDto> colourGroupViewDtos = finalModelColourGroupMap.get(getVo.getModelId());
            for (ModelColourGroupViewDto colourGroupViewDto : colourGroupViewDtos) {
                JSONObject objectNode = new JSONObject();
                objectNode.put("colorGroupId", colourGroupViewDto.getId());
                objectNode.put("colorGroupName", colourGroupViewDto.getColourDetails());
                if (finalModelDetailSizeMap.containsKey(colourGroupViewDto.getId())) {
                    List<ModelDetailSize> modelDetailSizeList = finalModelDetailSizeMap.get(colourGroupViewDto.getId());
                    objectNode.put("quantity", modelDetailSizeList.stream().map(ModelDetailSize::getQuantity).reduce(Integer::sum).orElse(0));
                } else {
                    objectNode.put("quantity", 0);
                }
                //查询是否已确认，设置确认状态
                if (nodeOperationRecordMap.containsKey(getVo.getId() + "," + getVo.getCurrentProcessNode() + "," + colourGroupViewDto.getId())) {
                    objectNode.put("confirmStatus", 1);
                    objectNode.put("confirmStatusName", "已确认");
                } else {
                    objectNode.put("confirmStatus", 0);
                    objectNode.put("confirmStatusName", "待确认");
                }
                objectNodeList.add(objectNode);
            }
        }
        return objectNodeList;
    }

    private PageInfo<ModelSamplingTaskViewDto> getModelSamplingTaskViewDtoPageInfo(ModelSamplingTaskQueryVo queryModelSamplingTaskVo, ModelSamplingTaskQueryDto samplingTaskQueryDto) {
        PageInfo<ModelSamplingTaskViewDto> pageInfo = null;
        //兼容老的历史数据(防止有些人的app不更新导致查询数据异常有误)
        if (queryModelSamplingTaskVo.getCompleteStatus() != null || queryModelSamplingTaskVo.getModelTaskFlag() != null) {
            //查询已完成的任务(流程配置)
            samplingTaskQueryDto.setProocessLikeDefaultResponsibilityPersonId(LoginHelper.getUserId());
            //名下未点击确认完成的待办任务(不考虑节点数据)
            if (Boolean.FALSE.equals(queryModelSamplingTaskVo.getCompleteStatus())) {
                samplingTaskQueryDto.setModelTaskFlagList(List.of(SamplingTaskProocessStatus.WAIT.getCode(), SamplingTaskProocessStatus.HAVE.getCode()));
                samplingTaskQueryDto.setCompleteStatus(Boolean.FALSE);
//                //这边需要冗余一个当前节点的负责人id,因为后面会大量用到查询对应登录用户报工、我的代办之类的
//                samplingTaskQueryDto.setLikeDefaultResponsibilityPersonId(LoginHelper.getUserId());
            } else if (Boolean.TRUE.equals(queryModelSamplingTaskVo.getCompleteStatus())) {
                samplingTaskQueryDto.setCompleteStatus(Boolean.TRUE);
                samplingTaskQueryDto.setModelTaskFlagList(List.of(SamplingTaskProocessStatus.COMPLETE.getCode()));
            }
            pageInfo = modelSamplingTaskBiz.queryProcessCompleteTaskPage(samplingTaskQueryDto);
        } else {
            //这边需要冗余一个当前节点的负责人id,因为后面会大量用到查询对应登录用户报工、我的代办之类的
            samplingTaskQueryDto.setLikeDefaultResponsibilityPersonId(LoginHelper.getUserId());
            pageInfo = modelSamplingTaskBiz.queryModelSamplingTaskPage(samplingTaskQueryDto);
        }
        return pageInfo;
    }

    private static Map<String, String> getSamplingTaskProocessMap(List<ModelSamplingTaskProocess> samplingTaskProocesses) {
        Map<String, String> samplingTaskProocessMap = new HashMap<>();
        if (CollUtil.isNotEmpty(samplingTaskProocesses)) {
            samplingTaskProocessMap.putAll(samplingTaskProocesses.stream().collect(Collectors.toMap(m -> m.getSampleingTaskId() + "_" + m.getDataProcessConfigId(), ModelSamplingTaskProocess::getProcessName, (k1, k2) -> (k1))));
        }
        return samplingTaskProocessMap;
    }

    private Map<String, List<ModelColourGroupViewDto>> getModelColourGroupMap(List<String> modelIdList) {
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
            modelColourGroupMap = modelColourGroupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId));
        }
        return modelColourGroupMap;
    }

    private Map<String, List<ModelDetailSize>> getModelDetailSizeMap(List<String> modelIdList) {
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelIdList(modelIdList).build());
        Map<String, List<ModelDetailSize>> modelDetailSizeMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelDetailSizes)) {
            modelDetailSizeMap = modelDetailSizes.stream().collect(Collectors.groupingBy(ModelDetailSize::getColorGroupId));
        }
        return modelDetailSizeMap;
    }

    /**
     * 查询我的代办统计数量
     *
     * @param queryModelSamplingTaskVo
     * @return
     */
    @Override
    public RestResult<Object> mySamplingTaskPageCount(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        //款条码--通过扫码进来的数据
        if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelBarcodeId())) {
            ModelBarcode modelBarcode = modelBarcodeBiz.queryById(queryModelSamplingTaskVo.getModelBarcodeId());
            if (Objects.isNull(modelBarcode)) {
                return null;
            }
            queryModelSamplingTaskVo.setModelId(modelBarcode.getModelId());
        }

        //当前登录人id
        String userId = LoginHelper.getUserId();

        ProcessConfigQueryDto configQueryDto = ProcessConfigQueryDto.builder().build();
        configQueryDto.setSortColumn("+sortNum");
        List<ProcessConfigViewDto> configViewDtos = dataProcessConfigClient.queryList(configQueryDto);
        //没有配置流程配置,说明可以直接返回0数据
        if (CollUtil.isEmpty(configViewDtos)) {
            //节点任务数量统计
            List<ObjectNode> totalList = new ArrayList<>(3);
            ObjectNode totalNode = JsonUtils.createJson();
            totalNode.put("title", "全部");
            totalList.add(totalNode);
            //全部总数
            totalNode.put("number", String.valueOf(0));
            totalNode.put("currentProcessNode", "");
            return RestResult.success(totalList);
        }

        //节点任务数量统计
        List<ObjectNode> totalList = new ArrayList<>(3);
        ObjectNode totalNode = JsonUtils.createJson();
        totalNode.put("title", "全部");
        totalList.add(totalNode);


        //全部数量汇总统计
        long totalCount = 0;
        for (ProcessConfigViewDto configViewDto : configViewDtos) {
            //查询当前流程节点（启用、默认用户、当前节点）
            ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto.builder().openFlag(Boolean.TRUE).likeDefaultResponsibilityPersonId(userId).dataProcessConfigId(configViewDto.getId()).build();
            List<ModelSamplingTaskProocess> taskProocesses = modelSamplingTaskProocessBiz.queryList(proocessQueryDto);
            if (CollUtil.isNotEmpty(taskProocesses)) {
                //如果符合配置的流程任务，查询对应任务的流程节点
                List<String> taskId = taskProocesses.stream().map(ModelSamplingTaskProocess::getSampleingTaskId).toList();
                QueryWrapper<ModelSamplingTask> taskQueryWrapper = new QueryWrapper<>();
                taskQueryWrapper.like("current_process_node", configViewDto.getId());
                taskQueryWrapper.in("id", taskId);
                //只有完成的任务不
                taskQueryWrapper.ne("sampling_status", SamplingTaskStatus.COMPLETE.getCode());
                if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelId())) {
                    taskQueryWrapper.eq("model_id", queryModelSamplingTaskVo.getModelId());
                }
                if (StrUtil.isNotBlank(queryModelSamplingTaskVo.getModelCode())) {
                    taskQueryWrapper.eq("model_code", queryModelSamplingTaskVo.getModelCode());
                }
                //按照提交查询对应节点下面，当前登录人所匹配的任务数量
                long nodeCount = modelSamplingTaskBiz.count(taskQueryWrapper);
                //任务数量大于0才进行填充数据
                if (nodeCount > 0) {
                    totalCount = totalCount + nodeCount;

                    ObjectNode node = JsonUtils.createJson();
                    node.put("title", configViewDto.getProcessName());
                    node.put("number", String.valueOf(nodeCount));
                    node.put("currentProcessNode", configViewDto.getId());
                    totalList.add(node);
                }

            }

        }
        //全部总数
        totalNode.put("number", String.valueOf(totalCount));
//        totalNode.put("currentProcessNode",configViewDtos.stream().map(ProcessConfigViewDto::getId).collect(Collectors.joining(",")));
        totalNode.put("currentProcessNode", "");
        return RestResult.success(totalList);
    }

    /**
     * 点击完成-更新款式打样任务
     *
     * @param putVo
     * @return
     */
    @Override
    public Boolean complete(ModelSamplingTaskPutVo putVo) {
        ModelSamplingTaskModifyDto modifyDto = ModelSamplingTaskModifyDto
                .builder()
                .id(putVo.getId())
                .samplingStatus(SamplingTaskStatus.COMPLETE.getCode())
                .updateTime(LocalDateTime.now())
                .updater(LoginHelper.getUserId())
                .updateName(LoginHelper.getNickname())
                .build();

        return modelSamplingTaskBiz.update(modifyDto);
    }

    /**
     * 追单添加
     *
     * @param putVo 把vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/26 13:52:38
     */
    @Override
    public Boolean chaseOrderAdd(ModelSamplingTaskChaseOrderPostVo putVo) {

        if (CollUtil.isEmpty(putVo.getModelModelViewDtoList())) {
            return Boolean.FALSE;
        }
        ModelViewDto modelModelViewDto = putVo.getModelModelViewDtoList().get(0);
        // 新增
        if (StrUtil.isBlank(putVo.getId())) {
            // 1.更新款式信息
            productModelClient.update(ModelModifyDto.builder().id(modelModelViewDto.getId()).urgentFlag(modelModelViewDto.getUrgentFlag()).modelStatus(Boolean.TRUE).build());

            // 2.保存款式确认数据
            ModelConfirmAddDto confirmAddDto = ModelConfirmAddDto.builder().modelId(modelModelViewDto.getId()).confirmStatus(Boolean.TRUE).confirmType(1).build();
            modelConfirmBiz.add(confirmAddDto);

            // 2.新增款式打样任务
            String samplingTaskId = IdUtil.getSnowflakeNextIdStr();
            this.saveByModelId(modelModelViewDto.getId(), Boolean.TRUE, samplingTaskId);

            // 3.细码表数据保存
            modelDetailSizeService.saveOrUpdate(putVo.getParam().toString(), Boolean.TRUE, samplingTaskId);
        } else {
            ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(putVo.getId());
            // 1.更新款式信息
            productModelClient.update(ModelModifyDto.builder().id(modelModelViewDto.getId()).urgentFlag(modelModelViewDto.getUrgentFlag()).modelStatus(Boolean.TRUE).build());
            // 2.更新细码表数据
            modelDetailSizeService.saveOrUpdate(putVo.getParam().toString(), modelSamplingTask.getChaseOrder(), putVo.getId());
        }

        return Boolean.TRUE;
    }

    @Override
    public Boolean developOrderAdd(ModelSamplingTaskChaseOrderPostVo putVo) {
        String modelId = "";
        if (CollUtil.isNotEmpty(putVo.getModelModelViewDtoList())) {
            modelId = putVo.getModelModelViewDtoList().get(0).getId();
        } else {
            modelId = putVo.getModelId();
        }

        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("款式未请求");
        }
        putVo.setModelId(modelId);

        // 2.新增款式打样任务
        putVo.setId(IdUtil.getSnowflakeNextIdStr());
        putVo.setSyncStatus(Boolean.FALSE);
        putVo.setRepeatType(Boolean.TRUE);
        //默认确认完成
        putVo.setTaskStatus(2);
        this.saveDevelopOrder(putVo);
        // 3.细码表数据保存
        modelDetailSizeService.taSaveOrUpdate(putVo.getParam().toString(), Boolean.TRUE, putVo.getId(), Boolean.TRUE);

        return Boolean.TRUE;
    }

    /**
     * 同安-同步escm同步细码数据
     *
     * @param putVo 把vo
     * @return
     */
    @Override
    public Boolean syncDevelopOrderAdd(ModelSamplingTaskChaseOrderPostVo putVo) {
        String modelId = "";
        if (CollUtil.isNotEmpty(putVo.getModelModelViewDtoList())) {
            modelId = putVo.getModelModelViewDtoList().get(0).getId();
        } else {
            modelId = putVo.getModelId();
        }

        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("款式未请求");
        }
        putVo.setModelId(modelId);

        // 2.新增款式打样任务
        putVo.setId(IdUtil.getSnowflakeNextIdStr());
        this.saveDevelopOrder(putVo);

        ModelViewDto modelViewDto = productModelClient.queryById(modelId);

        //3、新增开发订单货号(生成订单确认数据)
        List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelId(putVo.getModelId()).build());
        if (CollUtil.isNotEmpty(colourGroupViewDtos)) {
            List<ModelDevelopOrderGroupAddDto> orderGroupAddDtos = new ArrayList<>();
            //需要这个map映射关系去更新
            HashMap<String, ModelDevelopOrderGroupAddDto> orderGroupAddDtoHashMap = new HashMap<>();
            colourGroupViewDtos.forEach(f -> {
                //新增开发订单货号信息
                ModelDevelopOrderGroupAddDto groupAddDto = ModelDevelopOrderGroupAddDto.builder()
                        .colorGroupId(f.getId())
                        .articleNo(f.getColourArticleNo())
                        .colorName(f.getColourDetails())
                        .modelId(putVo.getModelId())
                        .confirmStatus(Boolean.FALSE)
                        .modelCode(putVo.getModelCode())
                        .sampleingTaskId(putVo.getId())
                        .knitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode())
                        .businessPieceId(modelViewDto.getBusinessPieceId())
                        .seriesName(modelViewDto.getSeriesName())
                        .productLine(modelViewDto.getProductLine())
                        .build();

                //新增映射货号
                orderGroupAddDtoHashMap.put(f.getColourArticleNo(), groupAddDto);

                orderGroupAddDtos.add(groupAddDto);
            });

            if (putVo.getSyncStatus() != null && putVo.getSyncStatus()) {
                //4、细码表数据保存(更新细码表数据)
                //同步订单细码，以及备注
                handSyncModelDetailSizeAddDtos(putVo, modelViewDto, colourGroupViewDtos, orderGroupAddDtoHashMap);
            }

            modelDevelopOrderGroupBiz.batchAdd(orderGroupAddDtos);

            //更新货号优化
            modelSamplingTaskBiz.updateById(ModelSamplingTask.builder()
                    .id(putVo.getId())
                    .colorGroupId(orderGroupAddDtos.stream().map(ModelDevelopOrderGroupAddDto::getColorGroupId).collect(Collectors.joining(",")))
                    .articleNo(orderGroupAddDtos.stream().map(ModelDevelopOrderGroupAddDto::getArticleNo).collect(Collectors.joining(",")))
                    .build());
        }

        // 初始化进度信息
        eventPublisher.publishEvent(new ModelSamplingTaskCreatedEvent(this, modelViewDto.getId()));

        return Boolean.TRUE;
    }


    /**
     * 同安-产前任务任务确认同步任务批量新增
     *
     * @param taskAddDto 添加任务dto
     * @return {@link Boolean }
     * @author hcy
     */
    @Override
    public Boolean preJobConfirmSyncTaskBatchAdd(List<ModelSamplingTaskAddDto> taskAddDtoList) {

        if (CollUtil.isEmpty(taskAddDtoList)) {
            throw new ServiceException("请选择产前任务");
        }

        //查询封样任务
        List<String> preJobIdList = taskAddDtoList.stream().map(ModelSamplingTaskAddDto::getPreJobId).toList();
        List<PreJobViewDto> preJobViewDtoList = preJobClient.queryList(PreJobQueryDto.builder().idList(preJobIdList).build());
        Map<String, PreJobViewDto> preJobViewDtoMap = preJobViewDtoList.stream().collect(Collectors.toMap(PreJobViewDto::getId, Function.identity()));


        //查询封样任务尺码
        List<PrePlanSizeViewDto> prePlanSizeViewList = prePlanSizeClient.queryList(PrePlanSizeQueryDto.builder().preJobIdList(preJobIdList).build());
        Map<String, List<PrePlanSizeViewDto>> prePlanIdGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(prePlanSizeViewList)) {
            prePlanIdGroup.putAll(prePlanSizeViewList.stream().collect(Collectors.groupingBy(PrePlanSizeViewDto::getPreJobId)));
        }

        //查询款式
        List<String> modelIdList = taskAddDtoList.stream().map(ModelSamplingTaskAddDto::getModelId).toList();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        //查询货号
        List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).collect(Collectors.toList())).build());
        Map<String, ModelColourGroupViewDto> groupViewDtoMap = colourGroupViewDtos.stream().collect(Collectors.toMap(m -> m.getColourArticleNo() + m.getModelId(), Function.identity()));


        List<ModelSamplingTask> samplingTasks = new ArrayList<>();
        Boolean isSync = true;
        //taskAddDto 中的  preJobId 和 modelId不一定是对应的，因为业务逻辑是从大货确认封样任务，但是研发管理没有同步过的封样阶段数据
        for (ModelSamplingTaskAddDto taskAddDto : taskAddDtoList) {

            PreJobViewDto preJobViewDto = preJobViewDtoMap.get(taskAddDto.getPreJobId());
            //校验是否存在(已存在不处理)
            ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryByModel(ModelSamplingTaskQueryDto.builder().preJobId(preJobViewDto.getId()).articleNo(preJobViewDto.getArticleNo()).modelId(preJobViewDto.getModelId()).build());
            if (modelSamplingTask != null) {
                continue;
            }

            ModelViewDto modelViewDto = modelViewDtoMap.get(taskAddDto.getModelId());

            ModelSamplingTaskChaseOrderPostVo orderPostVo = ModelSamplingTaskChaseOrderPostVo
                    .builder()
                    .modelId(modelViewDto.getModelId())
                    .modelCode(modelViewDto.getModelCode())
                    .repeatType(Boolean.FALSE)
                    .chaseOrder(Boolean.FALSE)
                    .deliveryTime(preJobViewDto.getRequiredDate())
                    .syncStatus(false)
                    .taskStatus(2)
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .build();
            // 2.新增款式打样任务
            this.saveDevelopOrder(orderPostVo);


            ModelColourGroupViewDto colourGroupViewDto = groupViewDtoMap.get(preJobViewDto.getArticleNo() + modelViewDto.getModelId());


            ModelSamplingTask samplingTask = ModelSamplingTask.builder()
                    .id(orderPostVo.getId())
                    .articleNo(preJobViewDto.getArticleNo())
                    .colorGroupId(colourGroupViewDto.getId())
                    .preJobId(preJobViewDto.getId())
                    .modelCode(modelViewDto.getModelCode())
                    .modelId(modelViewDto.getId())
                    //阶段次数(多个货号如果统计会有多条，这里默认一条)
                    .frequency(1)
                    .build();
            //产前任务急单状态
            if (preJobViewDto.getUrgentOrderStatus()) {
                samplingTask.setDevelopOrderStatus(DevelopOrderStatus.URGENT_ORDER.getCode());
            }
            modelSamplingTaskBiz.updateById(samplingTask);
            samplingTasks.add(samplingTask);

            //新增开发订单货号信息
            ModelDevelopOrderGroupAddDto groupAddDto = ModelDevelopOrderGroupAddDto.builder()
                    .colorGroupId(colourGroupViewDto.getId())
                    .articleNo(colourGroupViewDto.getColourArticleNo())
                    .colorName(colourGroupViewDto.getColourDetails())
                    .modelId(colourGroupViewDto.getModelId())
                    .confirmStatus(Boolean.TRUE)
                    .modelCode(modelViewDto.getModelCode())
                    .sampleingTaskId(orderPostVo.getId())
                    .knitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode())
                    .businessPieceId(modelViewDto.getBusinessPieceId())
                    .seriesName(modelViewDto.getSeriesName())
                    .productLine(modelViewDto.getProductLine())
                    .build();
            modelDevelopOrderGroupBiz.add(groupAddDto);

            //处理任务细码数据 (生成样衣码数据)
            if (prePlanIdGroup.containsKey(preJobViewDto.getId())) {
                List<ModelDetailSizeAddDto> sizeAddDtos = new ArrayList<>();
                List<PrePlanSizeViewDto> prePlanSizeViewDtos = prePlanIdGroup.get(preJobViewDto.getId());
                prePlanSizeViewDtos.forEach(f -> {
                    ModelDetailSizeAddDto detailSizeAddDto = ModelDetailSizeAddDto.builder().build();
                    sizeAddDtos.add(detailSizeAddDto);

                    detailSizeAddDto.setModelId(groupAddDto.getModelId());
                    detailSizeAddDto.setModelCode(groupAddDto.getModelCode());
                    detailSizeAddDto.setColorGroupId(groupAddDto.getColorGroupId());
                    detailSizeAddDto.setColorName(groupAddDto.getColorName());
                    detailSizeAddDto.setArticleNo(groupAddDto.getArticleNo());
                    //新增为常规类型
                    detailSizeAddDto.setMeasureType(PdmModelDetailSizeType.ROUTINE.getCode());
                    detailSizeAddDto.setMeasure(f.getMeasure());
                    detailSizeAddDto.setQuantity(f.getSumNum());
                    detailSizeAddDto.setChaseOrder(Boolean.FALSE);
                    detailSizeAddDto.setSampleingTaskId(orderPostVo.getId());
                });

                modelDetailSizeBiz.batchAdd(sizeAddDtos);
            }

        }

        //查询该开发订单的全部细码数据
        List<ModelDetailSize> detailSizeList = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskIdList(samplingTasks.stream().map(ModelSamplingTask::getId).toList()).build());
        //需要处理的货号
        List<String> articleNoList = detailSizeList.stream().map(ModelDetailSize::getArticleNo).distinct().toList();
        //处理款条码以及样衣码数据
        modelDevelopOrderGroupService.handleDetailBarcode(samplingTasks, detailSizeList, articleNoList);

        return isSync;
    }

    /**
     * 处理同步订单细码数据
     *
     * @param putVo
     * @param modelViewDto
     * @param colourGroupViewDtos
     * @param orderGroupAddDtoHashMap
     */
    private void handSyncModelDetailSizeAddDtos(ModelSamplingTaskChaseOrderPostVo putVo, ModelViewDto modelViewDto, List<ModelColourGroupViewDto> colourGroupViewDtos, HashMap<String, ModelDevelopOrderGroupAddDto> orderGroupAddDtoHashMap) {
        //新增打样管理
        ThirdEScmQueryDetailSizeDto queryOrderDto = ThirdEScmQueryDetailSizeDto.builder()
                .Brand(modelViewDto.getBrandName())
                .Stage(modelViewDto.getStageDictionaryDetailName())
                .Season(modelViewDto.getQuarterDictionaryDetailName())
                .StyleNo(modelViewDto.getModelCode())
                .build();
        List<ThirdEScmModelDetailSizeDto> modelDetailSizeList = thirdEScmClient.getModelDetailSize(queryOrderDto);
        if (CollUtil.isNotEmpty(modelDetailSizeList)) {
            //新增订单数据
            List<ModelDetailSizeAddDto> detailSizeAddDtos = new ArrayList<>();

            Map<String, String> articleNoIdMap = colourGroupViewDtos.stream().collect(Collectors.toMap(ModelColourGroupViewDto::getColourArticleNo, ModelColourGroupViewDto::getId, (k1, k2) -> k2));
            //遍历请求的数据
            modelDetailSizeList.forEach(modelDetailSize -> {

                ModelDetailSizeAddDto detailSizeAddDto = ModelDetailSizeAddDto
                        .builder()
                        .modelId(modelViewDto.getId())
                        .modelCode(modelViewDto.getModelCode())
                        .colorGroupId(articleNoIdMap.get(modelDetailSize.getArticleNo()))
                        .articleNo(modelDetailSize.getArticleNo())
                        .colorName(modelDetailSize.getColorName())
                        .measure(modelDetailSize.getMeasure())
                        .sampleingTaskId(putVo.getId())
                        .build();


                HashMap<String, List<ModelDetailSizeAddDto>> sizeAddDtoHashMap = getStringModelDetailSizeAddDtoHashMap(putVo, modelDetailSize, detailSizeAddDto);


                handleDetailSizeAddDtos(modelViewDto, modelDetailSize, detailSizeAddDto, detailSizeAddDtos, sizeAddDtoHashMap);


                //添加细码备注
                if (StrUtil.isNotBlank(modelDetailSize.getSizeNum()) && orderGroupAddDtoHashMap.containsKey(modelDetailSize.getArticleNo())) {
                    orderGroupAddDtoHashMap.get(modelDetailSize.getArticleNo()).setMemo(modelDetailSize.getSizeNum());
                }
            });

            if (CollUtil.isNotEmpty(detailSizeAddDtos)) {

                //同步过来的数据可能会出现重复数据
                Map<String, ModelDetailSizeAddDto> detailSizeAddDtoMap = detailSizeAddDtos.stream()
                        .peek(p -> {
                            p.setSampleingTaskId(StringUtils.defaultString(p.getSampleingTaskId()));
                            p.setArticleNo(StringUtils.defaultString(p.getArticleNo()));
                            p.setMeasure(StringUtils.defaultString(p.getMeasure()));
                            p.setMeasureType(StringUtils.defaultString(p.getMeasureType()));
                        })
                        .collect(Collectors.toMap(g -> g.getSampleingTaskId() + g.getArticleNo() + g.getMeasure() + g.getMeasureType(), Function.identity(), (k1, k2) -> k2));
                List<ModelDetailSizeAddDto> detailAddDtos = detailSizeAddDtoMap.values().stream().toList();

                modelDetailSizeBiz.batchAdd(detailAddDtos);

            }
        }
    }


    private static void handleDetailSizeAddDtos(ModelViewDto modelViewDto, ThirdEScmModelDetailSizeDto modelDetailSize, ModelDetailSizeAddDto detailSizeAddDto, List<ModelDetailSizeAddDto> detailSizeAddDtos, HashMap<String, List<ModelDetailSizeAddDto>> sizeAddDtoHashMap) {
        com.alibaba.fastjson2.JSONObject parseObject = JSON.parseObject(JSON.toJSONString(modelDetailSize));
        //遍历对应字段
        parseObject.forEach((key, value) -> {
            String measureType = PdmModelDetailSizeType.getCodeByField(key);
            //如果对应的key是 尺码类型的数据，校验数据插入尺码数据(不是空或者大于0)
            if (measureType != null && value != null && StrUtil.isNotBlank(value.toString()) && Integer.parseInt(value.toString()) > 0) {

                ModelDetailSizeAddDto sizeAddDto = BeanUtil.copyProperties(detailSizeAddDto, ModelDetailSizeAddDto.class);

                if (key.equals(PdmModelDetailSizeType.ROUTINE.getField())) {
                    //常规样衣
                    sizeAddDto.setQuantity(Integer.parseInt(value.toString()));
                    sizeAddDto.setMeasureType(measureType);
                    sizeAddDto.setMeasure(modelDetailSize.getMeasure());
                    detailSizeAddDtos.add(sizeAddDto);
                } else if (sizeAddDtoHashMap.containsKey(key)) {
                    //匹配备注样衣
                    List<ModelDetailSizeAddDto> modelDetailSizeAddDtos = sizeAddDtoHashMap.get(key);
                    detailSizeAddDtos.addAll(modelDetailSizeAddDtos);
                } else {
                    //匹配不到 默认男L女M
                    sizeAddDto.setQuantity(Integer.parseInt(value.toString()));
                    sizeAddDto.setMeasureType(measureType);
                    if (modelViewDto.getSexDictionaryDetailName().contains("男")) {
                        sizeAddDto.setMeasure("L");
                    } else if (modelViewDto.getSexDictionaryDetailName().contains("女")) {
                        sizeAddDto.setMeasure("M");
                    }
                    detailSizeAddDtos.add(sizeAddDto);
                }
            }
        });
    }

    private static HashMap<String, List<ModelDetailSizeAddDto>> getStringModelDetailSizeAddDtoHashMap(ModelSamplingTaskChaseOrderPostVo putVo, ThirdEScmModelDetailSizeDto modelDetailSize, ModelDetailSizeAddDto detailSizeAddDto) {
        HashMap<String, List<ModelDetailSizeAddDto>> sizeAddDtoHashMap = new HashMap<>();

        try {
            //拆分   模拟店:M 2 ;海外挑选:M 2 ;
            if (StrUtil.isNotBlank(modelDetailSize.getSizeNum())) {
                //拆分
                String[] measureTypeStrSplit = modelDetailSize.getSizeNum().split(";");
                for (int i = 0; i < measureTypeStrSplit.length; i++) {
                    //模拟店:M 2
                    String measureTypeStrS = measureTypeStrSplit[i];
                    if (StrUtil.isBlank(measureTypeStrS)) {
                        continue;
                    }
                    //["模拟店",[M 2]]
                    String[] measureTypeAndSizeSplit = measureTypeStrS.split(":");
                    if (measureTypeAndSizeSplit.length != 2) {
                        continue;
                    }
                    //模拟店
                    String detailSizeTypeName = measureTypeAndSizeSplit[0];
                    //M 2
                    String sizeAndNum = measureTypeAndSizeSplit[1];
                    //空格勿动
                    String[] sizeAndNumSplit = sizeAndNum.split(" ");
                    //L 1 M 1 XL 1(会有这么个情况)
                    if (sizeAndNumSplit.length < 2 && sizeAndNumSplit.length % 2 != 0) {
                        continue;
                    }

                    List<ModelDetailSizeAddDto> detailSizeAddDtos = new ArrayList<>();
                    //L 1 M 1 XL 1(会有这么个情况)
                    int index = 0;
                    for (int j = 0; j < sizeAndNumSplit.length; j++) {

                        //索引对不上不处理
                        if (index != j) {
                            continue;
                        }

                        //M
                        String size = sizeAndNumSplit[index];
                        //2
                        String num = sizeAndNumSplit[index + 1];
                        //校验是否数字
                        if (!NumberUtil.isNumber(num)) {
                            continue;
                        }

                        //索引增加
                        index = index + 2;

                        ModelDetailSizeAddDto sizeAddDto = BeanUtil.copyProperties(detailSizeAddDto, ModelDetailSizeAddDto.class);
                        sizeAddDto.setMeasure(size);
                        sizeAddDto.setQuantity(Integer.parseInt(num));
                        sizeAddDto.setSampleingTaskId(putVo.getId());
                        sizeAddDto.setMeasureType(PdmModelDetailSizeType.getCodeByName(detailSizeTypeName));

                        detailSizeAddDtos.add(sizeAddDto);
                    }

                    PdmModelDetailSizeType typeEnum = PdmModelDetailSizeType.getEnumByName(detailSizeTypeName);
                    if (typeEnum != null) {
                        sizeAddDtoHashMap.put(typeEnum.getField(), detailSizeAddDtos);
                    }

                }

            }
        } catch (Exception ignored) {
        }
        return sizeAddDtoHashMap;
    }

    @Override
    public Boolean taRepeatOrderAdd(ModelSamplingTaskChaseOrderPostVo putVo) {

        // 2.新增款式打样任务
        putVo.setChaseOrder(Boolean.FALSE);
        putVo.setRepeatType(Boolean.TRUE);
        putVo.setId(IdUtil.getSnowflakeNextIdStr());
        //这里只是给一个falses，
        putVo.setSyncStatus(Boolean.FALSE);
        //复版默认确认完成
        putVo.setTaskStatus(2);
        this.saveDevelopOrder(putVo);
        // 3.细码表数据保存
        modelDetailSizeService.taSaveOrUpdate(putVo.getParam().toString(), Boolean.TRUE, putVo.getId(), Boolean.TRUE);

        return Boolean.TRUE;
    }


    /**
     * 暂停
     */
    @Override
    public Boolean pause(ModelSamplingTaskModifyDto modifyDto) {

        ModelSamplingTaskModifyDto orderModifyDto = ModelSamplingTaskModifyDto.builder()./*reason(modifyDto.getReason()).*/id(modifyDto.getId()).developOrderStatus(DevelopOrderStatus.PAUSE.getCode()).build();
        Boolean updateFlag = modelSamplingTaskBiz.update(orderModifyDto);
        //修改开发订单中止的备注信息
        ModelSamplingTaskProocess samplingTaskProocess = modelSamplingTaskProocessBiz.queryByModel(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(modifyDto.getId()).processCode(DataProcessConfigType.DEVELOP_ORDER.getCode()).build());
        if (Objects.nonNull(samplingTaskProocess)) {
            modelSamplingTaskProocessBiz.updateById(ModelSamplingTaskProocess.builder().id(samplingTaskProocess.getId()).memo(modifyDto.getRemark()).build());
        }

        return updateFlag;
    }

    /**
     * 中止
     */
    @Override
    public Boolean discontinue(ModelSamplingTaskModifyDto modifyDto) {
        ModelSamplingTaskModifyDto orderModifyDto = ModelSamplingTaskModifyDto.builder()./*reason(modifyDto.getReason()).*/id(modifyDto.getId()).developOrderStatus(DevelopOrderStatus.DISCONTINUE.getCode()).build();
        Boolean updateFlag = modelSamplingTaskBiz.update(orderModifyDto);

        //修改开发订单中止的备注信息
        ModelSamplingTaskProocess samplingTaskProocess = modelSamplingTaskProocessBiz.queryByModel(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(modifyDto.getId()).processCode(DataProcessConfigType.DEVELOP_ORDER.getCode()).build());
        if (Objects.nonNull(samplingTaskProocess)) {
            modelSamplingTaskProocessBiz.updateById(ModelSamplingTaskProocess.builder().id(samplingTaskProocess.getId()).memo(modifyDto.getRemark()).build());
        }

        return updateFlag;


    }

    /**
     * 取消暂停或者中止
     */
    @Override
    public Boolean cancelPauseAndDiscontinue(ModelSamplingTaskModifyDto modifyDto) {

        ModelSamplingTaskModifyDto orderModifyDto = ModelSamplingTaskModifyDto.builder().id(modifyDto.getId()).developOrderStatus(DevelopOrderStatus.NORMAL.getCode()).build();

        //查询任务
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(modifyDto.getId());
        if (modelSamplingTask.getUrgentSign() != null && modelSamplingTask.getUrgentSign()) {
            orderModifyDto.setDevelopOrderStatus(DevelopOrderStatus.URGENT_ORDER.getCode());
        }

        return modelSamplingTaskBiz.update(orderModifyDto);
    }


    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link ModelSamplingTaskGetVo }
     * @author lifuhao
     * @date 2024/09/29 15:30:29
     */
    @Override
    public ModelSamplingTaskGetVo queryById(String id) {

        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(id);
        ModelSamplingTaskGetVo modelSamplingTaskGetVo = ModelSamplingTaskMapper.INSTANCE.entity2Vo(modelSamplingTask);
        initListResult(Arrays.asList(modelSamplingTaskGetVo));

        RestResult<ObjectNode> detailSize = modelDetailSizeService.queryDetailSize(ModelDetailSizeQueryVo.builder()
                .sampleingTaskId(modelSamplingTask.getId())
                .chaseOrder(modelSamplingTask.getChaseOrder())
                .modelId(modelSamplingTask.getModelId())
                .build());
        modelSamplingTaskGetVo.setParam(detailSize.getBody());

        return modelSamplingTaskGetVo;
    }

    /**
     * 撤销对应任务的节点
     *
     * @param modelSamplingTaskPutVo
     * @return
     */
    @Override
    public RestResult<String> revokeTaskNode(ModelSamplingTaskPutVo modelSamplingTaskPutVo) {

        //校验任务与任务节点是否传入
        if (StrUtil.isBlank(modelSamplingTaskPutVo.getId()) || StrUtil.isBlank(modelSamplingTaskPutVo.getCurrentProcessNode())) {
            throw new ServiceException("打样任务与任务节点参数未传");
        }
        ModelSamplingTaskProocess samplingTaskProocess = modelSamplingTaskProocessBiz.queryByModel(ModelSamplingTaskProocessQueryDto.builder().id(modelSamplingTaskPutVo.getId()).modelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode()).dataProcessConfigId(modelSamplingTaskPutVo.getCurrentProcessNode()).build());
        if (ObjectUtil.isEmpty(samplingTaskProocess)) {
            throw new ServiceException("当前任务节点未完成,不可撤销");
        }

        List<ModelSamplingTaskProocess> samplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().modelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode()).gtSortNum(samplingTaskProocess.getSortNum()).sampleingTaskId(samplingTaskProocess.getSampleingTaskId()).build());
        if (CollUtil.isNotEmpty(samplingTaskProocesses)) {
            throw new ServiceException("当前任务节点后面的节点存在已完成的节点，不可撤销请检查");
        }
        Boolean updateFlag = modelSamplingTaskProocessBiz.update(ModelSamplingTaskProocessModifyDto.builder().id(samplingTaskProocess.getId()).modelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode()).updateTime(LocalDateTime.now()).updater(LoginHelper.getUserId()).updateName(LoginHelper.getNickname()).build());

        if (!updateFlag) {
            throw new ServiceException("撤销失败");
        }

        //更新打样任务节点为当前节点
        modelSamplingTaskBiz.update(ModelSamplingTaskModifyDto.builder().id(samplingTaskProocess.getSampleingTaskId()).currentProcessNode(samplingTaskProocess.getDataProcessConfigId()).defaultResponsibilityPersonId(samplingTaskProocess.getDefaultResponsibilityPersonId()).updateTime(LocalDateTime.now()).updater(LoginHelper.getUserId()).updateName(LoginHelper.getNickname()).build());


        return RestResult.success("撤销成功,退出刷新");
    }

    @Override
    public JSONArray queryPdmStageList() {
        JSONArray array = new JSONArray();

        // memo 字段为 1 的为开发管理的阶段
        List<String> dictCodeList = new ArrayList<>();
        DataDictionaryDetailQueryDto queryDto = DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build();
        queryDto.setSortColumn("+dictSort");
        List<DataDictionaryDetailViewDto> dataDictionaryViewDtos = dataDictionaryDetailClient.queryList(queryDto);
        if (CollUtil.isNotEmpty(dataDictionaryViewDtos)) {
            dataDictionaryViewDtos.forEach(f -> {
                JSONObject object = new JSONObject();
                object.put("code", f.getDictCode());
                object.put("name", f.getDictName());
                array.add(object);
            });

        }

        return array;
    }

    /**
     * 查询进度跟踪
     *
     * @param queryModelSamplingTaskVo 查询模型采样任务vo
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingTaskGetVo }>>
     * @author lifuhao
     * @date 2024/10/30 14:46:47
     */
    @Override
    public RestResult<List<ModelSamplingTaskGetVo>> queryProgressTracking(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        // 1.初始化查询条件
        if (initQueryConditions(queryModelSamplingTaskVo)) {
            return RestResult.success(null);
        }

        //2、信息转换处理
        ModelSamplingTaskQueryDto queryModelSamplingTaskDto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);

        //3、查询处理
        PageInfo<ModelSamplingTaskViewDto> pageInfo = modelSamplingTaskBiz.queryProgressTracking(queryModelSamplingTaskDto);
        if (pageInfo == null) {
            return RestResult.success(null);
        }


        List<ModelSamplingTaskGetVo> getVoList = ModelSamplingTaskMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        //4.初始化返回数据
        initSamplingColorData(getVoList);

        List<TotalVO> totalList = new ArrayList<>();
        List<ModelSamplingTaskViewDto> totalViewList = modelSamplingTaskBiz.queryProgressTrackingList(queryModelSamplingTaskDto);
        List<ModelSamplingTaskGetVo> totalGetVoList = ModelSamplingTaskMapper.INSTANCE.viewDtoList2Vo(totalViewList);
        initSamplingColorData(totalGetVoList);
        //统计款号
        long modelCodeCount = totalGetVoList.stream().map(ModelSamplingTaskGetVo::getModelCode).distinct().count();
        //统计色组
        int articleCount = totalGetVoList.size();
        //统计件数
        int totalSum = totalGetVoList.stream().filter(i -> i.getColorNameQuantity() != null).mapToInt(ModelSamplingTaskGetVo::getColorNameQuantity).sum();
        //拼装数据
        TotalVO totalVO = TotalVO.builder()
                .title("汇总")
                .number(modelCodeCount + "款  " + articleCount + "色组  " + totalSum + "件数")
                .build();
        totalList.add(totalVO);
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(getVoList, page, totalList);
    }

    private List<ModelSamplingTaskGetVo> queryExportList(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        // 1.初始化查询条件
        if (initQueryConditions(queryModelSamplingTaskVo)) {
            return null;
        }

        //2、信息转换处理
        ModelSamplingTaskQueryDto queryModelSamplingTaskDto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);

        //3、查询处理
        List<ModelSamplingTaskViewDto> queryList = modelSamplingTaskBiz.queryProgressTrackingList(queryModelSamplingTaskDto);
        if (CollUtil.isEmpty(queryList)) {
            return null;
        }
        List<ModelSamplingTaskGetVo> getVoList = ModelSamplingTaskMapper.INSTANCE.viewDtoList2Vo(queryList);
        //4.初始化返回数据
        initSamplingColorData(getVoList);

        return getVoList;
    }

    /**
     * 导出进度跟踪
     *
     * @param queryModelSamplingTaskVo 查询模型采样任务vo
     * @param response                 响应
     */
    @Override
    public void exportProgressTracking(ModelSamplingTaskQueryVo queryModelSamplingTaskVo, HttpServletResponse response) {
        List<ModelSamplingTaskGetVo> exportList = this.queryExportList(queryModelSamplingTaskVo);
        if (CollUtil.isEmpty(exportList)) {
            throw new CheckedException("没有可以导出的数据");
        }
        List<EasyPoiProgressTrackingVo> poiList = ModelSamplingTaskMapper.INSTANCE.getVoList2ExportList(exportList);
        ExcelUtil.exportExcel(poiList, LocalDate.now() + "进度跟踪", EasyPoiProgressTrackingVo.class, response);
    }

    /**
     * pc我的代办任务页面
     *
     * @param queryDto pc我的代办任务页面dto
     * @return {@link PageInfo }<{@link ModelSamplingTaskQueryDto }>
     * @author lifuhao
     * @date 2024/12/03 20:35:02
     */
    @Override
    public RestResult<List<ModelSamplingTaskProocessGetVo>> pcMySamplingTaskPage(ModelSamplingTaskQueryDto queryDto) {
        //查询款式分类数据
        ModelSamplingTaskProocessQueryDto queryVo = new ModelSamplingTaskProocessQueryDto();
        if (initMySamplingTaskPageQueryDto(queryDto, queryVo)) {
            return RestResult.success(null);
        }

        //我的代办只生成生产中的任务
        queryVo.setNeSamplingStatus(SamplingTaskStatus.COMPLETE.getCode());
        queryVo.setIsNotBankCurrentProcessNode(Boolean.TRUE);
        queryVo.setNeModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());
        PageInfo<ModelSamplingTaskProocessViewDto> pageInfo = modelSamplingTaskProocessBiz.queryMySamplingTaskPage(queryVo);

        if (pageInfo == null) {
            return RestResult.success(null);
        }
        List<ModelSamplingTaskProocessGetVo> getVoList = ModelSamplingTaskProocessMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        //初始化返回数据
        getModelSamplingTaskProocessGetVos(getVoList);

        List<TotalVO> totalList = getTotalVOS(getVoList);
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page, totalList);
    }

    private static List<TotalVO> getTotalVOS(List<ModelSamplingTaskProocessGetVo> getVoList) {
        Map<String, Map<String, Integer>> summaryMap = new HashMap<>();
        String[] fields = {"brand", "quarter", "stage", "modelId"};
        for (String field : fields) {
            summaryMap.put(field, new HashMap<>());
        }

        if (CollUtil.isNotEmpty(getVoList)) {
            for (ModelSamplingTaskProocessGetVo vo : getVoList) {

                if (StrUtil.isNotBlank(vo.getBrandName())) {
                    String brand = vo.getBrandName();
                    summaryMap.get("brand").merge(brand, 1, Integer::sum);
                }
                if (StrUtil.isNotBlank(vo.getQuarterDictionaryDetailName())) {
                    String quarter = vo.getQuarterDictionaryDetailName();
                    summaryMap.get("quarter").merge(quarter, 1, Integer::sum);
                }
                if (StrUtil.isNotBlank(vo.getStageDictionaryDetailName())) {
                    String stage = vo.getStageDictionaryDetailName();
                    summaryMap.get("stage").merge(stage, 1, Integer::sum);
                }
                if (StrUtil.isNotBlank(vo.getModelId())) {
                    String modelId = vo.getModelId();
                    summaryMap.get("modelId").merge(modelId, 1, Integer::sum);
                }
            }
        }
        List<TotalVO> totalList = Arrays.asList(
                TotalVO.builder().title("品牌").number(String.valueOf(summaryMap.get("brand").size())).build(),
                TotalVO.builder().title("季度").number(String.valueOf(summaryMap.get("quarter").size())).build(),
                TotalVO.builder().title("阶段").number(String.valueOf(summaryMap.get("stage").size())).build(),
                TotalVO.builder().title("款数").number(String.valueOf(summaryMap.get("modelId").size())).build()
        );
        return totalList;
    }

    /**
     * 我的已完成任务页面
     *
     * @param queryDto 我的已完成任务页面
     * @return {@link PageInfo }<{@link ModelSamplingTaskQueryDto }>
     * @author lifuhao
     * @date 2024/12/03 20:35:02
     */
    @Override
    public RestResult<List<ModelSamplingTaskProocessGetVo>> pcCompleteMySamplingTaskPage(ModelSamplingTaskQueryDto queryDto) {
        //查询款式分类数据
        ModelSamplingTaskProocessQueryDto queryVo = new ModelSamplingTaskProocessQueryDto();
        if (initMySamplingTaskPageQueryDto(queryDto, queryVo)) {
            return RestResult.success(null);
        }
        //我的代办完成的任务
        queryVo.setModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode());

        PageInfo<ModelSamplingTaskProocessViewDto> pageInfo = modelSamplingTaskProocessBiz.queryModelSamplingTaskProocessPage(queryVo);

        if (pageInfo == null) {
            return RestResult.success(null);
        }
        List<ModelSamplingTaskProocessGetVo> getVoList = ModelSamplingTaskProocessMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        //初始化返回数据
        getModelSamplingTaskProocessGetVos(getVoList);
        List<TotalVO> totalList = getTotalVOS(getVoList);
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page, totalList);
    }

    private boolean initMySamplingTaskPageQueryDto(ModelSamplingTaskQueryDto queryDto, ModelSamplingTaskProocessQueryDto queryVo) {
        if (StrUtil.isNotBlank(queryDto.getStyleClassifyName())
                || StrUtil.isNotBlank(queryDto.getBrandId())
                || StrUtil.isNotBlank(queryDto.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(queryDto.getStageDictionaryDetailCode())
                || StrUtil.isNotBlank(queryDto.getLikeModelCode())) {

            ModelQueryDto modelQueryDto = ModelQueryDto.builder()
                    .likeModelCode(queryDto.getLikeModelCode())
                    .eqStyleClassifyName(queryDto.getStyleClassifyName())
                    .eqBrandId(queryDto.getBrandId())
                    .eqQuarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode())
                    .eqStageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode()).build();
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(modelQueryDto);
            if (CollUtil.isEmpty(modelViewDtos)) {
                return true;
            }
            queryVo.setModelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList());
        }

        queryVo.setLikeDefaultResponsibilityPersonId(LoginHelper.getUserId());
        queryVo.setSize(queryDto.getSize());
        queryVo.setIndex(queryDto.getIndex());
        return false;
    }


    /**
     * 更新进度跟踪
     *
     * @param modelSamplingTaskGetVo 模型采样任务获取vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/05/10 09:58:42
     */
    @Override
    public Boolean updateProgressTracking(ModelSamplingTaskGetVo modelSamplingTaskGetVo) {
        if (StrUtil.isBlank(modelSamplingTaskGetVo.getColorGroupId())) {
            throw new CheckedException("色组不能为空");
        }

        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().id(modelSamplingTaskGetVo.getColorGroupId()).build());
        List<ModelColourGroupModifyDto> updateDtoList = new ArrayList<>();
        if (CollUtil.isEmpty(modelColourGroupViewDtos)) {
            return Boolean.FALSE;
        }

        if (StrUtil.isNotBlank(modelSamplingTaskGetVo.getId()) && StrUtil.isNotBlank(modelSamplingTaskGetVo.getSewPlanFinishTime())) {
            List<ModelSamplingTaskProocess> modelSamplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(modelSamplingTaskGetVo.getId()).build());
            if (CollUtil.isNotEmpty(modelSamplingTaskProocesses)) {
                List<ModelSamplingTaskProocess> updateList = modelSamplingTaskProocesses.stream().filter(s -> s.getProcessName().equals("缝制")).toList();
                for (ModelSamplingTaskProocess modelSamplingTaskProocess : updateList) {
                    modelSamplingTaskProocess.setPlanFinishDateTime(LocalDateTimeUtil.convertStringToYMD(modelSamplingTaskGetVo.getSewPlanFinishTime()));
                }
                modelSamplingTaskProocessBiz.updateBatchById(updateList);
            }
        }

        for (ModelColourGroupViewDto modelColourGroupViewDto : modelColourGroupViewDtos) {
            ModelColourGroupModifyDto modelColourGroupModifyDto = new ModelColourGroupModifyDto();
            modelColourGroupModifyDto.setId(modelColourGroupViewDto.getId());
            modelColourGroupModifyDto.setRemark(modelSamplingTaskGetVo.getRemark());
            modelColourGroupModifyDto.setFabricRemarks(modelSamplingTaskGetVo.getFabricRemarks());
            modelColourGroupModifyDto.setAuxiliaryMaterialRemarks(modelSamplingTaskGetVo.getAuxiliaryMaterialRemarks());
//            if (modelSamplingTaskGetVo.getSamplingStatus() == 4) {
            // 待上线状态下可修改： 预计面料到厂（时间）、预计辅料到厂（时间）、预计印花回期（时间）
            if (StrUtil.isNotBlank(modelSamplingTaskGetVo.getAccessoriesPlanFinishTime())) {
                modelColourGroupModifyDto.setAccessoriesPlanFinishTime(LocalDateTimeUtil.convertStringToYMD(modelSamplingTaskGetVo.getAccessoriesPlanFinishTime()));
            }
            if (StrUtil.isNotBlank(modelSamplingTaskGetVo.getFabricPlanFinishTime())) {
                modelColourGroupModifyDto.setFabricPlanFinishTime(LocalDateTimeUtil.convertStringToYMD(modelSamplingTaskGetVo.getFabricPlanFinishTime()));
            }
            if (StrUtil.isNotBlank(modelSamplingTaskGetVo.getExpectedPrintingTime())) {
                modelColourGroupModifyDto.setExpectedPrintingTime(LocalDateTimeUtil.convertStringToYMD(modelSamplingTaskGetVo.getExpectedPrintingTime()));
            }
//            }
            updateDtoList.add(modelColourGroupModifyDto);
        }
        if (CollUtil.isNotEmpty(updateDtoList)) {
            productModelColourGroupClient.updateBatchById(updateDtoList);
        }
        return Boolean.TRUE;
    }


    /**
     * 初始化返回数据 我的代办pc端
     *
     * @param getVoList 获取vo列表
     * @return {@link List }<{@link ModelSamplingTaskProocessGetVo }>
     * @author lifuhao
     * @date 2024/12/04 14:16:36
     */
    private void getModelSamplingTaskProocessGetVos(List<ModelSamplingTaskProocessGetVo> getVoList) {
        List<String> modelIdList = getVoList.stream().map(ModelSamplingTaskProocessGetVo::getModelId).toList();
        Map<String, ModelViewDto> modelViewDtoMap = getViewDtoMap(modelIdList);
        for (ModelSamplingTaskProocessGetVo f : getVoList) {
            if (modelViewDtoMap.containsKey(f.getModelId())) {
                ModelViewDto modelViewDto = modelViewDtoMap.get(f.getModelId());
                f.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                f.setBrandName(modelViewDto.getBrandName());
                f.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                f.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                f.setUrgentFlag(modelViewDto.getUrgentFlag() == null || !modelViewDto.getUrgentFlag() ? "否" : "是");
                f.setSexDictionaryDetailName(modelViewDto.getSexDictionaryDetailName());
                f.setUdClothingDictionaryDetailName(modelViewDto.getUdClothingDictionaryDetailName());
                f.setKnitWovenDictionaryDetailName(modelViewDto.getKnitWovenDictionaryDetailName());
                f.setBusinessPieceName(modelViewDto.getBusinessPieceName());
                f.setSeriesName(modelViewDto.getSeriesName());
                f.setTopicName(modelViewDto.getTopicName());
                f.setListDate(modelViewDto.getListDate());
                f.setCustomer(modelViewDto.getCustomer());
                f.setCustomerModelCode(modelViewDto.getCustomerModelCode());
                f.setDesigner(modelViewDto.getDesigner());
                f.setMerchandiserName(modelViewDto.getMerchandiserName());
                f.setDeliveryDate(modelViewDto.getDeliveryDate());
                f.setRemark(modelViewDto.getMemo());
                if ("版师".equals(f.getProcessName())) {
                    f.setBtnsStatus(1);
                } else {
                    f.setBtnsStatus(0);
                }
            }
        }
    }

    /**
     * 初始化查询条件
     *
     * @param queryModelSamplingTaskVo 查询模型采样任务vo
     * @return boolean
     * @author lifuhao
     * @date 2024/10/30 14:45:07
     */
    private boolean initQueryConditions(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        List<String> modelIdList = getModelIdList(queryModelSamplingTaskVo);
        if (modelIdList == null) {
            return true;
        }
        //跟单员
        if (CollUtil.isNotEmpty(queryModelSamplingTaskVo.getMerchandiserList())) {
            List<ModelViewDto> modelConfirms = productModelClient.queryList(ModelQueryDto.builder().merchandiserList(queryModelSamplingTaskVo.getMerchandiserList()).build());
            if (CollUtil.isEmpty(modelConfirms)) {
                return true;
            }
            modelIdList.addAll(modelConfirms.stream().map(ModelViewDto::getId).distinct().toList());
        }
        if (CollUtil.isNotEmpty(queryModelSamplingTaskVo.getSewingUserIdList())) {
            List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().assignEmployeesList(queryModelSamplingTaskVo.getSewingUserIdList()).build());
            if (CollUtil.isEmpty(modelBarcodes)) {
                return true;
            }
            modelIdList.addAll(modelBarcodes.stream().map(ModelBarcode::getModelId).distinct().toList());
        }

        if (initQueryTime(queryModelSamplingTaskVo, modelIdList)) {
            return true;
        }

        queryModelSamplingTaskVo.setModelIdList(modelIdList.stream().distinct().toList());
        return false;
    }

    private List<String> getModelIdList(ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        List<String> modelIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(queryModelSamplingTaskVo.getBrandIdList())
                || CollUtil.isNotEmpty(queryModelSamplingTaskVo.getQuarterDictionaryDetailCodeList())
                || CollUtil.isNotEmpty(queryModelSamplingTaskVo.getStageDictionaryDetailCodeList())
                || StrUtil.isNotBlank(queryModelSamplingTaskVo.getLikeModelCode())
                || CollUtil.isNotEmpty(queryModelSamplingTaskVo.getPatternMakerList())
                || CollUtil.isNotEmpty(queryModelSamplingTaskVo.getDeliveryDateList())
                || queryModelSamplingTaskVo.getUrgentFlag() != null
                || queryModelSamplingTaskVo.getReproduceFlag() != null) {

            ModelQueryDto modelQueryDto = ModelQueryDto.builder()
                    .likeModelCode(queryModelSamplingTaskVo.getLikeModelCode())
                    .brandIdList(queryModelSamplingTaskVo.getBrandIdList())
                    .quarterDictionaryDetailCodeList(queryModelSamplingTaskVo.getQuarterDictionaryDetailCodeList())
                    .stageDictionaryDetailCodeList(queryModelSamplingTaskVo.getStageDictionaryDetailCodeList())
                    .patternMakerList(queryModelSamplingTaskVo.getPatternMakerList())
                    .reproduceFlag(queryModelSamplingTaskVo.getReproduceFlag())
                    .urgentFlag(queryModelSamplingTaskVo.getUrgentFlag())
                    .build();

            if (CollUtil.isNotEmpty(queryModelSamplingTaskVo.getDeliveryDateList())) {
                LocalDate startDeliveryDate = LocalDate.parse(queryModelSamplingTaskVo.getDeliveryDateList().get(0));
                LocalDate endDeliveryDate = LocalDate.parse(queryModelSamplingTaskVo.getDeliveryDateList().get(1));
                modelQueryDto.setStartDeliveryDate(startDeliveryDate);
                modelQueryDto.setEndDeliveryDate(endDeliveryDate);
            }
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(modelQueryDto);
            if (CollUtil.isEmpty(modelViewDtos)) {
                return null;
            }
            modelIdList.addAll(modelViewDtos.stream().map(ModelViewDto::getId).distinct().toList());
        }
        return modelIdList;
    }

    /**
     * 初始化查询时间
     *
     * @param queryModelSamplingTaskVo 查询模型采样任务vo
     * @param modelIdList              模型id列表
     * @return boolean
     */
    private boolean initQueryTime(ModelSamplingTaskQueryVo queryModelSamplingTaskVo, List<String> modelIdList) {
        if (CollUtil.isNotEmpty(queryModelSamplingTaskVo.getReleaseTimeList())) {
            List<String> releaseTimeList = queryModelSamplingTaskVo.getReleaseTimeList();
            ModelColourGroupQueryDto groupQueryDto = ModelColourGroupQueryDto.builder().startReleaseTime(LocalDate.parse(releaseTimeList.get(0))).
                    endReleaseTime(LocalDate.parse(releaseTimeList.get(1))).build();
            List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(groupQueryDto);
            if (CollUtil.isEmpty(modelColourGroupViewDtos)) {
                return true;
            }
            modelIdList.addAll(modelColourGroupViewDtos.stream().map(ModelColourGroupViewDto::getModelId).distinct().toList());
        }


        if (CollUtil.isNotEmpty(queryModelSamplingTaskVo.getCropTimeList())) {
            // 查询裁剪时间
            List<String> cropTimeList = queryModelSamplingTaskVo.getCropTimeList();
            // 开始裁剪日期
            LocalDateTime starTDateTime = Convert.toLocalDateTime(cropTimeList.get(0));
            // 结束裁剪日期
            LocalDateTime endDateTime = Convert.toLocalDateTime(cropTimeList.get(1));

            List<NodeOperationRecord> nodeOperationRecordList = nodeOperationRecordBiz.queryList(NodeOperationRecordQueryDto.builder()
                    .startCompletionTime(starTDateTime).endCompletionTime(endDateTime).taskProcessName("裁剪").build());
            if (CollUtil.isEmpty(nodeOperationRecordList)) {
                return true;
            }
            queryModelSamplingTaskVo.setIdList(nodeOperationRecordList.stream().map(NodeOperationRecord::getSampleingTaskId).distinct().toList());
        }
        return false;
    }

    /**
     * 初始化打样任务色组数据
     *
     * @param getVoList 获取vo列表
     * @author lifuhao
     * @date 2024/10/30 14:20:22
     */
    private void initSamplingColorData(List<ModelSamplingTaskGetVo> getVoList) {
        // 数据封装
        initListResult(getVoList);

        // 获取配置节点操作记录
        Map<String, List<NodeOperationRecord>> nodeOperationRecordMap = new HashMap<>();
        List<String> samplingTaskIdList = getVoList.stream().map(ModelSamplingTaskGetVo::getId).distinct().toList();
        List<NodeOperationRecord> nodeOperationRecords = nodeOperationRecordBiz.queryList(NodeOperationRecordQueryDto.builder().sampleingTaskIdList(samplingTaskIdList).build());
        if (CollUtil.isNotEmpty(nodeOperationRecords)) {
            nodeOperationRecordMap = nodeOperationRecords.stream().collect(Collectors.groupingBy(NodeOperationRecord::getSampleingTaskId));
        }

        // 打样任务id集合
        List<String> sampleingTaskIdList = getVoList.stream().map(ModelSamplingTaskGetVo::getId).distinct().toList();
        // 款式主键列表
        List<String> modelIdList = getVoList.stream().map(ModelSamplingTaskGetVo::getModelId).distinct().toList();

        // 获取所有的条码信息 并按照色组分组
        Map<String, List<ModelBarcode>> modelBarcodeMap = getModelBarcodeMap(sampleingTaskIdList);

        //打样任务完成数量统计 按照条码分组
        Map<String, Integer> reportModelIdAndNumMap = getReportModelIdAndNumMap(sampleingTaskIdList);

        //缝制领料人员
        HashMap<String, String> taskIdAndPersonNameMap = getPersonNameMap(sampleingTaskIdList);

        // 查询款式确认时间
//        Map<String, LocalDateTime> modelIdAndConfirmTimeMap = getModelIdAndConfirmTimeMap(modelIdList);

        // 任务节点查询
        Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProocessMap = getModelSamplingTaskProocessMap(sampleingTaskIdList);
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // 数据封装
        for (ModelSamplingTaskGetVo modelSamplingTaskGetVo : getVoList) {
            // 获取当前打样任务 当前色组的条码信息 并获取报工数据
            Integer completeNum = getCompleteNum(modelSamplingTaskGetVo, modelBarcodeMap, reportModelIdAndNumMap);
            modelSamplingTaskGetVo.setCompleteNum(completeNum);

//            modelSamplingTaskGetVo.setMerchandiserFinishTime(modelIdAndConfirmTimeMap.getOrDefault(modelSamplingTaskGetVo.getModelId(), null));

            // 任务节点预计时间 完成时间
            initFinishDate(modelSamplingTaskGetVo, modelSamplingTaskProocessMap, dateTimeFormatter, dateFormatter, taskIdAndPersonNameMap, nodeOperationRecordMap);

            //获取当前色组 当前打样任务的款条码信息 获取最后一次报工时间 赋值到缝制完成时间
            planFinishTime(modelSamplingTaskGetVo, modelBarcodeMap, dateTimeFormatter);

            // 没有实际用处 前端需要
            modelSamplingTaskGetVo.setUniqueId(IdUtil.getSnowflakeNextIdStr());

            // 缝制预警
            sewingWarning(modelSamplingTaskGetVo);
        }
    }

    /**
     * 获取款式确认时间
     *
     * @param modelIdList 款式id列表
     * @return {@link Map }<{@link String }, {@link LocalDateTime }>
     */
    private Map<String, LocalDateTime> getModelIdAndConfirmTimeMap(List<String> modelIdList) {
        List<ModelConfirm> modelConfirms = modelConfirmBiz.queryList(
                ModelConfirmQueryDto.builder().modelIdList(modelIdList).confirmType(1).build());

        if (CollUtil.isEmpty(modelConfirms)) {
            return new HashMap<>();
        }

        return modelConfirms.stream()
                .collect(Collectors.groupingBy(ModelConfirm::getModelId, Collectors.collectingAndThen(
                        Collectors.minBy(Comparator.comparing(ModelConfirm::getCreateTime)),
                        opt -> opt.map(ModelConfirm::getCreateTime).orElse(null)))).entrySet().stream()
                .filter(entry -> entry.getValue() != null).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    /**
     * 缝制预警
     *
     * @param modelSamplingTaskGetVo
     */
    private static void sewingWarning(ModelSamplingTaskGetVo modelSamplingTaskGetVo) {
        //告警：颜色黄色：当前时间-交期时间<3，并且状态是未完成
        //预期：颜色蓝色：当前时间-交期时间>=3，并且状态是未完成
        //完成：颜色绿色：状态是已完成就是绿色
        //正常：颜色白色：其他
        if (!SamplingTaskStatus.COMPLETE.getCode().equals(modelSamplingTaskGetVo.getSamplingStatus())) {
            // 当前时间-交期时间<3
            if (modelSamplingTaskGetVo.getDeliveryTime() != null) {
                long daysDifference = ChronoUnit.DAYS.between(LocalDate.now(), modelSamplingTaskGetVo.getDeliveryTime());
                if (daysDifference < 3) {
                    modelSamplingTaskGetVo.setSewingWarning("告警");
                } else if (daysDifference >= 3) {
                    modelSamplingTaskGetVo.setSewingWarning("预期");
                }
            }
        } else if (SamplingTaskStatus.COMPLETE.getCode().equals(modelSamplingTaskGetVo.getSamplingStatus())) {
            modelSamplingTaskGetVo.setSewingWarning("完成");
        } else {
            modelSamplingTaskGetVo.setSewingWarning("正常");
        }
    }

    private void planFinishTime(ModelSamplingTaskGetVo modelSamplingTaskGetVo, Map<String, List<ModelBarcode>> modelBarcodeMap, DateTimeFormatter dateTimeFormatter) {
        if (modelBarcodeMap.containsKey(modelSamplingTaskGetVo.getId() + "-" + modelSamplingTaskGetVo.getColorName())) {
            List<ModelBarcode> modelBarcodes = modelBarcodeMap.get(modelSamplingTaskGetVo.getId() + "-" + modelSamplingTaskGetVo.getColorName());
            List<String> modelBarcodesIdList = modelBarcodes.stream().map(ModelBarcode::getId).toList();
            if (CollUtil.isNotEmpty(modelBarcodesIdList)) {
                // 获取款尺码的报工数据
                List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().modelBarcodeIdList(modelBarcodesIdList).build());
                if (CollUtil.isNotEmpty(seamingReports)) {
                    List<SeamingReport> seamingReportList = seamingReports.stream().sorted(Comparator.comparing(SeamingReport::getCreateTime).reversed()).toList();
                    modelSamplingTaskGetVo.setSewTime(dateTimeFormatter.format(seamingReportList.get(0).getUpdateTime()));
                }
            }
        }
    }

    private HashMap<String, String> getPersonNameMap(List<String> sampleingTaskIdList) {

        // 查询所有款条码信息数据
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).build());
        HashMap<String, String> taskIdAndPersonNameMap = new HashMap<>();

        // 查询所有用户信息数据
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().build());
        Map<String, String> accountUserViewDtoMap = CollUtil.isNotEmpty(accountUserViewDtos)
                ? accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName))
                : Collections.emptyMap();

        if (CollUtil.isNotEmpty(modelBarcodes)) {
            // 按打样任务id分组
            Map<String, List<ModelBarcode>> modelBarcodeMap = modelBarcodes.stream()
                    .collect(Collectors.groupingBy(ModelBarcode::getSampleingTaskId));

            modelBarcodeMap.forEach((key, value) -> {
                // 获取所有款式条码下的分配人员 并去重  assignEmployees 保存格式为：1,2,3
                Set<String> assignEmployeesSet = value.stream()
                        .map(ModelBarcode::getAssignEmployees)
                        .flatMap(assignEmployee -> StrUtil.isNotBlank(assignEmployee)
                                ? Arrays.stream(assignEmployee.split(","))
                                : Stream.empty())
                        .collect(Collectors.toSet());

                // 转换成人员名称并封装成map key:打样任务id value:人员名称集合 格式为：1,2,3
                if (CollUtil.isNotEmpty(assignEmployeesSet)) {
                    String employeeNames = assignEmployeesSet.stream()
                            .filter(accountUserViewDtoMap::containsKey)
                            .map(accountUserViewDtoMap::get)
                            .collect(Collectors.joining(","));
                    taskIdAndPersonNameMap.put(key, employeeNames);
                }
            });
        }
        return taskIdAndPersonNameMap;

        // 查询所有任务分配信息数据
//        HashMap<String, String> taskIdAndPersonNameMap = new HashMap<>();
//        List<ModelSamplingTaskAllocation> modelSamplingTaskAllocations = modelSamplingTaskAllocationBiz.queryList(ModelSamplingTaskAllocationQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).build());
//        if (CollUtil.isNotEmpty(modelSamplingTaskAllocations)){
//            List<String> workTemIdLsit = modelSamplingTaskAllocations.stream().map(ModelSamplingTaskAllocation::getWorkTeamId).distinct().toList();
//            List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().workTeamIdList(workTemIdLsit).build());
//
//            Map<String, List<String>> teamIdGroup = new HashMap<>();
//            if (CollUtil.isNotEmpty(teamPersonList)){
//                Map<String, List<String>> map = teamPersonList.stream().collect(Collectors.groupingBy(WorkTeamPerson::getWorkTeamId, Collectors.mapping(WorkTeamPerson::getPersonName, Collectors.toList())));
//                teamIdGroup.putAll(map);
//            }
//            Map<String, List<String>> taskIdGroup = modelSamplingTaskAllocations.stream().collect(Collectors.groupingBy(ModelSamplingTaskAllocation::getSampleingTaskId, Collectors.mapping(ModelSamplingTaskAllocation::getWorkTeamId, Collectors.toList())));
//
//            taskIdGroup.forEach((key, teamIdList) -> {
//                List<String> personNameJoin = teamIdList.stream().map(teamId -> {
//                    List<String> personNameList = teamIdGroup.get(teamId);
//                    if (personNameList == null) {
//                        return "";
//                    }
//                    return String.join(",", personNameList);
//                }).toList();
//                taskIdAndPersonNameMap.put(key, personNameJoin.stream().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
//            });
//        }
//        return taskIdAndPersonNameMap;
    }

    /**
     * 初始完成日期
     *
     * @param modelSamplingTaskGetVo       模型采样任务获取vo
     * @param modelSamplingTaskProocessMap 模型采样任务流程图
     * @param dateTimeFormatter            日期时间格式化器
     * @param dateFormatter                日期格式化程序
     */
    private void initFinishDate(ModelSamplingTaskGetVo modelSamplingTaskGetVo, Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProocessMap, DateTimeFormatter dateTimeFormatter,
                                DateTimeFormatter dateFormatter, HashMap<String, String> taskIdAndPersonNameMap, Map<String, List<NodeOperationRecord>> nodeOperationRecordMap) {
        if (modelSamplingTaskProocessMap.containsKey(modelSamplingTaskGetVo.getId())) {
            // 获取配置节点操作记录
            Map<String, List<NodeOperationRecord>> operationRecordMap = getOperationRecordMap(modelSamplingTaskGetVo, nodeOperationRecordMap);

            List<ModelSamplingTaskProocess> modelSamplingTaskProocesses = modelSamplingTaskProocessMap.get(modelSamplingTaskGetVo.getId());
            for (ModelSamplingTaskProocess modelSamplingTaskProocess : modelSamplingTaskProocesses) {
                String actualFinishTime = modelSamplingTaskProocess.getActualFinishTime() == null ? "" : dateTimeFormatter.format(modelSamplingTaskProocess.getActualFinishTime());
                String planFinishTime = modelSamplingTaskProocess.getPlanFinishDateTime() == null ? "" : dateFormatter.format(modelSamplingTaskProocess.getPlanFinishDateTime());
                String completionTime = operationRecordTime(modelSamplingTaskGetVo, dateTimeFormatter, modelSamplingTaskProocess, operationRecordMap);
                String time = StrUtil.isNotBlank(completionTime) ? completionTime : actualFinishTime;

                String processName = modelSamplingTaskProocess.getProcessName();
                acseSetValue(modelSamplingTaskGetVo, modelSamplingTaskProocess, processName, planFinishTime, actualFinishTime, time);
            }
        }

        //领料缝制分配人员
        modelSamplingTaskGetVo.setAllocationPersonName(taskIdAndPersonNameMap.get(modelSamplingTaskGetVo.getId()));
    }

    private static void acseSetValue(ModelSamplingTaskGetVo modelSamplingTaskGetVo, ModelSamplingTaskProocess modelSamplingTaskProocess,
                                     String processName, String planFinishTime, String actualFinishTime, String time) {
        switch (processName) {
            case "版师":
                modelSamplingTaskGetVo.setPatternMakerPlanFinishTime(planFinishTime);
                modelSamplingTaskGetVo.setPatternMakerTime(actualFinishTime);
                break;
            case "面料收货":
                modelSamplingTaskGetVo.setFabricTime(time);
                break;
            case "辅料收货":
                modelSamplingTaskGetVo.setAccessoriesTime(time);
                break;
            case "唛架":
                modelSamplingTaskGetVo.setMarkerTime(actualFinishTime);
                break;
            case "印绣花":
                modelSamplingTaskGetVo.setPrintingEmbroideryTime(modelSamplingTaskProocess.getOpenFlag() ? actualFinishTime : "禁用");
                break;
            case "裁剪":
                modelSamplingTaskGetVo.setCropTime(time);
                break;
            case "缝制":
                setSewPlanFinishTime(modelSamplingTaskGetVo, modelSamplingTaskProocess, planFinishTime, actualFinishTime);
                break;
            case "烫/膜/激光":
                modelSamplingTaskGetVo.setHotFilmLaserTime(modelSamplingTaskProocess.getOpenFlag() ? actualFinishTime : "禁用");
                break;
            case "开单":
                modelSamplingTaskGetVo.setMerchandiserFinishTime(time);
                break;
            default:
                // 其他情况可选
                break;
        }
    }

    private static void setSewPlanFinishTime(ModelSamplingTaskGetVo modelSamplingTaskGetVo,
                                             ModelSamplingTaskProocess modelSamplingTaskProocess,
                                             String planFinishTime, String actualFinishTime) {
        initSewConfig(modelSamplingTaskGetVo, modelSamplingTaskProocess, planFinishTime, actualFinishTime);
        if (modelSamplingTaskGetVo.getReleaseTime() != null) {
            modelSamplingTaskGetVo.setSewPlanFinishTime(planFinishTime);
        }
    }

    private static Map<String, List<NodeOperationRecord>> getOperationRecordMap(ModelSamplingTaskGetVo modelSamplingTaskGetVo, Map<String, List<NodeOperationRecord>> nodeOperationRecordMap) {
        Map<String, List<NodeOperationRecord>> operationRecordMap = new HashMap<>();
        if (nodeOperationRecordMap.containsKey(modelSamplingTaskGetVo.getId())) {
            List<NodeOperationRecord> nodeOperationRecords = nodeOperationRecordMap.get(modelSamplingTaskGetVo.getId());
            if (CollUtil.isNotEmpty(nodeOperationRecords)) {
                operationRecordMap = nodeOperationRecords.stream().filter(o -> StrUtil.isNotBlank(o.getTaskProocessId())).collect(Collectors.groupingBy(o -> o.getColorGroupName() + "-" + o.getTaskProocessId()));
            }
        }
        return operationRecordMap;
    }

    private static String operationRecordTime(ModelSamplingTaskGetVo modelSamplingTaskGetVo, DateTimeFormatter dateTimeFormatter, ModelSamplingTaskProocess modelSamplingTaskProocess, Map<String, List<NodeOperationRecord>> operationRecordMap) {
        if (operationRecordMap.containsKey(modelSamplingTaskGetVo.getColorName() + "-" + modelSamplingTaskProocess.getId())) {
            LocalDateTime completionTime = operationRecordMap.get(modelSamplingTaskGetVo.getColorName() + "-" + modelSamplingTaskProocess.getId()).get(0).getCompletionTime();
            return completionTime == null ? "" : dateTimeFormatter.format(completionTime);
        }
        return null;
    }

    /**
     * 初始化缝制
     *
     * @param modelSamplingTaskGetVo    模型采样任务获取vo
     * @param modelSamplingTaskProocess 模型采样任务过程
     * @param planFinishTime            计划完成时间
     * @param actualFinishTime          实际完成时间
     */
    private static void initSewConfig(ModelSamplingTaskGetVo modelSamplingTaskGetVo, ModelSamplingTaskProocess modelSamplingTaskProocess, String planFinishTime, String actualFinishTime) {
        //判断 状态非已完成 并且当前时间超过预计缝制预计完成时间标红显示
        if (modelSamplingTaskGetVo.getSamplingStatus() != 3 && StrUtil.isNotBlank(planFinishTime) &&
                modelSamplingTaskProocess.getPlanFinishDateTime().isBefore(LocalDate.now())) {
            JSONObject jsonObject = new JSONObject();
            JSONObject colorObject = new JSONObject();
            colorObject.put("color", "#fc4752");
            jsonObject.put("style", colorObject);
            modelSamplingTaskGetVo.setSewPlanFinishTime_cellConfig(jsonObject);
        }
        modelSamplingTaskGetVo.setSewTime(actualFinishTime);
    }

    /**
     * 获取完整num
     *
     * @param modelSamplingTaskGetVo 模型采样任务获取vo
     * @param modelBarcodeMap        模型条形码地图
     * @param reportModelIdAndNumMap 报表模型id和num映射
     * @return {@link Integer }
     */
    private Integer getCompleteNum(ModelSamplingTaskGetVo modelSamplingTaskGetVo, Map<String, List<ModelBarcode>> modelBarcodeMap, Map<String, Integer> reportModelIdAndNumMap) {
        Integer completeNum = 0;
        if (modelBarcodeMap.containsKey(modelSamplingTaskGetVo.getId() + "-" + modelSamplingTaskGetVo.getColorName())) {
            List<ModelBarcode> modelBarcodeList = modelBarcodeMap.get(modelSamplingTaskGetVo.getId() + "-" + modelSamplingTaskGetVo.getColorName());
            for (ModelBarcode modelBarcode : modelBarcodeList) {
                if (reportModelIdAndNumMap.containsKey(modelBarcode.getId())) {
                    completeNum += reportModelIdAndNumMap.get(modelBarcode.getId());
                }
            }
        }
        return completeNum;
    }

    /**
     * 获取模型采样任务流程图
     *
     * @param sampleingTaskIdList 采样任务id列表
     * @return {@link Map }<{@link String }, {@link List }<{@link ModelSamplingTaskProocess }>>
     */
    private Map<String, List<ModelSamplingTaskProocess>> getModelSamplingTaskProocessMap(List<String> sampleingTaskIdList) {
        Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProocessMap = new HashMap<>();
        ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).build();
//        proocessQueryDto.setOpenFlag(Boolean.TRUE);
        proocessQueryDto.setSortColumn("+sortNum");
        List<ModelSamplingTaskProocess> samplingTaskProocessList = modelSamplingTaskProocessBiz.queryList(proocessQueryDto);
        if (CollUtil.isNotEmpty(samplingTaskProocessList)) {
            modelSamplingTaskProocessMap = samplingTaskProocessList.stream().collect(Collectors.groupingBy(ModelSamplingTaskProocess::getSampleingTaskId));
        }
        return modelSamplingTaskProocessMap;
    }

    /**
     * 获取报表模型id和num映射
     *
     * @param sampleingTaskIdList 采样任务id列表
     * @return {@link Map }<{@link String }, {@link Integer }>
     */
    private Map<String, Integer> getReportModelIdAndNumMap(List<String> sampleingTaskIdList) {
        Map<String, Integer> reportModelIdAndNumMap = new HashMap<>();
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().reportStatus(SeamingReportStatus.ADOPT.getCode()).sampleingTaskIdList(sampleingTaskIdList).build());
        if (CollUtil.isNotEmpty(seamingReports)) {
            reportModelIdAndNumMap = seamingReports.stream().collect(Collectors.groupingBy(SeamingReport::getModelBarcodeId, Collectors.summingInt(SeamingReport::getAuditQuantity)));
        }
        return reportModelIdAndNumMap;
    }

    /**
     * 获取模型条形码地图
     *
     * @param sampleingTaskIdList 采样任务id列表
     * @return {@link Map }<{@link String }, {@link List }<{@link ModelBarcode }>>
     */
    private Map<String, List<ModelBarcode>> getModelBarcodeMap(List<String> sampleingTaskIdList) {
        Map<String, List<ModelBarcode>> modelBarcodeMap = new HashMap<>();
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).build());
        if (CollUtil.isNotEmpty(modelBarcodes)) {
            modelBarcodeMap = modelBarcodes.stream().collect(Collectors.groupingBy(b -> b.getSampleingTaskId() + "-" + b.getColorName(), Collectors.toList()));
        }
        return modelBarcodeMap;
    }

    /**
     * 初始化返回列表数据
     *
     * @param getVoList
     */
    private void initListResult(List<ModelSamplingTaskGetVo> getVoList) {
        List<String> modelIdList = getVoList.stream().map(ModelSamplingTaskGetVo::getModelId).toList();
        Map<String, ModelViewDto> modelViewDtoMap = getViewDtoMap(modelIdList);
        Map<String, ModelColourGroupViewDto> modelColourGroupViewDtoMap = getModelColourGroupViewDtoMap(getVoList);

        // 查询款式信息
        Map<String, Long> modelColourGroupCountMap = getModelColourGroupCountMap(modelIdList);


        //获取任务的节点并查询出来
        List<String> processNodeList = getVoList.stream()
                .filter(s -> StrUtil.isNotBlank(s.getCurrentProcessNode()))
                .flatMap(modelSamplingTaskGetVo -> Arrays.stream(modelSamplingTaskGetVo.getCurrentProcessNode().split(",")))
                .filter(StrUtil::isNotBlank)
                .distinct()
                .collect(Collectors.toList());

        //任务id
        List<String> taskIdList = getVoList.stream().map(ModelSamplingTaskGetVo::getId).toList();
        Map<String, ModelSamplingTaskProocess> samplingTaskProocessMap = getSamplingTaskProocessMap(taskIdList, processNodeList);


        //SKU数量
        //打样任务计划数量总数统计
        Map<String, Integer> modelIdAndNumMap = new HashMap<>();
        Map<String, Integer> sampleingTaskIdAndNumMap = new HashMap<>();
//        Map<String, Long> skunumByModelIdMap = new HashMap<>();
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelIdList(modelIdList).sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)) {
            modelIdAndNumMap = modelDetailSizes.stream().filter(f -> ObjUtil.isNotNull(f.getSampleingTaskId()) && ObjUtil.isNotNull(f.getQuantity()))
                    .collect(Collectors.groupingBy(s -> s.getSampleingTaskId() + "-" + s.getColorGroupId(), Collectors.summingInt(ModelDetailSize::getQuantity)));
            sampleingTaskIdAndNumMap = modelDetailSizes.stream().filter(f -> ObjUtil.isNotNull(f.getSampleingTaskId()) && ObjUtil.isNotNull(f.getQuantity()))
                    .collect(Collectors.groupingBy(ModelDetailSize::getSampleingTaskId, Collectors.summingInt(ModelDetailSize::getQuantity)));
            //统计款式细码表分组下面尺码的个数
//            skunumByModelIdMap = modelDetailSizes.stream().collect(Collectors.groupingBy(ModelDetailSize::getSampleingTaskId, Collectors.counting()));
        }

        //打样任务完成数量统计
        Map<String, Integer> reportModelIdAndNumMap = getModelIdAndNumMap(modelIdList);

        Map<String, Integer> finalModelIdAndNumMap = modelIdAndNumMap;
        //        Map<String, Long> finalSkunumByModelIdMap = skunumByModelIdMap;
//        Map<String, List<ModelConfirm>> finalModelConfirmMap = modelConfirmMap;
        Map<String, Integer> finalSampleingTaskIdAndNumMap = sampleingTaskIdAndNumMap;
        getVoList.forEach(f -> {
            ModelViewDto modelViewDto = modelViewDtoMap.get(f.getModelId());
            if (ObjectUtil.isNotEmpty(modelViewDto)) {
                handleModelData(f, modelViewDto);
            }
            if (modelColourGroupViewDtoMap.containsKey(f.getColorGroupId())) {
                ModelColourGroupViewDto m = modelColourGroupViewDtoMap.get(f.getColorGroupId());
                f.setRemark(m.getRemark());
                f.setFabricPlanFinishTime(m.getFabricPlanFinishTime() == null ? "" : m.getFabricPlanFinishTime().toString());
                f.setAccessoriesPlanFinishTime(m.getAccessoriesPlanFinishTime() == null ? "" : m.getAccessoriesPlanFinishTime().toString());
                f.setExpectedPrintingTime(m.getExpectedPrintingTime() == null ? "" : m.getExpectedPrintingTime().toString());
                f.setFabricRemarks(m.getFabricRemarks());
                f.setAuxiliaryMaterialRemarks(m.getAuxiliaryMaterialRemarks());
                f.setReleaseTime(m.getReleaseTime());
            }

            //状态名称
            f.setSamplingStatusName(SamplingTaskStatus.getNameByCode(f.getSamplingStatus()));

            //获取任务节点并且查找任务节点的映射关系
            if (StrUtil.isNotBlank(f.getCurrentProcessNode())) {
                String[] split = f.getCurrentProcessNode().split(",");
                // 流程节点并行的默认取第一个 来展示到页面
                ModelSamplingTaskProocess samplingTaskProocess = samplingTaskProocessMap.get(f.getId() + "_" + split[0]);
                if (ObjectUtil.isNotEmpty(samplingTaskProocess)) {
                    f.setCurrentProcessNodeName(samplingTaskProocess.getProcessName());
                }
            }
            f.setCurrentProcessNodeNameColor(NodeNameColorEnum.getCodeByName(f.getCurrentProcessNodeName()));
            //查询齐套名称转换
            f.setKittingStatusName(f.getKittingStatus() ? "已齐套" : "待齐套");
            //todo  裁剪结束时间、齐套结束时间
            //sku数
            f.setSkuNum(modelColourGroupCountMap.getOrDefault(f.getModelId(), 0L).intValue());
            if (StrUtil.isNotBlank(f.getColorGroupId())) {
                //打样任务样衣总数
                f.setTotalNum(finalModelIdAndNumMap.getOrDefault(f.getId() + "-" + f.getColorGroupId(), 0));
            } else {
                f.setTotalNum(finalSampleingTaskIdAndNumMap.getOrDefault(f.getId(), 0));
            }
            //完成数量
            f.setCompleteNum(reportModelIdAndNumMap.getOrDefault(f.getId(), 0));

        });
    }

    private static void handleModelData(ModelSamplingTaskGetVo f, ModelViewDto modelViewDto) {
        f.setImgUrlList(modelViewDto.getImgUrlList());
        f.setStyleClassifyName(modelViewDto.getStyleClassifyName());
        f.setBrandName(modelViewDto.getBrandName());
        f.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
        f.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
        f.setUrgentFlag(modelViewDto.getUrgentFlag());
        f.setUrgentFlagName(modelViewDto.getUrgentFlag() == null || !modelViewDto.getUrgentFlag() ? "否" : "是");
        f.setMerchandiserName(modelViewDto.getMerchandiserName());
        f.setPatternMakerName(modelViewDto.getPatternMakerName());
        f.setSeriesName(modelViewDto.getSeriesName());
        f.setBusinessPieceName(modelViewDto.getBusinessPieceName());
        f.setUdClothingDictionaryDetailName(modelViewDto.getUdClothingDictionaryDetailName());
        f.setKnitWovenDictionaryDetailName(modelViewDto.getKnitWovenDictionaryDetailName());
        f.setTopicName(modelViewDto.getTopicName());
        f.setModelModelViewDtoList(List.of(modelViewDto));
        f.setChaseOrderName(f.getChaseOrder() != null && f.getChaseOrder() ? "是" : "否");
        f.setFabricStatusName(f.getFabricStatus() != null && f.getFabricStatus() == 1 ? "已齐套" : "待齐套");
        f.setFabricStatusName_color(f.getFabricStatus() != null && f.getFabricStatus() == 1 ? "#108ee9" : "#87d068");
        f.setAccessoriesStatusName(f.getAccessoriesStatus() != null && f.getAccessoriesStatus() == 1 ? "已齐套" : "待齐套");
        f.setAccessoriesStatusName_color(f.getAccessoriesStatus() != null && f.getAccessoriesStatus() == 1 ? "#108ee9" : "#87d068");
        f.setModelCodeStage(f.getModelCode() + "(" + f.getStageDictionaryDetailName() + ")");
        f.setReproduceFlagName(Optional.ofNullable(f.getRepeatType()).orElse(false) ? "是" : "否");
        f.setSexDictionaryDetailName(modelViewDto.getSexDictionaryDetailName());

        //交期(没有就取款式，有就使用自身的交期)
        if (f.getDeliveryTime() == null) {
            f.setDeliveryTime(modelViewDto.getDeliveryDate());
        }
    }

    private Map<String, Integer> getModelIdAndNumMap(List<String> modelIdList) {
        Map<String, Integer> reportModelIdAndNumMap = new HashMap<>();
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().reportStatus(SeamingReportStatus.ADOPT.getCode()).modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(seamingReports)) {
            reportModelIdAndNumMap = seamingReports.stream().filter(f -> ObjUtil.isNotNull(f.getSampleingTaskId()) && ObjUtil.isNotNull(f.getAuditQuantity())).collect(Collectors.groupingBy(SeamingReport::getSampleingTaskId, Collectors.summingInt(SeamingReport::getAuditQuantity)));
        }
        return reportModelIdAndNumMap;
    }

    private Map<String, ModelSamplingTaskProocess> getSamplingTaskProocessMap(List<String> taskIdList, List<String> processNodeList) {
        List<ModelSamplingTaskProocess> samplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(taskIdList).dataProcessConfigIdList(processNodeList).build());
        //判断流程是否为空
        Map<String, ModelSamplingTaskProocess> samplingTaskProocessMap = new HashMap<>();
        if (CollUtil.isNotEmpty(samplingTaskProocesses)) {
            samplingTaskProocessMap = samplingTaskProocesses.stream().collect(Collectors.toMap(m -> m.getSampleingTaskId() + "_" + m.getDataProcessConfigId(), Function.identity(), (k1, k2) -> k1));
        }
        return samplingTaskProocessMap;
    }

    private Map<String, Long> getModelColourGroupCountMap(List<String> modelIdList) {
        Map<String, Long> modelColourGroupCountMap = new HashMap<>();
        List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(colourGroupViewDtos)) {
            modelColourGroupCountMap = colourGroupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId, Collectors.counting()));
        }
        return modelColourGroupCountMap;
    }

    private Map<String, ModelViewDto> getViewDtoMap(List<String> modelIdList) {
        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());

        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            modelViewDtoMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }
        return modelViewDtoMap;
    }

    private Map<String, ModelColourGroupViewDto> getModelColourGroupViewDtoMap(List<ModelSamplingTaskGetVo> getVoList) {
        Map<String, ModelColourGroupViewDto> modelColourGroupViewDtoMap = new HashMap<>();
        List<String> colorCroupIdList = getVoList.stream().map(ModelSamplingTaskGetVo::getColorGroupId).distinct().toList();
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().idList(colorCroupIdList).build());
        if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
            modelColourGroupViewDtoMap = modelColourGroupViewDtos.stream().collect(Collectors.toMap(ModelColourGroupViewDto::getId, Function.identity()));
        }
        return modelColourGroupViewDtoMap;
    }


    /**
     * 计算时间
     *
     * @param planBeginTime
     * @param planBeginType
     * @param taskAddDto
     * @return
     */
    private static LocalDate getLocalDate(Integer planBeginTime, Integer planBeginType, ModelSamplingTaskAddDto taskAddDto) {

        LocalDate dateTime = null;
        //设置计划开始时间
        if (planBeginTime != null && taskAddDto != null) {
            //更新计划开始时间
            if (PlanRemindTypeEnum.CREATE_ORDRE_AFTER.getCode().equals(planBeginType)) {
                //创建订单后
                LocalDateTime localDateTime = LocalDateTime.now().plusDays(planBeginTime);
                dateTime = localDateTime.toLocalDate();
            } else if (PlanRemindTypeEnum.PROCESS_DEVELOP_AFTER.getCode().equals(planBeginType)) {
                //流程开发后(订单确认当前时间)
                dateTime = LocalDate.now().plusDays(planBeginTime);
            } else if (PlanRemindTypeEnum.DELIVERY_TIME_BEFORE.getCode().equals(planBeginType)) {
                //交期提前
                if (taskAddDto.getDeliveryTime() != null) {
                    dateTime = taskAddDto.getDeliveryTime().minusDays(planBeginTime);
                }
            }
        }
        return dateTime;
    }

    @Override
    public RestResult<List<JSONObject>> sewingReportPage(ModelSamplingTaskQueryDto queryModelSamplingTaskDto) {
        // 1. 根据员工ID在SeamingReport中查询相关记录
        SeamingReportQueryDto seamingReportQueryDto = SeamingReportQueryDto.builder()
                .reportStatus(SeamingReportStatus.ADOPT.getCode())
                .build();

        //报工查询时间
        if (CollUtil.isNotEmpty(queryModelSamplingTaskDto.getSeamingReportDateList())) {
            String queryStartCreateTime = queryModelSamplingTaskDto.getSeamingReportDateList().get(0) + " 00:00:00";
            String queryEndCreateTime = queryModelSamplingTaskDto.getSeamingReportDateList().get(1) + " 23:59:59";
            seamingReportQueryDto.setStartCreateTime(DateUtil.parse(queryStartCreateTime).toLocalDateTime());
            seamingReportQueryDto.setEndCreateTime(DateUtil.parse(queryEndCreateTime).toLocalDateTime());
        }

        List<AccountUserViewDto> accountUserViewDtos = userClient.queryList(AccountUserQueryDto.builder().workNo((queryModelSamplingTaskDto.getSewingUserId())).build());
        AccountUserViewDto userViewDto = accountUserViewDtos.get(0);
        if (queryModelSamplingTaskDto.getSewingUserId() != null) {
            seamingReportQueryDto.setReportPersonId(userViewDto.getId());
        }

        List<SeamingReport> seamingReports = seamingReportBiz.queryList(seamingReportQueryDto);
        if (seamingReports.isEmpty()) {
            return RestResult.success(new ArrayList<>(), PageMapper.INSTANCE.mapping(new PageInfo<>()));
        }

        // 2. 获取所有相关的sampleingTaskId列表
        List<String> sampleingTaskIdList = seamingReports.stream()
                .map(SeamingReport::getSampleingTaskId)
                .collect(Collectors.toList());

        // 3. 根据sampleingTaskId列表在ModelSamplingTask中查询相关记录
        ModelSamplingTaskQueryDto taskQueryDto = ModelSamplingTaskQueryDto.builder()
                .index(queryModelSamplingTaskDto.getIndex())
                .size(queryModelSamplingTaskDto.getSize())
                .idList(sampleingTaskIdList)
                .brandIdList(queryModelSamplingTaskDto.getBrandIdList())
                .quarterDictionaryDetailCodeList(queryModelSamplingTaskDto.getQuarterDictionaryDetailCodeList())
                .stageDictionaryDetailCodeList(queryModelSamplingTaskDto.getStageDictionaryDetailCodeList())
                .modelCode(queryModelSamplingTaskDto.getModelCode())
                .build();

        PageInfo<ModelSamplingTaskViewDto> pageInfo = modelSamplingTaskBiz.queryModelSamplingTaskPage(taskQueryDto);
        if (pageInfo == null || pageInfo.getList() == null || pageInfo.getList().isEmpty()) {
            return RestResult.success(new ArrayList<>(), PageMapper.INSTANCE.mapping(pageInfo));
        }

        // 4. 结果转换为 ModelSamplingTaskGetVo 列表
        List<ModelSamplingTaskGetVo> getVoList = ModelSamplingTaskMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

        // 5. 初始化结果列表数据
        List<JSONObject> jsonObjects = initModelSamplingTaskFields(getVoList);

        // 6. 封装分页信息
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(jsonObjects, page);
    }

    private List<JSONObject> initModelSamplingTaskFields(List<ModelSamplingTaskGetVo> getVoList) {
        List<JSONObject> resultList = new ArrayList<>();

        // 1、获取所有 SampleingTaskId 列表
        List<String> sampleingTaskIdList = getVoList.stream().map(ModelSamplingTaskGetVo::getId).collect(Collectors.toList());

        // 2、查询款式信息（如果需要）
        List<String> modelIdList = getVoList.stream().map(ModelSamplingTaskGetVo::getModelId).collect(Collectors.toList());
        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtoList.stream()
                .collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));

        // 3、查询打样任务计划数量总数统计
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(
                ModelDetailSizeQueryDto.builder().modelIdList(modelIdList).build());
        Map<String, Integer> modelIdAndNumMap = modelDetailSizes.stream()
                .filter(f -> ObjUtil.isNotNull(f.getSampleingTaskId()) && ObjUtil.isNotNull(f.getQuantity()))
                .collect(Collectors.groupingBy(ModelDetailSize::getSampleingTaskId, Collectors.summingInt(ModelDetailSize::getQuantity)));

//            // 4、查询打样任务完成数量统计
//            List<SeamingReport> seamingReports = seamingReportBiz.queryList(
//                    SeamingReportQueryDto.builder().reportStatus(SeamingReportStatus.ADOPT.getCode()).sampleingTaskIdList(sampleingTaskIdList).build());
//            Map<String, Integer> reportModelIdAndNumMap = seamingReports.stream()
//                    .filter(f -> ObjUtil.isNotNull(f.getSampleingTaskId()) && ObjUtil.isNotNull(f.getAuditQuantity()))
//                    .collect(Collectors.groupingBy(SeamingReport::getSampleingTaskId, Collectors.summingInt(SeamingReport::getAuditQuantity)));
//            Map<String, SeamingReport> seamingReportMap = seamingReports.stream()
//                    .collect(Collectors.toMap(SeamingReport::getSampleingTaskId, Function.identity(), (oldValue, newValue) -> newValue));

        // 5、查询缝制班组信息
        ModelSamplingTaskAllocationQueryDto taskAllocationQueryDto = ModelSamplingTaskAllocationQueryDto
                .builder()
                .processCode(DataProcessConfigType.SEWING.getCode())
                .sampleingTaskIdList(sampleingTaskIdList) // 这里使用 sampleingTaskIdList
                .build();
        List<ModelSamplingTaskAllocation> taskAllocations = modelSamplingTaskAllocationBiz.queryList(taskAllocationQueryDto);
        // 3. 提取 SampleingTaskId 和 WorkTeamName 并构建映射
        Map<String, String> sampleingTaskIdToWorkTeamNameMap = taskAllocations.stream()
                .collect(Collectors.toMap(
                        ModelSamplingTaskAllocation::getSampleingTaskId, // Key: SampleingTaskId
                        ModelSamplingTaskAllocation::getWorkTeamName,     // Value: WorkTeamName
                        (oldValue, newValue) -> newValue)
                );

        // 6、查询打样任务流程信息
        List<ModelSamplingTaskProocess> taskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).processCode(DataProcessConfigType.SEWING.getCode()).build());
        Map<String, ModelSamplingTaskProocess> samplingTaskProocessMap = taskProocesses.stream()
                .collect(Collectors.toMap(ModelSamplingTaskProocess::getSampleingTaskId, Function.identity(), (oldValue, newValue) -> newValue));

        ModelSamplingTaskQualityMeasureQueryDto measureQueryDto = ModelSamplingTaskQualityMeasureQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).build();
        List<ModelSamplingTaskQualityMeasure> samplingTaskQualityMeasures = modelSamplingTaskQualityMeasureBiz.queryList(measureQueryDto);
        // 查询报工记录并按人分组
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(
                SeamingReportQueryDto.builder()
                        .reportStatus(SeamingReportStatus.ADOPT.getCode())
                        .sampleingTaskIdList(sampleingTaskIdList)
                        .build());

        // 报工数量
        Map<String, Integer> reportPerUserMap;
        reportPerUserMap = seamingReports.stream()
                .filter(f -> ObjUtil.isNotNull(f.getAuditQuantity()))
                .collect(Collectors.groupingBy(
                        f -> f.getSampleingTaskId() + "_" + f.getReportPersonId(),
                        Collectors.summingInt(SeamingReport::getAuditQuantity)));

        // 质检数量
        Map<String, Integer> qualityMeasurePerUserMap = new HashMap<>();
        if (CollUtil.isNotEmpty(samplingTaskQualityMeasures)) {
            qualityMeasurePerUserMap = samplingTaskQualityMeasures.stream()
                    .filter(e -> StrUtil.isNotBlank(e.getSampleingTaskId()) && StrUtil.isNotBlank(e.getSeamingReportPersonId()))
                    .collect(Collectors.groupingBy(
                            e -> e.getSampleingTaskId() + "_" + e.getSeamingReportPersonId(),
                            Collectors.summingInt(e -> 1)
                    ));
        }

        // 构建每个 task 下的所有员工记录
        for (ModelSamplingTaskGetVo task : getVoList) {
            String taskId = task.getId();

            // 获取该任务下的所有报工人 ID
            Set<String> personIds = seamingReports.stream()
                    .filter(r -> taskId.equals(r.getSampleingTaskId()))
                    .map(SeamingReport::getReportPersonId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toSet());

            if (personIds.isEmpty()) {
                // 如果没有报工人，也返回一条空记录
                JSONObject jsonObject = createJsonObject(task, null, seamingReports, modelViewDtoMap, modelIdAndNumMap, samplingTaskProocessMap, sampleingTaskIdToWorkTeamNameMap, reportPerUserMap, qualityMeasurePerUserMap);
                resultList.add(jsonObject);
            } else {
                for (String personId : personIds) {
                    JSONObject jsonObject = createJsonObject(task, personId, seamingReports, modelViewDtoMap, modelIdAndNumMap, samplingTaskProocessMap, sampleingTaskIdToWorkTeamNameMap, reportPerUserMap, qualityMeasurePerUserMap);
                    resultList.add(jsonObject);
                }
            }
        }

        return resultList;
    }

    private JSONObject createJsonObject(ModelSamplingTaskGetVo task,
                                        String personId,
                                        List<SeamingReport> seamingReports,
                                        Map<String, ModelViewDto> modelViewDtoMap,
                                        Map<String, Integer> modelIdAndNumMap,
                                        Map<String, ModelSamplingTaskProocess> processMap,
                                        Map<String, String> workTeamNameMap,
                                        Map<String, Integer> reportPerUserMap,
                                        Map<String, Integer> qualityMeasurePerUserMap) {

        JSONObject jsonObject = new JSONObject();
        String taskId = task.getId();

        // 款式信息
        ModelViewDto modelViewDto = modelViewDtoMap.get(task.getModelId());
        if (modelViewDto != null) {
            jsonObject.put("modelCode", modelViewDto.getModelCode());
            jsonObject.put("brandName", modelViewDto.getBrandName());
            jsonObject.put("styleClassifyName", modelViewDto.getStyleClassifyName());
            jsonObject.put("quarterDictionaryDetailName", modelViewDto.getQuarterDictionaryDetailName());
            jsonObject.put("stageDictionaryDetailName", modelViewDto.getStageDictionaryDetailName());
            jsonObject.put("deliveryTime", modelViewDto.getDeliveryDate());
        }

        // 总计划数量（不变）
        Integer totalNum = modelIdAndNumMap.get(taskId);
        jsonObject.put("totalNum", totalNum != null ? totalNum : 0);

        // 班组信息
        jsonObject.put("workTeamName", workTeamNameMap.get(taskId));

        // 打样任务流程信息
        ModelSamplingTaskProocess process = processMap.get(taskId);
        if (process != null) {
            jsonObject.put("actualStartTime", process.getActualStartTime());
            jsonObject.put("planFinishDateTime", process.getPlanFinishDateTime());
            jsonObject.put("memo", process.getMemo());
        }

        // 员工相关字段
        if (StrUtil.isNotBlank(personId)) {
            SeamingReport report = seamingReports.stream()
                    .filter(r -> taskId.equals(r.getSampleingTaskId()) && personId.equals(r.getReportPersonId()))
                    .findFirst()
                    .orElse(null);

            AccountUserViewDto user = userClient.getUserById(personId);
            jsonObject.put("employeeCode", user != null ? user.getWorkNo() : "");
            jsonObject.put("employeeName", report != null ? report.getReportPersonName() : "");
            // 修改后的代码，报工日期
            if (report != null && report.getCreateTime() != null) {
                // 将 LocalDateTime 转换为 LocalDate 并格式化为字符串
                String formattedDate = report.getCreateTime().toLocalDate().toString();
                jsonObject.put("employeeDate", formattedDate);
            }

            // 报工数量
            Integer reportCount = reportPerUserMap.getOrDefault(taskId + "_" + personId, 0);
            jsonObject.put("reportQuantity", reportCount);

            // 质检数量
            Integer qualityCount = qualityMeasurePerUserMap.getOrDefault(taskId + "_" + personId, 0);
            jsonObject.put("inspectionWorkHoursReport", qualityCount);
        } else {
            jsonObject.put("employeeCode", "");
            jsonObject.put("employeeName", "");
            jsonObject.put("reportQuantity", 0);
            jsonObject.put("inspectionWorkHoursReport", 0);
        }

        return jsonObject;
    }

    @Override
    public void sewingReportExport(ModelSamplingTaskQueryDto queryModelSamplingTaskDto, HttpServletResponse response) {
        RestResult<List<JSONObject>> result = sewingReportPage(queryModelSamplingTaskDto);
        List<JSONObject> body = result.getBody();

        if (CollUtil.isEmpty(body)) {
            throw new ServiceException("没有可导出的数据");
        }

        List<ModelSamplingTaskReportVo> voList = body.stream()
                .map(this::convertJsonToReportVo)
                .collect(Collectors.toList());

        ExcelUtil.exportExcel(voList, "打样任务报表", ModelSamplingTaskReportVo.class, response);
    }

    /**
     * 批量更新打样任务标志字段
     *
     * @param modifyDto 修改参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean taBatchUpdateSign(ModelSamplingTaskModifyDto modifyDto) {
        // 查询对应的打样任务主表
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz
                .queryList(ModelSamplingTaskQueryDto.builder().idList(modifyDto.getIdList()).build());
        if (CollUtil.isEmpty(modelSamplingTasks)) {
            throw new ServiceException("没有可更新的数据");
        }

        boolean urgentFlag = modifyDto.getUrgentSign();

        List<ModelSamplingTask> samplingTaskModifyDtoList = modelSamplingTasks
                .stream()
                .map(task -> {
                    if (urgentFlag && DevelopOrderStatus.NORMAL.getCode().equals(task.getDevelopOrderStatus())) {
                        task.setDevelopOrderStatus(DevelopOrderStatus.URGENT_ORDER.getCode());
                    } else if (!urgentFlag && DevelopOrderStatus.URGENT_ORDER.getCode().equals(task.getDevelopOrderStatus())) {
                        task.setDevelopOrderStatus(DevelopOrderStatus.NORMAL.getCode());
                    }
                    return ModelSamplingTask
                            .builder()
                            .id(task.getId())
                            .developOrderStatus(task.getDevelopOrderStatus())
                            .urgentSign(urgentFlag).build();
                }).toList();


        return modelSamplingTaskBiz.updateBatchById(samplingTaskModifyDtoList);
    }

    private ModelSamplingTaskReportVo convertJsonToReportVo(JSONObject jsonObject) {
        ModelSamplingTaskReportVo vo = new ModelSamplingTaskReportVo();

        vo.setModelCode(jsonObject.getString("modelCode"));
        vo.setBrandName(jsonObject.getString("brandName"));
        vo.setStyleClassifyName(jsonObject.getString("styleClassifyName"));
        vo.setQuarterDictionaryDetailName(jsonObject.getString("quarterDictionaryDetailName"));
        vo.setStageDictionaryDetailName(jsonObject.getString("stageDictionaryDetailName"));
        Date deliveryTimeDate = jsonObject.getDate("deliveryTime");
        if (deliveryTimeDate != null) {
            LocalDate deliveryTime = deliveryTimeDate.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
            vo.setDeliveryTime(deliveryTime);
        }
        vo.setInspectionWorkHoursReport(jsonObject.getInteger("inspectionWorkHoursReport"));
        vo.setTotalNum(jsonObject.getInteger("totalNum"));
        vo.setReportQuantity(jsonObject.getInteger("reportQuantity"));

        vo.setEmployeeCode(jsonObject.getString("employeeCode"));
        vo.setEmployeeName(jsonObject.getString("employeeName"));
        Date createTime = jsonObject.getDate("createTime");
        if (createTime != null) {
            LocalDate localDate = createTime.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
            vo.setCreateTime(localDate);
        }

        vo.setWorkTeamName(jsonObject.getString("workTeamName"));
        Date actualStartTime = jsonObject.getDate("actualStartTime");
        if (actualStartTime != null) {
            LocalDateTime localDateTime = actualStartTime.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime();
            vo.setActualStartTime(localDateTime);
        }
        Date planFinishDateTime = jsonObject.getDate("planFinishDateTime");
        if (planFinishDateTime != null) {
            LocalDate localDate = planFinishDateTime.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
            vo.setPlanFinishDateTime(localDate);
        }
        vo.setMemo(jsonObject.getString("memo"));

        return vo;
    }


    /**
     * 同安-导出开发订单对应领料单
     *
     * @param taskQueryDto 查询dto
     * @param response     回答
     */
    @Override
    public void taExportPicking(ModelSamplingTaskQueryDto taskQueryDto, HttpServletResponse response) {

        //查询基础数据字典
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).dictCode(taskQueryDto.getStageDictionaryDetailCode()).build());
        DataDictionaryDetailViewDto detailViewDto = dataDictionaryDetailViewDtos.get(0);


        List<ModelSamplingTask> samplingTasks = getModelSamplingTaskList(taskQueryDto);
        //提取款式主键用于判断数量最多的货号
        List<String> modelIdList = samplingTasks.stream().map(ModelSamplingTask::getModelId).distinct().toList();

        // 查询款式信息
        List<ModelViewDto> modelViewDtoList = productModelClient.queryModelSimpleList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isEmpty(modelViewDtoList)) {
            throw new ServiceException("款式信息为空");
        }

        // 根据业务板块和针梭织类型筛选款式（如果前端传了这两个参数）
        if (StrUtil.isNotBlank(taskQueryDto.getBusinessPieceId()) || StrUtil.isNotBlank(taskQueryDto.getKnitWovenDictionaryDetailCode())) {
            Set<String> filteredModelIds = modelViewDtoList.stream()
                    .filter(model -> {
                        boolean match = true;
                        // 按业务板块筛选
                        if (StrUtil.isNotBlank(taskQueryDto.getBusinessPieceId())) {
                            match = taskQueryDto.getBusinessPieceId().equals(model.getBusinessPieceId());
                        }
                        // 按针梭织类型筛选
                        if (StrUtil.isNotBlank(taskQueryDto.getKnitWovenDictionaryDetailCode())) {
                            match = match && taskQueryDto.getKnitWovenDictionaryDetailCode().equals(model.getKnitWovenDictionaryDetailCode());
                        }
                        return match;
                    })
                    .map(ModelViewDto::getId)
                    .collect(Collectors.toSet());

            // 根据筛选后的款式ID过滤打样任务
            samplingTasks = samplingTasks.stream()
                    .filter(task -> filteredModelIds.contains(task.getModelId()))
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(samplingTasks)) {
                throw new ServiceException("根据业务板块和针梭织类型筛选后无数据，无法导出");
            }
            // 更新modelIdList
            modelIdList = new ArrayList<>(filteredModelIds);
            modelViewDtoList = productModelClient.queryModelSimpleList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isEmpty(modelViewDtoList)) {
                throw new ServiceException("款式信息为空");
            }
        }
        List<String> modelSamplingTaskIdList = samplingTasks.stream().map(ModelSamplingTask::getId).distinct().toList();
        // 获取最大的订单交期
        Optional<LocalDate> maxDeliveryDateOpt = samplingTasks.stream()
                .map(ModelSamplingTask::getDeliveryTime)
                .filter(Objects::nonNull)
                .max(LocalDate::compareTo);

        // 查询打样任务关联的BOM表({任务id:{物料：{颜色}}})
        Map<String, Map<String, Map<String, List<ModelSamplingTaskBom>>>> modelSamplingTaskBomGroup = new HashMap<>();
        //查询封样物料管理
        Map<String, Map<String, Map<String, List<PreSampleMaterialManagementViewDto>>>> sampleMaterialGroup = new HashMap<>();
        //获取物料信息
        handleGetBomMaterial(detailViewDto, samplingTasks, sampleMaterialGroup, modelSamplingTaskIdList, modelSamplingTaskBomGroup);
        // 查询货号列表
        List<ModelColourGroupViewDto> colourGroupViewDtoList = getModelColourGroupViewDtos(modelIdList);
        // 根据ID进去映射
        Map<String, String> modelColourGroupMap = colourGroupViewDtoList.stream()
                .collect(Collectors.toMap(ModelColourGroupViewDto::getId, ModelColourGroupViewDto::getColourDictionaryDetailName));
        // 获取色组名称列表
        List<String> colourNameList = colourGroupViewDtoList.stream()
                .map(ModelColourGroupViewDto::getColourDictionaryDetailName).distinct().sorted().toList();
        // 查询细码表
        Map<String, Integer> modelDetailSizeNumMap = new HashMap<>();
        Map<String, Map<String, Integer>> modelDetailSizeNumBySizeMap = new HashMap<>();
        getModelDetailSizeMap(modelSamplingTaskIdList, modelDetailSizeNumMap, modelDetailSizeNumBySizeMap);

        ModelViewDto modelViewDto = modelViewDtoList.get(0);
        String repeatTypeName = taskQueryDto.getRepeatType() ? "复版样" : "";
        String centerHeader = modelViewDto.getQuarterDictionaryDetailName() + modelViewDto.getStageDictionaryDetailName() + repeatTypeName + "领料单";
        // 创建workbook，XSSFWorkbook创建的是.xlsx后缀文件，HSSFWorkbook创建的是.xls后缀文件
        XSSFWorkbook workbook = new XSSFWorkbook();
        // 创建sheet，并命名
        XSSFSheet sheet = workbook.createSheet("领料单");
        // 创建行
        createHead(sheet, centerHeader, workbook);
        XSSFCellStyle xssfCellStyle = borderStyle(sheet);
        XSSFCellStyle style1 = cellStyle(9, false, "微软雅黑", -1, workbook);
        XSSFCellStyle style2 = cellStyle(9, true, "微软雅黑", IndexedColors.RED.getIndex(), workbook);
        XSSFCellStyle quantityCellStyle = quantityCellStyle(workbook, xssfCellStyle);

        int[] rowsNumber = {1};
        int columns = 0;
        int size = colourNameList.size();

        if (detailViewDto.getDictName().equals("封样")) {

            //产前任务对呀的开发订单id
            Map<String, ModelSamplingTask> preJobIdAndTaskIdMap = samplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getPreJobId, Function.identity()));

            for (ModelViewDto viewDto : modelViewDtoList) {

                Map<String, Map<String, List<PreSampleMaterialManagementViewDto>>> preMaterialMap = sampleMaterialGroup.get(viewDto.getId());
                if (preMaterialMap == null) {
                    continue;
                }

                createModelInfoRow(sheet, viewDto.getModelCode(), rowsNumber, style1, style2, maxDeliveryDateOpt);
                createStyleClassifyRow(sheet, viewDto.getStyleClassifyName(), viewDto.getId(), rowsNumber, style2);
                // 封装表头
                XSSFRow headerRow = sheet.createRow(rowsNumber[0]++);
                columns = 0;
                createStyledCell(headerRow, columns++, "部位代码", xssfCellStyle);
                createStyledCell(headerRow, columns++, "面辅料编号", xssfCellStyle);
                createStyledCell(headerRow, columns++, "面辅料名称", xssfCellStyle);
                // 记录需要合并的列
                List<Integer> mergeColumns = new ArrayList<>();
                Map<String, Integer> columnsMap = new HashMap<>();
                for (int i = 0; i < size; i++) {
                    int i1 = columns++;
                    String colourName = colourNameList.get(i);
                    createStyledCell(headerRow, i1, colourName, xssfCellStyle);
                    columnsMap.put(colourName, i1);
                    int i2 = columns++;
                    mergeColumns.add(i2);
                    createStyledCell(headerRow, i2, "数量/件", quantityCellStyle);

                    int i3 = columns++;
                    createStyledCell(headerRow, i3, "每色组用量(M/条/个/套)", xssfCellStyle);
                }

                int usePartColumns = columns;
                createStyledCell(headerRow, usePartColumns, "使用部位", xssfCellStyle);
                // 新增供应商列
                createStyledCell(headerRow, usePartColumns + 1, "单件用量(M/条/个/套)", xssfCellStyle);

                createBomDataRow(rowsNumber, preMaterialMap, sheet, xssfCellStyle, usePartColumns, preJobIdAndTaskIdMap, modelColourGroupMap, columnsMap, modelDetailSizeNumBySizeMap, mergeColumns, quantityCellStyle);
            }

        } else {

//            int[] rowsNumber = {1};
//            int columns = 0;
//            int size = colourNameList.size();
            for (ModelSamplingTask samplingTask : samplingTasks) {
                // 查询打样任务BOM表
                Map<String, Map<String, List<ModelSamplingTaskBom>>> samplingTaskBomMap = modelSamplingTaskBomGroup.get(samplingTask.getId());
                if (CollUtil.isEmpty(samplingTaskBomMap)) {
                    continue;
                }
                createModelInfoRow(sheet, samplingTask.getModelCode(), rowsNumber, style1, style2, maxDeliveryDateOpt);
                createStyleClassifyRow(sheet, samplingTask.getStyleClassifyName(), samplingTask.getModelId(), rowsNumber, style2);

                // 封装表头
                XSSFRow headerRow = sheet.createRow(rowsNumber[0]++);
                columns = 0;
                createStyledCell(headerRow, columns++, "部位代码", xssfCellStyle);
                createStyledCell(headerRow, columns++, "面辅料编号", xssfCellStyle);
                createStyledCell(headerRow, columns++, "面辅料名称", xssfCellStyle);

                // 记录需要合并的列
                List<Integer> mergeColumns = new ArrayList<>();
                Map<String, Integer> columnsMap = new HashMap<>();
                for (int i = 0; i < size; i++) {
                    int i1 = columns++;
                    String colourName = colourNameList.get(i);
                    createStyledCell(headerRow, i1, colourName, xssfCellStyle);
                    columnsMap.put(colourName, i1);
                    int i2 = columns++;
                    mergeColumns.add(i2);
                    createStyledCell(headerRow, i2, "数量/件", quantityCellStyle);
                }

                int usePartColumns = columns;
                createStyledCell(headerRow, usePartColumns, "使用部位", xssfCellStyle);
                // 新增供应商列
                createStyledCell(headerRow, usePartColumns + 1, "供应商", xssfCellStyle);

                createBomDataRow(sheet, samplingTask, rowsNumber, samplingTaskBomMap, modelColourGroupMap, columnsMap, mergeColumns, usePartColumns, xssfCellStyle, modelDetailSizeNumBySizeMap, quantityCellStyle);
            }
        }


        // 最后一行增加制单人（取导出人）、制单时间（取导出时间）
        XSSFRow lastRow = sheet.createRow(rowsNumber[0]++);
        createStyledCell(lastRow, 0, "制单人", style1);
        createStyledCell(lastRow, 1, LoginHelper.getNickname(), style1);
        createStyledCell(lastRow, 2, "制单时间", style1);
        createStyledCell(lastRow, 3, LocalDateTimeUtil.formatTime(LocalDateTime.now(), "yyyy-MM-dd HH:mm:ss"), style1);

        // 调整列宽
        sheet.setColumnWidth(0, 12 * 256);
        sheet.setColumnWidth(1, 20 * 256);
        sheet.setColumnWidth(2, 23 * 256);
        mergeCells(sheet, 0, 0, 0, columns);

        try {
            // 设置响应头
            String fileName = "开发订单领料单" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
//            FilterOutputStream outputStream = new FilterOutputStream("D://123.xlsx");
//            File file = new File("D://123.xlsx");
//            FileOutputStream outputStream = new FileOutputStream("D://123.xlsx");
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
                log.error("导出开发订单领料单异常：", ex);
            }

        }
    }

    private void handleGetBomMaterial(DataDictionaryDetailViewDto detailViewDto, List<ModelSamplingTask> samplingTasks, Map<String, Map<String, Map<String, List<PreSampleMaterialManagementViewDto>>>> sampleMaterialGroup, List<String> modelSamplingTaskIdList, Map<String, Map<String, Map<String, List<ModelSamplingTaskBom>>>> modelSamplingTaskBomGroup) {
        if (detailViewDto.getDictName().equals("封样")) {
            List<String> preJobIdList = samplingTasks.stream().map(ModelSamplingTask::getPreJobId).filter(StrUtil::isNotBlank).toList();
            if (CollUtil.isNotEmpty(preJobIdList)) {
                List<PreSampleMaterialManagementViewDto> sampleMaterialManagementList = preSampleMaterialManagementClient.queryList(PreSampleMaterialManagementQueryDto.builder().preJobIdList(preJobIdList).build());
                if (CollUtil.isNotEmpty(sampleMaterialManagementList)) {
//                    sampleMaterialManagementList.stream().
                    sampleMaterialGroup.putAll(sampleMaterialManagementList.stream()
                            .collect(Collectors.groupingBy(PreSampleMaterialManagementViewDto::getModelId,
                                    Collectors.groupingBy(PreSampleMaterialManagementViewDto::getMaterialCode,
                                            Collectors.groupingBy(PreSampleMaterialManagementViewDto::getPreJobId)))));
                }
            }
        } else {
            getModelSamplingTaskBomGroup(modelSamplingTaskIdList, modelSamplingTaskBomGroup);
        }
    }

    private void createBomDataRow(int[] rowsNumber, Map<String, Map<String, List<PreSampleMaterialManagementViewDto>>> preMaterialMap, XSSFSheet sheet, XSSFCellStyle xssfCellStyle, int usePartColumns, Map<String, ModelSamplingTask> preJobIdAndTaskIdMap, Map<String, String> modelColourGroupMap, Map<String, Integer> columnsMap, Map<String, Map<String, Integer>> modelDetailSizeNumBySizeMap, List<Integer> mergeColumns, XSSFCellStyle quantityCellStyle) {

        if (CollUtil.isEmpty(preMaterialMap)) {
            return;
        }

        int startRow = rowsNumber[0];

        // 1. 将原始的按物料分组的Map展平，得到当前款号下所有的BOM条目列表
        List<PreSampleMaterialManagementViewDto> allBomsForTask = preMaterialMap.values().stream()
                .flatMap(materialMap -> materialMap.values().stream())
                .flatMap(Collection::stream)
                .toList();
        // 2. 核心修复：
        //    - 主排序：按“部位代码”进行分组，并使用TreeMap确保部位代码按字母顺序排序。
        //    - 次排序：在每个部位代码内，再按“物料编码”进行分组，以处理一个部位使用多种物料的情况。
        Map<String, Map<String, List<PreSampleMaterialManagementViewDto>>> bomsByPartAndMaterial = allBomsForTask.stream()
                .collect(Collectors.groupingBy(
                        PreSampleMaterialManagementViewDto::getPartCode,
                        () -> new TreeMap<>(Comparator.<String, Boolean>comparing(s -> s == null || s.isEmpty()).thenComparing(String.CASE_INSENSITIVE_ORDER)),
                        Collectors.groupingBy(PreSampleMaterialManagementViewDto::getMaterialCode)
                ));

        // 3. 遍历按“部位代码”排好序的Map
        bomsByPartAndMaterial.forEach((partCode, materialMap) -> {
            // 在每个部位内部，遍历其下的所有物料（每种物料在Excel中占一行）
            materialMap.forEach((materialCode, bomList) -> {
                if (CollUtil.isEmpty(bomList)) {
                    return; // 正常情况下不应为空，做防御性编程
                }

                XSSFRow bomRow = sheet.createRow(rowsNumber[0]++);
                PreSampleMaterialManagementViewDto firstBom = bomList.get(0);

                // 填充行内固定信息（部位、物料、供应商等）
                createStyledCell(bomRow, 0, partCode, xssfCellStyle); // 使用Map的key作为部位代码，确保正确
                createStyledCell(bomRow, 1, materialCode, xssfCellStyle); // 使用Map的key作为物料编码
                createStyledCell(bomRow, 2, firstBom.getMaterialName(), xssfCellStyle);
                createStyledCell(bomRow, usePartColumns, firstBom.getUsedPart(), xssfCellStyle);
                createStyledCell(bomRow, usePartColumns + 1, firstBom.getOneAmountUsed(), xssfCellStyle);

                // 将当前物料的BOM条目按“货号ID”分组，用于填充颜色和数量列
                Map<String, List<PreSampleMaterialManagementViewDto>> bomsByColorGroup = bomList.stream()
                        .collect(Collectors.groupingBy(PreSampleMaterialManagementViewDto::getPreJobId));

                bomsByColorGroup.forEach((preJobId, taskBomList) -> {

                    ModelSamplingTask modelSamplingTask = preJobIdAndTaskIdMap.get(preJobId);

                    String colourName = modelColourGroupMap.get(modelSamplingTask.getColorGroupId());
                    if (StrUtil.isBlank(colourName)) {
                        return;
                    }
                    Integer colorColumn = columnsMap.get(colourName);
                    if (colorColumn != null) {
                        // 拼接物料颜色
                        String colorValue = taskBomList.stream()
                                .map(PreSampleMaterialManagementViewDto::getMaterialColor)
                                .distinct()
                                .collect(Collectors.joining("/"));
                        createStyledCell(bomRow, colorColumn, colorValue, xssfCellStyle);

                        // 拼接尺码和数量
                        String key = modelSamplingTask.getId() + "-" + modelSamplingTask.getColorGroupId();
                        preJobIdAndTaskIdMap.get(preJobId);
                        Map<String, Integer> sizeQuantityMap = modelDetailSizeNumBySizeMap.get(key);
                        if (sizeQuantityMap != null && !sizeQuantityMap.isEmpty()) {


                            String sizeQuantityStr = sizeQuantityMap.entrySet().stream()
                                    .map(entry -> entry.getValue() + "/" + entry.getKey())
                                    .collect(Collectors.joining("; "));
                            //数量/件 列在颜色列的旁边
                            createStyledCell(bomRow, colorColumn + 1, sizeQuantityStr, null);
                        }

                        //每色组用量（M/条/个/套）
                        PreSampleMaterialManagementViewDto managementViewDto = taskBomList.get(0);
                        createStyledCell(bomRow, colorColumn + 2, managementViewDto.getColorGroupUsed(), xssfCellStyle);

//                        int quantitySum = sizeQuantityMap.values().stream().mapToInt(Integer::intValue).sum();
//                        //每色组用量设置
//                        if (managementViewDto.getAmountUsed() != null){
//                            BigDecimal multiplied = managementViewDto.getAmountUsed().multiply(new BigDecimal(quantitySum));
//                            createStyledCell(bomRow, colorColumn + 2, multiplied + StringUtils.defaultString(managementViewDto.getUnit()), xssfCellStyle);
//                        }
                    }
                });
            });
        });


        int endRow = rowsNumber[0] - 1;
        // 如果没有BOM数据，则直接返回，防止后续设置边框时出错
        if (startRow > endRow) {
            return;
        }
        setBorderToRegion(sheet, startRow, endRow, 0, usePartColumns + 1, xssfCellStyle);
        for (int r = startRow; r <= endRow; r++) {
            XSSFRow row = sheet.getRow(r);
            if (row == null) {
                continue;
            }
            for (Integer colIndex : mergeColumns) {
                XSSFCell cell = row.getCell(colIndex);
                if (cell == null) {
                    cell = row.createCell(colIndex);
                }
                cell.setCellStyle(quantityCellStyle);
            }
        }
        mergeColumns.forEach(col -> mergeCells(sheet, startRow, endRow, col, col));
    }

    private List<ModelColourGroupViewDto> getModelColourGroupViewDtos(List<String> modelIdList) {
        List<ModelColourGroupViewDto> colourGroupViewDtoList = productModelColourGroupClient.queryList(ModelColourGroupQueryDto
                .builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(colourGroupViewDtoList)) {
            throw new ServiceException("货号列表为空");
        }
        return colourGroupViewDtoList;
    }

    private List<ModelSamplingTask> getModelSamplingTaskList(ModelSamplingTaskQueryDto taskQueryDto) {
        // 检验必填的查询条件
        if (StrUtil.isBlank(taskQueryDto.getBrandId())
                || StrUtil.isBlank(taskQueryDto.getStageDictionaryDetailCode())
                || StrUtil.isBlank(taskQueryDto.getQuarterDictionaryDetailCode())
                || taskQueryDto.getRepeatType() == null) {
            throw new ServiceException("请选择品牌、阶段、季度、复版的查询条件");
        }

        // 查询对应的打样任务表
        List<ModelSamplingTask> samplingTasks = modelSamplingTaskBiz.queryList(taskQueryDto);
        if (CollUtil.isEmpty(samplingTasks)) {
            throw new ServiceException("查询条件为空,无法导出");
        }
        // 对款式按照款号从小到大排序
        samplingTasks = samplingTasks.stream()
                .sorted(Comparator.comparing(ModelSamplingTask::getModelCode, new CustomModelCodeComparator()))
                .collect(Collectors.toList());
        return samplingTasks;
    }

    /**
     * 创建开发订单领料单
     *
     * @param modelSamplingTaskIdList     样衣ID列表
     * @param modelDetailSizeNumMap       货号-数量
     * @param modelDetailSizeNumBySizeMap 货号-尺寸-数量
     */
    private void getModelDetailSizeMap(List<String> modelSamplingTaskIdList, Map<String, Integer> modelDetailSizeNumMap, Map<String, Map<String, Integer>> modelDetailSizeNumBySizeMap) {
        List<ModelDetailSize> modelDetailSizeList = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto
                .builder().sampleingTaskIdList(modelSamplingTaskIdList).build());
        if (CollUtil.isEmpty(modelDetailSizeList)) {
            throw new ServiceException("样衣数量为空");
        }

        for (ModelDetailSize size : modelDetailSizeList) {
            String key = size.getSampleingTaskId() + "-" + size.getColorGroupId();
            if (StrUtil.isBlank(key) || StrUtil.isBlank(size.getMeasure())) {
                continue;
            }
            modelDetailSizeNumMap.merge(key, size.getQuantity(), Integer::sum);

            modelDetailSizeNumBySizeMap.computeIfAbsent(key, k -> new HashMap<>())
                    .merge(size.getMeasure(), size.getQuantity(), Integer::sum);
        }
    }

    /**
     * 同安-同步获取复版数据
     *
     * @param queryVo 查询模型采样任务vo
     * @return {@link Boolean }
     * @author hcy
     */
    @Override
    public String taSyncRepeatTask(ModelSamplingTaskRepeatSyncTaskVo queryVo) {

        //获取复版进度条件处理 查询参数映射：STAGE_MAPPING
        ThirdEScmQueryStyleRepeatDto styleRepeatDto = getThirdEScmQueryStyleRepeatDto(queryVo);

        //获取任务复版进度 : 过滤 复版类型 == 复花版 或者 复版类型包含 3D
        List<ThirdEScmModelRepeatProgressDto> modelRepeatProgress = Optional.ofNullable(thirdEScmClient.getModelRepeatProgress(styleRepeatDto)).orElse(List.of())
                .stream().filter(f -> {
                    String repeatTypeMemo = f.getRepeatTypeMemo();
                    // 过滤掉包含"3D"的记录，并且必须包含"复版"或"复办"
                    return StrUtil.isNotBlank(repeatTypeMemo)
                            && !repeatTypeMemo.contains("3D")
                            && (repeatTypeMemo.contains("复版") || repeatTypeMemo.contains("复办"));
                }).peek(dto -> {
                    // 对返回的阶段进行反向映射，确保后续业务逻辑使用正确的原始阶段
                    String originalStage = REVERSE_STAGE_MAPPING.containsKey(dto.getStage()) ?
                            REVERSE_STAGE_MAPPING.get(dto.getStage()) : dto.getStage();
                    dto.setStage(originalStage);
                }).toList();
        if (CollUtil.isEmpty(modelRepeatProgress)) {
            throw new ServiceException("查询不到可复版的任务进度");
        }

        //新增开发订单货号
        List<ModelDevelopOrderGroupAddDto> orderGroupAddDtos = new ArrayList<>();
        //新增细码数据
        List<ModelDetailSizeAddDto> sizeAddDtos = new ArrayList<>();

        //按照 款+阶段+季度 组合唯一
        Map<String, List<ThirdEScmModelRepeatProgressDto>> modelGroup = modelRepeatProgress.stream().collect(Collectors.groupingBy(styleDto -> styleDto.getStyleNo() + "_" + styleDto.getStage() + "_" + styleDto.getSeason() + "_" + styleDto.getRepeatTypeMemo()));

        List<String> taskIdList = new ArrayList<>();

        StringBuilder errMessage = new StringBuilder();
        errMessage.append("同步复版任务信息条数有：").append(modelGroup.size()).append("条\n");
        modelGroup.forEach((modelKey, repeatList) -> {
            ThirdEScmModelRepeatProgressDto repeatProgressDto = repeatList.get(0);
            //查询开发阶段款式
            ModelQueryDto modelQueryDto = ModelQueryDto.builder()
                    .modelCode(repeatProgressDto.getStyleNo())
                    .stageDictionaryDetailName(repeatProgressDto.getStage())
                    .quarterDictionaryDetailName(repeatProgressDto.getSeason())
                    .build();
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(modelQueryDto);
            if (CollUtil.isEmpty(modelViewDtos) && ObjUtil.equals("技转", modelQueryDto.getStageDictionaryDetailName())) {
                // 查询大货阶段款式
                List<ModelViewDto> bulkStageModelViewList = productModelClient.queryList(ModelQueryDto.builder()
                        .modelCode(repeatProgressDto.getStyleNo())
                        .stageDictionaryDetailName("大货")
                        .quarterDictionaryDetailName(repeatProgressDto.getSeason())
                        .build());
                if (CollUtil.isNotEmpty(bulkStageModelViewList)) {
                    // 复制一个技转阶段的开发款
                    modelViewDtos = this.copyBulk2DevModel(bulkStageModelViewList.get(0));
                }
            }

            if (CollUtil.isEmpty(modelViewDtos)) {
                errMessage.append("款式数据不存在:").append(repeatProgressDto.getStyleNo()).append(",阶段:").append(repeatProgressDto.getStage()).append(",季度:").append(repeatProgressDto.getSeason()).append("\n");
                //没有款式
                return;
            }
            ModelViewDto modelViewDto = modelViewDtos.get(0);


            //查询尺码
            ModelSizeQueryDto sizeQueryDto = ModelSizeQueryDto.builder().modelId(modelViewDto.getId()).build();
            if ("男".equals(modelViewDto.getSexDictionaryDetailName())) {
                sizeQueryDto.setEqDataSizeName("L");
            } else if ("女".equals(modelViewDto.getSexDictionaryDetailName())) {
                sizeQueryDto.setEqDataSizeName("M");
            } else {
                //不是男女里面
                errMessage.append("款式数据没有男女性别:").append(repeatProgressDto.getStyleNo()).append("\n");
                return;
            }
            List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(sizeQueryDto);
            // 即使找不到尺码，也使用默认值
            ModelSizeViewDto modelSizeViewDto = null;
            if (CollUtil.isEmpty(sizeViewDtos)) {
                // 创建一个默认的尺码对象
                modelSizeViewDto = new ModelSizeViewDto();
                modelSizeViewDto.setDataSizeName(sizeQueryDto.getEqDataSizeName());
                // 可以根据需要设置其他属性
            } else {
                modelSizeViewDto = sizeViewDtos.get(0);
            }

            //查询颜色
            ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder().modelId(modelViewDto.getId()).build();
            colourGroupQueryDto.setSortColumn("+sort");
            List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(colourGroupQueryDto);
            if (CollUtil.isEmpty(colourGroupViewDtos)) {
                errMessage.append("款式数据:").append(repeatProgressDto.getStyleNo()).append(",没有货号").append("\n");
                return;
            }
            //取第一个颜色
            ModelColourGroupViewDto colourGroupViewDto = colourGroupViewDtos.get(0);


            //该款复版类型备注已存在，再复版
            //escm过来的数据看是否已存在，如果存在则不处理
            ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryByModel(ModelSamplingTaskQueryDto.builder().repeatType(Boolean.TRUE).repeatTypeMemo(repeatProgressDto.getRepeatTypeMemo()).modelId(modelViewDto.getId()).build());
            if (ObjectUtil.isNotEmpty(modelSamplingTask)) {
                //这里不处理
//                taskIdList.add(modelSamplingTask.getId());
                errMessage.append("款式数据:").append(repeatProgressDto.getStyleNo()).append(",复版类型:").append(modelSamplingTask.getRepeatTypeMemo()).append(",已存在跳过更新").append("\n");
                return;
            }
            //处理开发订单新增,订单细码新增、订单细码数量新增
            handleTaskAndDevelopAndSize(repeatList, modelViewDto, colourGroupViewDto, orderGroupAddDtos, modelSizeViewDto, sizeAddDtos, taskIdList);
        });

        //批量处理同步复版数据
        handleBatchSyncAddTask(orderGroupAddDtos, sizeAddDtos, taskIdList);

        return errMessage.toString();
    }

    /**
     * 复版大货款 为开发款
     *
     * @param sourceModel
     */
    private List<ModelViewDto> copyBulk2DevModel(ModelViewDto sourceModel) {
        List<ModelColourGroupViewDto> colourGroupViewList = sourceModel.getModelColourGroupList();
        List<ModelSizeViewDto> modelSIzeList = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(sourceModel.getId()).build());

        String modelId = IdUtil.getSnowflakeNextIdStr();
        ModelAddDto modelAddDto = ModelAddDto.builder()
                .id(modelId)
                .modelCode(sourceModel.getModelCode())
                .styleClassifyId(sourceModel.getStyleClassifyId())
                .brandId(sourceModel.getBrandId())
                .businessPieceId(sourceModel.getBusinessPieceId())
                .seriesId(sourceModel.getSeriesId())
                .quarterDictionaryDetailCode(sourceModel.getQuarterDictionaryDetailCode())
                .stageDictionaryDetailCode("JZ")
                .topicId(sourceModel.getTopicId())
                .knitWovenDictionaryDetailCode(sourceModel.getKnitWovenDictionaryDetailCode())
                .knitWovenDictionaryDetailName(sourceModel.getKnitWovenDictionaryDetailName())
                .sexDictionaryDetailCode(sourceModel.getSexDictionaryDetailCode())
                .sexDictionaryDetailName(sourceModel.getSexDictionaryDetailName())
                .udClothingDictionaryDetailCode(sourceModel.getUdClothingDictionaryDetailCode())
                .udClothingDictionaryDetailName(sourceModel.getUdClothingDictionaryDetailName())
                .modelSizeList(Optional.ofNullable(modelSIzeList).orElseGet(List::of).stream().map(ms -> ModelSizeAddDto.builder()
                        .dataSizeId(ms.getDataSizeId())
                        .build()).toList())
                .modelColourList(Optional.ofNullable(colourGroupViewList).orElseGet(List::of).stream().map(cg -> ModelColourGroupAddDto.builder()
                        .colourDictionaryDetailCode(cg.getColourDictionaryDetailCode())
                        .colourDetails(cg.getColourDetails())
                        .colourArticleNo(cg.getColourArticleNo())
                        .build()).toList())
                .urgentFlag(sourceModel.getUrgentFlag())
                .suitFlag(sourceModel.getSuitFlag())
                .deliveryDate(LocalDate.now()) // 默认今天 （大货款没有交期 开发款交期必传）
                .build();

        boolean insertModelFlag = productModelClient.create(modelAddDto);
        if (!insertModelFlag) {
            throw new ServiceException("创建技转开发款式时，调用product服务保存失败");
        }

        // 复制bom
        boolean copyBomFlag = modelColourGroupClient.copyModelColourGroup(ModelColourGroupCopyDto.builder()
                .sourceModelId(sourceModel.getId())
                .targetModelId(modelId)
                .build());
        if (!copyBomFlag) {
            throw new ServiceException("复制bom信息，调用product服务保存失败");
        }


        // 复制尺码组
        modelSizeGroupService.copyModelSizeGroup(sourceModel.getId(), modelId);

        // 复制包装信息
        boolean copyPackageFlag = modelPackageInfoClient.copyModelPackageInfo(ModelPackageInfoCopyDto.builder()
                .sourceModelId(sourceModel.getId())
                .targetModelId(modelId)
                .build());
        if (!copyPackageFlag) {
            throw new ServiceException("复制包装信息，调用product服务保存失败");
        }

        // 复制印秀花
        boolean copyPrintFlag = modelPrintEmbroideryService.copyModelEmbroidery(sourceModel.getId(), modelId);
        if (!copyPrintFlag) {
            throw new ServiceException("复制印秀花，调用product服务保存失败");
        }

        ModelViewDto modelViewDto = new ModelViewDto();
        BeanUtil.copyProperties(modelAddDto, modelViewDto);
        return List.of(modelViewDto);
    }

    private void handleBatchSyncAddTask(List<ModelDevelopOrderGroupAddDto> orderGroupAddDtos, List<ModelDetailSizeAddDto> sizeAddDtos, List<String> taskIdList) {
        //保存细码数量、订单细码数据
        if (CollUtil.isNotEmpty(orderGroupAddDtos)) {
            modelDevelopOrderGroupBiz.batchAdd(orderGroupAddDtos);
        }
        if (CollUtil.isNotEmpty(sizeAddDtos)) {


            //同步过来的数据可能会出现重复数据
            Map<String, ModelDetailSizeAddDto> detailSizeAddDtoMap = sizeAddDtos.stream()
                    .peek(p -> {
                        p.setSampleingTaskId(StringUtils.defaultString(p.getSampleingTaskId()));
                        p.setArticleNo(StringUtils.defaultString(p.getArticleNo()));
                        p.setMeasure(StringUtils.defaultString(p.getMeasure()));
                        p.setMeasureType(StringUtils.defaultString(p.getMeasureType()));
                    })
                    .collect(Collectors.toMap(g -> g.getSampleingTaskId() + g.getArticleNo() + g.getMeasure() + g.getMeasureType(), Function.identity(), (k1, k2) -> k2));
            List<ModelDetailSizeAddDto> detailAddDtos = detailSizeAddDtoMap.values().stream().toList();

            modelDetailSizeBiz.batchAdd(detailAddDtos);
        }


        if (CollUtil.isNotEmpty(taskIdList)) {
            // 获取所有articleNo
//            List<String> filterArticleNos = Optional.ofNullable(orderGroupAddDtos).orElseGet(ArrayList::new)
//                    .stream().map(ModelDevelopOrderGroupAddDto::getArticleNo)
//                    .filter(Objects::nonNull)
//                    .distinct()
//                    .toList();
            List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(taskIdList).build());
            if (CollUtil.isNotEmpty(modelSamplingTasks)) {
                modelDevelopOrderGroupService.handleSyncRepeatTaskConfirmation(modelSamplingTasks, null);
            }
        }
    }

    /**
     * 批量删除
     *
     * @param idList id列表
     * @return
     */
    @Override
    public Boolean batchDelete(List<String> idList) {

        modelSamplingTaskBiz.batchDelete(idList);

        //删除细码
        QueryWrapper<ModelDevelopOrderGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("sampleing_task_id", idList);
        modelDevelopOrderGroupBiz.remove(queryWrapper);
        //删除任务bom
        QueryWrapper<ModelSamplingTaskBom> queryBomWrapper = new QueryWrapper<>();
        queryBomWrapper.in("sampleing_task_id", idList);
        modelSamplingTaskBomBiz.remove(queryBomWrapper);
        //删除任务印绣花
        QueryWrapper<ModelSamplingTaskEmbroidery> queryPrintWrapper = new QueryWrapper<>();
        queryPrintWrapper.in("sampleing_task_id", idList);
        modelSamplingTaskEmbroideryBiz.remove(queryPrintWrapper);
        //删除流程
        QueryWrapper<ModelSamplingTaskProocess> queryProcessWrapper = new QueryWrapper<>();
        queryProcessWrapper.in("sampleing_task_id", idList);
        modelSamplingTaskProocessBiz.remove(queryProcessWrapper);

        return true;
    }

    /**
     * 批量更新开发订单交期
     *
     * @param putVo
     * @return
     */
    @Override
    public Boolean batchUpdateDeliveryTime(ModelSamplingTaskPutVo putVo) {
        //校验任务id
        if (CollUtil.isEmpty(putVo.getIdList())) {
            //开发订单主键未勾选
            throw new ServiceException("开发订单主键未勾选");
        }
        List<ModelSamplingTask> modelSamplingTasks = putVo.getIdList().stream().map(m -> ModelSamplingTask.builder().id(m).deliveryTime(putVo.getDeliveryTime()).build()).toList();

        return modelSamplingTaskBiz.updateBatchById(modelSamplingTasks);
    }

    private void handleTaskAndDevelopAndSize(List<ThirdEScmModelRepeatProgressDto> repeatList, ModelViewDto modelViewDto, ModelColourGroupViewDto colourGroupViewDto, List<ModelDevelopOrderGroupAddDto> orderGroupAddDtos, ModelSizeViewDto modelSizeViewDto, List<ModelDetailSizeAddDto> sizeAddDtos, List<String> taskIdList) {
        repeatList.forEach(repeatProgress -> {
            ModelSamplingTaskChaseOrderPostVo orderPostVo = ModelSamplingTaskChaseOrderPostVo.builder().build();
            // 2.新增款式打样任务
            orderPostVo.setModelId(modelViewDto.getId());
            orderPostVo.setModelCode(modelViewDto.getModelCode());
            orderPostVo.setChaseOrder(Boolean.FALSE);
            orderPostVo.setRepeatType(Boolean.TRUE);
            orderPostVo.setId(IdUtil.getSnowflakeNextIdStr());
            orderPostVo.setSyncStatus(Boolean.TRUE);
            //复版默认确认完成
            orderPostVo.setTaskStatus(2);
            orderPostVo.setRepeatTypeMemo(repeatProgress.getRepeatTypeMemo());
            orderPostVo.setFrequency(2);
            taskIdList.add(orderPostVo.getId());
            this.saveDevelopOrder(orderPostVo);


            //新增细码表数据
            //新增开发订单货号信息
            ModelDevelopOrderGroupAddDto groupAddDto = ModelDevelopOrderGroupAddDto.builder()
                    .colorGroupId(colourGroupViewDto.getId())
                    .articleNo(colourGroupViewDto.getColourArticleNo())
                    .colorName(colourGroupViewDto.getColourDetails())
                    .modelId(modelViewDto.getId())
                    .confirmStatus(Boolean.TRUE)
                    .modelCode(modelViewDto.getModelCode())
                    .sampleingTaskId(orderPostVo.getId())
                    .knitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode())
                    .businessPieceId(modelViewDto.getBusinessPieceId())
                    .seriesName(modelViewDto.getSeriesName())
                    .productLine(modelViewDto.getProductLine())
                    .build();
            orderGroupAddDtos.add(groupAddDto);

            //更新货号优化
            modelSamplingTaskBiz.updateById(ModelSamplingTask.builder()
                    .id(orderPostVo.getId())
                    .colorGroupId(groupAddDto.getColorGroupId())
                    .articleNo(groupAddDto.getArticleNo())
                    .build());

            //细码表数据保存
            ModelDetailSizeAddDto detailSizeAddDto = ModelDetailSizeAddDto.builder().build();
            detailSizeAddDto.setModelId(modelViewDto.getModelId());
            detailSizeAddDto.setModelCode(modelViewDto.getModelCode());
            detailSizeAddDto.setColorGroupId(colourGroupViewDto.getId());
            detailSizeAddDto.setColorName(colourGroupViewDto.getColourDetails());
            detailSizeAddDto.setArticleNo(colourGroupViewDto.getColourArticleNo());
            //新增为常规类型
            detailSizeAddDto.setMeasureType(PdmModelDetailSizeType.ROUTINE.getCode());
            detailSizeAddDto.setMeasure(modelSizeViewDto.getDataSizeName());
            detailSizeAddDto.setQuantity(1);
            detailSizeAddDto.setChaseOrder(Boolean.FALSE);
            detailSizeAddDto.setSampleingTaskId(orderPostVo.getId());
            sizeAddDtos.add(detailSizeAddDto);
        });
    }

    private ThirdEScmQueryStyleRepeatDto getThirdEScmQueryStyleRepeatDto(ModelSamplingTaskRepeatSyncTaskVo queryVo) {
        ThirdEScmQueryStyleRepeatDto styleRepeatDto = ThirdEScmQueryStyleRepeatDto.builder().build();


        if (StrUtil.isNotBlank(queryVo.getStageDictionaryDetailCode())) {

            DataDictionaryDetailViewDto stage = dataDictionaryDetailClient.queryByModel(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                            .dictCode(queryVo.getStageDictionaryDetailCode())
                            .build());
            if (ObjectUtil.isEmpty(stage)) {
                throw new CheckedException("阶段信息错误");
            }

            // 阶段映射处理: 错位
            if (STAGE_MAPPING.containsKey(stage.getDictName())) {
                styleRepeatDto.setStage(STAGE_MAPPING.get(stage.getDictName()));
            } else {
                styleRepeatDto.setStage(stage.getDictName());
            }
        } else {
            throw new CheckedException("阶段信息必填");
        }


        if (StrUtil.isNotBlank(queryVo.getQuarterDictionaryDetailCode())) {
            DataDictionaryDetailViewDto quarter = dataDictionaryDetailClient.queryByModel(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.QUARTER.getCode())
                            .dictCode(queryVo.getQuarterDictionaryDetailCode())
                            .build());

            if (ObjectUtil.isEmpty(quarter)) {
                throw new CheckedException("季度信息错误");
            }
            styleRepeatDto.setSeason(quarter.getDictName());
        } else {
            throw new CheckedException("季度信息必填");
        }


        if (StrUtil.isNotBlank(queryVo.getBrandId())) {
            //品牌
            DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(queryVo.getBrandId());
            if (ObjectUtil.isEmpty(dataBrandViewDto)) {
                throw new CheckedException("品牌信息错误");
            }
            styleRepeatDto.setBrand(dataBrandViewDto.getBrandName());
        } else {
            throw new CheckedException("品牌信息必填");
        }

        if (StrUtil.isNotBlank(queryVo.getBusinessPieceId())) {
            //业务板块
            DataBusinessPieceViewDto dataBusinessPieceViewDto = dataBusinessPieceClient.queryById(queryVo.getBusinessPieceId());
            if (ObjectUtil.isEmpty(dataBusinessPieceViewDto)) {
                throw new CheckedException("业务板块信息错误");
            }
            styleRepeatDto.setBusiness(dataBusinessPieceViewDto.getName());
        }

        //防止前端错误，两个都判断一下
        if (StrUtil.isNotBlank(queryVo.getModelCode())) {
            styleRepeatDto.setStyleNo(queryVo.getModelCode());
        }
        if (StrUtil.isNotBlank(queryVo.getLikeModelCode())) {
            styleRepeatDto.setStyleNo(queryVo.getLikeModelCode());
        }
        return styleRepeatDto;
    }

    private void createBomDataRow(XSSFSheet sheet, ModelSamplingTask samplingTask, int[] rowsNumber,
                                  Map<String, Map<String, List<ModelSamplingTaskBom>>> samplingTaskBomMap,
                                  Map<String, String> modelColourGroupMap,
                                  Map<String, Integer> columnsMap,
                                  List<Integer> mergeColumns,
                                  int usePartColumns,
                                  XSSFCellStyle cellStyle,
                                  Map<String, Map<String, Integer>> modelDetailSizeNumBySizeMap, XSSFCellStyle quantityCellStyle) {
        if (CollUtil.isEmpty(samplingTaskBomMap)) {
            return;
        }

        int startRow = rowsNumber[0];

        // 1. 将原始的按物料分组的Map展平，得到当前款号下所有的BOM条目列表
        List<ModelSamplingTaskBom> allBomsForTask = samplingTaskBomMap.values().stream()
                .flatMap(materialMap -> materialMap.values().stream())
                .flatMap(Collection::stream)
                .toList();

        // 2. 核心修复：
        //    - 主排序：按“部位代码”进行分组，并使用TreeMap确保部位代码按字母顺序排序。
        //    - 次排序：在每个部位代码内，再按“物料编码”进行分组，以处理一个部位使用多种物料的情况。
        Map<String, Map<String, List<ModelSamplingTaskBom>>> bomsByPartAndMaterial = allBomsForTask.stream()
                .collect(Collectors.groupingBy(
                        ModelSamplingTaskBom::getPartCode,
                        () -> new TreeMap<>(Comparator.<String, Boolean>comparing(s -> s == null || s.isEmpty()).thenComparing(String.CASE_INSENSITIVE_ORDER)),
                        Collectors.groupingBy(ModelSamplingTaskBom::getMaterialCode)
                ));

        // 3. 遍历按“部位代码”排好序的Map
        bomsByPartAndMaterial.forEach((partCode, materialMap) -> {
            // 在每个部位内部，遍历其下的所有物料（每种物料在Excel中占一行）
            materialMap.forEach((materialCode, bomList) -> {
                if (CollUtil.isEmpty(bomList)) {
                    return; // 正常情况下不应为空，做防御性编程
                }

                XSSFRow bomRow = sheet.createRow(rowsNumber[0]++);
                ModelSamplingTaskBom firstBom = bomList.get(0);

                // 填充行内固定信息（部位、物料、供应商等）
                createStyledCell(bomRow, 0, partCode, cellStyle); // 使用Map的key作为部位代码，确保正确
                createStyledCell(bomRow, 1, materialCode, cellStyle); // 使用Map的key作为物料编码
                createStyledCell(bomRow, 2, firstBom.getMaterialName(), cellStyle);
                createStyledCell(bomRow, usePartColumns, firstBom.getUsedPart(), cellStyle);
                createStyledCell(bomRow, usePartColumns + 1, firstBom.getCustomerName(), cellStyle);

                // 将当前物料的BOM条目按“货号ID”分组，用于填充颜色和数量列
                Map<String, List<ModelSamplingTaskBom>> bomsByColorGroup = bomList.stream()
                        .collect(Collectors.groupingBy(ModelSamplingTaskBom::getColorGroupId));

                bomsByColorGroup.forEach((colorGroupId, taskBomList) -> {
                    String colourName = modelColourGroupMap.get(colorGroupId);
                    if (StrUtil.isBlank(colourName)) {
                        return;
                    }
                    Integer colorColumn = columnsMap.get(colourName);
                    if (colorColumn != null) {
                        // 拼接物料颜色
                        String colorValue = taskBomList.stream()
                                .map(ModelSamplingTaskBom::getItemColor)
                                .distinct()
                                .collect(Collectors.joining("/"));
                        createStyledCell(bomRow, colorColumn, colorValue, cellStyle);

                        // 拼接尺码和数量
                        String key = samplingTask.getId() + "-" + colorGroupId;
                        Map<String, Integer> sizeQuantityMap = modelDetailSizeNumBySizeMap.get(key);
                        if (sizeQuantityMap != null && !sizeQuantityMap.isEmpty()) {
                            String sizeQuantityStr = sizeQuantityMap.entrySet().stream()
                                    .map(entry -> entry.getValue() + "/" + entry.getKey())
                                    .collect(Collectors.joining("; "));
                            // 数量/件 列在颜色列的旁边
                            createStyledCell(bomRow, colorColumn + 1, sizeQuantityStr, null);
                        }
                    }
                });
            });
        });


        int endRow = rowsNumber[0] - 1;
        // 如果没有BOM数据，则直接返回，防止后续设置边框时出错
        if (startRow > endRow) {
            return;
        }
        setBorderToRegion(sheet, startRow, endRow, 0, usePartColumns + 1, cellStyle);
        for (int r = startRow; r <= endRow; r++) {
            XSSFRow row = sheet.getRow(r);
            if (row == null) {
                continue;
            }
            for (Integer colIndex : mergeColumns) {
                XSSFCell cell = row.getCell(colIndex);
                if (cell == null) {
                    cell = row.createCell(colIndex);
                }
                cell.setCellStyle(quantityCellStyle);
            }
        }
        mergeColumns.forEach(col -> mergeCells(sheet, startRow, endRow, col, col));
    }

    /**
     * 创建模型信息行
     *
     * @param sheet              表
     * @param samplingTask       模型信息
     * @param rowsNumber         行数
     * @param style1             样式1
     * @param style2             样式2
     * @param maxDeliveryDateOpt 最大交期
     */
    private void createModelInfoRow(XSSFSheet sheet, String modelCode, int[] rowsNumber, XSSFCellStyle style1, XSSFCellStyle style2, Optional<LocalDate> maxDeliveryDateOpt) {
        XSSFRow modelLine = sheet.createRow(rowsNumber[0]);
        createStyledCell(modelLine, 0, "款号", style1);
        createStyledCell(modelLine, 1, modelCode, style1);

        if (rowsNumber[0] == 1 && maxDeliveryDateOpt.isPresent()) {
            createStyledCell(modelLine, 3, "样衣交期: " + maxDeliveryDateOpt.get(), style2);
            mergeCells(sheet, 1, 1, 3, 5);
        }
        rowsNumber[0]++;
    }


    /**
     * 创建品名行
     *
     * @param sheet        表
     * @param samplingTask 模型信息
     * @param rowsNumber   行数
     */
    private void createStyleClassifyRow(XSSFSheet sheet, String styleClassifyName, String modelId, int[] rowsNumber, XSSFCellStyle style2) {
        XSSFRow styleClassifyLine = sheet.createRow(rowsNumber[0]++);
        styleClassifyLine.createCell(0).setCellValue("品名");
        styleClassifyLine.createCell(1).setCellValue(styleClassifyName);

        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().modelId(modelId).build());
        // 检查是否有任何任务的frequency大于0，表示存在复版
        boolean hasRevisions = modelSamplingTasks.stream()
                .anyMatch(task -> task.getFrequency() != null && task.getFrequency() > 1);

        // 将"复版确认后方可开裁"与品名放在同一行
        if (hasRevisions) {
            createStyledCell(styleClassifyLine, 3, "复版确认后方可开裁", style2);
        }
    }

    /**
     * 创建表头
     *
     * @param sheet        表
     * @param centerHeader 中间标题
     * @param workbook     工作簿
     */
    private void createHead(XSSFSheet sheet, String centerHeader, XSSFWorkbook workbook) {
        XSSFRow header = sheet.createRow(0);
        header.setHeight((short) 440);
        XSSFCell cell1 = header.createCell(0);
        cell1.setCellValue("安踏（体育）用品有限公司                   " + centerHeader + "                   编号：ANTA-WI-Q-B119");
        cell1.setCellStyle(cellStyle(18, true, "宋体", -1, workbook));
    }

    /**
     * 获取开发订单领料单
     *
     * @param modelSamplingTaskIdList 开发任务id列表
     * @return {@link Map }<{@link String }, {@link Map }<{@link String },
     * {@link Map }<{@link String },
     * {@link List }<{@link ModelSamplingTaskBom }>>>>
     */
    private void getModelSamplingTaskBomGroup(List<String> modelSamplingTaskIdList, Map<String, Map<String, Map<String, List<ModelSamplingTaskBom>>>> modelSamplingTaskBomGroup) {

        ModelSamplingTaskBomQueryDto taskBomQueryDto = ModelSamplingTaskBomQueryDto
                .builder()
                .sampleingTaskIdList(modelSamplingTaskIdList)
                .build();
        taskBomQueryDto.setSortColumn("+partCode");

        List<ModelSamplingTaskBom> modelSamplingTaskBomList = modelSamplingTaskBomBiz.queryBomList(taskBomQueryDto);
        if (CollUtil.isEmpty(modelSamplingTaskBomList)) {
            throw new ServiceException("开发订单关联对应的BOM数据为空");
        }

//        //领料单：导出面料+名称包含棉和衬的
//        modelSamplingTaskBomList = modelSamplingTaskBomList.stream()
//                .filter(modelSamplingTaskBom -> (MaterialType.ZF01.getCode().equals(modelSamplingTaskBom.getBigCategoryCode())
//                        || ( MaterialType.ZF02.getCode().equals(modelSamplingTaskBom.getBigCategoryCode())
//                        && (modelSamplingTaskBom.getMaterialName().contains("棉") || modelSamplingTaskBom.getMaterialName().contains("衬")))))
//                .sorted(Comparator.comparing(ModelSamplingTaskBom::getPartCode))
//                .collect(Collectors.toList());

        List<ModelSamplingTaskBom> filterSamplingTaskBoms = new ArrayList<>();

        List<ModelSamplingTaskBom> samplingTaskBoms1 = modelSamplingTaskBomList.stream()
                .filter(modelSamplingTaskBom -> (MaterialType.ZF01.getCode().equals(modelSamplingTaskBom.getBigCategoryCode())))
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(samplingTaskBoms1)) {
            filterSamplingTaskBoms.addAll(samplingTaskBoms1);
        }
        List<ModelSamplingTaskBom> samplingTaskBoms2 = modelSamplingTaskBomList.stream()
                .filter(modelSamplingTaskBom -> (MaterialType.ZF02.getCode().equals(modelSamplingTaskBom.getBigCategoryCode())
                        && (modelSamplingTaskBom.getMaterialName().contains("棉") || modelSamplingTaskBom.getMaterialName().contains("衬"))))
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(samplingTaskBoms2)) {
            filterSamplingTaskBoms.addAll(samplingTaskBoms2);
        }


        if (CollUtil.isEmpty(filterSamplingTaskBoms)) {
            throw new ServiceException("查询不到面料或名称包含棉和衬的");
        }

        // 这是要分组两次，第一次是按开发订单分组，第二次是按物料编码表分组
//        return filterSamplingTaskBoms.stream()
//                .collect(Collectors.groupingBy(ModelSamplingTaskBom::getSampleingTaskId,
//                        Collectors.groupingBy(ModelSamplingTaskBom::getMaterialCode,
//                                Collectors.groupingBy(ModelSamplingTaskBom::getColorGroupId))));
        modelSamplingTaskBomGroup.putAll(filterSamplingTaskBoms.stream()
                .collect(Collectors.groupingBy(ModelSamplingTaskBom::getSampleingTaskId,
                        Collectors.groupingBy(ModelSamplingTaskBom::getMaterialCode,
                                Collectors.groupingBy(ModelSamplingTaskBom::getColorGroupId)))));
    }


    /**
     * 设置字体样式
     *
     * @param fontSize 字体大小
     * @param bold     是否加粗
     * @param workbook 工作簿
     * @return {@link XSSFCellStyle }
     */
    private XSSFCellStyle cellStyle(int fontSize, boolean bold, String fontName, int color, XSSFWorkbook workbook) {
        // 创建字体样式
        XSSFFont font = workbook.createFont();
        font.setFontHeightInPoints((short) fontSize);
        font.setBold(bold);                    //加粗
        font.setFontName(fontName);

        if (color != -1) {
            font.setColor((short) color);
        }

        // 创建单元格样式并绑定字体
        XSSFCellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setFont(font);

        return cellStyle;
    }


    /**
     * 合并单元格
     *
     * @param sheet    表格
     * @param startRow 开始行
     * @param endRow   结束行
     * @param startCol 列开始
     * @param endCol   列结束
     */
    private void mergeCells(XSSFSheet sheet, int startRow, int endRow, int startCol, int endCol) {
        if (startRow == endRow && startCol == endCol) {
            // 单元格不需要合并，直接返回
            return;
        }
        sheet.addMergedRegion(new CellRangeAddress(startRow, endRow, startCol, endCol));
    }


    /**
     * 设置边框
     *
     * @param sheet 表格
     * @return {@link XSSFCellStyle }
     */
    private XSSFCellStyle borderStyle(XSSFSheet sheet) {
        // 创建一个具有边框的样式
        XSSFCellStyle borderStyle = sheet.getWorkbook().createCellStyle();
        borderStyle.setBorderTop(BorderStyle.THIN);      // 上边框
        borderStyle.setBorderBottom(BorderStyle.THIN);   // 下边框
        borderStyle.setBorderLeft(BorderStyle.THIN);     // 左边框
        borderStyle.setBorderRight(BorderStyle.THIN);    // 右边框


        // 将字体应用到样式
        borderStyle.setFont(setFont(sheet, "微软雅黑", 9));
        return borderStyle;
    }

    private XSSFCellStyle quantityCellStyle(XSSFWorkbook workbook, XSSFCellStyle xssfCellStyle) {
        XSSFCellStyle quantityCellStyle = workbook.createCellStyle();
        quantityCellStyle.cloneStyleFrom(xssfCellStyle);
        quantityCellStyle.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.CENTER);
        quantityCellStyle.setVerticalAlignment(org.apache.poi.ss.usermodel.VerticalAlignment.CENTER);
        quantityCellStyle.setWrapText(true);
        return quantityCellStyle;
    }


    // 设置字体
    private XSSFFont setFont(XSSFSheet sheet, String fontName, int fontSize) {
        // 创建字体并设置为微软雅黑
        XSSFFont font = sheet.getWorkbook().createFont();
        font.setFontName(fontName);                     // 设置字体为微软雅黑
        font.setFontHeightInPoints((short) fontSize);
        return font;
    }


    /**
     * 设置指定区域内的所有单元格边框
     *
     * @param sheet         Excel Sheet
     * @param startRow      起始行索引（包含）
     * @param endRow        结束行索引（包含）
     * @param startCol      起始列索引（包含）
     * @param endCol        结束列索引（包含）
     * @param xssfCellStyle 当前工作簿
     */
    public void setBorderToRegion(XSSFSheet sheet, int startRow, int endRow, int startCol, int endCol, XSSFCellStyle xssfCellStyle) {
        for (int r = startRow; r <= endRow; r++) {
            XSSFRow row = sheet.getRow(r);
            if (row == null) {
                row = sheet.createRow(r);
            }

            for (int c = startCol; c <= endCol; c++) {
                XSSFCell cell = row.getCell(c);
                if (cell == null) {
                    cell = row.createCell(c);
                }
                cell.setCellStyle(xssfCellStyle);
            }
        }
    }


    /**
     * 单元格设置样式和填充
     *
     * @param row    行
     * @param column 列
     * @param value  值
     * @param style  样式
     */
    private void createStyledCell(XSSFRow row, int column, String value, XSSFCellStyle style) {
        XSSFCell cell = row.createCell(column);
        cell.setCellValue(value);
        if (style != null) {
            cell.setCellStyle(style);
        }

    }

    private static class CustomModelCodeComparator implements Comparator<String> {

        @Override
        public int compare(String o1, String o2) {
            int len1 = o1.length();
            int len2 = o2.length();
            int minLen = Math.min(len1, len2);

            for (int i = 0; i < minLen; i++) {
                char c1 = o1.charAt(i);
                char c2 = o2.charAt(i);

                if (c1 == c2) {
                    continue;
                }

                // 获取小写版本用于通用比较
                char lc1 = Character.toLowerCase(c1);
                char lc2 = Character.toLowerCase(c2);

                // 如果是同一个字母但大小写不同（例如 'a' 和 'A'），处理特殊情况
                if (lc1 == lc2) {
                    // 小写排在前面
                    return Character.isLowerCase(c1) ? -1 : 1;
                }

                // 如果是不同的字母或数字，则不区分大小写进行比较
                // 这样做也能正确处理数字与字母的比较，因为数字不受影响
                int result = Character.compare(lc1, lc2);
                if (result != 0) {
                    return result;
                }
            }

            // 如果一个字符串是另一个的前缀，则短的排在前面
            return Integer.compare(len1, len2);
        }
    }


    /**
     * 查询款式打样任务阶段阶段下拉框
     *
     * @param queryDto 查询DTO
     * @return {@link List }<{@link Column }>
     */
    @Override
    public List<Column> queryOptionStage(ModelSamplingTaskQueryDto queryDto) {
        // 查询款式信息
        ModelViewDto modelViewDto = productModelClient.queryById(queryDto.getModelId());
        if (modelViewDto == null) {
            return null;
        }

        queryDto.setSortColumn("+create_time");
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelSamplingTasks)) {
            return null;
        }

        String stageName = modelViewDto.getStageDictionaryDetailName();
        List<Column> columns = new ArrayList<>();

        for (ModelSamplingTask samplingTask : modelSamplingTasks) {
            Column column = new Column();
            column.setCode(samplingTask.getFrequency());
            column.setName(stageColumnName(stageName, samplingTask.getFrequency()));
            columns.add(column);
        }

        return columns;
    }

    /**
     * 确认面辅料收货
     *
     * @param putVo PutVo
     * @return boolean
     */
    @Override
    public boolean fabricConfirm(ModelSamplingTaskPutVo putVo) {
        if (StrUtil.isBlank(putVo.getModelId())) {
            throw new ServiceException("款式id未传");
        }
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryByModel(ModelSamplingTaskQueryDto.builder().modelId(putVo.getModelId()).id(putVo.getSamplingTaskId()).build());
        if (ObjectUtil.isEmpty(modelSamplingTask)) {
            throw new ServiceException("当前款找不到对应任务");
        }
        //防止下面用到
        putVo.setSamplingTaskId(modelSamplingTask.getId());

        // 查询当前打样任务的流程节点配置
        List<ModelSamplingTaskProocessGetVo> modelSamplingTaskProocessGetVos = modelSamplingTaskProocessService.queryList(ModelSamplingTaskProocessQueryDto.builder()
                .sampleingTaskId(modelSamplingTask.getId()).build());


        if (CollUtil.isEmpty(putVo.getColorGroupIdList())) {
            throw new ServiceException("请选择颜色组");
        }

        //查询款式色组信息
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelId(putVo.getModelId()).build());
        if (CollUtil.isEmpty(modelColourGroupViewDtos)) {
            throw new ServiceException("查询不到货号信息");
        }
        Map<String, ModelColourGroupViewDto> colourGroupMap = modelColourGroupViewDtos.stream().collect(Collectors.toMap(ModelColourGroupViewDto::getId, Function.identity()));


        ModelSamplingTaskProocessGetVo sampleingTaskProocessGetVo;
        // 更新打样任务流程节点完成
        // 面料齐套
        if (putVo.getFabricStatus() != null && putVo.getFabricStatus().equals(1)) {
            sampleingTaskProocessGetVo = modelSamplingTaskProocessGetVos.stream().filter(m -> "面料收货".equals(m.getProcessName())).findFirst().orElse(null);
        } else if (putVo.getAccessoriesStatus() != null && putVo.getAccessoriesStatus().equals(1)) {
            // 辅料齐套
            sampleingTaskProocessGetVo = modelSamplingTaskProocessGetVos.stream().filter(m -> "辅料收货".equals(m.getProcessName())).findFirst().orElse(null);
        } else {
            sampleingTaskProocessGetVo = null;
        }


        ModelSamplingTaskModifyDto taskModifyDto = ModelSamplingTaskModifyDto
                .builder()
                .id(modelSamplingTask.getId())
//                .fabricStatus(putVo.getFabricStatus())
//                .accessoriesStatus(putVo.getAccessoriesStatus())
                .kittingTime(LocalDateTime.now()).updateTime(LocalDateTime.now())
                .updater(LoginHelper.getUserId())
                .updateName(LoginHelper.getNickname())
                .build();
        // 更新流程节点完成或者进行中
        handleUpdateProcessStatus(putVo, sampleingTaskProocessGetVo, colourGroupMap, modelColourGroupViewDtos, taskModifyDto);

        return modelSamplingTaskBiz.update(taskModifyDto);
    }

    @Override
    public Boolean modelAddSyncTaskBatchAdd(ModelSamplingTaskAddDto taskAddDto) {
        if (StrUtil.isNotBlank(taskAddDto.getModelId())) {
            //查询款式
            ModelViewDto modelViewDto = productModelClient.queryById(taskAddDto.getModelId());
            if (modelViewDto == null) {
                return false;
            }
            //处理新增任务
            return handleAddTask(taskAddDto.getModelId(), taskAddDto.getSyncStatus(), modelViewDto);
        } else if (CollUtil.isNotEmpty(taskAddDto.getModelIdList())) {
            List<String> modelIdList = taskAddDto.getModelIdList();
            log.info("批量新增任务:modelIdList:{}", modelIdList);

            //批量新增打样任务
            modelIdList.forEach(modelId -> {
                //查询款式
                ModelViewDto modelViewDto = productModelClient.queryById(modelId);
                if (modelViewDto == null) {
                    return;
                }
                handleAddTask(modelId, taskAddDto.getSyncStatus(), modelViewDto);
            });

        }

        //UpdateModelIdList() 和 ModelIdList是有可能并存的
        if (CollUtil.isNotEmpty(taskAddDto.getUpdateModelIdList())) {
            log.info("批量更新任务:updateModelIdList:{}", taskAddDto.getUpdateModelIdList());
            //更新款式任务信息
            this.modelUpdateSyncTaskBatch(ModelSamplingTaskModifyDto.builder().modelIdList(taskAddDto.getUpdateModelIdList()).build());
        }

        return true;
    }

    @Override
    public Boolean handleAddTask(String modelId, Boolean syncStatus, ModelViewDto modelViewDto) {
        //查询模板数据
        RestResult<ObjectNode> nodeRestResult = modelDetailSizeService.queryDetailSizeTemplate(ModelDetailSizeQueryVo.builder()
                .modelId(modelId)
                .build());
        ObjectNode objectNode = nodeRestResult.getBody();
        JsonNode tableConfig = objectNode.get("tableConfig");
        if (tableConfig == null) {
            return false;
        }

        ModelSamplingTaskChaseOrderPostVo orderPostVo = ModelSamplingTaskChaseOrderPostVo
                .builder()
                .modelId(modelViewDto.getId())
                .modelCode(modelViewDto.getModelCode())
                .repeatType(Boolean.FALSE)
                .chaseOrder(modelViewDto.getUrgentFlag() == null ? Boolean.FALSE : modelViewDto.getUrgentFlag())
                .param(objectNode)
                .deliveryTime(modelViewDto.getDeliveryDate())
                .syncStatus(syncStatus)
                .build();

        return syncDevelopOrderAdd(orderPostVo);
    }

    @Override
    public Boolean modelUpdateSyncTaskBatch(ModelSamplingTaskModifyDto modifyDto) {
        //更新款式细码
        if (CollUtil.isEmpty(modifyDto.getModelIdList())) {
            return true;
        }

        //查询款式
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modifyDto.getModelIdList()).build());
        if (CollUtil.isEmpty(modelViewDtos)) {
            return false;
        }
        //查询货号
        List<ModelColourGroupViewDto> colourGroupViewDtos = modelColourGroupClient.queryList(ModelColourGroupQueryDto.builder()
                .modelIdList(modifyDto.getModelIdList())
                .build());

        if (CollUtil.isEmpty(colourGroupViewDtos)) {
            log.info("查询不到货号,不处理,款式id:{}", modifyDto.getModelIdList());
            return false;
        }
        Map<String, List<ModelColourGroupViewDto>> modelColourGroup = colourGroupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId));


        //查询任务(只更新第一次数据)
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder()
                .frequency(1)
                .modelIdList(modifyDto.getModelIdList())
                .build());
        //任务列表
        Map<String, ModelSamplingTask> samplingTaskMap;
        //查询任务细码货号表
        Map<String, List<ModelDevelopOrderGroup>> taskIdAndDevelopGroup;
        //流程
        Map<String, ModelSamplingTaskProocess> samplingTaskProocessMap;
        if (CollUtil.isNotEmpty(modelSamplingTasks)) {
            //任务列表
            samplingTaskMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getModelId, Function.identity(), (k1, k2) -> k2));
            //任务细码货号表
            List<ModelDevelopOrderGroup> developOrderGroups = modelDevelopOrderGroupBiz.queryList(ModelDevelopOrderGroupQueryDto.builder()
                    .sampleingTaskIdList(modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList())
                    .build());
            if (CollUtil.isNotEmpty(developOrderGroups)) {
                taskIdAndDevelopGroup = developOrderGroups.stream().collect(Collectors.groupingBy(ModelDevelopOrderGroup::getSampleingTaskId));
            } else {
                taskIdAndDevelopGroup = new HashMap<>();
            }
            //查询裁剪流程状态
            List<ModelSamplingTaskProocess> taskProocessList = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder()
                    .processCode(DataProcessConfigType.CROP.getCode())
                    .sampleingTaskIdList(modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList())
                    .build());
            samplingTaskProocessMap = taskProocessList.stream().collect(Collectors.toMap(ModelSamplingTaskProocess::getSampleingTaskId, Function.identity()));
        } else {
            samplingTaskMap = new HashMap<>();
            taskIdAndDevelopGroup = new HashMap<>();
            samplingTaskProocessMap = new HashMap<>();
        }


        //校验任务
        Boolean syncStatus = true;

        for (ModelViewDto modelViewDto : modelViewDtos) {

            //校验是否有开发订单，没用则新增，有则更新
            if (samplingTaskMap.containsKey(modelViewDto.getId())) {
                log.info("更新任务,款式id:{}", modelViewDto.getId());
                //更新
                ModelSamplingTask modelSamplingTask = samplingTaskMap.get(modelViewDto.getId());
                //处理更新任务数据
                syncStatus = handleUpdateTask(modelViewDto, taskIdAndDevelopGroup, modelSamplingTask, modelColourGroup.get(modelViewDto.getId()), samplingTaskProocessMap);
            } else {

                log.info("新增任务,款式id:{}", modelViewDto.getId());
                //新增开发订单
                handleAddTask(modelViewDto.getId(), Boolean.TRUE, modelViewDto);
            }
        }

        return syncStatus;
    }


    private void handleUpdateProcessStatus(ModelSamplingTaskPutVo putVo, ModelSamplingTaskProocessGetVo sampleingTaskProocessGetVo, Map<String, ModelColourGroupViewDto> colourGroupMap, List<ModelColourGroupViewDto> modelColourGroupViewDtos, ModelSamplingTaskModifyDto taskModifyDto) {
        if (sampleingTaskProocessGetVo != null) {

            //插入对应货号流程节点确定数据
            List<NodeOperationRecordAddDto> recordAddDtos = new ArrayList<>();
            putVo.getColorGroupIdList().forEach(colorGroupId -> {
                ModelColourGroupViewDto colourGroupViewDto = colourGroupMap.get(colorGroupId);
                NodeOperationRecordAddDto nodeOperationRecordAddDto = NodeOperationRecordAddDto.builder()
                        .sampleingTaskId(sampleingTaskProocessGetVo.getSampleingTaskId())
                        .colorGroupId(colorGroupId)
                        .colourArticleNo(colourGroupViewDto.getColourArticleNo())
                        .colorGroupName(colourGroupViewDto.getColourDetails())
                        .taskProocessId(sampleingTaskProocessGetVo.getDataProcessConfigId())
                        .taskProcessName(sampleingTaskProocessGetVo.getProcessName())
                        .completionTime(LocalDateTime.now())
                        .modelId(putVo.getModelId())
//                        .dataProcessConfigId(sampleingTaskProocessGetVo.getDataProcessConfigId())
                        .build();
                recordAddDtos.add(nodeOperationRecordAddDto);
            });
            nodeOperationRecordBiz.batchAdd(recordAddDtos);


            //获取已经确认的货号
            List<NodeOperationRecord> nodeOperationRecords = nodeOperationRecordBiz.queryList(NodeOperationRecordQueryDto
                    .builder()
                    .sampleingTaskId(sampleingTaskProocessGetVo.getSampleingTaskId())
                    .taskProocessId(sampleingTaskProocessGetVo.getDataProcessConfigId())
                    .build());

            List<String> colorGroupIdList = nodeOperationRecords.stream().map(NodeOperationRecord::getColorGroupId).distinct().toList();
            if (colorGroupIdList.size() == modelColourGroupViewDtos.size()) {
                ModelSamplingTaskProocessPutVo proocessPutVo = ModelSamplingTaskProocessPutVo.builder()
                        .id(sampleingTaskProocessGetVo.getId()).build();
                //对应流程全部货号已完成，进入下一节点
                modelSamplingTaskProocessService.complete(proocessPutVo);

                //已齐套数据
                if (putVo.getFabricStatus() != null && putVo.getFabricStatus().equals(1)) {
                    taskModifyDto.setFabricStatus(1);
                } else if (putVo.getAccessoriesStatus() != null && putVo.getAccessoriesStatus().equals(1)) {
                    taskModifyDto.setAccessoriesStatus(1);
                }
            } else {
                //更新为进行中
                modelSamplingTaskProocessBiz.updateById(ModelSamplingTaskProocess.builder().modelTaskFlag(SamplingTaskProocessStatus.HAVE.getCode()).id(sampleingTaskProocessGetVo.getId()).build());
                //部分齐套数据数据
                if (putVo.getFabricStatus() != null && putVo.getFabricStatus().equals(1)) {
                    taskModifyDto.setFabricStatus(2);
                } else if (putVo.getAccessoriesStatus() != null && putVo.getAccessoriesStatus().equals(1)) {
                    taskModifyDto.setAccessoriesStatus(2);
                }
            }
        }
    }

    /**
     * 更新订单细码数据
     *
     * @param modelViewDto
     * @param taskIdAndDevelopGroup
     * @param modelSamplingTask
     * @param colourGroupViewDtos
     * @param samplingTaskProocessMap
     * @return
     */
    public Boolean handleUpdateTask(ModelViewDto modelViewDto, Map<String, List<ModelDevelopOrderGroup>> taskIdAndDevelopGroup, ModelSamplingTask modelSamplingTask, List<ModelColourGroupViewDto> colourGroupViewDtos, Map<String, ModelSamplingTaskProocess> samplingTaskProocessMap) {


        if (CollUtil.isEmpty(colourGroupViewDtos)) {
            //没有货号不处理数据
            return false;
        }

        Boolean syncStatus;
        //未确认订单细码能删除全部细码
        List<ModelDevelopOrderGroup> modelDevelopOrderGroups = Optional.ofNullable(taskIdAndDevelopGroup.get(modelSamplingTask.getId()))
                .orElse(Collections.emptyList());
        Map<String, ModelDevelopOrderGroup> developOrderGroupMap = modelDevelopOrderGroups.stream()
                .collect(Collectors.toMap(ModelDevelopOrderGroup::getArticleNo, Function.identity(), (m1, m2) -> m1));


        //新增货号颜色
        AtomicBoolean addNewColour = new AtomicBoolean(Boolean.FALSE);
        //校验任务未全部确认
        colourGroupViewDtos.forEach(colourGroupViewDto -> {
            //获取色组
            if (!developOrderGroupMap.containsKey(colourGroupViewDto.getColourArticleNo())) {
                //新增戏码
                //新增开发订单货号信息
                ModelDevelopOrderGroupAddDto groupAddDto = ModelDevelopOrderGroupAddDto.builder()
                        .colorGroupId(colourGroupViewDto.getId())
                        .articleNo(colourGroupViewDto.getColourArticleNo())
                        .colorName(colourGroupViewDto.getColourDetails())
                        .modelId(colourGroupViewDto.getModelId())
                        .confirmStatus(Boolean.FALSE)
                        .modelCode(modelSamplingTask.getModelCode())
                        .sampleingTaskId(modelSamplingTask.getId())
                        .knitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode())
                        .businessPieceId(modelViewDto.getBusinessPieceId())
                        .seriesName(modelViewDto.getSeriesName())
                        .productLine(modelViewDto.getProductLine())
                        .build();
                modelDevelopOrderGroupBiz.add(groupAddDto);


                //新增货号
                addNewColour.set(Boolean.TRUE);
            }
            //删除key值
            developOrderGroupMap.remove(colourGroupViewDto.getColourArticleNo());
        });


        //更新最新货号颜色
        if (addNewColour.get()) {
            //修改最新的款式货号至任务货号字段中
            List<String> articleNoList = new ArrayList<>();
            List<String> colourIdList = new ArrayList<>();
            colourGroupViewDtos.stream().sorted(Comparator.comparing(ModelColourGroupViewDto::getColourArticleNo)).forEach(colourGroupViewDto -> {
                articleNoList.add(colourGroupViewDto.getColourArticleNo());
                colourIdList.add(colourGroupViewDto.getId());
            });
            modelSamplingTaskBiz.updateById(ModelSamplingTask.builder().id(modelSamplingTask.getId()).articleNo(String.join(",", articleNoList)).colorGroupId(String.join(",", colourIdList)).build());

        }


        //删除对应的货号
        if (CollUtil.isNotEmpty(developOrderGroupMap)) {
            //已确认细码、未确认裁剪可删除需要删除的细码货号、以及bom
            ModelSamplingTaskProocess samplingTaskProocess = samplingTaskProocessMap.get(modelSamplingTask.getId());
            //校验任务是否确认 (任务未确认 或 任务确认未确认开始裁剪)
            if (modelSamplingTask.getTaskStatus().equals(1)
                    || (modelSamplingTask.getTaskStatus().equals(2)
                    && samplingTaskProocess.getModelTaskFlag().equals(SamplingTaskProocessStatus.HAVE.getCode()))) {
                //未确认细码直接删除
                List<String> deleteDevelopGroupIdList = developOrderGroupMap.values().stream().map(ModelDevelopOrderGroup::getId).toList();
                modelDevelopOrderGroupBiz.removeBatchByIds(deleteDevelopGroupIdList);
            }
        }

        //删除taskBom  -》 全删
        QueryWrapper<ModelSamplingTaskBom> bomQueryWrapper = new QueryWrapper<>();
        bomQueryWrapper.eq("sampleing_task_id", modelSamplingTask.getId());
        modelSamplingTaskBomBiz.remove(bomQueryWrapper);

        //这段逻辑和下面bom逻辑不要调换，再测试环境中调换一直报错，没复现出原因
        if (modelViewDto.getSourceType().equals(Source.ZZMES.getCode())) {
            //赞助来源需要特殊处理样衣数据
            List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelId(modelSamplingTask.getModelId()).build());
            if (CollUtil.isNotEmpty(modelDetailSizes)) {
                //过滤任务id空的，因为在product模块查询的时候已经插入初始任务id为空的数据了
                List<ModelDetailSize> detailSizeList = modelDetailSizes.stream().filter(m -> StrUtil.isBlank(m.getSampleingTaskId())).toList();
                if (CollUtil.isNotEmpty(detailSizeList)) {
                    detailSizeList.forEach(m -> m.setSampleingTaskId(modelSamplingTask.getId()));
                    modelDetailSizeBiz.updateBatchById(detailSizeList);
                }
            }
        } else {
            //查询样衣细码数据，删除历史
            List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).modelId(modelSamplingTask.getModelId()).build());
            if (CollUtil.isEmpty(modelDetailSizes)) {
                //同步更新最新样衣数量
                modelDetailSizeService.syncDetailSizeByTask(modelViewDto, modelSamplingTask);
            }
        }

        //任务bom、印绣花新增同步
        syncStatus = modelSamplingTaskBomService.syncTaskBom(ModelSamplingTaskBomModifyDto.builder()
                .modelId(modelSamplingTask.getModelId())
                .build());

        return syncStatus;
    }


    /**
     * 构建列名
     *
     * @param stageName 阶段名称
     * @param frequency 复版
     * @return {@link String }
     */
    private String stageColumnName(String stageName, Integer frequency) {
        return stageName + Optional.ofNullable(frequency)
                .filter(freq -> freq > 1)
                .map(freq -> "(" + (freq - 1) + ")")
                .orElse("");
    }


}
