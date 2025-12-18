package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.data.client.DataProcessConfigClient;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.pdm.SamplingTaskProocessStatus;
import com.cnatii.mom.common.enums.pdm.SamplingTaskStatus;
import com.cnatii.mom.common.enums.pdm.SeamingReportStatus;
import com.cnatii.mom.common.enums.pdm.SeamingReportUserSummaryWagesType;
import com.cnatii.mom.common.enums.product.PreJobStatus;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAllocationAddDto;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportAddDto;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportUserSummaryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanItemModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportViewDto;
import com.cnatii.mom.common.product.client.PreJobClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.mapper.SeamingReportMapper;
import com.cnatii.mom.pdm.service.ModelBarcodeService;
import com.cnatii.mom.pdm.service.ModelSamplingTaskAllocationService;
import com.cnatii.mom.pdm.service.ModelSamplingTaskProocessService;
import com.cnatii.mom.pdm.service.SeamingReportService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskProocessPutVo;
import com.cnatii.mom.pdm.vo.output.ModelBarcodeGetVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportAndBarcodeGetVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportExportVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportGetVo;
import com.cnatii.mom.pdm.vo.query.ModelBarcodeQueryVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 缝制报工表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class SeamingReportServiceImpl implements SeamingReportService {
    private final DataProcessConfigClient dataProcessConfigClient;
    private final ModelSamplingTaskBiz modelSamplingTaskBiz;
    private final ModelBarcodeService modelBarcodeService;
    private final SeamingReportBiz seamingReportBiz;
    private final SewingPickMaterialBiz sewingPickMaterialBiz;
    private final AccountUserClient accountUserClient;
    private final ModelSamplingTaskAllocationService modelSamplingTaskAllocationService;
    private final ModelSamplingTaskAllocationBiz modelSamplingTaskAllocationBiz;
    private final ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;
    private final ModelSamplingTaskProocessService modelSamplingTaskProocessService;
    private final WorkTeamPersonBiz workTeamPersonBiz;
    private final WorkTeamBiz workTeamBiz;
    private final ModelDetailSizeBiz modelDetailSizeBiz;
    private final SeamingReportUserSummaryBiz seamingReportUserSummaryBiz;
    private final SeamingReportUserSummaryHoursWagesBiz summaryHoursWagesBiz;
    @Resource
    private SchedulingPlanItemBiz schedulingPlanItemBiz;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private ModelDetailBarcodeBiz modelDetailBarcodeBiz;
    @Resource
    private ModelBarcodeBiz modelBarcodeBiz;
    @Resource
    private PreJobClient preJobClient;
    /**
     * 缝制名称固定,查询基础数据然后获取节点
     */
    private final String seamingProcessName = "缝制";

    @Override
    public List<SeamingReportAndBarcodeGetVo> querySewReportList(SeamingReportQueryVo querySeamingReportVo) {
        //判断是否是扫码过来的数据
        if (StrUtil.isNotBlank(querySeamingReportVo.getModelBarcodeId())) {
            return getSeamingReportAndBarcodeGetVos(querySeamingReportVo);
        }
        //查询流程配置当前登录用户负责的(进行中、待生产)
        ModelSamplingTaskQueryDto taskQueryDto = ModelSamplingTaskQueryDto.builder()
                .samplingStatusList(Arrays.asList(SamplingTaskStatus.PREPARE.getCode(), SamplingTaskStatus.WAIT.getCode(), SamplingTaskStatus.HAVE.getCode()))
                .repeatType(querySeamingReportVo.getRepeatType())
                .likeModelCode(querySeamingReportVo.getModelCode()).build();

        //currentProcessNode(dataProcessConfigId)
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(taskQueryDto);
        if (CollUtil.isEmpty(modelSamplingTasks)) {
            return null;
        }
        //根据款式id查询对应的报工数据
        ModelBarcodeQueryVo barcodeQueryVo = ModelBarcodeQueryVo.builder().modelCode(querySeamingReportVo.getModelCode()).build();
        if (querySeamingReportVo.getRepeatType() != null){
            barcodeQueryVo.setSampleingTaskIdList(modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList());
        }
        List<ModelBarcodeGetVo> barcodeGetVos = modelBarcodeService.queryList(barcodeQueryVo);
        if (CollUtil.isEmpty(barcodeGetVos)) {
            return null;
        }
        // 过滤分配人员不为空的数据
        barcodeGetVos = barcodeGetVos.stream().filter(modelBarcode -> StrUtil.isNotBlank(modelBarcode.getAssignEmployees())).toList();
        Map<String, List<AccountUserViewDto>> accoutUserViewDtoMap = getUserViewDtoMap(barcodeGetVos);
        //款式和任务号
        Map<String, ModelSamplingTask> modelIdAndTaskMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));
        List<SeamingReportAndBarcodeGetVo> reportAndBarcodeGetVos = BeanUtil.copyToList(barcodeGetVos, SeamingReportAndBarcodeGetVo.class);
        List<SeamingReportAndBarcodeGetVo> seamingReportAndBarcodeGetVos = initReportAndBarcodeGetVos(reportAndBarcodeGetVos, modelIdAndTaskMap, accoutUserViewDtoMap, querySeamingReportVo);

        //获取报工和条码数据(初始化)
        return seamingReportAndBarcodeGetVos;
    }

    @Override
    public List<SeamingReportAndBarcodeGetVo> taQueryReportList(SeamingReportQueryVo querySeamingReportVo) {
        if (StrUtil.isNotBlank(querySeamingReportVo.getModelSampleNo())) {
            // 查询样衣码
            List<ModelDetailBarcode> modelDetailBarcodeList = modelDetailBarcodeBiz.queryList(ModelDetailBarcodeQueryDto.builder()
                    .likeSampleNo(querySeamingReportVo.getModelSampleNo())
                    .build());
            if (CollUtil.isEmpty(modelDetailBarcodeList)) {
                throw new ServiceException("样衣码不存在");
            }

            List<String> modelBarcodeIdList = modelDetailBarcodeList.stream().map(ModelDetailBarcode::getModelBarcodeId).filter(Objects::nonNull).distinct().toList();
            if (CollUtil.isEmpty(modelBarcodeIdList)) {
                return null;
            }
            querySeamingReportVo.setDetailSizeStatus(Boolean.TRUE);
            querySeamingReportVo.setModelBarcodeIdList(modelBarcodeIdList);
            return getSeamingReportAndBarcodeGetVoList(querySeamingReportVo);
        }

        //判断是否是扫码过来的数据
        if (StrUtil.isNotBlank(querySeamingReportVo.getModelBarcodeId())) {
            querySeamingReportVo.setDetailSizeStatus(Boolean.TRUE);
            return getSeamingReportAndBarcodeGetVos(querySeamingReportVo);
        }
        //查询所以未完成的缝制任务流程
        List<ModelSamplingTaskProocess> samplingTaskProocesses = null;
        if (querySeamingReportVo.getRepeatType()!= null){
            List<ModelSamplingTaskProocessViewDto> taskProocessViewDtos = modelSamplingTaskProocessBiz.queryTaskAndProocessList(ModelSamplingTaskProocessQueryDto.builder().repeatType(querySeamingReportVo.getRepeatType()).processCode(DataProcessConfigType.SEWING.getCode()).neModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode()).build());
            samplingTaskProocesses = BeanUtil.copyToList(taskProocessViewDtos, ModelSamplingTaskProocess.class);
        }else {
            samplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().processCode(DataProcessConfigType.SEWING.getCode()).neModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode()).build());
        }
        if (CollUtil.isEmpty(samplingTaskProocesses)) {
            //没有待完成
            return null;
        }
        //先查询缝制任务，再查询任务id,可以尽可能查询较小数据
        List<String> sampleingTaskIdList = samplingTaskProocesses.stream().map(ModelSamplingTaskProocess::getSampleingTaskId).distinct().toList();
        //查询分配的任务(查询分配给当前用户的任务)
        List<ModelSamplingTaskAllocation> samplingTaskAllocations = modelSamplingTaskAllocationBiz.queryList(ModelSamplingTaskAllocationQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).personId(LoginHelper.getUserId()).build());
        if (CollUtil.isEmpty(samplingTaskAllocations)) {
            return null;
        }
        Map<String, ModelSamplingTaskProocess> samplingTaskProocessMap = samplingTaskProocesses.stream().collect(Collectors.toMap(ModelSamplingTaskProocess::getSampleingTaskId, Function.identity(), (k1, k2) -> k2));

        //查询任务
        ModelSamplingTaskQueryDto taskQueryDto = ModelSamplingTaskQueryDto.builder()
                .idList(samplingTaskAllocations.stream().map(ModelSamplingTaskAllocation::getSampleingTaskId).toList())
                .stageDictionaryDetailCode(querySeamingReportVo.getStageDictionaryDetailCode())
                .repeatType(querySeamingReportVo.getRepeatType())
                .build();
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(taskQueryDto);
        if (CollUtil.isEmpty(modelSamplingTasks)) {
            return null;
        }
        //根据款式id查询对应的报工数据
        List<String> taskIdList = modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList();
        List<ModelBarcodeGetVo> barcodeGetVos = modelBarcodeService.queryList(ModelBarcodeQueryVo.builder()
                .sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isEmpty(barcodeGetVos)) {
            return null;
        }

        // 过滤分配人员不为空的数据(新逻辑这里没有数据，为了兼容老逻辑这里查询赋值)
        barcodeGetVos.forEach(f -> f.setAssignEmployees(LoginHelper.getUserId()));
        Map<String, List<AccountUserViewDto>> accoutUserViewDtoMap = getUserViewDtoMap(barcodeGetVos);
        //款式和任务号
        Map<String, ModelSamplingTask> modelIdAndTaskMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));
        List<SeamingReportAndBarcodeGetVo> reportAndBarcodeGetVos = BeanUtil.copyToList(barcodeGetVos, SeamingReportAndBarcodeGetVo.class);

        reportAndBarcodeGetVos.forEach(f -> {
            ModelSamplingTaskProocess samplingTaskProocess = samplingTaskProocessMap.get(f.getSampleingTaskId());
            if (samplingTaskProocess != null && samplingTaskProocess.getActualStartTime() == null) {
                f.setStartProduction(false);
            } else {
                f.setStartProduction(true);
            }
        });
        //查询数量类型
        querySeamingReportVo.setDetailSizeStatus(Boolean.TRUE);

        //获取报工和条码数据(初始化)
        return initReportAndBarcodeGetVos(reportAndBarcodeGetVos, modelIdAndTaskMap, accoutUserViewDtoMap, querySeamingReportVo);
    }


    /**
     * 获取接缝报告和条形码获取vos
     *
     * @param querySeamingReportVo 查询接缝报告vo
     * @return {@link List }<{@link SeamingReportAndBarcodeGetVo }>
     * @author lifuhao
     * @date 2024/12/03 14:44:18
     */
    private List<SeamingReportAndBarcodeGetVo> getSeamingReportAndBarcodeGetVos(SeamingReportQueryVo querySeamingReportVo) {
        ModelBarcodeGetVo barcodeGetVo = modelBarcodeService.queryModelBarcode(ModelBarcodeQueryDto.builder().id(querySeamingReportVo.getModelBarcodeId()).build());
        if (ObjectUtil.isEmpty(barcodeGetVo)) {
            throw new ServiceException("当前二维码不存在,请查看是否被删除");
        }
        //校验当前款是否已生成任务(如果是扫码的话，不需要校验当前登录人)
        ModelSamplingTaskQueryDto taskQueryDto = ModelSamplingTaskQueryDto.builder().id(barcodeGetVo.getSampleingTaskId()).build();
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryByModel(taskQueryDto);
        if (ObjectUtil.isEmpty(modelSamplingTask)) {
            throw new ServiceException("当前款式未生成任务");
        }

        List<ModelBarcodeGetVo> modelBarcodeGetVos = modelBarcodeService.queryList(ModelBarcodeQueryVo.builder()
                .sampleingTaskId(barcodeGetVo.getSampleingTaskId()).build());
        if (CollUtil.isEmpty(modelBarcodeGetVos)) {
            return null;
        }
        // 过滤分配人员不为空的数据
        if (querySeamingReportVo.getDetailSizeStatus() == null || querySeamingReportVo.getDetailSizeStatus() == Boolean.FALSE) {
            modelBarcodeGetVos = modelBarcodeGetVos.stream().filter(modelBarcode -> StrUtil.isNotBlank(modelBarcode.getAssignEmployees())).toList();

        }
        Map<String, List<AccountUserViewDto>> accoutUserViewDtoMap = getUserViewDtoMap(modelBarcodeGetVos);
        //查询缝制流程数据
        ModelSamplingTaskProocess samplingTaskProocess = modelSamplingTaskProocessBiz.queryByModel(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(barcodeGetVo.getSampleingTaskId()).processCode(DataProcessConfigType.SEWING.getCode()).build());


        //返回操作
        Map<String, ModelSamplingTask> modelIdAndTaskMap = new HashMap<>();
        modelIdAndTaskMap.put(modelSamplingTask.getId(), modelSamplingTask);
        List<SeamingReportAndBarcodeGetVo> reportAndBarcodeGetVos = BeanUtil.copyToList(modelBarcodeGetVos, SeamingReportAndBarcodeGetVo.class);

        reportAndBarcodeGetVos.forEach(f -> {
            f.setStartProduction(samplingTaskProocess == null || samplingTaskProocess.getActualStartTime() != null);
        });

        initReportAndBarcodeGetVos(reportAndBarcodeGetVos, modelIdAndTaskMap, accoutUserViewDtoMap, querySeamingReportVo);
        return reportAndBarcodeGetVos;
    }


    private List<SeamingReportAndBarcodeGetVo> getSeamingReportAndBarcodeGetVoList(SeamingReportQueryVo querySeamingReportVo) {
        List<String> modelBarcodeIdList = querySeamingReportVo.getModelBarcodeIdList();
        List<ModelBarcodeGetVo> barcodeGetVoList = modelBarcodeService.queryList(ModelBarcodeQueryVo.builder().idList(modelBarcodeIdList).build());
        if (CollUtil.isEmpty(barcodeGetVoList)) {
            throw new ServiceException("当前二维码不存在,请查看是否被删除");
        }

        //校验当前款是否已生成任务(如果是扫码的话，不需要校验当前登录人)
        List<String> sampleingTaskIdList = barcodeGetVoList.stream()
                .map(ModelBarcodeGetVo::getSampleingTaskId)
                .filter(ObjectUtil::isNotEmpty).
                distinct()
                .toList();

        ModelSamplingTaskQueryDto taskQueryDto = ModelSamplingTaskQueryDto.builder().repeatType(querySeamingReportVo.getRepeatType()).idList(sampleingTaskIdList).build();
        List<ModelSamplingTask> modelSamplingTaskList = modelSamplingTaskBiz.queryList(taskQueryDto);
        if (CollUtil.isEmpty(modelSamplingTaskList)) {
            throw new ServiceException("当前款式未生成任务");
        }

        //过滤查询对应的复版数据
        List<String> filterTaskIdList = modelSamplingTaskList.stream().map(ModelSamplingTask::getId).toList();

        List<ModelBarcodeGetVo> modelBarcodeGetVos = modelBarcodeService.queryList(ModelBarcodeQueryVo.builder().sampleingTaskIdList(filterTaskIdList).build());
        if (CollUtil.isEmpty(modelBarcodeGetVos)) {
            throw new ServiceException("当前样衣码，查询不到对应的款条码");

        }

        if (querySeamingReportVo.getDetailSizeStatus() == null || !querySeamingReportVo.getDetailSizeStatus()) {
            modelBarcodeGetVos = modelBarcodeGetVos.stream().filter(modelBarcode -> StrUtil.isNotBlank(modelBarcode.getAssignEmployees())).toList();
        }

        Map<String, List<AccountUserViewDto>> accoutUserViewDtoMap = getUserViewDtoMap(modelBarcodeGetVos);

        List<ModelSamplingTaskProocess> samplingTaskProocessList = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder()
                .sampleingTaskIdList(filterTaskIdList)
                .processCode(DataProcessConfigType.SEWING.getCode())
                .build());

        Map<String, ModelSamplingTaskProocess> samplingTaskProocessMap = samplingTaskProocessList.stream()
                .collect(Collectors.toMap(ModelSamplingTaskProocess::getSampleingTaskId, Function.identity(), (k1, k2) -> k2));

        //返回操作
        List<SeamingReportAndBarcodeGetVo> reportAndBarcodeGetVos = BeanUtil.copyToList(modelBarcodeGetVos, SeamingReportAndBarcodeGetVo.class);
        Map<String, ModelSamplingTask> modelIdAndTaskMap = modelSamplingTaskList.stream().collect(Collectors.toMap(ModelSamplingTask::getId, modelSamplingTask -> modelSamplingTask));
        reportAndBarcodeGetVos.forEach(f -> {
            // BUG修复：从Map中获取对应任务的流程状态
            ModelSamplingTaskProocess samplingTaskProocess = samplingTaskProocessMap.get(f.getSampleingTaskId());
            f.setStartProduction(!(samplingTaskProocess != null && samplingTaskProocess.getActualStartTime() == null));
        });

        return initReportAndBarcodeGetVos(reportAndBarcodeGetVos, modelIdAndTaskMap, accoutUserViewDtoMap, querySeamingReportVo);
    }

    private Map<String, List<AccountUserViewDto>> getUserViewDtoMap(List<ModelBarcodeGetVo> modelBarcodeGetVos) {
        // 获取分配员工id
        List<String> userIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelBarcodeGetVos)) {
            for (ModelBarcodeGetVo modelBarcodeGetVo : modelBarcodeGetVos) {
                if (StrUtil.isNotBlank(modelBarcodeGetVo.getAssignEmployees())) {
                    userIdList.addAll(Arrays.stream(modelBarcodeGetVo.getAssignEmployees().split(",")).toList());
                }
            }
        }
        // 获取分配员工信息
        Map<String, List<AccountUserViewDto>> accoutUserViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(userIdList)) {
            List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
            if (CollUtil.isNotEmpty(accountUserViewDtos)) {
                accoutUserViewDtoMap = accountUserViewDtos.stream().collect(Collectors.groupingBy(AccountUserViewDto::getId));
            }
        }
        return accoutUserViewDtoMap;
    }

    /**
     * 提交新增缝制报工
     */
    @Override
    public Boolean submitCreate(SeamingReportAddDto addDto) {
        // 校验报工人员
        if (CollUtil.isEmpty(addDto.getReportPersonList())) {
            throw new ServiceException("请选择报工人员");
        }

        //校验是否已领料过，未领料不能报工
        String modelBarcodeId = addDto.getModelBarcodeId();
        ModelBarcodeGetVo modelBarcodeGetVo = modelBarcodeService.queryModelBarcode(ModelBarcodeQueryDto.builder().id(modelBarcodeId).build());
        if (Objects.isNull(modelBarcodeGetVo)) {
            throw new ServiceException("当前二维码不存在,请查看是否被删除");
        }

        //查询报工数据
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().reportStatusList(Arrays.asList(SeamingReportStatus.ADOPT.getCode(), SeamingReportStatus.WAIT.getCode())).modelBarcodeId(addDto.getModelBarcodeId()).build());
        Integer reportNum = 0;
        if (CollUtil.isNotEmpty(seamingReports)) {
            reportNum = seamingReports.stream().map(SeamingReport::getReportNum).reduce(Integer::sum).orElse(0);
        }

        // 报工人员有多个 遍历合计报工数量
        int reportNumTotal = 0;
        for (ObjectNode jsonNodes : addDto.getReportPersonList()) {
            reportNumTotal += Integer.parseInt(jsonNodes.get("reportNum").asText());
        }

        if (reportNumTotal + reportNum > modelBarcodeGetVo.getQuantity()) {
            throw new ServiceException("（已报数量+当前输入数量）不能大于 领取数量");
        }

        SewingPickMaterialQueryDto pickMaterialQueryDto = SewingPickMaterialQueryDto.builder().modelBarcodeId(modelBarcodeId).build();
        List<SewingPickMaterial> sewingPickMaterials = sewingPickMaterialBiz.queryList(pickMaterialQueryDto);
        if (CollUtil.isEmpty(sewingPickMaterials) || sewingPickMaterials.stream().mapToInt(SewingPickMaterial::getPickNum).sum() == 0) {
            throw new ServiceException("当前款未领料,不能报工");
        }
        //信息处理
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(addDto.getSampleingTaskId());
        handleSeamingReportAddBatch(addDto, modelSamplingTask);

        // 查询当前款条码的未审核的报工数据 进行自动审核
        List<SeamingReport> waitReportList = seamingReportBiz.queryList(SeamingReportQueryDto.builder().modelBarcodeId(addDto.getModelBarcodeId()).reportStatus(SeamingReportStatus.WAIT.getCode()).build());

        if (CollUtil.isNotEmpty(waitReportList)) {
            // 默认自动审核报工
            List<SeamingReportModifyDto> seamingReportModifyDtoList = SeamingReportMapper.INSTANCE.entityList2ModifyDtoList(waitReportList);
            batchExamine(seamingReportModifyDtoList, Boolean.FALSE);
        }

        // 反查当前报工的打样任务是否报工完成 并更新任务状态
        if (StrUtil.isNotBlank(modelBarcodeGetVo.getSampleingTaskId())) {
            queryAndUpdateSamplingTaskStatus(modelBarcodeGetVo);
        }

        // 反更新pdm排产计划明细
        updateSchedulingPlanItem(modelSamplingTask);

        return Boolean.TRUE;
    }

    private void handleSeamingReportAddBatch(SeamingReportAddDto addDto, ModelSamplingTask modelSamplingTask) {
        // 多个报工人员 生成多个报工数据
        List<SeamingReportAddDto> addSeamingReportDtoList = new ArrayList<>();
        for (ObjectNode entries : addDto.getReportPersonList()) {
            if (entries.get("reportNum") == null || entries.get("reportNum").asInt() <= 0) {
                continue;
            }
            SeamingReportAddDto seamingReportAddDto = new SeamingReportAddDto();
            seamingReportAddDto.setSampleingTaskId(addDto.getSampleingTaskId());
            seamingReportAddDto.setModelBarcodeId(addDto.getModelBarcodeId());
            seamingReportAddDto.setPickMaterialId(addDto.getPickMaterialId());
            seamingReportAddDto.setModelId(modelSamplingTask.getModelId());
            seamingReportAddDto.setModelCode(modelSamplingTask.getModelCode());
            seamingReportAddDto.setReportNum(entries.get("reportNum").asInt());
            seamingReportAddDto.setReportPersonId(entries.get("reportPersonId").asText());
            seamingReportAddDto.setReportPersonName(entries.get("reportPersonName").asText());
            seamingReportAddDto.setMemo(entries.get("memo").asText());
            seamingReportAddDto.setReportStatus(SeamingReportStatus.WAIT.getCode());
            seamingReportAddDto.setAuditQuantity(entries.get("reportNum").asInt());
            addSeamingReportDtoList.add(seamingReportAddDto);
        }
        seamingReportBiz.batchAdd(addSeamingReportDtoList);
    }

    private void queryAndUpdateSamplingTaskStatus(ModelBarcodeGetVo modelBarcodeGetVo) {
        List<ModelBarcodeGetVo> modelBarcodeGetVos = modelBarcodeService.queryList(ModelBarcodeQueryVo.builder().sampleingTaskId(modelBarcodeGetVo.getSampleingTaskId()).build());
        if (CollUtil.isNotEmpty(modelBarcodeGetVos)) {
            List<String> modelBarcodeIdList = modelBarcodeGetVos.stream().map(ModelBarcodeGetVo::getId).toList();

            // 款条码对应的数量
            Integer quantity = modelBarcodeGetVos.stream().map(ModelBarcodeGetVo::getQuantity).reduce(Integer::sum).orElse(0);

            if (CollUtil.isNotEmpty(modelBarcodeIdList)) {
                List<SeamingReport> seamingReportList = seamingReportBiz.queryList(SeamingReportQueryDto.builder()
                        .reportStatusList(Arrays.asList(SeamingReportStatus.ADOPT.getCode(), SeamingReportStatus.WAIT.getCode()))
                        .modelBarcodeIdList(modelBarcodeIdList).build());

                if (CollUtil.isNotEmpty(seamingReportList)) {
                    Integer reportNumList = seamingReportList.stream().map(SeamingReport::getReportNum).reduce(Integer::sum).orElse(0);

                    if (reportNumList >= quantity) {
                        // 更新缝制节点为已完成
                        List<ModelSamplingTaskProocess> modelSamplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(modelBarcodeGetVo.getSampleingTaskId()).processName("缝制").build());
                        if (CollUtil.isNotEmpty(modelSamplingTaskProocesses)) {
                            modelSamplingTaskProocessService.complete(ModelSamplingTaskProocessPutVo.builder().id(modelSamplingTaskProocesses.get(0).getId()).build());
                        }

                        // 更新任务状态
                        modelSamplingTaskBiz.updateById(ModelSamplingTask.builder()
                                .id(modelBarcodeGetVo.getSampleingTaskId())
                                .samplingStatus(SamplingTaskStatus.COMPLETE.getCode())
                                .reportCompleteDate(LocalDate.now())
                                .reportCompleteStatus(Boolean.TRUE).build());
                    }
                }
            }
        }
    }


    /**
     * 提交新增缝制报工(同安)
     */
    @Override
    public Boolean taSubmitCreate(SeamingReportAddDto addDto) {
        //校验是否已领料过，未领料不能报工
        String modelBarcodeId = addDto.getModelBarcodeId();
        ModelBarcodeGetVo modelBarcodeGetVo = modelBarcodeService.queryModelBarcode(ModelBarcodeQueryDto.builder().id(modelBarcodeId).build());
        if (Objects.isNull(modelBarcodeGetVo)) {
            throw new ServiceException("当前二维码不存在,请查看是否被删除");
        }

        //查询报工数据
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().reportStatusList(Arrays.asList(SeamingReportStatus.ADOPT.getCode(), SeamingReportStatus.WAIT.getCode())).modelBarcodeId(addDto.getModelBarcodeId()).build());
        Integer reportNum = 0;
        if (CollUtil.isNotEmpty(seamingReports)) {
            reportNum = seamingReports.stream().map(SeamingReport::getReportNum).reduce(Integer::sum).orElse(0);
        }

        //校验报工是否超出
        int totalReport = addDto.getReportNum() + reportNum;
        if (totalReport > modelBarcodeGetVo.getQuantity()) {
            throw new ServiceException("本次报工数量(" + addDto.getReportNum() + ") + 已报数量(" + reportNum + ") = " + totalReport + "，已超过条码数量上限(" + modelBarcodeGetVo.getQuantity() + ")");
        }

        //信息处理
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(addDto.getSampleingTaskId());

        //新增报工信息
        SeamingReportAddDto seamingReportAddDto = new SeamingReportAddDto();
        seamingReportAddDto.setSampleingTaskId(addDto.getSampleingTaskId());
        seamingReportAddDto.setModelBarcodeId(addDto.getModelBarcodeId());
        seamingReportAddDto.setPickMaterialId(addDto.getPickMaterialId());
        seamingReportAddDto.setModelId(modelSamplingTask.getModelId());
        seamingReportAddDto.setModelCode(modelSamplingTask.getModelCode());
        seamingReportAddDto.setReportNum(addDto.getReportNum());
        seamingReportAddDto.setReportPersonId(LoginHelper.getUserId());
        seamingReportAddDto.setReportPersonName(LoginHelper.getNickname());
        seamingReportAddDto.setMemo(addDto.getMemo());
        seamingReportAddDto.setReportStatus(SeamingReportStatus.WAIT.getCode());
        seamingReportAddDto.setAuditQuantity(addDto.getReportNum());
        //新增报工数据
        return seamingReportBiz.add(seamingReportAddDto);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean taBatchSubmitCreate(SeamingReportAddDto addDto) {
        if (CollectionUtil.isEmpty(addDto.getReportPersonList())) {
            throw new ServiceException("报工信息为空");
        }
        //信息处理
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(addDto.getSampleingTaskId());
        if (modelSamplingTask == null) {
            throw new ServiceException("当前任务不存在");
        }
        //校验是否已领料过，未领料不能报工
        ModelBarcodeGetVo modelBarcodeGetVo = modelBarcodeService.queryModelBarcode(ModelBarcodeQueryDto.builder().id(addDto.getModelBarcodeId()).build());
        if (Objects.isNull(modelBarcodeGetVo)) {
            throw new ServiceException("当前二维码不存在,请查看是否被删除");
        }
        //查询款式
        ModelViewDto modelViewDto = productModelClient.queryById(modelSamplingTask.getModelId());

       return handleBatchSubmitCreate(addDto, modelBarcodeGetVo, modelViewDto, modelSamplingTask);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean taSelectBatchSubmitCreate(SeamingReportAddDto addDto) {
        if (CollectionUtil.isEmpty(addDto.getReportPersonList())
                || CollUtil.isEmpty(addDto.getSampleingTaskIdList())
                || CollUtil.isEmpty(addDto.getModelBarcodeIdList())) {
            throw new ServiceException("报工信息为空:reportPersonList、sampleingTaskIdList、modelBarcodeIdList");
        }
        //信息处理
        List<ModelSamplingTask> modelSamplingTaskList = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(addDto.getSampleingTaskIdList()).build());
        if (CollUtil.isEmpty(modelSamplingTaskList)) {
            throw new ServiceException("当前任务不存在");
        }
        Map<String, ModelSamplingTask> modelSamplingTaskMap = modelSamplingTaskList.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));


        //查询款式
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelSamplingTaskList.stream().map(ModelSamplingTask::getModelId).toList()).build());
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));

        //校验是否已领料过，未领料不能报工
        List<ModelBarcodeGetVo> modelBarcodeGetVos = modelBarcodeService.queryList(ModelBarcodeQueryVo.builder().idList(addDto.getModelBarcodeIdList()).build());
        if (Objects.isNull(modelBarcodeGetVos)) {
            throw new ServiceException("当前二维码不存在,请查看是否被删除");
        }

        AtomicReference<Boolean> batchAddFlag = new AtomicReference<>(true);
        modelBarcodeGetVos.forEach(modelBarcodeGetVo -> {
            ModelSamplingTask modelSamplingTask = modelSamplingTaskMap.get(modelBarcodeGetVo.getSampleingTaskId());
            ModelViewDto modelViewDto = modelViewDtoMap.get(modelBarcodeGetVo.getModelId());
            List<ObjectNode> reportPersonList = addDto.getReportPersonList();

            //查询报工数据
            String suit = reportPersonList.get(0).has("suit") ? reportPersonList.get(0).get("suit").asText() : null;
            Integer totalReportNum = Optional.ofNullable(seamingReportBiz.queryList(SeamingReportQueryDto.builder()
                            .reportStatusList(
                                    Arrays.asList(
                                            SeamingReportStatus.ADOPT.getCode(),
                                            SeamingReportStatus.WAIT.getCode())
                            ).modelBarcodeId(modelBarcodeGetVo.getId())
                            .suit(suit)
                            .build())).orElse(Collections.emptyList())
                    .stream().map(SeamingReport::getReportNum).reduce(Integer::sum).orElse(0);

            reportPersonList.forEach(reportPerson -> {
                //因为批量报工是合并起来的，这里需要拆开对应的条码数量
                reportPerson.put("reportNum", modelBarcodeGetVo.getQuantity() - totalReportNum);
            });

            batchAddFlag.set(handleBatchSubmitCreate(addDto, modelBarcodeGetVo, modelViewDto, modelSamplingTask));
        });

        return batchAddFlag.get();

    }

    private Boolean handleBatchSubmitCreate(SeamingReportAddDto addDto, ModelBarcodeGetVo modelBarcodeGetVo, ModelViewDto modelViewDto, ModelSamplingTask modelSamplingTask) {
        List<SeamingReportAddDto> seamingReportAddList = new ArrayList<>(List.of());
        for (ObjectNode reportPerson : addDto.getReportPersonList()) {

            if (modelViewDto.getSuitFlag() && (!reportPerson.has("suit") || reportPerson.get("suit").isNull())) {
                throw new ServiceException("款式为套装套装标识必选");
            }
            String suit = reportPerson.has("suit") ? reportPerson.get("suit").asText() : null;

            // 校验报工信息
            this.validateReportPerson(reportPerson);
            //新增报工信息
            SeamingReportAddDto seamingReportAddDto = new SeamingReportAddDto();
            seamingReportAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            seamingReportAddDto.setSampleingTaskId(modelBarcodeGetVo.getSampleingTaskId());
            seamingReportAddDto.setModelBarcodeId(modelBarcodeGetVo.getId());
            seamingReportAddDto.setPickMaterialId(addDto.getPickMaterialId());
            seamingReportAddDto.setSuit(suit);
            seamingReportAddDto.setModelId(modelSamplingTask.getModelId());
            seamingReportAddDto.setModelCode(modelSamplingTask.getModelCode());

            seamingReportAddDto.setAuditQuantity(reportPerson.get("reportNum").asInt());
            seamingReportAddDto.setReportNum(reportPerson.get("reportNum").asInt());
            seamingReportAddDto.setReportPersonId(reportPerson.get("reportPersonId").asText());
            seamingReportAddDto.setReportPersonName(reportPerson.get("reportPersonName").asText());
            if (reportPerson.has("memo")) {
                seamingReportAddDto.setMemo(reportPerson.get("memo").asText());
            }

            seamingReportAddDto.setReportStatus(SeamingReportStatus.WAIT.getCode());

            seamingReportAddList.add(seamingReportAddDto);
        }

        //校验报工数据是否超出
        if (!modelViewDto.getSuitFlag()) {
            //非套装
            handleSeamingReportAddBatch(addDto, "", seamingReportAddList, modelBarcodeGetVo);
        } else {
            //套装数据校验
            Map<String, List<SeamingReportAddDto>> suitCurrTotalReportNumMap = seamingReportAddList.stream().collect(Collectors.groupingBy(SeamingReportAddDto::getSuit));
            suitCurrTotalReportNumMap.forEach((suit, suitSeamingReportAddList) -> {
                handleSeamingReportAddBatch(addDto, suit, suitSeamingReportAddList, modelBarcodeGetVo);
            });
        }

        Boolean batchAddFlag = seamingReportBiz.batchAdd(seamingReportAddList);

        //样衣报工完成，更新封样任务
        handleUpdatProJobStatus(modelSamplingTask);


        //样衣自动报工审核通过
        if (batchAddFlag) {
            List<SeamingReportModifyDto> reportModifyDtos = seamingReportAddList.stream()
                    .map(m -> SeamingReportModifyDto.builder().id(m.getId())
                            .suit(m.getSuit())
                            .auditQuantity(m.getReportNum()).build())
                    .toList();
            try {
                this.batchExamine(reportModifyDtos, Boolean.TRUE);
            } catch (Exception e) {
                log.error("样衣自动报工审核通过失败", e);
            }
        }
        return batchAddFlag;
    }

    /**
     * 样衣报工完成，更新封样任务
     * @param modelSamplingTask
     */
    private void handleUpdatProJobStatus(ModelSamplingTask modelSamplingTask) {
        //如果是产前任务，则判断更新产前任务状态为报工完成
        if (StrUtil.isNotBlank(modelSamplingTask.getPreJobId())){
            //查询报工数据
            List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).build());
            int reportSum = seamingReports.stream().mapToInt(SeamingReport::getReportNum).sum();
            //查询样衣数量
            List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).build());
            int detailSizeSum = modelDetailSizes.stream().mapToInt(ModelDetailSize::getQuantity).sum();
            if (reportSum >= detailSizeSum){
                //更新产前任务状态为完成
                preJobClient.updatePreJobStatus(PreJobModifyDto.builder()
                        .id(modelSamplingTask.getPreJobId())
                        .status(PreJobStatus.COMPLETED.getCode())
                        .build());
            }
        }
    }


    /**
     * 校验报工是否超出
     */
    private void handleSeamingReportAddBatch(SeamingReportAddDto addDto, String suit, List<SeamingReportAddDto> suitSeamingReportAddList, ModelBarcodeGetVo modelBarcodeGetVo) {
        Integer totalReportNum = Optional.ofNullable(seamingReportBiz.queryList(SeamingReportQueryDto.builder()
                        .reportStatusList(
                                Arrays.asList(
                                        SeamingReportStatus.ADOPT.getCode(),
                                        SeamingReportStatus.WAIT.getCode())
                        ).modelBarcodeId(modelBarcodeGetVo.getId())
                        .suit(suit)
                        .build())).orElse(Collections.emptyList())
                .stream().map(SeamingReport::getReportNum).reduce(Integer::sum).orElse(0);

        int currTotalReportNum = suitSeamingReportAddList.stream().mapToInt(SeamingReportAddDto::getReportNum).sum();
        //校验报工是否超出
        int totalReport = currTotalReportNum + totalReportNum;
        if (totalReport > modelBarcodeGetVo.getQuantity()) {
            throw new ServiceException(suit + "本次总报工数量(" + currTotalReportNum + ") + 已报数量(" + totalReportNum + ") = " + totalReport + "，已超过条码数量上限(" + modelBarcodeGetVo.getQuantity() + ")");
        }
    }

    /**
     * 验证报工人员信息
     *
     * @param reportPerson 报工人员信息JSON对象
     */
    private void validateReportPerson(ObjectNode reportPerson) {
        if (!reportPerson.has("reportNum") || reportPerson.get("reportNum").isNull()) {
            throw new ServiceException("报工数量不能为空");
        }
        if (reportPerson.get("reportNum").asInt() <= 0) {
            throw new ServiceException("报工数量必须大于0");
        }
        if (!reportPerson.has("reportPersonId") || reportPerson.get("reportPersonId").isNull()) {
            throw new ServiceException("报工人ID不能为空");
        }
        if (!reportPerson.has("reportPersonName") || reportPerson.get("reportPersonName").isNull()) {
            throw new ServiceException("报工人姓名不能为空");
        }
    }

    /**
     * 更新排产计划明细
     *
     * @param modelSamplingTask 打样任务
     */
    private void updateSchedulingPlanItem(ModelSamplingTask modelSamplingTask) {
        //  更新排产计划明细
        SchedulingPlanItem schedulingPlanItem = schedulingPlanItemBiz.queryByModel(SchedulingPlanItemQueryDto.builder().samplingTaskId(modelSamplingTask.getId()).build());
        if (Optional.ofNullable(schedulingPlanItem).isEmpty()) {
            return;
        }
        SeamingReportQueryDto reportQueryDto = SeamingReportQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).build();
        reportQueryDto.setSortColumn("+create_time");
        List<SeamingReport> seamingReportList = seamingReportBiz.queryList(reportQueryDto);
        if (CollUtil.isEmpty(seamingReportList)) {
            return;
        }

        SchedulingPlanItemModifyDto modifyDto = SchedulingPlanItemModifyDto.builder().build();
        if (schedulingPlanItem.getRealityLaunchDate() == null || schedulingPlanItem.getRealityOfflineDate() == null) {
            modifyDto.setId(schedulingPlanItem.getId());
            if (schedulingPlanItem.getRealityLaunchDate() == null) {
                modifyDto.setRealityLaunchDate(LocalDate.now());
                //预计下线天数 （实际上线时间 + 计划天数）
                modifyDto.setExpectLaunchDate(modifyDto.getRealityLaunchDate().plusDays(schedulingPlanItem.getPlanDays()));
            }
            if (schedulingPlanItem.getRealityOfflineDate() == null) {
                compareNumber(schedulingPlanItem.getModelId(), seamingReportList, modifyDto);
            }
            schedulingPlanItemBiz.update(modifyDto);
        }

    }

    /**
     * 比较数量
     *
     * @param modelId           款式主键
     * @param seamingReportList 报工列表
     * @param modifyDto         修改参数
     */
    private void compareNumber(String modelId, List<SeamingReport> seamingReportList, SchedulingPlanItemModifyDto modifyDto) {
        // 查询细码表
        List<ModelDetailSize> modelDetailSizeList = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isNotEmpty(modelDetailSizeList)) {
            int sum = modelDetailSizeList.stream()
                    .map(ModelDetailSize::getQuantity)
                    .filter(Objects::nonNull)
                    .mapToInt(Integer::intValue)
                    .sum();
            int reportNumSum = seamingReportList
                    .stream()
                    .map(SeamingReport::getReportNum)
                    .filter(Objects::nonNull)
                    .mapToInt(Integer::intValue).sum();

            if (reportNumSum >= sum) {
                modifyDto.setRealityOfflineDate(LocalDate.now());
            }
        }
    }

    /**
     * 批量审核前校验并准备数据
     *
     * @param modifyDtoList 待审核列表
     */
    private void validateAndPrepareExamine(List<SeamingReportModifyDto> modifyDtoList) {
        if (CollUtil.isEmpty(modifyDtoList)) {
            return;
        }
        List<String> reportIds = modifyDtoList.stream()
                .map(SeamingReportModifyDto::getId)
                .filter(Objects::nonNull)
                .toList();
        if (CollUtil.isEmpty(reportIds)) {
            return;
        }

        List<SeamingReport> originReports = seamingReportBiz.listByIds(reportIds);
        if (CollUtil.isEmpty(originReports) || originReports.size() != reportIds.size()) {
            throw new ServiceException("报工数据不存在");
        }

        List<String> modelIds = originReports.stream().map(SeamingReport::getModelId).filter(Objects::nonNull).distinct().toList();
        List<String> modelBarcodeIdList = originReports.stream().map(SeamingReport::getModelBarcodeId).filter(Objects::nonNull).distinct().toList();
        Map<String, Integer> reportIdToReportNum = originReports.stream().collect(Collectors.toMap(SeamingReport::getId, SeamingReport::getReportNum));
        Map<String, String> reportIdToTaskIdMap = originReports.stream().collect(Collectors.toMap(SeamingReport::getId, SeamingReport::getSampleingTaskId));

        List<ModelDetailSize> detailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelIdList(modelIds).build());
        Map<String, Integer> modelIdAndTotalQuantity = detailSizes.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getSampleingTaskId(), Collectors.summingInt(ModelDetailSize::getQuantity)));
        Map<String, Integer> colorMeasureAndTotalQuantity = detailSizes.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getSampleingTaskId() + "-" + s.getColorGroupId() + "-" + s.getMeasure(), Collectors.summingInt(ModelDetailSize::getQuantity)));

        // 批量查询所有 ModelBarcodeGetVo
        List<ModelBarcodeGetVo> modelBarcodeGetVoList = modelBarcodeService.queryList(ModelBarcodeQueryVo.builder().idList(modelBarcodeIdList).build());
        Map<String, ModelBarcodeGetVo> barcodeIdToBarcodeVo = modelBarcodeGetVoList.stream().collect(Collectors.toMap(ModelBarcodeGetVo::getId, Function.identity()));

        // 统计所有相关任务下的已审核（ADOPT状态）报工，按颜色尺码分组累计
        List<SeamingReport> allAdoptedReports = seamingReportBiz.queryList(
                SeamingReportQueryDto.builder()
                        .sampleingTaskIdList(originReports.stream().map(SeamingReport::getSampleingTaskId).filter(Objects::nonNull).distinct().toList())
                        .suit(originReports.get(0).getSuit())
                        .reportStatus(SeamingReportStatus.ADOPT.getCode())
                        .build()
        );
        // 颜色尺码累计已审核数量
        Map<String, Integer> colorSizeAuditSum = new HashMap<>();
        for (SeamingReport report : allAdoptedReports) {
            ModelBarcodeGetVo barcodeVo = barcodeIdToBarcodeVo.get(report.getModelBarcodeId());
            if (barcodeVo != null) {
                String colorSizeKey = barcodeVo.getModelId() + "-" + barcodeVo.getSampleingTaskId() + "-" + barcodeVo.getColorGroupId() + "-" + barcodeVo.getMeasure();
                colorSizeAuditSum.merge(colorSizeKey, report.getAuditQuantity(), Integer::sum);
            }
        }

        //初始化解析数据
        initParseModifyDtoList(modifyDtoList, reportIdToReportNum, reportIdToTaskIdMap, barcodeIdToBarcodeVo, colorMeasureAndTotalQuantity, colorSizeAuditSum, modelIdAndTotalQuantity);
    }

    private void initParseModifyDtoList(List<SeamingReportModifyDto> modifyDtoList, Map<String, Integer> reportIdToReportNum, Map<String, String> reportIdToTaskIdMap, Map<String, ModelBarcodeGetVo> barcodeIdToBarcodeVo, Map<String, Integer> colorMeasureAndTotalQuantity, Map<String, Integer> colorSizeAuditSum, Map<String, Integer> modelIdAndTotalQuantity) {
        for (SeamingReportModifyDto dto : modifyDtoList) {
            Integer reportNum = reportIdToReportNum.get(dto.getId());
            if (reportNum == null) {
                throw new ServiceException("未找到原始报工数据，无法审核！");
            }
            if (dto.getAuditQuantity() == null || dto.getAuditQuantity() < 0) {
                throw new ServiceException("审核数量不能为空或者小于0");
            }

            // 获取当前报工记录的 modelId 和 sampleingTaskId
            String sampleingTaskId = reportIdToTaskIdMap.get(dto.getId());
            SeamingReport originReport = seamingReportBiz.queryById(dto.getId());
            String key = originReport.getModelId() + "-" + sampleingTaskId;

            // 优化：循环内直接查 Map
            ModelBarcodeGetVo barcodeVo = barcodeIdToBarcodeVo.get(originReport.getModelBarcodeId());
            if (barcodeVo != null) {
                String colorSizeKey = barcodeVo.getModelId() + "-" + barcodeVo.getSampleingTaskId() + "-" + barcodeVo.getColorGroupId() + "-" + barcodeVo.getMeasure();
                Integer maxColorSizeQuantity = colorMeasureAndTotalQuantity.get(colorSizeKey);
                int alreadyAudit = colorSizeAuditSum.getOrDefault(colorSizeKey, 0);
                int thisAudit = dto.getAuditQuantity();
                if (maxColorSizeQuantity != null && alreadyAudit + thisAudit > maxColorSizeQuantity) {
                    throw new ServiceException("累计审核数量不能大于此款式订单对应颜色尺码的数量，已审核：" + alreadyAudit + "，本次审核：" + thisAudit + "，最大：" + maxColorSizeQuantity);
                }
            }

            // 获取 modelIdAndTotalQuantity 中对应 KEY 的数量
            Integer totalQuantity = modelIdAndTotalQuantity.get(key);
            if (totalQuantity != null && dto.getAuditQuantity() > totalQuantity) {
                throw new ServiceException("审核数量不能大于任务总数，任务总数为：" + totalQuantity + "，审核数量为：" + dto.getAuditQuantity());
            }

            dto.setReportStatus(SeamingReportStatus.ADOPT.getCode());
            dto.setAuditPersonId(LoginHelper.getUserId());
            dto.setAuditPersonName(LoginHelper.getNickname());
            dto.setSampleingTaskId(reportIdToTaskIdMap.get(dto.getId()));
        }
    }

    /**
     * 批量审核
     * @param syncUserSummary     是否同步用户报工汇总
     */
    @Override
    public Boolean batchExamine(List<SeamingReportModifyDto> modifyReportDtoList, Boolean syncUserSummary) {
        //这里查询一下全部的报工数据
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().idList(modifyReportDtoList.stream().map(SeamingReportModifyDto::getId).toList()).build());
        Map<String, String> reportIdSuitMap = seamingReports.stream().collect(Collectors.toMap(SeamingReport::getId, SeamingReport::getSuit));

