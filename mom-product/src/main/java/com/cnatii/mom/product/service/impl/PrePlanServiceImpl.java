package com.cnatii.mom.product.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataProcessConfigClient;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.ProcessType;
import com.cnatii.mom.common.enums.product.PreJobStatus;
import com.cnatii.mom.common.enums.product.PreJobType;
import com.cnatii.mom.common.enums.product.PrePlanConfigStatus;
import com.cnatii.mom.common.enums.product.PrePlanInspectType;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.modify.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.*;
import com.cnatii.mom.product.service.PrePlanConfService;
import com.cnatii.mom.product.service.PrePlanService;
import com.cnatii.mom.product.vo.input.PrePlanBomExcelPutVo;
import com.cnatii.mom.product.vo.output.PrePlanBomExportVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.cnatii.mom.common.mybatis.core.mapper.BaseMapperPlus.log;

/**
 * <p>
 * 产前计划 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Service
public class PrePlanServiceImpl implements PrePlanService {

    @Resource
    private PrePlanBiz biz;
    @Resource
    private ModelBiz modelBiz;
    @Resource
    private PrePlanSizeBiz prePlanSizeBiz;
    @Resource
    private ModelSizeBiz modelSizeBiz;
    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;
    @Resource
    private ModelBomBiz modelBomBiz;
    @Resource
    private ModelBomItemBiz modelBomItemBiz;
    @Resource
    private PrePlanBomBiz prePlanBomBiz;
    @Resource
    private PrePlanPrintInfoBiz prePlanPrintInfoBiz;
    @Resource
    private PrePlanConfBiz prePlanConfBiz;
    @Resource
    private PrePlanConfService prePlanConfService;
    @Resource
    private PrePlanConfJobBiz prePlanConfJobBiz;
    @Resource
    private PrePlanInspectBiz prePlanInspectBiz;
    @Resource
    private PreJobBiz preJobBiz;
    @Resource
    private PrePlanConfPrintBiz prePlanConfPrintBiz;
    @Resource
    private PrePlanReportRecordBiz prePlanReportRecordBiz;
    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private DataProcessConfigClient processConfigClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;


    @Resource
    private CommonLogic commonLogic;

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/15 15:05:01
     */
    @Override
    public Boolean add(PrePlanAddDto addDto) {

        // 获取款式信息
        Model model = modelBiz.queryById(addDto.getModelId());
        if (model == null) {
            return false;
        }
        List<PrePlan> prePlans = biz.queryList(PrePlanQueryDto.builder().build());

        // 保存计划信息
        PrePlanAddDto p = new PrePlanAddDto();
        p.setTenantId(TenantEnum.CHANGTING.getCode());
        p.setPlanNo(String.format("%04d", prePlans.size() + 1));
        p.setModelId(model.getId());
        p.setModelCode(model.getModelCode());
        p.setStyleClassifyId(model.getStyleClassifyId());
        p.setStyleClassifyName(model.getStyleClassifyName());
        p.setBrandId(model.getBrandId());
        p.setBrandName(model.getBrandName());
        p.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
        p.setQuarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode());

        // 保存计划信息
        biz.add(p);

        return Boolean.TRUE;
    }

    /**
     * 查询预计划页面
     *
     * @param queryPrePlanDto 查询预计划数据
     * @return {@link PageInfo }<{@link PrePlanViewDto }>
     * @author lifuhao
     * @date 2024/10/15 15:19:35
     */
    @Override
    public PageInfo<PrePlanViewDto> queryPrePlanPage(PrePlanQueryDto queryPrePlanDto) {
        PageInfo<PrePlanViewDto> prePlanViewDtoPageInfo = biz.queryPrePlanPage(queryPrePlanDto);
        if (prePlanViewDtoPageInfo == null) {
            return null;
        }
        List<String> prePlanIds = prePlanViewDtoPageInfo.getList().stream().map(PrePlanViewDto::getId).toList();

        // 封装响应数据
        encapsulateResponseData(prePlanIds, prePlanViewDtoPageInfo);


        return prePlanViewDtoPageInfo;
    }

    /**
     * 封装响应数据
     *
     * @param prePlanIds             预先计划id
     * @param prePlanViewDtoPageInfo 预先计划查看数据到页面信息
     * @author lifuhao
     * @date 2024/11/21 20:05:36
     */
    private void encapsulateResponseData(List<String> prePlanIds, PageInfo<PrePlanViewDto> prePlanViewDtoPageInfo) {
        // 查询当前计划键值对
        Map<String, List<PrePlanConfJob>> prePlanConfJobMap = new HashMap<>();
        if (CollUtil.isNotEmpty(prePlanIds)) {
            List<PrePlanConfJob> prePlanConfJobs = prePlanConfJobBiz.queryList(PrePlanConfJobQueryDto.builder().planIdList(prePlanIds).build());
            if (CollUtil.isNotEmpty(prePlanConfJobs)) {
                prePlanConfJobMap = prePlanConfJobs.stream().collect(Collectors.groupingBy(PrePlanConfJob::getPlanId));
            }
        }
        prePlanConfBiz.queryList(PrePlanConfQueryDto.builder().planIdList(prePlanIds).build());

        // 获取尺码信息
        Map<String, List<PrePlanSize>> prePlanSizeMap = new HashMap<>();
        List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().planIdList(prePlanIds).build());
        if (CollUtil.isNotEmpty(prePlanSizes)) {
            prePlanSizeMap = prePlanSizes.stream().collect(Collectors.groupingBy(PrePlanSize::getPlanId));
        }

        // 获取菲票报工数据
        Map<String, List<PrePlanReportRecord>> prePlanReportRecordMap = new HashMap<>();
        List<PrePlanReportRecord> prePlanReportRecords = prePlanReportRecordBiz.queryList(PrePlanReportRecordQueryDto.builder().planIdList(prePlanIds).build());
        if (CollUtil.isNotEmpty(prePlanReportRecords)) {
            prePlanReportRecordMap = prePlanReportRecords.stream().collect(Collectors.groupingBy(PrePlanReportRecord::getPlanId));
        }

        // 获取封样品检的数据
        Map<String, List<PrePlanInspect>> prePlanInspectMap = new HashMap<>();
        List<PrePlanInspect> prePlanInspectList = prePlanInspectBiz.queryList(PrePlanInspectQueryDto.builder().planIdList(prePlanIds).build());
        if (CollUtil.isNotEmpty(prePlanInspectList)) {
            prePlanInspectMap = prePlanInspectList.stream().collect(Collectors.groupingBy(PrePlanInspect::getPlanId));
        }

        for (PrePlanViewDto prePlanViewDto : prePlanViewDtoPageInfo.getList()) {
            prePlanViewDto.setDispatchStatusName(BooleanEnum.getNameByIntCode(prePlanViewDto.getDispatchStatus()));
            prePlanViewDto.setBtnsStatus(prePlanViewDto.getDispatchStatus());
            // 当前进度
            if (prePlanConfJobMap.containsKey(prePlanViewDto.getId())) {
                List<PrePlanConfJob> prePlanConfJobs = prePlanConfJobMap.get(prePlanViewDto.getId());
                PrePlanConfJob prePlanConfJob = prePlanConfJobs.get(0);
                prePlanViewDto.setCurrentProgress(prePlanConfJob.getProcessName());
                prePlanViewDto.setCurrentResponsiblePerson(prePlanConfJob.getResponsiblePersonName());
            }
            // 封样数量  产前样数量
            if (prePlanSizeMap.containsKey(prePlanViewDto.getId())) {
                List<PrePlanSize> prePlanSizeList = prePlanSizeMap.get(prePlanViewDto.getId());
                Integer sealedSampleNum = prePlanSizeList.stream().filter(p -> p.getSealedSampleNum() != null)
                        .map(PrePlanSize::getSealedSampleNum).reduce(Integer::sum).orElse(0);
                Integer preProductSampleNum = prePlanSizeList.stream().filter(p -> p.getPreProductSampleNum() != null)
                        .map(PrePlanSize::getPreProductSampleNum).reduce(Integer::sum).orElse(0);
                prePlanViewDto.setSealedSampleNum(sealedSampleNum);
                prePlanViewDto.setPreProductSampleNum(preProductSampleNum);
            }
            // 封样完成数量  产前样完成数量
            if (prePlanReportRecordMap.containsKey(prePlanViewDto.getId())) {
                List<PrePlanReportRecord> prePlanReportRecordList = prePlanReportRecordMap.get(prePlanViewDto.getId());
                Integer sealedSampleCompletedNum = prePlanReportRecordList.stream().filter(p -> PreJobType.PREPLAN_SEALED_SAMPLE.getCode()
                        .equals(p.getProcessCode())).map(PrePlanReportRecord::getReorptCount).reduce(Integer::sum).orElse(0);
                Integer preProductSampleCompletedNum = prePlanReportRecordList.stream().filter(p -> PreJobType.PREPLAN_PRODUCTION_SAMPLE.getCode()
                        .equals(p.getProcessCode())).map(PrePlanReportRecord::getReorptCount).reduce(Integer::sum).orElse(0);
                prePlanViewDto.setSealedSampleCompletedNum(sealedSampleCompletedNum);
                prePlanViewDto.setPreProductSampleCompletedNum(preProductSampleCompletedNum);
            }
            // 检验结果
            if (prePlanInspectMap.containsKey(prePlanViewDto.getId())) {
                handleData(prePlanViewDto, prePlanInspectMap);
            }
        }
    }

    private static void handleData(PrePlanViewDto prePlanViewDto, Map<String, List<PrePlanInspect>> prePlanInspectMap) {
        List<PrePlanInspect> prePlanInspects = prePlanInspectMap.get(prePlanViewDto.getId());
        PrePlanInspect prePlanInspect = prePlanInspects.get(0);
        if (PrePlanInspectType.TO_BE_CHECKED.getCode().equals(prePlanInspect.getInternalInspecResult())
                || PrePlanInspectType.TO_BE_CHECKED.getCode().equals(prePlanInspect.getExternalInspecResult())) {
            prePlanViewDto.setInspectionResults(PrePlanInspectType.TO_BE_CHECKED.getName());
        } else if (PrePlanInspectType.QUALIFIED.getCode().equals(prePlanInspect.getInternalInspecResult())
                && PrePlanInspectType.QUALIFIED.getCode().equals(prePlanInspect.getExternalInspecResult())) {
            prePlanViewDto.setInspectionResults(PrePlanInspectType.QUALIFIED.getName());
        } else if (PrePlanInspectType.NOT_QUALIFIED.getCode().equals(prePlanInspect.getInternalInspecResult())
                || PrePlanInspectType.NOT_QUALIFIED.getCode().equals(prePlanInspect.getExternalInspecResult())) {
            prePlanViewDto.setInspectionResults(PrePlanInspectType.NOT_QUALIFIED.getName());
        }
    }

    /**
     * 组合查询列表
     *
     * @param queryPrePlanDto 查询预计划数据
     * @return {@link List }<{@link PrePlanViewDto }>
     * @author lifuhao
     * @date 2024/10/15 18:48:34
     */
    @Override
    public PrePlanViewDto combinationQueryList(PrePlanQueryDto queryPrePlanDto) {

        PrePlanViewDto prePlanViewDto = new PrePlanViewDto();
        List<PrePlanSizeViewDto> prePlanSizeViewDtos = new ArrayList<>();
        List<PrePlanBomViewDto> prePlanBomViewDtos = new ArrayList<>();
        List<PrePlanPrintInfoViewDto> prePlanPrintInfoViewDtos = new ArrayList<>();
        List<PrePlanConfViewDto> prePlanConfViewDtos = new ArrayList<>();

        // 没有产前计划id 说明是新增 直接用款式id去获取数据
        if (StrUtil.isBlank(queryPrePlanDto.getId()) && StrUtil.isNotBlank(queryPrePlanDto.getModelId())) {
            handleData(queryPrePlanDto, prePlanSizeViewDtos, prePlanBomViewDtos, prePlanConfViewDtos);
        } else if (queryPrePlanDto.getId() != null) {
            // 存在产前计划id  说明编辑 回写即可

            // 回写产前计划尺码信息
            List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().planId(queryPrePlanDto.getId()).build());
            if (CollUtil.isNotEmpty(prePlanSizes)) {
                prePlanSizeViewDtos = PrePlanSizeMapper.INSTANCE.entityList2ViewDtoList(prePlanSizes);
            }

            // 回写产前计划BOM信息
            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(queryPrePlanDto.getModelId()).build());
            Map<String, List<ModelBomItem>> modelBomItemMap = new HashMap<>();
            if (CollUtil.isNotEmpty(modelBomItems)) {
                modelBomItemMap = modelBomItems.stream().collect(Collectors.groupingBy(m -> m.getColourArticleNo() + m.getModelBomId()));
            }
            Map<String, ModelBom> modelBomMap = new HashMap<>();
            List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(queryPrePlanDto.getModelId()).build());
            if (CollUtil.isNotEmpty(modelBoms)) {
                modelBomMap = modelBoms.stream().collect(Collectors.toMap(ModelBom::getId, Function.identity()));
            }
            List<PrePlanBom> prePlanBoms = prePlanBomBiz.queryList(PrePlanBomQueryDto.builder().planId(queryPrePlanDto.getId()).build());
            if (CollUtil.isNotEmpty(prePlanBoms)) {
                prePlanBomViewDtos = PrePlanBomMapper.INSTANCE.entityList2ViewDtoList(prePlanBoms);
                for (PrePlanBomViewDto prePlanBomViewDto : prePlanBomViewDtos) {
                    if (modelBomMap.containsKey(prePlanBomViewDto.getBomId())) {
                        ModelBom modelBom = modelBomMap.get(prePlanBomViewDto.getBomId());
                        prePlanBomViewDto.setWeight(modelBom.getWeight());
                        prePlanBomViewDto.setWidth(modelBom.getWidth());
                        prePlanBomViewDto.setPartCode(modelBom.getPartCode());
                    }
                    if (modelBomItemMap.containsKey(prePlanBomViewDto.getArticleNo() + prePlanBomViewDto.getBomId())) {
                        List<ModelBomItem> modelBomItemList = modelBomItemMap.get(prePlanBomViewDto.getArticleNo() + prePlanBomViewDto.getBomId());
                        ModelBomItem modelBomItem = modelBomItemList.get(0);
                        prePlanBomViewDto.setColourDetails(modelBomItem.getColourDetails());
                    }
                }
            }

            // 回写产前印绣花信息
            List<PrePlanPrintInfo> prePlanPrintInfos = prePlanPrintInfoBiz.queryList(PrePlanPrintInfoQueryDto.builder().planId(queryPrePlanDto.getId()).build());
            if (CollUtil.isNotEmpty(prePlanPrintInfos)) {
                prePlanPrintInfoViewDtos = PrePlanPrintInfoMapper.INSTANCE.entityList2ViewDtoList(prePlanPrintInfos);
            }

            // 回写产前计划配置信息
            prePlanConfViewDtos = prePlanConfService.queryList(PrePlanConfQueryDto.builder().planId(queryPrePlanDto.getId()).build());

            PrePlan prePlan = biz.queryById(queryPrePlanDto.getId());
            prePlanViewDto = PrePlanMapper.INSTANCE.entity2ViewDto(prePlan);
        }
        prePlanViewDto.setPrePlanSizePutVos(prePlanSizeViewDtos);
        prePlanViewDto.setPrePlanBomPutVos(prePlanBomViewDtos);
        prePlanViewDto.setPrePlanPrintInfoPutVos(prePlanPrintInfoViewDtos);
        prePlanViewDto.setPrePlanConfPutVos(prePlanConfViewDtos);

        return prePlanViewDto;
    }

    private void handleData(PrePlanQueryDto queryPrePlanDto, List<PrePlanSizeViewDto> prePlanSizeViewDtos, List<PrePlanBomViewDto> prePlanBomViewDtos, List<PrePlanConfViewDto> prePlanConfViewDtos) {
        // 查询款式货号信息
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .modelId(queryPrePlanDto.getModelId()).build());
        // 查询款式尺码信息
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder()
                .modelId(queryPrePlanDto.getModelId()).build());

        if (CollUtil.isNotEmpty(modelSizes)) {
            for (ModelSize modelSize : modelSizes) {
                for (ModelColourGroup modelColourGroup : modelColourGroupList) {
                    PrePlanSizeViewDto p = new PrePlanSizeViewDto();
                    p.setArticleNo(modelColourGroup.getColourArticleNo());
                    p.setColorDetail(modelColourGroup.getColourDetails());
                    p.setMeasure(modelSize.getDataSizeName());
                    p.setModelId(modelSize.getModelId());
                    prePlanSizeViewDtos.add(p);
                }
            }
        }

        // 获取BOM信息
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(queryPrePlanDto.getModelId()).build());
        Map<String, ModelBom> modelBomMap = new HashMap<>();
        List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(queryPrePlanDto.getModelId()).build());
        if (CollUtil.isNotEmpty(modelBoms)) {
            modelBomMap = modelBoms.stream().collect(Collectors.toMap(ModelBom::getId, Function.identity()));
        }
        for (ModelBomItem modelBomItem : modelBomItems) {
            if (modelBomMap.containsKey(modelBomItem.getModelBomId())) {
                ModelBom modelBom = modelBomMap.get(modelBomItem.getModelBomId());
                PrePlanBomViewDto bom = new PrePlanBomViewDto();
                bom.setBomId(modelBom.getId());
                bom.setArticleNo(modelBomItem.getColourArticleNo());
                bom.setMaterialName(modelBom.getMaterialName());
                bom.setPartCode(modelBom.getPartCode());
                bom.setColourDetails(modelBomItem.getColourDetails());
                bom.setWeight(modelBom.getWeight());
                bom.setWidth(modelBom.getWidth());
                bom.setUsedPart(modelBom.getUsedPart());
                bom.setReadyToWearColor(modelBomItem.getColourDetails());
                prePlanBomViewDtos.add(bom);
            }
        }

        // 获取计划配置枚举
        List<ProcessConfigViewDto> allProcessConfigList = processConfigClient.queryList(ProcessConfigQueryDto.builder()
                .processTypeList(List.of(ProcessType.PRE_PLAN_BEFORE.getByteCode(), ProcessType.PRE_PLAN_AFTER.getByteCode())).build());
        LocalDate computeFinishDate = LocalDate.now();
        if (CollUtil.isNotEmpty(allProcessConfigList)) {
            //获取最小的任务状态
            for (ProcessConfigViewDto processView : allProcessConfigList) {
                PrePlanConfViewDto conf = new PrePlanConfViewDto();
                conf.setActiveFlag(processView.getOpenFlag());
                conf.setProcessCode(processView.getId());
                conf.setProcessName(processView.getProcessName());
                conf.setStatus(PrePlanConfigStatus.READY.getByteCode());
                conf.setResponsiblePerson(processView.getDefaultResponsibilityPersonId());
                conf.setResponsiblePersonName(processView.getDefaultResponsibilityPersonName());
                conf.setProcessType(processView.getProcessType().intValue());
                conf.setStatusName(PrePlanConfigStatus.READY.getName());
                conf.setBtnsStatus(1);
                conf.setSort(processView.getSortNum());
                computeFinishDate = computeFinishDate.plusDays(processView.getPlanFinishTime());
                conf.setPlanFinishDate(computeFinishDate);
                prePlanConfViewDtos.add(conf);
            }
        }
    }

    /**
     * 保存和更新
     *
     * @param modifyDto 保存和更新数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/16 09:06:02
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean addOrUpdatePrePlan(PrePlanModifyDto modifyDto) {

        // 获取用户信息
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().build());
        Map<String, AccountUserViewDto> accountUserViewDtoMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));

        // 新增集合列表
        List<PrePlanSizeAddDto> prePlanSizeAddDtos = new ArrayList<>();
        List<PrePlanBomAddDto> prePlanBomAddDtos = new ArrayList<>();
        List<PrePlanPrintInfoAddDto> prePlanPrintInfoAddDtos = new ArrayList<>();
        List<PrePlanConfAddDto> prePlanConfAddDtos = new ArrayList<>();
        List<PrePlanConfPrintAddDto> prePlanConfPrintAddDtos = new ArrayList<>();

        // 修改集合列表
        List<PrePlanSize> prePlanSizesUpdateList = new ArrayList<>();
        List<PrePlanConf> prePlanConfUpdateList = new ArrayList<>();
        List<PrePlanConfPrint> prePlanConfPrintUpdateList = new ArrayList<>();
        List<PrePlanConfJob> prePlanConfJobs = new ArrayList<>();

        // 先判断是新增数据 还是修改数据
        if (StrUtil.isBlank(modifyDto.getId())) {
            // 新增
            // 1.保存计划信息
            Model model = modelBiz.queryById(modifyDto.getModelId());
            if (model == null) {
                return false;
            }
            String planId = IdUtil.getSnowflakeNextIdStr();
            PrePlanAddDto p = getPrePlanAddDto(modifyDto, planId, model, accountUserViewDtoMap);
            biz.add(p);
            // 2.保存尺码信息
            prePlanSizeAddDtos.addAll(handlePrePlanSizeAddDto(modifyDto, planId, model));
            // 3.保存bom信息
            prePlanBomAddDtos.addAll(handlePrePlanBomAddDto(modifyDto, planId, model));
            // 4.保存印绣花信息
            prePlanPrintInfoAddDtos.addAll(handlePrePlanPrintInfoAddDto(modifyDto, planId, model.getId()));
            // 5.保存计划配置信息
            prePlanConfAddDtos.addAll(handlePrePlanConfAddDto(modifyDto, planId, model, accountUserViewDtoMap));
            // 7.生成封样品检
            PrePlanInspectAddDto pri = getPrePlanInspectAddDto(model, planId);
            prePlanInspectBiz.add(pri);
            // 8.生产封样产前任务
            PreJobAddDto pj = getResult(model, planId);
            preJobBiz.add(pj);
            // 9.生成菲票信息
            addPrePlanConfPrint(prePlanSizeAddDtos, pj.getId(), prePlanConfPrintAddDtos);

        } else {
            //获取当前的产前计划
            PrePlan prePlan = hanldeUpdatePrePlan(modifyDto, accountUserViewDtoMap);
            //更新产前计划
            biz.updateById(prePlan);
            // 修改
            // 1.修改尺码信息  不能先删后插的方式, 菲票关联的计划尺码信息
            if (CollUtil.isNotEmpty(modifyDto.getPrePlanSizePutVos())) {
                // 获取现有的尺码id
                List<String> sizeIdList = new ArrayList<>();
                List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().planId(modifyDto.getId()).build());
                if (CollUtil.isNotEmpty(prePlanSizes)) {
                    sizeIdList = prePlanSizes.stream().map(PrePlanSize::getId).distinct().toList();
                }
                // 先过滤出没有id的 新增的
                List<PrePlanSizeModifyDto> prePlanSizeModifyDtoAddList = modifyDto.getPrePlanSizePutVos().stream().filter(p -> StrUtil.isBlank(p.getId())).toList();
                prePlanSizeAddDtos = PrePlanSizeMapper.INSTANCE.modifyDtoList2DtoList(prePlanSizeModifyDtoAddList);

                // 再过滤出有id的 修改的
                List<PrePlanSizeModifyDto> prePlanSizeModifyDtoUpdateList = modifyDto.getPrePlanSizePutVos().stream().filter(p -> StrUtil.isNotBlank(p.getId())).toList();
                prePlanSizesUpdateList = PrePlanSizeMapper.INSTANCE.modifyDtoList2EntityList(prePlanSizeModifyDtoUpdateList);

                // 过滤出要删除的
                List<String> sizeIdDeleteList = sizeIdList.stream().filter(p -> modifyDto.getPrePlanSizePutVos().stream().noneMatch(q -> q.getId().equals(p))).toList();
                // 删除尺码 ，删除对应的菲票，删除对应的报工数据
                deleteSize(modifyDto, sizeIdDeleteList);
            }
            // 2.修改bom信息
            UpdateWrapper<PrePlanBom> pb = new UpdateWrapper<>();
            pb.eq("plan_id", modifyDto.getId());
            pb.set("del_flag", 1);
            prePlanBomBiz.update(pb);
            prePlanBomAddDtos.addAll(handlePrePlanBomAddDto(modifyDto));

            // 3.修改印绣花信息
            UpdateWrapper<PrePlanPrintInfo> ppi = new UpdateWrapper<>();
            ppi.eq("plan_id", modifyDto.getId());
            ppi.set("del_flag", 1);
            prePlanPrintInfoBiz.update(ppi);
            prePlanPrintInfoAddDtos.addAll(handlePrePlanPrintInfoAddDto(modifyDto, prePlan));
            // 4.修改计划产品配置信息
            prePlanConfUpdateList = getPrePlanConfs(modifyDto, prePlanConfUpdateList);
            // 获取封样的任务id
            String preJobId = getPreJobId(modifyDto);
            // 5.菲票只能更新 不能删除原来的，再原来的基础上加数量
            if (CollUtil.isNotEmpty(prePlanSizeAddDtos)) {
                // 存在新增的尺码 要新增对应的菲票
                addPrePlanConfPrint(prePlanSizeAddDtos, preJobId, prePlanConfPrintAddDtos);
            }
            handlePrePlanSizesUpdateList(modifyDto, prePlanSizesUpdateList, prePlanConfPrintUpdateList, preJobId, prePlanConfPrintAddDtos);
        }
        // 数据整体入库
        if (CollUtil.isNotEmpty(prePlanSizeAddDtos)) {
            prePlanSizeBiz.batchAdd(prePlanSizeAddDtos);
        }
        if (CollUtil.isNotEmpty(prePlanBomAddDtos)) {
            prePlanBomBiz.batchAdd(prePlanBomAddDtos);
        }
        if (CollUtil.isNotEmpty(prePlanPrintInfoAddDtos)) {
            prePlanPrintInfoBiz.batchAdd(prePlanPrintInfoAddDtos);
        }
        if (CollUtil.isNotEmpty(prePlanConfAddDtos)) {
            prePlanConfBiz.batchAdd(prePlanConfAddDtos);
        }
        if (CollUtil.isNotEmpty(prePlanConfPrintAddDtos)) {
            prePlanConfPrintBiz.batchAdd(prePlanConfPrintAddDtos);
        }
        // 修改
        if (CollUtil.isNotEmpty(prePlanSizesUpdateList)) {
            prePlanSizeBiz.updateBatchById(prePlanSizesUpdateList);
        }
        if (CollUtil.isNotEmpty(prePlanConfPrintUpdateList)) {
            prePlanConfPrintBiz.updateBatchById(prePlanConfPrintUpdateList);
        }
        if (CollUtil.isNotEmpty(prePlanConfUpdateList)) {
            prePlanConfBiz.updateBatchById(prePlanConfUpdateList);
        }
        if (CollUtil.isNotEmpty(prePlanConfJobs)) {
            prePlanConfJobBiz.updateBatchById(prePlanConfJobs);
        }

        return Boolean.TRUE;
    }

    private void handlePrePlanSizesUpdateList(PrePlanModifyDto modifyDto, List<PrePlanSize> prePlanSizesUpdateList, List<PrePlanConfPrint> prePlanConfPrintUpdateList, String preJobId, List<PrePlanConfPrintAddDto> prePlanConfPrintAddDtos) {
        if (CollUtil.isNotEmpty(prePlanSizesUpdateList)) {
            // 存在修改的尺码 要修改对应的菲票 只做数量增加
            Map<String, PrePlanSize> prePlanSizeMap = prePlanSizesUpdateList.stream().collect(Collectors.toMap(PrePlanSize::getId, Function.identity()));
            List<String> sizeIdList = prePlanSizesUpdateList.stream().map(PrePlanSize::getId).distinct().toList();
//                prePlanConfPrintUpdateList = prePlanConfPrintBiz.queryList(PrePlanConfPrintQueryDto.builder().planId(modifyDto.getId()).planSizeIdList(sizeIdList).build());
            List<PrePlanConfPrint> prePlanConfPrints = prePlanConfPrintBiz.queryList(PrePlanConfPrintQueryDto.builder().planId(modifyDto.getId()).planSizeIdList(sizeIdList).build());
            Map<String, List<PrePlanConfPrint>> prePlanConfPrintMap = new HashMap<>();
            if (CollUtil.isNotEmpty(prePlanConfPrints)) {
                prePlanConfPrintMap = prePlanConfPrints.stream().collect(Collectors.groupingBy(PrePlanConfPrint::getPlanSizeId));
            }

            for (PrePlanSize prePlanSize : prePlanSizesUpdateList) {
                if (prePlanConfPrintMap.containsKey(prePlanSize.getId())) {
                    List<PrePlanConfPrint> prePlanConfPrintList = prePlanConfPrintMap.get(prePlanSize.getId());
                    for (PrePlanConfPrint prePlanConfPrint : prePlanConfPrintList) {
                        if (prePlanSizeMap.containsKey(prePlanConfPrint.getPlanSizeId())) {
                            // 封样 菲票 数量增加
                            updateAddQuantity(prePlanConfPrint, prePlanSizeMap, prePlanConfPrintUpdateList);
                        }
                    }
                } else {
                    PrePlanSizeAddDto prePlanSizeAddDto = PrePlanSizeMapper.INSTANCE.entity2Dto(prePlanSize);
                    addPrePlanConfPrint(Arrays.asList(prePlanSizeAddDto), preJobId, prePlanConfPrintAddDtos);
                }
            }
        }
    }

    private String getPreJobId(PrePlanModifyDto modifyDto) {
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().planId(modifyDto.getId()).processCode(PreJobType.PREPLAN_SEALED_SAMPLE.getCode()).build());
        String preJobId = null;
        if (CollUtil.isNotEmpty(preJobs)) {
            preJobId = preJobs.get(0).getId();
        }
        return preJobId;
    }

    private List<PrePlanConf> getPrePlanConfs(PrePlanModifyDto modifyDto, List<PrePlanConf> prePlanConfUpdateList) {
        if (CollUtil.isNotEmpty(modifyDto.getPrePlanConfPutVos())) {
            // 获取责任人名称
            List<PrePlanConfModifyDto> prePlanConfPutVos = modifyDto.getPrePlanConfPutVos();
            Map<String, AccountUserViewDto> userViewDtoMap = new HashMap<>();
            List<String> userIds = prePlanConfPutVos.stream().map(PrePlanConfModifyDto::getResponsiblePerson).distinct().toList();
            List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIds).build());
            if (CollUtil.isNotEmpty(userViewDtoList)) {
                userViewDtoMap = userViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
            }
            for (PrePlanConfModifyDto prePlanConfPutVo : prePlanConfPutVos) {
                if (userViewDtoMap.containsKey(prePlanConfPutVo.getResponsiblePerson())) {
                    prePlanConfPutVo.setResponsiblePersonName(userViewDtoMap.get(prePlanConfPutVo.getResponsiblePerson()).getName());
                }
            }
            prePlanConfUpdateList = PrePlanConfMapper.INSTANCE.modifyDtoList2EntityList(prePlanConfPutVos);

        }
        return prePlanConfUpdateList;
    }

    private static List<PrePlanBomAddDto> handlePrePlanBomAddDto(PrePlanModifyDto modifyDto) {
        List<PrePlanBomAddDto> prePlanBomAddDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(modifyDto.getPrePlanBomPutVos())) {
            for (PrePlanBomModifyDto prePlanBomPutVo : modifyDto.getPrePlanBomPutVos()) {
                prePlanBomPutVo.setId(null);
                PrePlanBomAddDto b = new PrePlanBomAddDto();
                BeanUtils.copyProperties(prePlanBomPutVo, b);
                prePlanBomAddDtos.add(b);
            }
        }
        return prePlanBomAddDtos;
    }

    private PrePlan hanldeUpdatePrePlan(PrePlanModifyDto modifyDto, Map<String, AccountUserViewDto> accountUserViewDtoMap) {
        PrePlan prePlan = biz.queryById(modifyDto.getId());
        if (prePlan == null) {
            throw new CheckedException("找不到对应的产前计划");
        }
        if (!ObjectUtil.equal(prePlan.getMemo(), modifyDto.getMemo())) {
            prePlan.setMemo(modifyDto.getMemo());
        }
        if (!ObjectUtil.equal(prePlan.getContactPerson(), modifyDto.getContactPerson())) {
            prePlan.setContactPerson(modifyDto.getContactPerson());
            if (CollUtil.isNotEmpty(accountUserViewDtoMap) && StrUtil.isNotBlank(modifyDto.getContactPerson()) && accountUserViewDtoMap.containsKey(modifyDto.getContactPerson())) {
                prePlan.setContactPersonName(accountUserViewDtoMap.get(modifyDto.getContactPerson()).getName());
            }
        }
        //更新封样预计完成时间
        if (!ObjectUtil.equal(prePlan.getSealedSampleFinishDate(), modifyDto.getSealedSampleFinishDate())) {
            prePlan.setSealedSampleFinishDate(modifyDto.getSealedSampleFinishDate());
        }
        //更新产前样预计完成时间
        if (ObjectUtil.equal(prePlan.getPreProductSampleFinishDate(), modifyDto.getPreProductSampleFinishDate())) {
            prePlan.setPreProductSampleFinishDate(modifyDto.getPreProductSampleFinishDate());
        }
        return prePlan;
    }

    private PreJobAddDto getResult(Model model, String planId) {
        String preJobId = IdUtil.getSnowflakeNextIdStr();
        PreJobAddDto pj = new PreJobAddDto();
        BeanUtils.copyProperties(model, pj);
        pj.setId(preJobId);
        pj.setTenantId(TenantEnum.CHANGTING.getCode());
        pj.setPlanId(planId);
        pj.setJobNo("PX" + String.format("%06d", preJobBiz.queryList(PreJobQueryDto.builder().build()).size() + 1));
        pj.setProcessCode(PreJobType.PREPLAN_SEALED_SAMPLE.getCode());
        pj.setProcessName(PreJobType.PREPLAN_SEALED_SAMPLE.getName());
        pj.setStatus(PreJobStatus.READY.getCode());
        return pj;
    }

    private PrePlanInspectAddDto getPrePlanInspectAddDto(Model model, String planId) {
        PrePlanInspectAddDto pri = new PrePlanInspectAddDto();
        BeanUtils.copyProperties(model, pri);
        pri.setTenantId(TenantEnum.CHANGTING.getCode());
        pri.setPlanId(planId);
        pri.setInspectNo("JY" + String.format("%06d", prePlanInspectBiz.queryList(PrePlanInspectQueryDto.builder().build()).size() + 1));
        pri.setInternalInspecResult(PrePlanInspectType.TO_BE_CHECKED.getCode());
        pri.setExternalInspecResult(PrePlanInspectType.TO_BE_CHECKED.getCode());
        pri.setInspectJobStatus(BooleanEnum.NO.getIntCode());
        return pri;
    }

    private List<PrePlanConfAddDto> handlePrePlanConfAddDto(PrePlanModifyDto modifyDto, String planId, Model model,
                                                            Map<String, AccountUserViewDto> accountUserViewDtoMap) {
        List<PrePlanConfAddDto> prePlanConfAddDtos = new ArrayList<>();
        int i = 0;
        if (CollUtil.isNotEmpty(modifyDto.getPrePlanConfPutVos())) {
            for (PrePlanConfModifyDto prePlanConfPutVo : modifyDto.getPrePlanConfPutVos()) {
                PrePlanConfAddDto pc = new PrePlanConfAddDto();
                BeanUtils.copyProperties(prePlanConfPutVo, pc);
                pc.setTenantId(TenantEnum.CHANGTING.getCode());
                pc.setPlanId(planId);
                pc.setModelId(model.getId());
                pc.setProcessType(prePlanConfPutVo.getProcessType());

                if (accountUserViewDtoMap.containsKey(pc.getResponsiblePerson())) {
                    AccountUserViewDto accountUserViewDto = accountUserViewDtoMap.get(pc.getResponsiblePerson());
                    pc.setResponsiblePersonName(accountUserViewDto.getName());
                }
                if (accountUserViewDtoMap.containsKey(pc.getConfirmPerson())) {
                    AccountUserViewDto accountUserViewDto = accountUserViewDtoMap.get(pc.getConfirmPerson());
                    pc.setConfirmPersonName(accountUserViewDto.getName());
                }

                //  6.保存当前计划任务 同时保存当前计划任务, 排序第一个 状态为启用的
                if (i == 0 && pc.getActiveFlag().equals(true)) {
                    PrePlanConfJobAddDto pj = new PrePlanConfJobAddDto();
                    pj.setTenantId(TenantEnum.CHANGTING.getCode());
                    pj.setPlanId(planId);
                    pj.setModelId(model.getId());
                    pj.setProcessCode(pc.getProcessCode());
                    pj.setProcessName(pc.getProcessName());
                    pj.setResponsiblePerson(pc.getResponsiblePerson());
                    pj.setResponsiblePersonName(pc.getResponsiblePersonName());
                    prePlanConfJobBiz.add(pj);
                    i++;
                }


                prePlanConfAddDtos.add(pc);
            }
        }
        return prePlanConfAddDtos;
    }

    private static List<PrePlanPrintInfoAddDto> handlePrePlanPrintInfoAddDto(PrePlanModifyDto modifyDto, String planId, String modelId) {
        List<PrePlanPrintInfoAddDto> prePlanPrintInfoAddDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(modifyDto.getPrePlanPrintInfoPutVos())) {
            for (PrePlanPrintInfoModifyDto prePlanPrintInfoPutVo : modifyDto.getPrePlanPrintInfoPutVos()) {
                PrePlanPrintInfoAddDto pi = new PrePlanPrintInfoAddDto();
                BeanUtils.copyProperties(prePlanPrintInfoPutVo, pi);
                pi.setTenantId(TenantEnum.CHANGTING.getCode());
                pi.setPlanId(planId);
                pi.setModelId(modelId);
                prePlanPrintInfoAddDtos.add(pi);
            }
        }
        return prePlanPrintInfoAddDtos;
    }


    private static List<PrePlanPrintInfoAddDto> handlePrePlanPrintInfoAddDto(PrePlanModifyDto modifyDto, PrePlan prePlan) {
        List<PrePlanPrintInfoAddDto> prePlanPrintInfoAddDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(modifyDto.getPrePlanPrintInfoPutVos())) {
            for (PrePlanPrintInfoModifyDto prePlanPrintInfoPutVo : modifyDto.getPrePlanPrintInfoPutVos()) {
                prePlanPrintInfoPutVo.setId(null);
                PrePlanPrintInfoAddDto pi = new PrePlanPrintInfoAddDto();
                BeanUtils.copyProperties(prePlanPrintInfoPutVo, pi);
                pi.setTenantId(TenantEnum.CHANGTING.getCode());
                pi.setPlanId(prePlan.getId());
                pi.setModelId(prePlan.getModelId());
                prePlanPrintInfoAddDtos.add(pi);
            }
        }
        return prePlanPrintInfoAddDtos;
    }

    private static List<PrePlanBomAddDto> handlePrePlanBomAddDto(PrePlanModifyDto modifyDto, String planId, Model model) {
        List<PrePlanBomAddDto> prePlanBomAddDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(modifyDto.getPrePlanBomPutVos())) {
            for (PrePlanBomModifyDto prePlanBomPutVo : modifyDto.getPrePlanBomPutVos()) {
                PrePlanBomAddDto b = new PrePlanBomAddDto();
                BeanUtils.copyProperties(prePlanBomPutVo, b);
                b.setTenantId(TenantEnum.CHANGTING.getCode());
                b.setPlanId(planId);
                b.setModelId(model.getId());
                prePlanBomAddDtos.add(b);
            }
        }
        return prePlanBomAddDtos;
    }

    private static List<PrePlanSizeAddDto> handlePrePlanSizeAddDto(PrePlanModifyDto modifyDto, String planId, Model model) {
        List<PrePlanSizeAddDto> prePlanSizeAddDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(modifyDto.getPrePlanSizePutVos())) {
            for (PrePlanSizeModifyDto prePlanSizePutVo : modifyDto.getPrePlanSizePutVos()) {
                PrePlanSizeAddDto s = new PrePlanSizeAddDto();
                BeanUtils.copyProperties(prePlanSizePutVo, s);
                s.setId(IdUtil.getSnowflakeNextIdStr());
                s.setTenantId(TenantEnum.CHANGTING.getCode());
                s.setPlanId(planId);
                s.setModelId(model.getId());
                prePlanSizeAddDtos.add(s);
            }
        }
        return prePlanSizeAddDtos;
    }

    private PrePlanAddDto getPrePlanAddDto(PrePlanModifyDto modifyDto, String planId, Model model, Map<String, AccountUserViewDto> accountUserViewDtoMap) {
        PrePlanAddDto p = new PrePlanAddDto();
        p.setTenantId(TenantEnum.CHANGTING.getCode());
        p.setId(planId);
        p.setPlanNo("PL" + String.format("%07d", biz.queryList(PrePlanQueryDto.builder().build()).size() + 1));
        p.setModelId(model.getId());
        p.setModelCode(model.getModelCode());
        p.setStyleClassifyId(model.getStyleClassifyId());
        p.setStyleClassifyName(model.getStyleClassifyName());
        p.setBrandId(model.getBrandId());
        p.setBrandName(model.getBrandName());
        p.setDispatchStatus(BooleanEnum.NO.getIntCode());
        p.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
        p.setQuarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode());
        p.setMemo(modifyDto.getMemo());
        p.setContactPerson(modifyDto.getContactPerson());
        if (CollUtil.isNotEmpty(accountUserViewDtoMap)
                && StrUtil.isNotBlank(modifyDto.getContactPerson())
                && accountUserViewDtoMap.containsKey(modifyDto.getContactPerson())) {
            p.setContactPersonName(accountUserViewDtoMap.get(modifyDto.getContactPerson()).getName());
        }
        p.setSealedSampleFinishDate(modifyDto.getSealedSampleFinishDate());
        p.setPreProductSampleFinishDate(modifyDto.getPreProductSampleFinishDate());
        return p;
    }

    /**
     * 下发
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void dispatch(PrePlanModifyDto modifyDto) {
        //1. 获取对应的产前计划
        PrePlan prePlan = biz.queryById(modifyDto.getId());
        //2. 开启产前计划任务
        prePlan.setDispatchStatus(BooleanEnum.YES.getIntCode());
        biz.updateById(prePlan);
        //获取尺码表记录
        List<PrePlanSize> sizeList = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().planId(prePlan.getId()).build());
        //开启产前任务
        List<PrePlanInspect> inspectList = prePlanInspectBiz.queryList(PrePlanInspectQueryDto.builder().planId(prePlan.getId()).build());
        if (CollUtil.isNotEmpty(inspectList)) {
            for (PrePlanInspect prePlanInspect : inspectList) {
                prePlanInspect.setInspectJobStatus(BooleanEnum.YES.getIntCode());
            }
            prePlanInspectBiz.updateBatchById(inspectList);
        }
        //开启封样检验任务
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().planId(prePlan.getId()).build());
        if (CollUtil.isNotEmpty(preJobs)) {
            for (PreJob preJob : preJobs) {
                preJob.setStatus(PreJobStatus.TO_BEGIN.getCode());
            }
            preJobBiz.updateBatchById(preJobs);
        }
        //激活产前计划配置任务
        List<PrePlanConf> confList = prePlanConfBiz.queryList(PrePlanConfQueryDto.builder()
                .activeFlag(Boolean.TRUE).planId(prePlan.getId()).neStatus(PrePlanConfigStatus.FINISHED.getByteCode()).build());
        //激活配置任务
        commonLogic.judgeNextNode(prePlan.getId(), prePlan.getModelId());
        //3. 发送消息
        if (CollUtil.isNotEmpty(confList)) {
            //获取公共消息接收人
            List<String> roleNameList = Arrays.asList(RoleEnum.SGJL.getName(),
                    RoleEnum.CGJL.getName(), RoleEnum.PRODUCT_MANAGER.getName(),
                    RoleEnum.PTBJL.getName());
            List<AccountUserViewDto> commonUserNoticeList = accountUserRoleClient.queryUserList(AccountUserRoleQueryDto.builder()
                    .roleNameList(roleNameList).build());

            List<MessageAddDto> batchMessageList = new ArrayList<>();
            for (PrePlanConf addDto : confList) {
                MessageAddDto tmpAdd = new MessageAddDto();
                tmpAdd.setMsgType(MsgType.NOTICE.getCode());
                tmpAdd.setTopic(prePlan.getModelCode() + "款封样开单");
                StringBuilder content = new StringBuilder();
                content.append(prePlan.getModelCode()).append("款封样开单:");
                if (CollUtil.isNotEmpty(sizeList)) {
                    int sealedSampleNum = sizeList.stream().filter(i -> i.getSealedSampleNum() != null).mapToInt(PrePlanSize::getSealedSampleNum).sum();
                    content.append("封样:").append(sealedSampleNum).append("件、");
                    int trainingSampleNum = sizeList.stream().filter(i -> i.getTrainingSampleNum() != null).mapToInt(PrePlanSize::getTrainingSampleNum).sum();
                    content.append("培训样:").append(trainingSampleNum).append("件、");
                    int preProductSampleNum = sizeList.stream().filter(i -> i.getPreProductSampleNum() != null).mapToInt(PrePlanSize::getPreProductSampleNum).sum();
                    content.append("产前样:").append(preProductSampleNum).append("件、");
                    int internalInspectNum = sizeList.stream().filter(i -> i.getInternalInspectNum() != null).mapToInt(PrePlanSize::getInternalInspectNum).sum();
                    content.append("内检:").append(internalInspectNum).append("件、");
                    int externalInspectNum = sizeList.stream().filter(i -> i.getExternalInspectNum() != null).mapToInt(PrePlanSize::getExternalInspectNum).sum();
                    content.append("外检:").append(externalInspectNum).append("件、");
                    int otherNum = sizeList.stream().filter(i -> i.getOtherNum() != null).mapToInt(PrePlanSize::getOtherNum).sum();
                    content.append("其他:").append(otherNum).append("件;");
                    int sumNum = sizeList.stream().filter(i -> i.getSumNum() != null).mapToInt(PrePlanSize::getSumNum).sum();
                    content.append("汇总:").append(sumNum).append("件、");
                } else {
                    content.append("封样0件、培训样0件、产前样0件、内检0件、外检0件、其他0件；汇总0件、");
                }
                content.append("备注:").append(prePlan.getMemo());
                tmpAdd.setContent(content.toString());
                tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
                tmpAdd.setRecipientList(CollUtil.toList(addDto.getResponsiblePerson()));
                if (CollUtil.isNotEmpty(commonUserNoticeList)) {
                    List<String> tmpNoticUserIdList = new ArrayList<>(commonUserNoticeList.stream().map(AccountUserViewDto::getId).distinct().toList());
                    tmpNoticUserIdList.add(addDto.getResponsiblePerson());
                    tmpAdd.setRecipientList(tmpNoticUserIdList);
                }
                tmpAdd.setJobNotice(Boolean.FALSE);
                batchMessageList.add(tmpAdd);
            }
            if (CollUtil.isNotEmpty(batchMessageList)) {
                messageClient.batchAddMessage(batchMessageList);
            }
        }
    }


    /**
     * 更新添加数量
     *
     * @param prePlanConfPrint 预案配置文件打印
     * @param prePlanSizeMap   预规划尺寸图
     * @author lifuhao
     * @date 2024/12/12 14:06:23
     */
    private static void updateAddQuantity(PrePlanConfPrint prePlanConfPrint, Map<String, PrePlanSize> prePlanSizeMap, List<PrePlanConfPrint> prePlanConfPrintUpdateList) {
        PrePlanSize prePlanSize = prePlanSizeMap.get(prePlanConfPrint.getPlanSizeId());
        // 封样 菲票 数量增加
        if (PreJobType.PREPLAN_SEALED_SAMPLE.getCode().equals(prePlanConfPrint.getProcessCode())) {
            prePlanConfPrint.setQuantity(prePlanConfPrint.getQuantity() + prePlanSize.getSealedSampleNum());
        }
        // 培训样 菲票 数量增加
        if (PreJobType.PREPLAN_TRAINING_SAMPLES.getCode().equals(prePlanConfPrint.getProcessCode())) {
            prePlanConfPrint.setQuantity(prePlanConfPrint.getQuantity() + prePlanSize.getTrainingSampleNum());
        }
        // 产前样 菲票 数量增加
        if (PreJobType.PREPLAN_PRODUCTION_SAMPLE.getCode().equals(prePlanConfPrint.getProcessCode())) {
            prePlanConfPrint.setQuantity(prePlanConfPrint.getQuantity() + prePlanSize.getPreProductSampleNum());
        }

        prePlanConfPrintUpdateList.add(prePlanConfPrint);
    }

    /**
     * 新增菲票信息
     *
     * @param prePlanSizeAddDtos      尺码集合
     * @param prePlanConfPrintAddDtos 菲票
     * @author lifuhao
     * @date 2024/10/17 15:00:26
     */
    private static void addPrePlanConfPrint(List<PrePlanSizeAddDto> prePlanSizeAddDtos, String preJobId, List<PrePlanConfPrintAddDto> prePlanConfPrintAddDtos) {
        for (PrePlanSizeAddDto prePlanSizeAddDto : prePlanSizeAddDtos) {
            // 封样 菲票
            if (prePlanSizeAddDto.getSealedSampleNum() != null && prePlanSizeAddDto.getSealedSampleNum() > 0) {
                createPrePlanConfPrint(prePlanSizeAddDto, preJobId, prePlanConfPrintAddDtos,
                        PreJobType.PREPLAN_SEALED_SAMPLE.getCode(), PreJobType.PREPLAN_SEALED_SAMPLE.getName());
            }
        }
    }

    /**
     * 删除尺码
     *
     * @param modifyDto        修改数据
     * @param sizeIdDeleteList 尺码id删除列表
     * @author lifuhao
     * @date 2024/10/17 14:56:15
     */
    private void deleteSize(PrePlanModifyDto modifyDto, List<String> sizeIdDeleteList) {
        if (CollUtil.isNotEmpty(sizeIdDeleteList)) {
            return;
        }
        // 删除尺码
        UpdateWrapper<PrePlanSize> ps = new UpdateWrapper<>();
        ps.eq("plan_id", modifyDto.getId());
        ps.in("id", sizeIdDeleteList);
        ps.set("del_flag", 1);
        prePlanSizeBiz.update(ps);

        // 删除对应的菲票
        UpdateWrapper<PrePlanConfPrint> pcp = new UpdateWrapper<>();
        pcp.eq("plan_id", modifyDto.getId());
        pcp.in("plan_size_id", sizeIdDeleteList);
        pcp.set("del_flag", 1);
        prePlanConfPrintBiz.update(pcp);

        // 删除对应的报工数据
        UpdateWrapper<PrePlanReportRecord> pr = new UpdateWrapper<>();
        pr.eq("plan_id", modifyDto.getId());
        pr.in("plan_size_id", sizeIdDeleteList);
        pr.set("del_flag", 1);
        prePlanReportRecordBiz.update(pr);
    }

    /**
     * 创建菲票信息
     *
     * @param prePlanSizeAddDto       尺码DTO
     * @param prePlanConfPrintAddDtos 菲票表DTO集合
     * @param processCode             流程代码
     * @param processName             流程名称
     * @author lifuhao
     * @date 2024/10/17 13:45:43
     */
    private static void createPrePlanConfPrint(PrePlanSizeAddDto prePlanSizeAddDto, String preJobId, List<PrePlanConfPrintAddDto> prePlanConfPrintAddDtos
            , String processCode, String processName) {
        PrePlanConfPrintAddDto pcp = new PrePlanConfPrintAddDto();
        pcp.setTenantId(TenantEnum.CHANGTING.getCode());
        pcp.setPlanId(prePlanSizeAddDto.getPlanId());
        pcp.setModelId(prePlanSizeAddDto.getModelId());
        pcp.setPlanSizeId(prePlanSizeAddDto.getId());
        pcp.setJobId(preJobId);
        pcp.setProcessCode(processCode);
        pcp.setProcessName(processName);
        pcp.setPrintNum(0);
        pcp.setQuantity(prePlanSizeAddDto.getSealedSampleNum());
        prePlanConfPrintAddDtos.add(pcp);
    }

    /**
     * 产前计划进度图
     *
     * @param id 身份证件
     * @return {@link Object }
     * @author lifuhao
     * @date 2024/10/16 20:00:05
     */
    @Override
    public Object prePlanProgressChart(String id) {

        PrePlan prePlan = biz.queryById(id);
        // 最终返回前端的数据
        List<ObjectNode> result = new ArrayList<>();

        ObjectNode node = JsonUtils.createJson();
        List<ObjectNode> itemDataList = new ArrayList<>();

        // 默认创建节点
        ObjectNode item = JsonUtils.createJson();
        item.put("name", "创建人");
        item.put("value", prePlan.getCreateName());
        itemDataList.add(item);
        item = JsonUtils.createJson();
        item.put("name", "创建时间");
        item.put("value", prePlan.getCreateName());
        itemDataList.add(item);
        node.putPOJO("description", itemDataList);
        node.putPOJO("status", "process");
        node.putPOJO("title", "创建");
        result.add(node);

        // 获取当前产前计划下的所有为启用状态的流程配置信息
        List<PrePlanConf> prePlanConfs = prePlanConfBiz.queryList(PrePlanConfQueryDto.builder().planId(id).activeFlag(true).build());
        if (CollUtil.isNotEmpty(prePlanConfs)) {
            // 排序
            prePlanConfs.sort(Comparator.comparingInt(prePlanConf -> Integer.parseInt(prePlanConf.getProcessCode())));

            for (PrePlanConf prePlanConf : prePlanConfs) {
                itemDataList = new ArrayList<>();
                node = JsonUtils.createJson();
                item = JsonUtils.createJson();
                item.put("name", "责任人");
                item.put("value", prePlanConf.getResponsiblePersonName());
                itemDataList.add(item);
                item = JsonUtils.createJson();
                item.put("name", "计划完成日期");
                item.put("value", prePlanConf.getPlanFinishDate() != null ? prePlanConf.getPlanFinishDate().toString() : "");
                itemDataList.add(item);
                item = JsonUtils.createJson();
                item.put("name", "实际完成时间");
                item.put("value", prePlanConf.getRealFinishDate() != null ? prePlanConf.getRealFinishDate().toString() : "");
                itemDataList.add(item);
                node.putPOJO("description", itemDataList);
                node.putPOJO("title", prePlanConf.getProcessName());
                if (1 == prePlanConf.getStatus()) {
                    // 当前节点已完成
                    node.putPOJO("status", "process");
                } else {
                    // 当前节点未完成
                    node.putPOJO("status", "wait");
                }
                result.add(node);
            }
        }
//        List<PrePlanConfJob> prePlanConfJobs = prePlanConfJobBiz.queryList(PrePlanConfJobQueryDto.builder().planId(id).build());
        // 查询当前计划下的所有未完成的流程配置信息
        List<PrePlanConf> prePlanConfList = prePlanConfBiz.queryList(PrePlanConfQueryDto.builder().planId(id).status((byte) 0).build());
        itemDataList = new ArrayList<>();
        node = JsonUtils.createJson();
        node.putPOJO("description", itemDataList);
        node.putPOJO("title", "完成");
        // 为空则表示所有节点已完成
        if (CollUtil.isEmpty(prePlanConfList)) {
            node.putPOJO("status", "process");
        } else {
            node.putPOJO("status", "wait");
        }
        result.add(node);
        return result;
    }

    /**
     * 删除
     *
     * @param id 身份证件
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/17 17:05:08
     */
    @Override
    public Boolean delete(String id) {
        // 1.判断是否有节点已完成 则不能删除
        List<PrePlanConf> prePlanConfs = prePlanConfBiz.queryList(PrePlanConfQueryDto.builder().planId(id).build());
        if (CollUtil.isNotEmpty(prePlanConfs)) {
            for (PrePlanConf prePlanConf : prePlanConfs) {
                if (1 == prePlanConf.getStatus()) {
                    throw new IllegalArgumentException("当前计划存在节点已完成，不能删除");
                }
            }
        }

        // 删除计划
        biz.update(new UpdateWrapper<PrePlan>().eq("id", id).set("del_flag", 1));
        // 删除 尺码
        prePlanSizeBiz.update(new UpdateWrapper<PrePlanSize>().eq("plan_id", id).set("del_flag", 1));
        // 删除 bom
        prePlanBomBiz.update(new UpdateWrapper<PrePlanBom>().eq("plan_id", id).set("del_flag", 1));
        // 删除印绣花信息
        prePlanPrintInfoBiz.update(new UpdateWrapper<PrePlanPrintInfo>().eq("plan_id", id).set("del_flag", 1));
        // 删除计划配置流程
        prePlanConfBiz.update(new UpdateWrapper<PrePlanConf>().eq("plan_id", id).set("del_flag", 1));
        // 删除菲票
        prePlanConfPrintBiz.update(new UpdateWrapper<PrePlanConfPrint>().eq("plan_id", id).set("del_flag", 1));
        // 删除报工数据
        prePlanReportRecordBiz.update(new UpdateWrapper<PrePlanReportRecord>().eq("plan_id", id).set("del_flag", 1));

        return Boolean.TRUE;
    }

    /**
     * 产前计划-Bom 导入excel
     *
     * @param file    文件
     * @param modelId
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2024/10/21 10:27:14
     */
    @Override
    public List<PrePlanBomViewDto> importExcel(MultipartFile file, String modelId) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<PrePlanBomExcelPutVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, PrePlanBomExcelPutVo.class, params);
        } catch (Exception e) {
            log.error("发货单导入失败：" + e.getMessage());
            return null;
        }
        if (CollUtil.isEmpty(importList)) {
            return null;
        }
        List<PrePlanBomExcelPutVo> newImportList = importList.stream().filter(s -> StrUtil.isNotBlank(s.getMaterialName())).toList();
        return importedData(newImportList, modelId);
    }

    /**
     * 同步bom
     *
     * @param modelId 型号id
     * @return {@link List }<{@link PrePlanBomViewDto }>
     * @author lifuhao
     * @date 2024/10/21 19:00:48
     */
    @Override
    public List<PrePlanBomViewDto> sysModelBom(String modelId) {

        List<ModelBomViewDto> modelBomViewDtos = modelBomBiz.selectByPrePlanModel(modelId, null, null, null, null);

        List<PrePlanBomViewDto> prePlanBomViewDtos = new ArrayList<>();
        for (ModelBomViewDto modelBomViewDto : modelBomViewDtos) {
            PrePlanBomViewDto prePlanBomViewDto = new PrePlanBomViewDto();
            BeanUtils.copyProperties(modelBomViewDto, prePlanBomViewDto);
            prePlanBomViewDto.setBomId(modelBomViewDto.getId());
            prePlanBomViewDto.setArticleNo(modelBomViewDto.getOldArticleNo());
            prePlanBomViewDtos.add(prePlanBomViewDto);
        }

        return prePlanBomViewDtos;
    }

    /**
     * 产前计划 导出bom
     *
     * @param prePlanBomExportVos 导出数据
     * @param response            响应
     * @author lifuhao
     * @date 2024/10/21 19:14:32
     */
    @Override
    public void prePlanModelBomExport(List<PrePlanBomExportVo> prePlanBomExportVos, HttpServletResponse response) {
        ExcelUtil.exportExcel(prePlanBomExportVos, "bom", PrePlanBomExportVo.class, response);
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link PrePlanViewDto }>
     */
    @Override
    public List<PrePlanViewDto> queryList(PrePlanQueryDto queryDto) {

        List<PrePlan> prePlans = biz.queryList(queryDto);
        if (CollUtil.isEmpty(prePlans)) {
            return null;
        }
        List<PrePlanViewDto> viewDtoList = PrePlanMapper.INSTANCE.entityList2ViewDtoList(prePlans);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * init列表结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<PrePlanViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            List<String> idList = viewDtoList.stream().map(PrePlanViewDto::getId).toList();

            //产前计划-尺码
            List<PrePlanSize> prePlanSizeList = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().planIdList(idList).build());
            Map<String, List<PrePlanSize>> sizeMap = null;
            if (CollUtil.isNotEmpty(prePlanSizeList)) {
                sizeMap = prePlanSizeList.stream().collect(Collectors.groupingBy(PrePlanSize::getPlanId));
            }

            //印绣花信息
            List<PrePlanPrintInfo> printList = prePlanPrintInfoBiz.queryList(PrePlanPrintInfoQueryDto.builder().planIdList(idList).build());
            Map<String, List<PrePlanPrintInfo>> printMap = null;
            if (CollUtil.isNotEmpty(printList)) {
                printMap = printList.stream().collect(Collectors.groupingBy(PrePlanPrintInfo::getPlanId));
            }
            //产前计划-bom
            Map<String, List<PrePlanBomViewDto>> bomMap = getBomMap(idList);

            for (PrePlanViewDto prePlanViewDto : viewDtoList) {
                handle(prePlanViewDto, sizeMap, bomMap, printMap);
            }
        }
    }

    private static void handle(PrePlanViewDto prePlanViewDto, Map<String, List<PrePlanSize>> sizeMap, Map<String, List<PrePlanBomViewDto>> bomMap, Map<String, List<PrePlanPrintInfo>> printMap) {
        if (CollUtil.isNotEmpty(sizeMap) && sizeMap.containsKey(prePlanViewDto.getId())) {
            List<PrePlanSizeViewDto> sizeViewDtoList = PrePlanSizeMapper.INSTANCE.entityList2ViewDtoList(sizeMap.get(prePlanViewDto.getId()));
            for (PrePlanSizeViewDto prePlanSizeViewDto : sizeViewDtoList) {
                prePlanSizeViewDto.setContactPersonName(prePlanViewDto.getContactPersonName());
            }
            prePlanViewDto.setPrePlanSizePutVos(sizeViewDtoList);
        }
        if (CollUtil.isNotEmpty(bomMap) && bomMap.containsKey(prePlanViewDto.getId())) {
            prePlanViewDto.setPrePlanBomPutVos(bomMap.get(prePlanViewDto.getId()));
        }
        if (CollUtil.isNotEmpty(printMap) && printMap.containsKey(prePlanViewDto.getId())) {
            List<PrePlanPrintInfo> tmpPrintList = printMap.get(prePlanViewDto.getId());
            List<String> str = new ArrayList<>();
            for (PrePlanPrintInfo info : tmpPrintList) {
                if (StrUtil.isNotBlank(info.getUsePart())) {
                    if (StrUtil.isNotBlank(info.getCusomerInfo())) {
                        str.add(info.getUsePart() + "(" + info.getCusomerInfo() + ")");
                    } else {
                        str.add(info.getUsePart());
                    }
                }
            }
            if (CollUtil.isNotEmpty(str)) {
                prePlanViewDto.setPrintInfo(StrUtil.join(",", str));
            }
        }
    }

    private Map<String, List<PrePlanBomViewDto>> getBomMap(List<String> idList) {
        List<PrePlanBom> prePlanBomList = prePlanBomBiz.queryList(PrePlanBomQueryDto.builder().planIdList(idList).build());
        Map<String, List<PrePlanBomViewDto>> bomMap = null;
        if (CollUtil.isNotEmpty(prePlanBomList)) {
            List<String> modelIdList = prePlanBomList.stream().map(PrePlanBom::getModelId).distinct().toList();
            List<ModelBomViewDto> modelBomList = modelBomBiz.selectFabricByModelIdList(modelIdList, null);
            Map<String, List<ModelBomViewDto>> modelBomMap = null;
            if (CollUtil.isNotEmpty(modelBomList)) {
                modelBomMap = modelBomList.stream().collect(Collectors.groupingBy(ModelBomViewDto::getId));
            }
            List<PrePlanBomViewDto> prePlanBomViewDtoList = PrePlanBomMapper.INSTANCE.entityList2ViewDtoList(prePlanBomList);
            for (PrePlanBomViewDto prePlanBom : prePlanBomViewDtoList) {
                if (CollUtil.isNotEmpty(modelBomMap) && modelBomMap.containsKey(prePlanBom.getBomId())) {
                    List<ModelBomViewDto> tmpModelBomList = modelBomMap.get(prePlanBom.getBomId());
                    prePlanBom.setArticleNo(tmpModelBomList.get(0).getArticleNo());
                    prePlanBom.setColourDetails(tmpModelBomList.get(0).getItemColour());
                    prePlanBom.setPartCode(tmpModelBomList.get(0).getPartCode());
                    prePlanBom.setWidth(tmpModelBomList.get(0).getWidth());
                    prePlanBom.setWeight(tmpModelBomList.get(0).getWeight());
                    prePlanBom.setReadyToWearColor(tmpModelBomList.get(0).getItemColour());
                }
            }
            bomMap = prePlanBomViewDtoList.stream().collect(Collectors.groupingBy(PrePlanBomViewDto::getPlanId));
        }
        return bomMap;
    }

    /**
     * 处理导入数据，并再回传给前端 这里不涉及保存数据库
     *
     * @param importList 进口清单
     * @author lifuhao
     * @date 2024/10/21 10:59:18
     */
    private List<PrePlanBomViewDto> importedData(List<PrePlanBomExcelPutVo> importList, String modelId) {

//        List<String> materialNameList = importList.stream().map(PrePlanBomExcelPutVo::getMaterialName).distinct().toList();
//        List<String> partCodeList = importList.stream().map(PrePlanBomExcelPutVo::getPartCode).distinct().toList();
//        List<String> usedPartList = importList.stream().map(PrePlanBomExcelPutVo::getUsedPart).distinct().toList();
//        List<String> articleNoList = importList.stream().map(PrePlanBomExcelPutVo::getArticleNo).distinct().toList();

//        Map<String, List<ModelBomViewDto>> modelBomViewDtoMap = new HashMap<>();
//        List<ModelBomViewDto> modelBomViewDtos = modelBomBiz.selectByPrePlanModel(modelId, materialNameList,null, null, null);
//        if (CollUtil.isNotEmpty(modelBomViewDtos)){
//           modelBomViewDtoMap = modelBomViewDtos.stream()
//                    .collect(Collectors.groupingBy(m -> m.getMaterialName() + "-" + m.getPartCode() + "-" + m.getUsedPart() + "-" + m.getArticleNo()));
//        }
        List<PrePlanBomViewDto> prePlanBomViewDtos = new ArrayList<>();
        for (PrePlanBomExcelPutVo modelBomViewDto : importList) {
            PrePlanBomViewDto prePlanBomViewDto = new PrePlanBomViewDto();
            BeanUtils.copyProperties(modelBomViewDto, prePlanBomViewDto);
            prePlanBomViewDtos.add(prePlanBomViewDto);
        }
        return prePlanBomViewDtos;
    }
}