//        // 校验并准备审核数据
        Map<String, List<SeamingReportModifyDto>> suitGroup = modifyReportDtoList.stream().map(m -> {
            if (StrUtil.isBlank(m.getSuit())) {
                m.setSuit(reportIdSuitMap.getOrDefault(m.getId(), ""));
            }
            return m;
        }).collect(Collectors.groupingBy(SeamingReportModifyDto::getSuit));

        //校验审核数据
        List<SeamingReportModifyDto> modifyDtoList = new ArrayList<>();
        suitGroup.forEach((suit, suitModifyDtoList) -> {
            validateAndPrepareExamine(suitModifyDtoList);
            modifyDtoList.addAll(suitModifyDtoList);
        });

        List<SeamingReport> reportList = SeamingReportMapper.INSTANCE.modifyDtoList2Entity(modifyDtoList);

        boolean updateFlg = seamingReportBiz.updateBatchById(reportList);

        //过滤对应的任务，查看审核数量是否大于或则等于任务数据，如果符合条件则是当前任务报工完成
        //查询总的审核数据，和总的任务数据，比较是否符合全部报工状态变更
        if (updateFlg) {
            //查询任务审核数量
            //任务id 在 validateAndPrepareExamine 这里处理了
            List<String> sampleingTaskIds = reportList.stream().map(SeamingReport::getSampleingTaskId).distinct().toList();

            List<SeamingReport> seamingReportList = seamingReportBiz.queryList(SeamingReportQueryDto.builder().sampleingTaskIdList(sampleingTaskIds).reportStatus(SeamingReportStatus.ADOPT.getCode()).build());
            Map<String, Integer> modelIdIdAndAuditQuantity = seamingReportList.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getSampleingTaskId(), Collectors.summingInt(SeamingReport::getAuditQuantity)));

            //查询任务总数
            List<ModelDetailSize> detailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelIdList(seamingReportList.stream().map(SeamingReport::getModelId).distinct().toList()).build());
            Map<String, Integer> modelIdAndTotalQuantity = detailSizes.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getSampleingTaskId(), Collectors.summingInt(ModelDetailSize::getQuantity)));


            //处理任务id和款式id映射
            Map<String, List<SeamingReport>> modelIdAndTaskIdMap = seamingReportList.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getSampleingTaskId()));
            modelIdAndTaskIdMap.forEach((key, value) -> {

                //查询总的审核数据，和总的任务数据，比较是否符合全部报工状态变更
                Integer totalAuditQuantity = modelIdIdAndAuditQuantity.getOrDefault(key, 0);
                Integer totalQuantity = modelIdAndTotalQuantity.get(key);

                //如果是套装的话，数量需要乘2
                if (StrUtil.isNotBlank(value.get(0).getSuit())) {
                    totalAuditQuantity = totalAuditQuantity * 2;
                }
                //校验更新任务报工状态
                if (totalAuditQuantity != null && totalQuantity != null && totalAuditQuantity >= totalQuantity) {
                    String taskId = key.split("-")[1];
                    modelSamplingTaskBiz.updateById(ModelSamplingTask.builder().id(taskId).reportCompleteStatus(Boolean.TRUE).build());
                }
            });

            if (syncUserSummary != null && syncUserSummary) {
                handleSyncUserSummary(seamingReportList);
            }
        }
        return updateFlg;
    }

    /**
     * 处理同步用户报工汇总
     *
     */
    private void handleSyncUserSummary(List<SeamingReport> seamingReportList) {
        //根据报工人 + 任务 查询报工汇总
        List<SeamingReport> filterList = seamingReportList.stream().filter(f -> f.getReportStatus().equals(SeamingReportStatus.ADOPT.getCode())).toList();
        if (CollUtil.isNotEmpty(filterList)) {
            //按照任务+报工人汇总
            Map<String, List<SeamingReport>> personAndTaskGroup = filterList.stream().map(m -> {
                if (StrUtil.isBlank(m.getSuit())) {
                    m.setSuit("");
                }
                return m;
            }).collect(Collectors.groupingBy(g -> g.getSuit() + "_" + g.getReportPersonId() + "_" + g.getSampleingTaskId()));

            //报工人员id
            List<String> personIdList = filterList.stream().map(SeamingReport::getReportPersonId).distinct().toList();
            Map<String, WorkTeamPerson> workTeamPersonMap = new HashMap<>();
            Map<String, String> teamIdAndNameMap = new HashMap<>();
            List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().personIdList(personIdList).build());
            if (CollUtil.isNotEmpty(teamPersonList)) {
                Map<String, WorkTeamPerson> map = teamPersonList.stream().collect(Collectors.toMap(WorkTeamPerson::getPersonId, Function.identity(), (k1, k2) -> k2));
                workTeamPersonMap.putAll(map);

                List<WorkTeam> workTeams = workTeamBiz.queryList(WorkTeamQueryDto.builder().idList(teamPersonList.stream().map(WorkTeamPerson::getWorkTeamId).distinct().toList()).build());
                Map<String, String> teamMap = workTeams.stream().collect(Collectors.toMap(WorkTeam::getId, WorkTeam::getTeamName));
                teamIdAndNameMap.putAll(teamMap);
            }

            //查询员工工号数据
            Map<String, String> userIdAndWorkNoMap;
            List<AccountUserViewDto> userViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(personIdList).build());
            if (CollUtil.isNotEmpty(userViewDtos)) {
                userIdAndWorkNoMap = userViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getWorkNo));
            } else {
                userIdAndWorkNoMap = new HashMap<>();
            }

            //查询款式
            Map<String, ModelViewDto> modelViewDtoMap;
            List<String> modelIdList = filterList.stream().map(SeamingReport::getModelId).distinct().toList();
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelViewDtos)) {
                modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
            } else {
                modelViewDtoMap = new HashMap<>();
            }

            List<SeamingReportUserSummaryAddDto> addUserSummaryAddDtos = new ArrayList<>();
            List<SeamingReportUserSummary> updateUserSummaryList = new ArrayList<>();

            //遍历新增处理
            personAndTaskGroup.forEach((key, seamingReports) -> {
                String sampleingTaskId = seamingReports.get(0).getSampleingTaskId();
                String reportPersonId = seamingReports.get(0).getReportPersonId();
                //报工套装
                String suit = seamingReports.get(0).getSuit();
                //已审核报工数量汇总
                int auditQuantitySum = seamingReports.stream().mapToInt(SeamingReport::getAuditQuantity).sum();
                //这里需要在遍历里面查询员工报工汇总，不然不好查
                SeamingReportUserSummary reportUserSummary = seamingReportUserSummaryBiz.queryByModel(SeamingReportUserSummaryQueryDto.builder()
                        .suit(suit).reportPersonId(reportPersonId).sampleingTaskId(sampleingTaskId)
                        .build());
                if (reportUserSummary != null) {
                    //更新
                    updateUserSummaryList.add(SeamingReportUserSummary.builder().id(reportUserSummary.getId()).reportNum(auditQuantitySum).build());
                } else {

                    SeamingReport seamingReport = seamingReports.get(0);
                    //新增处理
                    SeamingReportUserSummaryAddDto summaryAddDto = SeamingReportUserSummaryAddDto
                            .builder()
                            .modelId(seamingReport.getModelId())
                            .modelCode(seamingReport.getModelCode())
                            .sampleingTaskId(seamingReport.getSampleingTaskId())
                            .reportPersonId(seamingReport.getReportPersonId())
                            .reportPersonWorkNo(userIdAndWorkNoMap.get(seamingReport.getReportPersonId()))
                            .reportPersonName(seamingReport.getReportPersonName())
                            .reportNum(auditQuantitySum)
                            .suit(seamingReport.getSuit())
                            .build();

                    //查询款式(款式查询条件赋值)
                    if (modelViewDtoMap.containsKey(seamingReport.getModelId())) {
                        ModelViewDto modelViewDto = modelViewDtoMap.get(seamingReport.getModelId());
                        summaryAddDto.setBrandId(modelViewDto.getBrandId());
                        summaryAddDto.setStageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode());
                        summaryAddDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
                        summaryAddDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                        summaryAddDto.setBusinessPieceId(modelViewDto.getBusinessPieceId());
                        summaryAddDto.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());
                    }


                    WorkTeamPerson workTeamPerson = workTeamPersonMap.get(seamingReport.getReportPersonId());
                    if (workTeamPerson != null) {
                        summaryAddDto.setWorkTeamId(workTeamPerson.getWorkTeamId());
                        summaryAddDto.setWorkTeamName(teamIdAndNameMap.get(workTeamPerson.getWorkTeamId()));
                    }
                    addUserSummaryAddDtos.add(summaryAddDto);
                }
            });
            //新增
            seamingReportUserSummaryBiz.batchAdd(addUserSummaryAddDtos);
            //修改
            seamingReportUserSummaryBiz.updateBatchById(updateUserSummaryList);
        }
    }

    /**
     * 查询报工审核列表
     */
    @Override
    public List<SeamingReportGetVo> queryReportExamineList(SeamingReportQueryVo querySeamingReportVo) {
        //查询基础数据缝制
        List<ProcessConfigViewDto> configViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder().processName(seamingProcessName).build());
        if (CollUtil.isEmpty(configViewDtos)) {
            throw new ServiceException("报工审核未配置");
        }
        String dataProcessConfigId = configViewDtos.iterator().next().getId();
        //查询未报工完成的任务数量
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().reportCompleteStatus(Boolean.FALSE).build());
        if (CollUtil.isEmpty(modelSamplingTasks)) {
            return null;
        }
        //查询是责任人的任务
        List<ModelSamplingTaskProocess> samplingTaskProocessList = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().dataProcessConfigId(dataProcessConfigId).sampleingTaskIdList(modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList()).likeDefaultResponsibilityPersonId(LoginHelper.getUserId()).build());
        if (CollUtil.isEmpty(samplingTaskProocessList)) {
            return null;
        }

        //查询报工数据（查询符合条件的报工审核数据）
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().sampleingTaskIdList(samplingTaskProocessList.stream().map(ModelSamplingTaskProocess::getSampleingTaskId).distinct().toList()).reportStatus(SeamingReportStatus.WAIT.getCode()).build());
        if (CollUtil.isEmpty(seamingReports)) {
            return null;
        }
        //转换数据
        List<SeamingReportGetVo> seamingReportGetVos = SeamingReportMapper.INSTANCE.entityList2VoList(seamingReports);

        //查询款条码数据、查询款式数据
        Map<String, ModelBarcodeGetVo> barcodeGetVoMap = new HashMap<>();
        List<ModelBarcodeGetVo> barcodeGetVos = modelBarcodeService.queryList(ModelBarcodeQueryVo.builder().idList(seamingReportGetVos.stream().map(SeamingReportGetVo::getModelBarcodeId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(barcodeGetVos)) {
            barcodeGetVoMap = barcodeGetVos.stream().collect(Collectors.toMap(ModelBarcodeGetVo::getId, Function.identity()));
        }
        //查询下任务编号
        Map<String, String> taskIdAndTaskNoMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, ModelSamplingTask::getSamplingTaskNo));

        //查询领料缝制数量
        Map<String, Integer> barcodeIdPickNumGroup = new HashMap<>();
        List<SewingPickMaterial> sewingPickMaterials = sewingPickMaterialBiz.queryList(SewingPickMaterialQueryDto.builder().modelBarcodeIdList(seamingReportGetVos.stream().map(SeamingReportGetVo::getModelBarcodeId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(sewingPickMaterials)) {
            barcodeIdPickNumGroup = sewingPickMaterials.stream().collect(Collectors.groupingBy(SewingPickMaterial::getModelBarcodeId, Collectors.summingInt(SewingPickMaterial::getPickNum)));
        }
        //映射关系转换
        Map<String, ModelBarcodeGetVo> finalBarcodeGetVoMap = barcodeGetVoMap;
        Map<String, Integer> finalBarcodeIdPickNumGroup = barcodeIdPickNumGroup;
        seamingReportGetVos.forEach(f -> {
            ModelBarcodeGetVo modelBarcodeGetVo = finalBarcodeGetVoMap.get(f.getModelBarcodeId());
            if (modelBarcodeGetVo != null) {
                f.setColorGroupId(modelBarcodeGetVo.getColorGroupId());
                f.setColorName(modelBarcodeGetVo.getColorName());
                f.setArticleNo(modelBarcodeGetVo.getArticleNo());
                f.setMeasure(modelBarcodeGetVo.getMeasure());
                f.setStyleClassifyName(modelBarcodeGetVo.getStyleClassifyName());
                f.setBrandName(modelBarcodeGetVo.getBrandName());
                f.setStageDictionaryDetailName(modelBarcodeGetVo.getStageDictionaryDetailName());
                f.setQuarterDictionaryDetailName(modelBarcodeGetVo.getQuarterDictionaryDetailName());
                f.setUrgentFlag(modelBarcodeGetVo.getUrgentFlag());
                f.setImgUrlList(modelBarcodeGetVo.getImgUrlList());
            }
            f.setSamplingTaskNo(taskIdAndTaskNoMap.get(f.getSampleingTaskId()));

            //领取数量
            Integer totalPickNum = finalBarcodeIdPickNumGroup.get(f.getModelBarcodeId());
            if (totalPickNum == null) {
                totalPickNum = 0;
            }
            f.setTotalPickNum(totalPickNum);
        });
        return seamingReportGetVos;
    }

    /**
     * 查询报工用户记录列表
     */
    @Override
    public List<SeamingReportGetVo> queryReportRecordList(SeamingReportQueryVo querySeamingReportVo) {
        SeamingReportQueryDto reportQueryDto = SeamingReportMapper.INSTANCE.queryVo2Dto(querySeamingReportVo);
        //时间转换(默认查询当天的报工数据)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD_HH_MM_SS);
        if (CollUtil.isNotEmpty(querySeamingReportVo.getReportDateList()) && querySeamingReportVo.getReportDateList().size() == 2) {
            LocalDate startLocalDate = querySeamingReportVo.getReportDateList().get(0);
            LocalDate endLocalDate = querySeamingReportVo.getReportDateList().get(1);

            reportQueryDto.setStartCreateTime(LocalDateTime.parse(startLocalDate + " 00:00:00", formatter));
            reportQueryDto.setEndCreateTime(LocalDateTime.parse(endLocalDate + " 23:59:59", formatter));
        } else {
            reportQueryDto.setStartCreateTime(LocalDateTime.parse(LocalDate.now() + " 00:00:00", formatter));
            reportQueryDto.setEndCreateTime(LocalDateTime.parse(LocalDate.now() + " 23:59:59", formatter));
        }

        //查询报工记录
        List<SeamingReport> reportList = seamingReportBiz.queryList(reportQueryDto);
        if (CollUtil.isEmpty(reportList)) {
            return null;
        }
        List<SeamingReportGetVo> seamingReportGetVos = SeamingReportMapper.INSTANCE.entityList2VoList(reportList);

        seamingReportGetVos.forEach(f -> f.setReportStatusName(SeamingReportStatus.getNameByCode(f.getReportStatus())));
        return seamingReportGetVos;
    }

    @Override
    public Boolean submitSpecifyAllocation(SeamingReportAddDto addDto) {
        //校验人员是否维护班组,和是否已分配班组(未分配则新增缝制分配)
        ModelSamplingTaskAllocationAddDto allocationAddDto = ModelSamplingTaskAllocationAddDto.builder().build();
        allocationAddDto.setModelId(addDto.getModelId());
        allocationAddDto.setModelCode(addDto.getModelCode());
        allocationAddDto.setSampleingTaskId(addDto.getSampleingTaskId());
        allocationAddDto.setPersonId(addDto.getReportPersonId());
        modelSamplingTaskAllocationService.checkPersonCreateAllocation(allocationAddDto);
        return Boolean.TRUE;
    }

    /**
     * 获取报工和条码数据(初始化)
     */
    private List<SeamingReportAndBarcodeGetVo> initReportAndBarcodeGetVos(List<SeamingReportAndBarcodeGetVo> reportAndBarcodeGetVos, Map<String, ModelSamplingTask> modelIdAndTaskMap, Map<String, List<AccountUserViewDto>> accoutUserViewDtoMap, SeamingReportQueryVo querySeamingReportVo) {

        //查询报工数据
        Map<String, List<SeamingReport>> seamingReportGroup = new HashMap<>();
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().reportStatusList(Arrays.asList(SeamingReportStatus.ADOPT.getCode(), SeamingReportStatus.WAIT.getCode())).modelBarcodeIdList(reportAndBarcodeGetVos.stream().map(SeamingReportAndBarcodeGetVo::getId).toList()).build());
        if (CollUtil.isNotEmpty(seamingReports)) {
            seamingReportGroup = seamingReports.stream().collect(Collectors.groupingBy(SeamingReport::getModelBarcodeId));
        }

        //查询缝制领料数量
        Map<String, List<SewingPickMaterial>> sewingPickMaterialGroup = new HashMap<>();
        List<SewingPickMaterial> sewingPickMaterials = sewingPickMaterialBiz.queryList(SewingPickMaterialQueryDto.builder().modelBarcodeIdList(reportAndBarcodeGetVos.stream().map(SeamingReportAndBarcodeGetVo::getId).toList()).build());
        if (CollUtil.isNotEmpty(sewingPickMaterials)) {
            sewingPickMaterialGroup = sewingPickMaterials.stream().collect(Collectors.groupingBy(SewingPickMaterial::getModelBarcodeId));
        }

        //查询款式
        HashMap<String, ModelViewDto> modelViewDtoHashMap = new HashMap<>();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(reportAndBarcodeGetVos.stream().map(SeamingReportAndBarcodeGetVo::getModelId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelViewDtoHashMap.putAll(modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity())));
        }

        //遍历处理报工尺码数据
        Map<String, List<SeamingReport>> finalSeamingReportGroup = seamingReportGroup;
        Map<String, List<SewingPickMaterial>> finalSewingPickMaterialGroup = sewingPickMaterialGroup;
        Map<String, List<SeamingReport>> finalSeamingReportGroup1;
        List<SeamingReportAndBarcodeGetVo> reportAndBarcodeList = new ArrayList<>();
        finalSeamingReportGroup1 = seamingReports.stream()
                .collect(Collectors.groupingBy(report -> report.getModelBarcodeId() + "-" + report.getReportPersonId()));
        reportAndBarcodeGetVos.forEach(f -> {
            f.setModelBarcodeId(f.getId());
            //获取任务号
            if (modelIdAndTaskMap.containsKey(f.getSampleingTaskId())) {
                ModelSamplingTask modelSamplingTask = modelIdAndTaskMap.get(f.getSampleingTaskId());
                f.setSamplingTaskNo(modelSamplingTask.getSamplingTaskNo());
                f.setSampleingTaskId(modelSamplingTask.getId());
                f.setDeliveryDate(modelSamplingTask.getDeliveryTime());
            }

            //款式套装查询映射
            ModelViewDto modelViewDto = modelViewDtoHashMap.getOrDefault(f.getModelId(), new ModelViewDto());
            f.setSuitFlag(modelViewDto.getSuitFlag());
            // 报工未完成判断
            handleReportAndBarcodeAdd(querySeamingReportVo, f, reportAndBarcodeList, finalSeamingReportGroup, finalSewingPickMaterialGroup);
            //处理报工回写
            handleSetReportPersonList(accoutUserViewDtoMap, f, finalSeamingReportGroup1);
        });
        return reportAndBarcodeList;
    }

    private static void handleSetReportPersonList(Map<String, List<AccountUserViewDto>> accoutUserViewDtoMap, SeamingReportAndBarcodeGetVo f, Map<String, List<SeamingReport>> finalSeamingReportGroup1) {
        List<ObjectNode> reportPersonList = new ArrayList<>();
        if (StrUtil.isNotBlank(f.getAssignEmployees())) {
            for (String userId : f.getAssignEmployees().split(",")) {
                if (!accoutUserViewDtoMap.containsKey(userId)) {
                    continue;
                }
                ObjectNode returnNode = JsonUtils.createJson();
                List<AccountUserViewDto> accountUserViewDtos = accoutUserViewDtoMap.get(userId);
                returnNode.putPOJO("reportPersonId", accountUserViewDtos.get(0).getId());
                returnNode.putPOJO("reportPersonName", accountUserViewDtos.get(0).getName());
                returnNode.putPOJO("memo", "");
                returnNode.putPOJO("reportNum", 0);
                if (finalSeamingReportGroup1.containsKey(f.getId() + "-" + userId)) {
                    // 已报工数据回写
                    List<SeamingReport> seamingReports1 = finalSeamingReportGroup1.get(f.getId() + "-" + userId);
                    returnNode.putPOJO("reportedNum", seamingReports1.stream().map(SeamingReport::getReportNum).reduce(Integer::sum).orElse(0));
                }
                reportPersonList.add(returnNode);
            }
        }
        f.setReportPersonList(reportPersonList);
    }

    private static void handleReportAndBarcodeAdd(SeamingReportQueryVo querySeamingReportVo,
                                                  SeamingReportAndBarcodeGetVo f,
                                                  List<SeamingReportAndBarcodeGetVo> reportAndBarcodeList,
                                                  Map<String, List<SeamingReport>> finalSeamingReportGroup,
                                                  Map<String, List<SewingPickMaterial>> finalSewingPickMaterialGroup) {
        f.setWagesShowStatus(Boolean.TRUE);
        //已报数量
        int reportedNum = getReportedNum(f, finalSeamingReportGroup);
        f.setReportNum(reportedNum);

        //领取数量
        int pickNum = finalSewingPickMaterialGroup.get(f.getId()) == null ? 0 : finalSewingPickMaterialGroup.get(f.getId()).stream().mapToInt(SewingPickMaterial::getPickNum).sum();
        f.setPickNum(pickNum);
        //查询细码订单数量
        if (querySeamingReportVo.getDetailSizeStatus() != null && querySeamingReportVo.getDetailSizeStatus()) {
            //新逻辑(报工数量 小于 款条码数量才能查看缝制任务)
            if (StrUtil.isNotBlank(querySeamingReportVo.getModelSampleNo())) {
                reportAndBarcodeList.add(f);
            } else if (f.getSuitFlag() != null && f.getSuitFlag() && reportedNum < f.getQuantity() * 2) {
                reportAndBarcodeList.add(f);
            } else if (reportedNum < f.getQuantity()) {
                reportAndBarcodeList.add(f);
            }

        } else {
            //老逻辑
            if (querySeamingReportVo.getReportCompletedStatus() == null || Objects.equals(querySeamingReportVo.getReportCompletedStatus(), 0)) {
                //查询默认未完成的数据
                if (reportedNum < pickNum) {
                    reportAndBarcodeList.add(f);
                }
            } else if (Objects.equals(querySeamingReportVo.getReportCompletedStatus(), 1)) {
                // 报工已完成判断
                if (reportedNum >= pickNum) {
                    reportAndBarcodeList.add(f);
                }
            }
        }
    }

    private static int getReportedNum(SeamingReportAndBarcodeGetVo f, Map<String, List<SeamingReport>> finalSeamingReportGroup) {
        int reportedNum = 0;
        if (finalSeamingReportGroup.get(f.getId()) != null) {
            reportedNum = finalSeamingReportGroup.get(f.getId()).stream().mapToInt(SeamingReport::getReportNum).sum();
            long count = finalSeamingReportGroup.get(f.getId()).stream().filter(f1 -> f1.getReportStatus().equals(SeamingReportStatus.ADOPT.getCode())).count();
            if (count > 0) {
                //展示协助工时
                f.setWagesShowStatus(Boolean.FALSE);
            }
        }
        return reportedNum;
    }

    @Override
    public List<SeamingReportGetVo> queryReportRecordCountList(SeamingReportQueryVo querySeamingReportVo) {
        // 1. 处理日期筛选，默认昨日至当天
        List<LocalDate> reportDateList = querySeamingReportVo.getReportDateList();
        LocalDate localDate = reportDateList.get(0);
        LocalDate endDate = reportDateList.get(1);
        LocalDateTime startCreateTime = localDate.atStartOfDay();
        LocalDateTime endCreateTime = endDate.atStartOfDay().plusDays(1).minusSeconds(1); // 23:59:59
        // 2. 仅展示当前用户的报工数据
        String reportPersonId = LoginHelper.getUserId();
        // 3. 按审核状态支持切换查看报工数据
        Byte reportStatus = querySeamingReportVo.getReportStatus();
        // 查询报工记录
        SeamingReportQueryDto reportQueryDto = SeamingReportQueryDto.builder()
                .startCreateTime(startCreateTime)
                .endCreateTime(endCreateTime)
//                .reportPersonId(reportPersonId)
                //改为了谁报工谁看，因为可能组长会帮其他人报工
                .creator(reportPersonId)
                .reportStatus(reportStatus != null ? reportStatus : null)
                .build();

        List<SeamingReport> reportList = seamingReportBiz.queryList(reportQueryDto);
        if (CollUtil.isEmpty(reportList)) {
            return new ArrayList<>();
        }
        // 获取所有涉及的 modelId 和 modelBarcodeId
        List<String> modelIds = reportList.stream().map(r -> r.getModelId()).distinct().collect(Collectors.toList());
        List<String> modelBarcodeIds = reportList.stream().map(r -> r.getModelBarcodeId()).distinct().collect(Collectors.toList());
        // 查询相关数据
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIds).build());
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().idList(modelBarcodeIds).build());
        // 构建映射
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        Map<String, ModelBarcode> modelBarcodeMap = modelBarcodes.stream().collect(Collectors.toMap(ModelBarcode::getId, Function.identity()));

        // 4. 提交总数=范围时间内，当前员工提交报工总数
        int submitTotal = reportList.stream().filter(r -> r.getCreator().equals(reportPersonId)).mapToInt(SeamingReport::getReportNum).sum();
        // 5. 待审核总数=范围时间内，当前员工当前状态“待审核”报工总数
        int pendingReviewTotal = reportList.stream()
                .filter(r -> r.getCreator().equals(reportPersonId) && SeamingReportStatus.WAIT.getCode().equals(r.getReportStatus()))
                .mapToInt(SeamingReport::getReportNum)
                .sum();
        // 6. 审核通过总数=范围时间内，当前员工当前状态“已审核”报工总数
        int reviewedTotal = reportList.stream()
                .filter(r -> r.getCreator().equals(reportPersonId) && SeamingReportStatus.ADOPT.getCode().equals(r.getReportStatus()))
                .mapToInt(SeamingReport::getAuditQuantity)
                .sum();
        // 处理 reportList，添加款式品名、颜色和尺码信息
        List<SeamingReportGetVo> seamingReportAndBarcodeGetVoList = reportList.stream().map(report -> {
            // 获取款式品名
            ModelViewDto modelViewDto = modelViewDtoMap.get(report.getModelId());
            String modelName = modelViewDto != null ? modelViewDto.getStyleClassifyName() : "未知款式";
            // 获取颜色和尺码
            ModelBarcode modelBarcode = modelBarcodeMap.get(report.getModelBarcodeId());
            String color = modelBarcode != null ? modelBarcode.getColorName() : "未知颜色";
            String size = modelBarcode != null ? modelBarcode.getMeasure() : "未知尺码";
            // 构建 SeamingReportGetVo
            return SeamingReportGetVo.builder()
                    .styleClassifyName(modelName)
                    .modelCode(report.getModelCode())
                    .id(report.getId())
                    .colorName(color)
                    .measure(size)
                    .reportNum(report.getReportNum())
                    .auditQuantity(report.getAuditQuantity())
                    .reportStatus(report.getReportStatus())
                    .createTime(report.getCreateTime())
                    .auditPersonName(report.getAuditPersonName())
                    .build();
        }).collect(Collectors.toList());
        // 构建返回结果
        SeamingReportGetVo result = SeamingReportGetVo.builder()
                .submitTotal(submitTotal)
                .pendingReviewTotal(pendingReviewTotal)
                .reviewedTotal(reviewedTotal)
                .seamingReportAndBarcodeGetVoList(seamingReportAndBarcodeGetVoList) // 添加详情数据
                .build();
        return Collections.singletonList(result);
    }

    @Override
    public List<SeamingReportGetVo> queryReportPersonName(SeamingReportQueryVo querySeamingReportVo) {
        // 校验参数
        if (StrUtil.isBlank(querySeamingReportVo.getSampleingTaskId())) {
            throw new ServiceException("任务id必填");
        }
        // 根据sampleingTaskId查询SeamingReport数据
        SeamingReportQueryDto build = SeamingReportQueryDto.builder()
                .sampleingTaskId(querySeamingReportVo.getSampleingTaskId())
                .build();
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(build);
        // 如果有报工记录，则按原有逻辑处理
        if (CollUtil.isNotEmpty(seamingReports)) {
            // 使用LinkedHashSet保持顺序并去重，然后转换为List
            Set<String> processedPersonIds = new LinkedHashSet<>();
            return seamingReports.stream()
                    .filter(report -> StrUtil.isNotBlank(report.getReportPersonId()))
                    .filter(report -> processedPersonIds.add(report.getReportPersonId()))
                    .map(report -> SeamingReportGetVo.builder()
                            .reportPersonId(report.getReportPersonId())
                            .reportPersonName(report.getReportPersonName())
                            .build())
                    .collect(Collectors.toList());
        } else {
            // 如果没有报工记录，则从班组人员信息中获取所有可能的报工人
            List<WorkTeam> workTeams = workTeamBiz.queryList(WorkTeamQueryDto.builder().teamType("1").build());
            List<WorkTeamPerson> teamPersons = workTeams.stream()
                    .map(workTeam -> workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().workTeamId(workTeam.getId()).build()))
                    .flatMap(Collection::stream)
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(teamPersons)) {
                return Collections.emptyList();
            }
            // 获取所有人员ID
            List<String> personIds = teamPersons.stream()
                    .map(WorkTeamPerson::getPersonId)
                    .filter(StrUtil::isNotBlank)
                    .distinct()
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(personIds)) {
                return Collections.emptyList();
            }
            // 查询人员详细信息
            List<AccountUserViewDto> accountUsers = accountUserClient.queryList(
                    AccountUserQueryDto.builder()
                            .idList(personIds)
                            .build()
            );
            if (CollUtil.isEmpty(accountUsers)) {
                return Collections.emptyList();
            }
            // 转换为返回格式
            return accountUsers.stream()
                    .map(user -> SeamingReportGetVo.builder()
                            .reportPersonId(user.getId())
                            .reportPersonName(user.getName())
                            .build())
                    .collect(Collectors.toList());
        }
    }

    /**
     * 查询报工用户列表
     */
    @Override
    public List<JSONObject> queryUserList(SeamingReportQueryVo querySeamingReportVo) {
        if (StrUtil.isBlank(querySeamingReportVo.getSampleingTaskId())) {
            throw new ServiceException("任务id必填:sampleingTaskId");
        }

        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().sampleingTaskId(querySeamingReportVo.getSampleingTaskId())
                .suit(querySeamingReportVo.getSuit())
                .build());
        if (CollUtil.isEmpty(seamingReports)) {
            return null;
        }
        //报工人员id
        List<String> personIdList = seamingReports.stream().map(SeamingReport::getReportPersonId).distinct().toList();
        //查询员工分配数据(查询缝制分配即可)
        Map<String, ModelSamplingTaskAllocation> taskAllocationMap;
        List<ModelSamplingTaskAllocation> samplingTaskAllocations = modelSamplingTaskAllocationBiz.queryList(ModelSamplingTaskAllocationQueryDto.builder()
                .sampleingTaskIdList(seamingReports.stream().map(SeamingReport::getSampleingTaskId).distinct().toList())
                .personIdList(personIdList)
                .build());
        if (CollUtil.isNotEmpty(samplingTaskAllocations)) {
            taskAllocationMap = samplingTaskAllocations.stream().collect(Collectors.toMap(m -> m.getSampleingTaskId() + "_" + m.getPersonId(), Function.identity(), (k1, k2) -> k2));
        } else {
            taskAllocationMap = new HashMap<>();
        }
        LinkedHashMap<String, JSONObject> linkedHashMap = new LinkedHashMap<>();
        //遍历返回缝制员工数据
        seamingReports.forEach(seamingReport -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("id", seamingReport.getReportPersonId());
            jsonObject.put("personId", seamingReport.getReportPersonId());
            jsonObject.put("personName", seamingReport.getReportPersonName());

            ModelSamplingTaskAllocation taskAllocation = taskAllocationMap.get(seamingReport.getSampleingTaskId() + "_" + seamingReport.getReportPersonId());
            if (taskAllocation != null) {
                jsonObject.put("workTeamId", taskAllocation.getWorkTeamId());
                jsonObject.put("workTeamName", taskAllocation.getWorkTeamName());
            }
            linkedHashMap.put(seamingReport.getReportPersonId(), jsonObject);
        });
        return linkedHashMap.values().stream().toList();
    }

    /**
     * 删除报工记录(同安)
     */
    @Override
    public Boolean taDeleteSeamingReport(SeamingReportQueryVo querySeamingReportVo) {

        if (CollUtil.isEmpty(querySeamingReportVo.getIdList()) && StrUtil.isBlank(querySeamingReportVo.getId())) {
            throw new ServiceException("请选择要删除的数据");
        }

        // 先查询要报工的数据
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().id(querySeamingReportVo.getId())
                .idList(querySeamingReportVo.getIdList())
                .build());
        if (CollUtil.isEmpty(seamingReports)) {
            throw new ServiceException("报工数据不存在");
        }

        // 按照任务+报工人汇总
        Map<String, List<SeamingReport>> personAndTaskGroup = seamingReports.stream().map(m -> {
            if (StrUtil.isBlank(m.getSuit())) {
                m.setSuit("");
            }
            return m;
        }).collect(Collectors.groupingBy(g -> g.getSuit() + "_" + g.getReportPersonId() + "_" + g.getSampleingTaskId()));


        List<ModelSamplingTask> updateModelSamplingTasks = new ArrayList<>();
        List<SeamingReportUserSummary> updateSeamingReportUserSummary = new ArrayList<>();
        List<String> deleteSeamingReportUserSummaryIdList = new ArrayList<>();

        // 批量处理修改和删除的数据
        processData(seamingReports, updateModelSamplingTasks, personAndTaskGroup,
                deleteSeamingReportUserSummaryIdList, updateSeamingReportUserSummary);

        // 数据保存
        List<SeamingReportUserSummaryHoursWages> seamingReportUserSummaryHoursWages = summaryHoursWagesBiz.queryList(SeamingReportUserSummaryHoursWagesQueryDto.builder()
                .seamingReportUserSummaryIdList(deleteSeamingReportUserSummaryIdList).build());
        if (CollUtil.isNotEmpty(seamingReportUserSummaryHoursWages)) {
            summaryHoursWagesBiz.removeBatchByIds(seamingReportUserSummaryHoursWages.stream().map(SeamingReportUserSummaryHoursWages::getId).distinct().toList());
        }
        if (CollUtil.isNotEmpty(updateModelSamplingTasks)) {
            modelSamplingTaskBiz.updateBatchById(updateModelSamplingTasks);
        }
        if (CollUtil.isNotEmpty(updateSeamingReportUserSummary)) {
            seamingReportUserSummaryBiz.updateBatchById(updateSeamingReportUserSummary);
        }
        if (CollUtil.isNotEmpty(deleteSeamingReportUserSummaryIdList)) {
            seamingReportUserSummaryBiz.removeByIds(deleteSeamingReportUserSummaryIdList);
        }
        return seamingReportBiz.removeByIds(seamingReports.stream().map(SeamingReport::getId).toList());
    }

    /**
     * 根据条件查询样衣报工明细数据 分页
     * @param querySeamingReportDto
     * @return
     */
    @Override
    public PageInfo<SeamingReportViewDto> querySeamingReportDetailPage(SeamingReportQueryDto querySeamingReportDto) {

        // 查询条件处理
        if (StrUtil.isNotBlank(querySeamingReportDto.getModelCode()) || StrUtil.isNotBlank(querySeamingReportDto.getStageDictionaryDetailCode())
                || StrUtil.isNotBlank(querySeamingReportDto.getQuarterDictionaryDetailCode()) || StrUtil.isNotBlank(querySeamingReportDto.getBrandId())
                || StrUtil.isNotBlank(querySeamingReportDto.getStyleClassifyId())) {
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().likeModelCode(querySeamingReportDto.getModelCode())
                    .stageDictionaryDetailCode(querySeamingReportDto.getStageDictionaryDetailCode())
                    .quarterDictionaryDetailCode(querySeamingReportDto.getQuarterDictionaryDetailCode())
                    .brandId(querySeamingReportDto.getBrandId())
                    .styleClassifyId(querySeamingReportDto.getStyleClassifyId()).build());
            if (CollUtil.isEmpty(modelViewDtos)) {
                return null;
            }
            List<String> modelIdList = modelViewDtos.stream().map(ModelViewDto::getId).toList();
            querySeamingReportDto.setModelIdList(modelIdList);
        }

        // 查询报工数据
        PageInfo<SeamingReportViewDto> seamingReportViewDtoPageInfo = seamingReportBiz.querySeamingReportPage(querySeamingReportDto);

        if (seamingReportViewDtoPageInfo == null){
            return null;
        }
        List<SeamingReportViewDto> seamingReportViewDtos = seamingReportViewDtoPageInfo.getList();

        // 获取款式信息
        Map<String, ModelViewDto> modelViewDtoMap = getModelViewDtoMap(seamingReportViewDtos);
        // 获取样衣码数据
        Map<String, ModelBarcode> modelBarcodeMap = getModelBarcodeMap(seamingReportViewDtos);
        // 获取报工对应的特殊工时记录
        Map<String, List<SeamingReportUserSummaryHoursWages>> summaryHoursWagesMap = getSummaryHoursWagesMap(seamingReportViewDtos);
        // 获取员工组别信息
        Map<String, String> groupNameMap = getGroupNameMap(seamingReportViewDtos);
        // 获取员工账号信息
        Map<String, String> employeeAccountMap = getEmployeeAccountMap(seamingReportViewDtos);

        for (SeamingReportViewDto seamingReportViewDto : seamingReportViewDtos) {
            if (modelViewDtoMap.containsKey(seamingReportViewDto.getModelId())){
                ModelViewDto modelViewDto = modelViewDtoMap.get(seamingReportViewDto.getModelId());
                seamingReportViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                seamingReportViewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                seamingReportViewDto.setBrandName(modelViewDto.getBrandName());
                seamingReportViewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            }
            if (modelBarcodeMap.containsKey(seamingReportViewDto.getModelBarcodeId())){
                ModelBarcode modelBarcode = modelBarcodeMap.get(seamingReportViewDto.getModelBarcodeId());
                seamingReportViewDto.setArticleNo(modelBarcode.getArticleNo());
                seamingReportViewDto.setMeasure(modelBarcode.getMeasure());
                seamingReportViewDto.setColorName(modelBarcode.getColorName());
            }
            if (summaryHoursWagesMap.containsKey(seamingReportViewDto.getSampleingTaskId())){
                List<SeamingReportUserSummaryHoursWages> seamingReportUserSummaryHoursWages = summaryHoursWagesMap.get(seamingReportViewDto.getSampleingTaskId());
                BigDecimal hours = seamingReportUserSummaryHoursWages.stream().map(SeamingReportUserSummaryHoursWages::getHours).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                String assistUserName = seamingReportUserSummaryHoursWages.stream().map(SeamingReportUserSummaryHoursWages::getAssistUserName).collect(Collectors.joining(","));
                seamingReportViewDto.setHours(hours);
                seamingReportViewDto.setAssistUserName(assistUserName);
            }
            // 设置组别信息
            if (groupNameMap.containsKey(seamingReportViewDto.getReportPersonId())) {
                seamingReportViewDto.setGroupName(groupNameMap.get(seamingReportViewDto.getReportPersonId()));
            }
            // 设置员工账号信息
            if (employeeAccountMap.containsKey(seamingReportViewDto.getReportPersonId())) {
                seamingReportViewDto.setEmployeeAccount(employeeAccountMap.get(seamingReportViewDto.getReportPersonId()));
            }
        }

        return seamingReportViewDtoPageInfo;
    }

    /**
     * 获取款式信息
     * @param seamingReportViewDtos
     * @return
     */
    private Map<String, ModelViewDto> getModelViewDtoMap(List<SeamingReportViewDto> seamingReportViewDtos) {
        List<String> modelIdList = seamingReportViewDtos.stream().map(SeamingReportViewDto::getModelId).distinct().toList();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }
        return modelViewDtoMap;
    }

    /**
     * 获取样衣码数据
     * @param seamingReportViewDtos
     * @return
     */
    private Map<String, ModelBarcode> getModelBarcodeMap(List<SeamingReportViewDto> seamingReportViewDtos) {
        List<String> modelBarcodeIdList = seamingReportViewDtos.stream().map(SeamingReportViewDto::getModelBarcodeId).distinct().toList();
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().idList(modelBarcodeIdList).build());
        Map<String, ModelBarcode> modelBarcodeMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelBarcodes)) {
            modelBarcodeMap = modelBarcodes.stream().collect(Collectors.toMap(ModelBarcode::getId, Function.identity()));
        }
        return modelBarcodeMap;
    }

    /**
     * 获取报工对应的特殊工时记录
     * @param seamingReportViewDtos
     */
    private Map<String, List<SeamingReportUserSummaryHoursWages>> getSummaryHoursWagesMap(List<SeamingReportViewDto> seamingReportViewDtos) {
        Map<String, List<SeamingReportUserSummaryHoursWages>> summaryHoursWagesMap = new HashMap<>();
        List<String> samplingTaskIdList = seamingReportViewDtos.stream().map(SeamingReportViewDto::getSampleingTaskId).distinct().toList();
        if (CollUtil.isNotEmpty(samplingTaskIdList)) {
            List<SeamingReportUserSummaryHoursWages> seamingReportUserSummaryHoursWages = summaryHoursWagesBiz.queryList(SeamingReportUserSummaryHoursWagesQueryDto.builder().sampleingTaskIdList(samplingTaskIdList)
                    .wagesType(SeamingReportUserSummaryWagesType.ASSIST.getCode()).build());
            if (CollUtil.isNotEmpty(seamingReportUserSummaryHoursWages)) {
                summaryHoursWagesMap = seamingReportUserSummaryHoursWages.stream().collect(Collectors.groupingBy(SeamingReportUserSummaryHoursWages::getSampleingTaskId));
            }
        }
        return summaryHoursWagesMap;
    }

    /**
     *  批量处理修改和删除的数据
     * @param seamingReports 报工数据
     * @param updateModelSamplingTasks 报工汇总数据
     * @param personAndTaskGroup 按照任务+报工人汇总
     * @param deleteSeamingReportUserSummaryIdList 删除的样衣员工报工数据id
     * @param updateSeamingReportUserSummary 修改的样衣员工报工数据
     */
    private void processData(List<SeamingReport> seamingReports, List<ModelSamplingTask> updateModelSamplingTasks,
                             Map<String, List<SeamingReport>> personAndTaskGroup, List<String> deleteSeamingReportUserSummaryIdList,
                             List<SeamingReportUserSummary> updateSeamingReportUserSummary) {

        // 收集任务id和报工人id
        List<String> sampleingTaskIdList = seamingReports.stream().map(SeamingReport::getSampleingTaskId).distinct().toList();
        List<String> reportPersonIdList = seamingReports.stream().map(SeamingReport::getReportPersonId).distinct().toList();

        // 1.更新样衣任务表
        sampleingTaskIdList.forEach(sampleingTaskId -> {
            ModelSamplingTask modelSamplingTask = ModelSamplingTask.builder()
                    .id(sampleingTaskId).reportCompleteStatus(Boolean.FALSE).build();
            updateModelSamplingTasks.add(modelSamplingTask);
        });

        // 2.更新样衣员工报工汇总表
        List<SeamingReportUserSummary> seamingReportUserSummaries = seamingReportUserSummaryBiz.queryList(SeamingReportUserSummaryQueryDto.builder()
                .sampleingTaskIdList(sampleingTaskIdList)
                .reportPersonIdList(reportPersonIdList)
                .build());

        // 按照任务+报工人汇总
        Map<String, List<SeamingReportUserSummary>> seamingReportUserSummaryMap = seamingReportUserSummaries.stream().map(m -> {
            if (StrUtil.isBlank(m.getSuit())) {
                m.setSuit("");
            }
            return m;
        }).collect(Collectors.groupingBy(g -> g.getSuit() + "_" + g.getReportPersonId() + "_" + g.getSampleingTaskId()));

        personAndTaskGroup.forEach((k, v) -> {
            if (seamingReportUserSummaryMap.containsKey(k)) {
                SeamingReportUserSummary seamingReportUserSummary = seamingReportUserSummaryMap.get(k).get(0);
                Integer deleteReportNum = v.stream().map(SeamingReport::getReportNum).reduce(Integer::sum).orElse(0);
                seamingReportUserSummary.setReportNum(seamingReportUserSummary.getReportNum() - deleteReportNum);

                // 汇总表小于0的直接删除
                if (seamingReportUserSummary.getReportNum() <= 0) {
                    deleteSeamingReportUserSummaryIdList.add(seamingReportUserSummary.getId());
                } else {
                    updateSeamingReportUserSummary.add(seamingReportUserSummary);
                }
            }
        });
    }

    /**
     * 获取员工组别信息
     *
     * @param seamingReportViewDtos
     * @return
     */
    private Map<String, String> getGroupNameMap(List<SeamingReportViewDto> seamingReportViewDtos) {
        Map<String, String> groupNameMap = new HashMap<>();

        // 获取所有报工人员ID
        List<String> personIdList = seamingReportViewDtos.stream()
                .map(SeamingReportViewDto::getReportPersonId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        if (CollUtil.isEmpty(personIdList)) {
            return groupNameMap;
        }

        // 查询班组人员关系
        List<WorkTeamPerson> workTeamPersons = workTeamPersonBiz.queryList(
                WorkTeamPersonQueryDto.builder().personIdList(personIdList).build());

        if (CollUtil.isEmpty(workTeamPersons)) {
            return groupNameMap;
        }

        // 获取班组信息
        List<String> workTeamIdList = workTeamPersons.stream()
                .map(WorkTeamPerson::getWorkTeamId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        Map<String, WorkTeam> workTeamMap = new HashMap<>();
        if (CollUtil.isNotEmpty(workTeamIdList)) {
            List<WorkTeam> workTeams = workTeamBiz.queryList(
                    WorkTeamQueryDto.builder().idList(workTeamIdList).build());
            if (CollUtil.isNotEmpty(workTeams)) {
                workTeamMap = workTeams.stream()
                        .collect(Collectors.toMap(WorkTeam::getId, Function.identity()));
            }
        }

        // 构建人员ID到组别名称的映射
        for (WorkTeamPerson workTeamPerson : workTeamPersons) {
            if (workTeamMap.containsKey(workTeamPerson.getWorkTeamId())) {
                WorkTeam workTeam = workTeamMap.get(workTeamPerson.getWorkTeamId());
                groupNameMap.put(workTeamPerson.getPersonId(), workTeam.getTeamName());
            }
        }

        return groupNameMap;
    }

    /**
     * 获取员工账号信息
     *
     * @param seamingReportViewDtos
     * @return
     */
    private Map<String, String> getEmployeeAccountMap(List<SeamingReportViewDto> seamingReportViewDtos) {
        Map<String, String> employeeAccountMap = new HashMap<>();

        // 获取所有报工人员ID
        List<String> personIdList = seamingReportViewDtos.stream()
                .map(SeamingReportViewDto::getReportPersonId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        if (CollUtil.isEmpty(personIdList)) {
            return employeeAccountMap;
        }

        // 查询用户信息
        List<AccountUserViewDto> accountUsers = accountUserClient.queryList(
                AccountUserQueryDto.builder().idList(personIdList).build());

        if (CollUtil.isNotEmpty(accountUsers)) {
            employeeAccountMap = accountUsers.stream()
                    .collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getWorkNo));
        }

        return employeeAccountMap;
    }

    /**
     * 导出样衣报工明细
     *
     * @param querySeamingReportDto 查询条件
     * @return 导出数据列表
     */
    @Override
    public List<SeamingReportExportVo> exportSeamingReportDetail(SeamingReportQueryDto querySeamingReportDto) {
        // 不设置分页参数，查询全部数据用于导出
        querySeamingReportDto.setIndex(1);
        querySeamingReportDto.setSize(10000);

        // 查询数据
        PageInfo<SeamingReportViewDto> pageInfo = querySeamingReportDetailPage(querySeamingReportDto);

        List<SeamingReportGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SeamingReportMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        // 转换为导出格式并处理格式化
        List<SeamingReportExportVo> exportVoList = new ArrayList<>();
        for (SeamingReportGetVo getVo : getVoList) {
            SeamingReportExportVo exportVo = SeamingReportMapper.INSTANCE.getVo2ExportVo(getVo);

            // 格式化日期
            if (getVo.getCreateTime() != null) {
                exportVo.setCreateTime(getVo.getCreateTime().format(DateTimeFormatter.ofPattern(DatePattern.NORM_DATETIME_PATTERN)));
            }

            // 格式化工时：如果有小数就保留两位，没有小数就不保留
            if (getVo.getHours() != null) {
                BigDecimal hours = getVo.getHours();
                // 判断是否为整数
                if (hours.scale() <= 0 || hours.compareTo(hours.setScale(0, RoundingMode.DOWN)) == 0) {
                    exportVo.setHours(hours.setScale(0).toString());
                } else {
                    exportVo.setHours(hours.setScale(2, RoundingMode.HALF_UP).toString());
                }
            }

            exportVoList.add(exportVo);
        }

        return exportVoList;
    }
}
