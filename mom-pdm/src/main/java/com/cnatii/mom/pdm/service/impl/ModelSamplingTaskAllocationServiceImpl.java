package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.pdm.SamplingTaskProocessStatus;
import com.cnatii.mom.common.enums.pdm.SeamingReportStatus;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAllocationAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskAllocationModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskAllocationViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskAllocationMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskAllocationService;
import com.cnatii.mom.pdm.service.WorkTeamService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskAllocationPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskAllocationPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskAllocationGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskAllocationNewVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamPersonGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskAllocationQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式打样任务缝制分配 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class ModelSamplingTaskAllocationServiceImpl implements ModelSamplingTaskAllocationService {

    private final ModelSamplingTaskAllocationBiz biz;
    private final ModelSamplingTaskBiz samplingTaskBiz;
    private final WorkTeamService workTeamService;
    private final WorkTeamPersonBiz workTeamPersonBiz;
    private final WorkTeamBiz workTeamBiz;
    private final ModelDetailSizeBiz modelDetailSizeBiz;
    private final ProductModelClient productModelClient;

    private final SewingPickMaterialBiz sewingPickMaterialBiz;
    private final SeamingReportBiz seamingReportBiz;

    private final ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;
    @Resource
    private AccountUserClient accountUserClient;


    private final String SEAMING_TYPE = "缝制";


    /**
     * 提交打样任务缝制分配
     *
     * @param postVoList
     * @return
     */
    @Override
    public Boolean batchSave(List<ModelSamplingTaskAllocationPostVo> postVoList) {

        //校验过滤班组是否重复选择
        List<String> workTeamIdList = postVoList.stream().map(ModelSamplingTaskAllocationPostVo::getWorkTeamId).distinct().toList();
        if (postVoList.size() != workTeamIdList.size()) {
            throw new ServiceException("班组不能重复");
        }

        //这里做一个校验，主要是为了防止批量操作，有些班组有主键有些没有
        String sampleingTaskId = postVoList.get(0).getSampleingTaskId();
        List<ModelSamplingTaskAllocation> taskAllocations = biz.queryList(ModelSamplingTaskAllocationQueryDto.builder().sampleingTaskId(sampleingTaskId).build());
        if (CollUtil.isNotEmpty(taskAllocations)) {

            //新增的班组是没有主键id的，拿出来过滤一下
            List<String> newWorkTeamIdList = postVoList.stream().filter(f -> StrUtil.isBlank(f.getId())).map(ModelSamplingTaskAllocationPostVo::getWorkTeamId).toList();
            if (CollUtil.isNotEmpty(newWorkTeamIdList) && newWorkTeamIdList.size() > 0) {

                //将已存在的班组 和 新增的班组做校验
                List<String> oldWorkTeamIdList = taskAllocations.stream().map(ModelSamplingTaskAllocation::getWorkTeamId).toList();
                List<String> contains = oldWorkTeamIdList.stream().filter(newWorkTeamIdList::contains).toList();
                if (CollUtil.isNotEmpty(contains)) {
                    throw new ServiceException("选择的任务班组已存在");
                }
            }


        }
        //校验任务总数是否大于任务总数以及分配数是否达到任务数
        ModelSamplingTaskAllocationPostVo taskAllocationPutVo = postVoList.iterator().next();
        String modelId = taskAllocationPutVo.getModelId();
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelDetailSizes)) {
            throw new ServiceException("款式细码未维护");
        }

        //校验总任务数量
        int sum = modelDetailSizes.stream().mapToInt(ModelDetailSize::getQuantity).sum();
        int allocationSum = postVoList.stream().mapToInt(ModelSamplingTaskAllocationPostVo::getAllocationQuantity).sum();
        //查询历史分配数量
        int oldAllocationQuantity = 0;
        if (CollUtil.isNotEmpty(taskAllocations)) {
            oldAllocationQuantity = taskAllocations.stream().mapToInt(ModelSamplingTaskAllocation::getAllocationQuantity).sum();
        }
        if (sum < allocationSum + oldAllocationQuantity) {
            throw new ServiceException("分配数量加历史分配数量大于总任务数量");
        }
        //款查询、班组查询
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);


        //班组查询
        List<WorkTeamGetVo> workTeamGetVos = workTeamService.queryList(WorkTeamQueryDto.builder().idList(workTeamIdList).build());
        if (workTeamGetVos == null) {
            throw new ServiceException("班组不存在");
        }
        Map<String, WorkTeamGetVo> teamGetVoMap = workTeamGetVos.stream().collect(Collectors.toMap(WorkTeamGetVo::getId, Function.identity()));


        //遍历处理新增、更新数据
        List<ModelSamplingTaskAllocation> addList = new ArrayList<>();
        List<ModelSamplingTaskAllocation> updateList = new ArrayList<>();
        postVoList.forEach(f -> {
            WorkTeamGetVo workTeamGetVo = teamGetVoMap.get(f.getWorkTeamId());

            //计划日产量
            BigDecimal planDailyProduction = f.getDailyProduction().multiply(BigDecimal.valueOf(workTeamGetVo.getPersonNum()));
            f.setPlanDailyProduction(planDailyProduction);
            //计划生成天数
            int planDays = BigDecimal.valueOf(f.getAllocationQuantity()).divide(planDailyProduction, 0, RoundingMode.UP).intValue();
            f.setPlanDays(planDays);


            //如果已存在班组则更新,反之新增
            ModelSamplingTaskAllocation samplingTaskAllocation = ModelSamplingTaskAllocationMapper.INSTANCE.postVo2Entity(f);
            samplingTaskAllocation.setModelCode(modelViewDto.getModelCode());
            samplingTaskAllocation.setWorkTeamName(workTeamGetVo.getTeamName());

            if (StrUtil.isBlank(f.getId())) {
                addList.add(samplingTaskAllocation);
            } else {
                updateList.add(samplingTaskAllocation);
            }
        });

        //新增或更新
        boolean addFlg = true;
        boolean updateFlg = true;
        if (CollUtil.isNotEmpty(addList)) {
            addFlg = biz.saveBatch(addList);
        }
        if (CollUtil.isNotEmpty(updateList)) {
            updateFlg = biz.updateBatchById(updateList);
        }

        return addFlg && updateFlg;
    }

    /**
     * 根据打样任务id查询款式打样任务缝制分配
     *
     * @param queryVo
     * @return
     */
    @Override
    public List<ModelSamplingTaskAllocationGetVo> queryTaskAllocation(ModelSamplingTaskAllocationQueryVo queryVo) {

//        if (CollUtil.isEmpty(queryVo.getSampleingTaskIdList())){
//            throw new ServiceException("打样任务id不能为空");
//        }
        List<String> sampleingTaskIdList = new ArrayList<>();
        if (StrUtil.isNotBlank(queryVo.getSampleingTaskId())) {
            sampleingTaskIdList.add(queryVo.getSampleingTaskId());
        }
        if (CollUtil.isNotEmpty(queryVo.getSampleingTaskIdList())) {
            sampleingTaskIdList.addAll(queryVo.getSampleingTaskIdList());
        }
        if (CollUtil.isEmpty(sampleingTaskIdList)) {
            throw new ServiceException("打样任务id不能为空");
        }

        List<ModelSamplingTaskAllocation> modelSamplingTaskAllocations = biz.queryList(ModelSamplingTaskAllocationQueryDto.builder().sampleingTaskIdList(sampleingTaskIdList).build());
        if (CollUtil.isEmpty(modelSamplingTaskAllocations)) {
            return null;
        }

        //转换数据
        List<ModelSamplingTaskAllocationGetVo> taskAllocationGetVos = ModelSamplingTaskAllocationMapper.INSTANCE.entityList2VoList(modelSamplingTaskAllocations);

        //查询班组数据
        List<WorkTeamGetVo> workTeamGetVos = workTeamService.queryList(WorkTeamQueryDto.builder().idList(modelSamplingTaskAllocations.stream().map(ModelSamplingTaskAllocation::getWorkTeamId).distinct().toList()).build());

        //遍历比对填充班组和缝制分配数据
        taskAllocationGetVos.forEach(f -> {
            f.setKey(f.getId());
            //填充班组数量
            Optional<WorkTeamGetVo> teamGetVoOptional = workTeamGetVos.stream().filter(w -> w.getId().equals(f.getWorkTeamId())).findFirst();
            if (teamGetVoOptional.isPresent()) {
                WorkTeamGetVo workTeamGetVo = teamGetVoOptional.get();
                f.setPersonNum(workTeamGetVo.getPersonNum());
                f.setLeaderName(workTeamGetVo.getLeaderName());
            }
        });

        return taskAllocationGetVos;
    }

    /**
     * 任务分配分页列表
     */
    @Override
    public RestResult<List<ModelSamplingTaskAllocationNewVo>> taskAllocationPage(ModelSamplingTaskAllocationQueryVo queryModelSamplingTaskAllocationVo) {

        //查询款式分类数据
        PageInfo<ModelSamplingTaskAllocationViewDto> pageInfo = getModelSamplingTaskAllocationList(queryModelSamplingTaskAllocationVo);
        if (pageInfo == null) {
            return RestResult.success(null);
        }
        //转换查询数据
        List<ModelSamplingTaskAllocationNewVo> allocationNewVos = BeanUtil.copyToList(pageInfo.getList(), ModelSamplingTaskAllocationNewVo.class);
        //查询打样任务
        List<ModelSamplingTask> modelSamplingTasks = samplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(allocationNewVos.stream().map(ModelSamplingTaskAllocationNewVo::getSampleingTaskId).distinct().toList()).build());

        //配套时间
        Map<String, LocalDate> supportingCompleteTimeMap = getSupportingCompleteTimeMap(modelSamplingTasks);
        //SKU数量

        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelIdList(modelSamplingTasks.stream().map(ModelSamplingTask::getModelId).distinct().toList()).build());
        Map<String, Long> skunumByModelIdMap = getSkunumByModelIdMap(modelDetailSizes);
        //打样任务计划数量总数统计
        Map<String, Integer> modelIdAndNumMap = getModelIdAndNumMap(modelDetailSizes);

        //查询领料缝制数据
        List<SewingPickMaterial> sewingPickMaterials = sewingPickMaterialBiz.queryList(SewingPickMaterialQueryDto.builder().sampleingTaskIdList(modelSamplingTasks.stream().map(ModelSamplingTask::getId).distinct().toList()).build());
        //领料
        Map<String, Map<String, Integer>> taskGroupByIssurerMap = getTaskGroupByIssurerMap(sewingPickMaterials);
        //上线时间
        Map<String, Map<String, LocalDateTime>> taskGroupByIssurerDateTmeMap = getTaskGroupByIssurerDateTmeMap(sewingPickMaterials);
        //遍历查询班组
        Map<String, WorkTeamGetVo> teamGetVoMap = getTeamGetVoMap(allocationNewVos);
        //遍历查询款式数据
        Map<String, ModelViewDto> modelViewDtoMap = getModelViewDtoMap(allocationNewVos);
        //报工审核的数据
        Map<String, Map<String, List<SeamingReport>>> taskGroupByPersonMap = getGroupByPersonMap(allocationNewVos);
        //返回给前端数据转换
        //报工
        allocationNewVos.forEach(f -> {
            //班组领料数据信息
            AtomicInteger receiveTaskNum = new AtomicInteger(0);
            AtomicInteger reportAuditQuantity = new AtomicInteger(0);
            ArrayList<LocalDate> reportDate = new ArrayList<>();

            //班组信息转换
            WorkTeamGetVo workTeamGetVo = teamGetVoMap.get(f.getWorkTeamId());
            if (ObjectUtil.isNotEmpty(workTeamGetVo)) {

                f.setPersonNum(workTeamGetVo.getPersonNum());
                f.setLeaderName(workTeamGetVo.getLeaderName());
                //报工日期
                Map<String, Integer> issurerMap = taskGroupByIssurerMap.get(f.getSampleingTaskId());
                Map<String, List<SeamingReport>> reportPersonMap = taskGroupByPersonMap.get(f.getSampleingTaskId());
                Map<String, LocalDateTime> issurerDateTmeMap = taskGroupByIssurerDateTmeMap.get(f.getSampleingTaskId());
                //实际班组成员扫码计算对应的数量
                if (workTeamGetVo.getWorkTeamPersonList() != null) {
                    workTeamGetVo.getWorkTeamPersonList().forEach(workTeamPerson -> {
                        //查询班组成员扫码领料数据
                        setReceiveTaskNum(workTeamPerson, issurerMap, receiveTaskNum);
                        //上线日期(取扫码领料时间)
                        setLaunchDate(f, workTeamPerson, issurerDateTmeMap);

                        //实际日产量计算
                        extracted(workTeamPerson, reportPersonMap, reportDate, reportAuditQuantity);

                    });
                }

            }
            //当前班组已领任务数
            f.setReceiveTaskNum(receiveTaskNum.get());
            //实际日产量-->取实际完成数量/报工日期--> 班组未扫码领料但报工的为“-”
            //日产量计算
            f.setRealityDailyProduction(getRealityDailyProduction(reportDate, reportAuditQuantity));

            //款式数据
            ModelViewDto modelViewDto = modelViewDtoMap.get(f.getModelId());
            if (ObjectUtil.isNotEmpty(modelViewDto)) {
                f.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                f.setBrandName(modelViewDto.getBrandName());
                f.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                f.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                f.setDeliveryDate(modelViewDto.getDeliveryDate());
            }


            //sku - 数量
            Long skuNum = getSkuNum(f, skunumByModelIdMap);
            f.setSkuNum(skuNum.intValue());
            //打样任务样衣总数
            Integer totalNum = getTotalNum(f, modelIdAndNumMap);
            f.setTotalNum(totalNum);

            //配套完成时间
            f.setSupportingCompleteTime(supportingCompleteTimeMap.get(f.getSampleingTaskId()));

            //预计下线日期 (领料日期+计划天数)
            if (f.getPlanDays() != null && f.getLaunchDate() != null) {
                f.setExpectOfflineDate(f.getLaunchDate().plusDays(f.getPlanDays()));
            }

            //完成情况 实际报工审核通过数/领料数
            f.setCompleteComparison(reportAuditQuantity.get() + "/" + receiveTaskNum.get());
            //实际下线时间 (最后报工时间)
            if (CollUtil.isNotEmpty(reportDate)) {
                LocalDate maxlocalDate = reportDate.stream().max(LocalDate::compareTo).get();
                f.setRealityOfflineDate(maxlocalDate);
            }
            //达成率
            setCompletionRate(f, reportAuditQuantity);
            if (f.getSewingStageFlag() != null) {
                switch (f.getSewingStageFlag()) {
                    case "0" -> f.setTeamSeamingStatusName("待排产");
                    case "1" -> f.setTeamSeamingStatusName("待生产");
                    case "2" -> f.setTeamSeamingStatusName("生产中");
                    case "3" -> f.setTeamSeamingStatusName("已完成");
                }
            }

        });
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(allocationNewVos, page);
    }

    private static void extracted(WorkTeamPersonGetVo workTeamPerson, Map<String, List<SeamingReport>> reportPersonMap, ArrayList<LocalDate> reportDate, AtomicInteger reportAuditQuantity) {
        if (reportPersonMap != null) {
            List<SeamingReport> reportList = reportPersonMap.get(workTeamPerson.getPersonId());
            if (CollUtil.isNotEmpty(reportList)) {
                reportDate.addAll(reportList.stream().map(m -> m.getCreateTime().toLocalDate()).toList());
                reportAuditQuantity.getAndAdd(reportList.stream().mapToInt(SeamingReport::getAuditQuantity).sum());
            }
        }
    }

    private static void setReceiveTaskNum(WorkTeamPersonGetVo workTeamPerson, Map<String, Integer> issurerMap, AtomicInteger receiveTaskNum) {
        if (issurerMap != null) {
            Integer num = issurerMap.get(workTeamPerson.getPersonId());
            if (num != null) {
                receiveTaskNum.getAndAdd(num);
            }
        }
    }

    private static Map<String, Integer> getModelIdAndNumMap(List<ModelDetailSize> modelDetailSizes) {
        Map<String, Integer> modelIdAndNumMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelDetailSizes)) {
            modelIdAndNumMap = modelDetailSizes.stream().collect(Collectors.groupingBy(ModelDetailSize::getModelId, Collectors.summingInt(ModelDetailSize::getQuantity)));
            //统计款式细码表分组下面尺码的个数
        }
        return modelIdAndNumMap;
    }

    private static Map<String, Long> getSkunumByModelIdMap(List<ModelDetailSize> modelDetailSizes) {
        Map<String, Long> skunumByModelIdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelDetailSizes)) {
            //统计款式细码表分组下面尺码的个数
            skunumByModelIdMap = modelDetailSizes.stream().collect(Collectors.groupingBy(ModelDetailSize::getModelId, Collectors.counting()));
        }
        return skunumByModelIdMap;
    }

    private static void setLaunchDate(ModelSamplingTaskAllocationNewVo f, WorkTeamPersonGetVo workTeamPerson, Map<String, LocalDateTime> issurerDateTmeMap) {
        if (issurerDateTmeMap != null) {
            LocalDateTime localDateTime = issurerDateTmeMap.get(workTeamPerson.getPersonId());
            if (f.getLaunchDate() == null && localDateTime != null) {
                f.setLaunchDate(localDateTime.toLocalDate());
            }
        }
    }

    private static Map<String, Map<String, Integer>> getTaskGroupByIssurerMap(List<SewingPickMaterial> sewingPickMaterials) {
        Map<String, Map<String, Integer>> taskGroupByIssurerMap = new HashMap<>();
        if (CollUtil.isNotEmpty(sewingPickMaterials)) {
            //按照任务分组  再按照领料人统计数量
            taskGroupByIssurerMap = sewingPickMaterials.stream().collect(Collectors.groupingBy(SewingPickMaterial::getSampleingTaskId, Collectors.groupingBy(SewingPickMaterial::getMaterialIssurerId, Collectors.summingInt(SewingPickMaterial::getPickNum))));
            //班组领料时间

        }
        return taskGroupByIssurerMap;
    }

    private static Map<String, Map<String, LocalDateTime>> getTaskGroupByIssurerDateTmeMap(List<SewingPickMaterial> sewingPickMaterials) {
        Map<String, Map<String, LocalDateTime>> taskGroupByIssurerDateTmeMap = new HashMap<>();
        if (CollUtil.isNotEmpty(sewingPickMaterials)) {
            //按照任务分组  再按照领料人统计数量
            //班组领料时间
            taskGroupByIssurerDateTmeMap = sewingPickMaterials.stream().collect(Collectors.groupingBy(SewingPickMaterial::getSampleingTaskId, Collectors.toMap(SewingPickMaterial::getMaterialIssurerId, SewingPickMaterial::getCreateTime, (k1, k2) -> k1)));

        }
        return taskGroupByIssurerDateTmeMap;
    }

    private static Integer getTotalNum(ModelSamplingTaskAllocationNewVo f, Map<String, Integer> finalModelIdAndNumMap) {
        Integer totalNum = finalModelIdAndNumMap.get(f.getModelId());
        if (totalNum == null) {
            totalNum = 0;
        }
        return totalNum;
    }

    private static Long getSkuNum(ModelSamplingTaskAllocationNewVo f, Map<String, Long> finalSkunumByModelIdMap) {
        Long skuNum = finalSkunumByModelIdMap.get(f.getModelId());
        if (skuNum == null) {
            skuNum = 0L;
        }
        return skuNum;
    }

    private static void setCompletionRate(ModelSamplingTaskAllocationNewVo f, AtomicInteger reportAuditQuantity) {
        f.setCompletionRate("0%");
        if (f.getAllocationQuantity() != null) {
            if (f.getAllocationQuantity() == 0) {
                f.setCompletionRate("0%");
            } else if (reportAuditQuantity.get() > 0) {
                BigDecimal multiply = BigDecimal.valueOf(reportAuditQuantity.get()).divide(BigDecimal.valueOf(f.getAllocationQuantity()), 2, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100));
                f.setCompletionRate(multiply.setScale(2, RoundingMode.HALF_UP) + "%");
            }
        }
    }

    private static BigDecimal getRealityDailyProduction(ArrayList<LocalDate> reportDate, AtomicInteger reportAuditQuantity) {
        if (CollUtil.isNotEmpty(reportDate) && !reportDate.isEmpty()) {
            LocalDate maxlocalDate = reportDate.stream().max(LocalDate::compareTo).get();
            LocalDate minlocalDate = reportDate.stream().min(LocalDate::compareTo).get();
            //计算最大报工日期和最小报工日期的时间相差多少天
            Period period = Period.between(maxlocalDate, minlocalDate);
            int diffDays = Math.abs(period.getDays()) + 1;

            //实际日产量计算
            return (BigDecimal.valueOf(reportAuditQuantity.get()).divide(BigDecimal.valueOf(diffDays), 2, RoundingMode.HALF_UP));
        }
        return BigDecimal.ZERO;
    }

    private Map<String, Map<String, List<SeamingReport>>> getGroupByPersonMap(List<ModelSamplingTaskAllocationNewVo> allocationNewVos) {
        Map<String, Map<String, List<SeamingReport>>> taskGroupByPersonMap = new HashMap<>();
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().reportStatus(SeamingReportStatus.ADOPT.getCode()).sampleingTaskIdList(allocationNewVos.stream().map(ModelSamplingTaskAllocationNewVo::getSampleingTaskId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(seamingReports)) {
            taskGroupByPersonMap = seamingReports.stream().collect(Collectors.groupingBy(SeamingReport::getSampleingTaskId, Collectors.groupingBy(SeamingReport::getReportPersonId, Collectors.toList())));
        }
        return taskGroupByPersonMap;
    }

    private Map<String, ModelViewDto> getModelViewDtoMap(List<ModelSamplingTaskAllocationNewVo> allocationNewVos) {
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().idList(allocationNewVos.stream().map(ModelSamplingTaskAllocationNewVo::getModelId).toList()).build());
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            modelViewDtoMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }
        return modelViewDtoMap;
    }

    private Map<String, WorkTeamGetVo> getTeamGetVoMap(List<ModelSamplingTaskAllocationNewVo> allocationNewVos) {
        Map<String, WorkTeamGetVo> teamGetVoMap = new HashMap<>();
        List<WorkTeamGetVo> workTeamGetVos = workTeamService.queryList(WorkTeamQueryDto.builder().idList(allocationNewVos.stream().map(ModelSamplingTaskAllocationNewVo::getWorkTeamId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(workTeamGetVos)) {
            teamGetVoMap = workTeamGetVos.stream().collect(Collectors.toMap(WorkTeamGetVo::getId, Function.identity()));
        }
        return teamGetVoMap;
    }

    private Map<String, LocalDate> getSupportingCompleteTimeMap(List<ModelSamplingTask> modelSamplingTasks) {
        Map<String, LocalDate> supportingCompleteTimeMap = new HashMap<>();
        modelSamplingTasks.forEach(f -> {
            ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(f.getId()).openFlag(Boolean.TRUE).build();
            proocessQueryDto.setSortColumn("+sortNum");
            List<ModelSamplingTaskProocess> samplingTaskProocessList = modelSamplingTaskProocessBiz.queryList(proocessQueryDto);
            if (CollUtil.isNotEmpty(samplingTaskProocessList) && samplingTaskProocessList.size() > 1) {
                for (int i = 0; i < samplingTaskProocessList.size(); i++) {
                    ModelSamplingTaskProocess taskProocess = samplingTaskProocessList.get(i);
                    //如果是缝制
                    if (taskProocess.getProcessName().equals(SEAMING_TYPE) && i != 0) {
                        ModelSamplingTaskProocess samplingTaskProocess = samplingTaskProocessList.get(i - 1);
                        if (samplingTaskProocess.getModelTaskFlag().equals(SamplingTaskProocessStatus.COMPLETE.getCode())) {
                            //缝制上一个节点完成的时间
                            LocalDateTime localDateTime = samplingTaskProocess.getUpdateTime();
                            supportingCompleteTimeMap.put(taskProocess.getSampleingTaskId(), localDateTime.toLocalDate());
                        }
                        break;
                    }
                }
            }
        });
        return supportingCompleteTimeMap;
    }

    private PageInfo<ModelSamplingTaskAllocationViewDto> getModelSamplingTaskAllocationList(ModelSamplingTaskAllocationQueryVo queryModelSamplingTaskAllocationVo) {
        if (StrUtil.isNotBlank(queryModelSamplingTaskAllocationVo.getStyleClassifyName())
                || StrUtil.isNotBlank(queryModelSamplingTaskAllocationVo.getBrandId())
                || StrUtil.isNotBlank(queryModelSamplingTaskAllocationVo.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(queryModelSamplingTaskAllocationVo.getStageDictionaryDetailCode())) {

            ModelQueryDto modelQueryDto = ModelQueryDto.builder()
                    .modelCode(queryModelSamplingTaskAllocationVo.getModelCode())
                    .eqStyleClassifyName(queryModelSamplingTaskAllocationVo.getStyleClassifyName())
                    .eqBrandId(queryModelSamplingTaskAllocationVo.getBrandId())
                    .eqQuarterDictionaryDetailCode(queryModelSamplingTaskAllocationVo.getQuarterDictionaryDetailCode())
                    .eqStageDictionaryDetailCode(queryModelSamplingTaskAllocationVo.getStageDictionaryDetailCode()).build();
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(modelQueryDto);
            if (CollUtil.isEmpty(modelViewDtos)) {
                return null;
            }
            queryModelSamplingTaskAllocationVo.setModelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList());
        }
        //1、信息转换处理
        ModelSamplingTaskAllocationQueryDto queryModelSamplingTaskAllocationDto = ModelSamplingTaskAllocationMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskAllocationVo);

        //2、查询处理
        return biz.queryModelSamplingTaskAllocationPage(queryModelSamplingTaskAllocationDto);
    }

    /**
     * 重新分配保存
     *
     * @param putVo
     * @return
     */
    @Override
    public Boolean afreshAllocation(ModelSamplingTaskAllocationPutVo putVo) {

//        ModelSamplingTaskAllocation taskAllocation = biz.queryById(putVo.getId());

        ModelSamplingTaskAllocationModifyDto modifyDto = ModelSamplingTaskAllocationMapper.INSTANCE.putVo2Dto(putVo);
        //班组查询
        List<WorkTeamGetVo> workTeamGetVos = workTeamService.queryList(WorkTeamQueryDto.builder().idList(Collections.singletonList(putVo.getWorkTeamId())).build());
        if (workTeamGetVos == null) {
            throw new ServiceException("班组不存在");
        }
        Map<String, WorkTeamGetVo> teamGetVoMap = workTeamGetVos.stream().collect(Collectors.toMap(WorkTeamGetVo::getId, Function.identity()));
        WorkTeamGetVo workTeamGetVo = teamGetVoMap.get(modifyDto.getWorkTeamId());

        //计划日产量
        BigDecimal planDailyProduction = modifyDto.getDailyProduction().multiply(BigDecimal.valueOf(workTeamGetVo.getPersonNum()));
        modifyDto.setPlanDailyProduction(planDailyProduction);
        //计划生成天数
        int planDays = BigDecimal.valueOf(modifyDto.getAllocationQuantity()).divide(planDailyProduction, 0, RoundingMode.UP).intValue();
        modifyDto.setPlanDays(planDays);
        modifyDto.setWorkTeamName(workTeamGetVo.getTeamName());

        return biz.update(modifyDto);
    }

    /**
     * 重新分配查询-可分配班组
     *
     * @param queryVo
     * @return
     */
    @Override
    public RestResult<List<WorkTeamGetVo>> approveAllocationWorkTeam(ModelSamplingTaskAllocationQueryVo queryVo) {
        //校验当前行主键是否为空
        if (StrUtil.isBlank(queryVo.getId())) {
            throw new ServiceException("当前行主键为传");
        }
        ModelSamplingTaskAllocation samplingTaskAllocation = biz.queryById(queryVo.getId());
        //查询班组，过滤当前行的班组
        List<WorkTeamGetVo> workTeamGetVos = workTeamService.queryList(WorkTeamQueryDto.builder().build());
        if (CollUtil.isEmpty(workTeamGetVos)) {
            return RestResult.success(null);
        }

        return RestResult.success(workTeamGetVos.stream().filter(f -> !f.getId().equals(samplingTaskAllocation.getWorkTeamId())).collect(Collectors.toList()));
    }

    /**
     * 校验人员是否维护班组,和是否已分配班组(未分配则新增缝制分配)
     *
     * @param allocationAddDto
     */
    @Override
    public void checkPersonCreateAllocation(ModelSamplingTaskAllocationAddDto allocationAddDto) {
        //校验领料人或者报工人在不在班组管理里面
        WorkTeamPerson workTeamPerson = workTeamPersonBiz.queryByModel(WorkTeamPersonQueryDto.builder().personId(allocationAddDto.getPersonId()).build());
        if (ObjectUtil.isEmpty(workTeamPerson)) {
            throw new ServiceException("领料人:" + allocationAddDto.getPersonName() + ",不在班组管理里面,请维护");
        }

        List<ModelSamplingTaskAllocation> samplingTaskAllocations = biz.queryList(ModelSamplingTaskAllocationQueryDto.builder()
                .sampleingTaskId(allocationAddDto.getSampleingTaskId()).workTeamId(workTeamPerson.getWorkTeamId()).build());
        if (CollUtil.isEmpty(samplingTaskAllocations)) {
            //当前任务没有对应的班，可以直接新增
            WorkTeam workTeam = workTeamBiz.queryById(workTeamPerson.getWorkTeamId());

            List<WorkTeamPerson> workTeamPeople = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().workTeamId(workTeamPerson.getWorkTeamId()).build());

            allocationAddDto.setWorkTeamId(workTeamPerson.getWorkTeamId());
            allocationAddDto.setWorkTeamName(workTeam.getTeamName());

            //计划日产量
            BigDecimal dailyProduction = workTeam.getDailyProduction();
            if (dailyProduction != null) {
                BigDecimal planDailyProduction = dailyProduction.multiply(BigDecimal.valueOf(workTeamPeople.size()));
                allocationAddDto.setPlanDailyProduction(planDailyProduction);
                //人均日产量
                allocationAddDto.setDailyProduction(dailyProduction);
            }

            allocationAddDto.setAllocationQuantity(0);
            allocationAddDto.setPlanDays(0);
            biz.add(allocationAddDto);
        }
    }

    /**
     * 缝制分配员工(同安))
     *
     * @param putVo
     * @return
     */
    @Override
    public Boolean sewingAllocationPerson(ModelSamplingTaskAllocationPutVo putVo) {

        List<ModelSamplingTask> modelSamplingTasks = getModelSamplingTasks(putVo.getPersonIdList(), "请选择员工", putVo);
        //查询任务分配员工
        Map<String, List<ModelSamplingTaskAllocation>> tastIdGroupPersonMap = getTastIdGroupPersonMap(putVo);
        //查询班组员工明细
        List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder()
                .idList(putVo.getPersonIdList())
                .build());
        //查询班组数据
        List<WorkTeam> workTeamList = workTeamBiz.queryList(WorkTeamQueryDto.builder()
                .idList(teamPersonList.stream().map(WorkTeamPerson::getWorkTeamId).distinct().collect(Collectors.toList()))
                .build());
        Map<String, String> teamIdAndNameMap = workTeamList.stream().collect(Collectors.toMap(WorkTeam::getId, WorkTeam::getTeamName));

        //新增分配数据
        List<ModelSamplingTaskAllocationAddDto> addDtos = new ArrayList<>();
        //需要删除的数据
        List<ModelSamplingTaskAllocation> deleteDtos = new ArrayList<>();
        modelSamplingTasks.forEach(modelSamplingTask -> {
            //查询历史已经分配的数据
            List<ModelSamplingTaskAllocation> modelSamplingTaskAllocations = tastIdGroupPersonMap.get(modelSamplingTask.getId());
            //需要删除的用户
            List<String> delPersonIdList;
            Set<String> personIdList;
            if (CollUtil.isEmpty(modelSamplingTaskAllocations)) {
                personIdList = new HashSet<>();
                delPersonIdList = new ArrayList<>();
            } else {
                personIdList = modelSamplingTaskAllocations.stream().map(ModelSamplingTaskAllocation::getPersonId).collect(Collectors.toSet());
                delPersonIdList = modelSamplingTaskAllocations.stream().map(ModelSamplingTaskAllocation::getPersonId).collect(Collectors.toList());
            }

            for (WorkTeamPerson workTeamPerson : teamPersonList) {
                if (!personIdList.contains(workTeamPerson.getPersonId())) {
                    //新增任务分配
                    ModelSamplingTaskAllocationAddDto addDto = ModelSamplingTaskAllocationAddDto.builder()
                            .personId(workTeamPerson.getPersonId())
                            .personName(workTeamPerson.getPersonName())
                            .workTeamId(workTeamPerson.getWorkTeamId())
                            .workTeamName(teamIdAndNameMap.get(workTeamPerson.getWorkTeamId()))
                            .sampleingTaskId(modelSamplingTask.getId())
                            .modelId(modelSamplingTask.getModelId())
                            .modelCode(modelSamplingTask.getModelCode())
                            .processCode(DataProcessConfigType.SEWING.getCode())
                            .processName(DataProcessConfigType.SEWING.getName())
                            .sewingStageFlag("1")
                            .build();
                    addDtos.add(addDto);
                } else {
                    //不需要删除的用户数据
                    delPersonIdList.remove(workTeamPerson.getPersonId());
                }
            }

            if (CollUtil.isNotEmpty(delPersonIdList)) {
                List<ModelSamplingTaskAllocation> allocations = modelSamplingTaskAllocations.stream().filter(modelSamplingTaskAllocation -> delPersonIdList.contains(modelSamplingTaskAllocation.getPersonId())).toList();
                deleteDtos.addAll(allocations);
            }
        });


        //新增数据
        boolean returnlFlag = true;
        if (CollUtil.isNotEmpty(addDtos)) {
            returnlFlag = biz.batchAdd(addDtos);
        }
        //删除的数据
        if (CollUtil.isNotEmpty(deleteDtos)) {
            returnlFlag = biz.removeBatchByIds(deleteDtos);
        }

        // 更新 ModelSamplingTaskProcess 表中对应任务的状态为 3
        if (CollUtil.isNotEmpty(modelSamplingTasks)) {
            List<String> taskIds = modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList();

            // 查询出所有关联的流程记录
            List<ModelSamplingTaskProocess> processList = modelSamplingTaskProocessBiz.queryList(
                    ModelSamplingTaskProocessQueryDto.builder()
                            .sampleingTaskIdList(taskIds)
                            .processCode(DataProcessConfigType.SEWING.getCode())
                            .build()
            );

            if (CollUtil.isNotEmpty(processList)) {
                List<ModelSamplingTaskProocess> updateList = new ArrayList<>();
                for (ModelSamplingTaskProocess process : processList) {
                    process.setModelTaskFlag((byte) 3); // 设置为状态 3
                    process.setUpdateTime(LocalDateTime.now());
                    updateList.add(process);
                }

                // 根据主键 ID 批量更新
                modelSamplingTaskProocessBiz.updateBatchById(updateList);
            }
        }
        return returnlFlag;
    }

    private Map<String, List<ModelSamplingTaskAllocation>> getTastIdGroupPersonMap(ModelSamplingTaskAllocationPutVo putVo) {
        Map<String, List<ModelSamplingTaskAllocation>> tastIdGroupPersonMap;
        List<ModelSamplingTaskAllocation> samplingTaskAllocations = biz.queryList(ModelSamplingTaskAllocationQueryDto.builder()
                .sampleingTaskIdList(putVo.getSampleingTaskIdList())
                .build());
        if (CollUtil.isNotEmpty(samplingTaskAllocations)) {
            tastIdGroupPersonMap = samplingTaskAllocations.stream().collect(Collectors.groupingBy(ModelSamplingTaskAllocation::getSampleingTaskId));
        } else {
            tastIdGroupPersonMap = new HashMap<>();
        }
        return tastIdGroupPersonMap;
    }

    private List<ModelSamplingTask> getModelSamplingTasks(List<String> putVo, String message, ModelSamplingTaskAllocationPutVo putVo1) {
        if (CollUtil.isEmpty(putVo)) {
            throw new ServiceException(message);
        }

        if (StrUtil.isNotBlank(putVo1.getSampleingTaskId())) {
            putVo1.setSampleingTaskIdList(Collections.singletonList(putVo1.getSampleingTaskId()));
        }
        if (CollUtil.isEmpty(putVo1.getSampleingTaskIdList())) {
            throw new ServiceException("任务Id不能为空");
        }

        //查询任务
        return samplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder()
                .idList(putVo1.getSampleingTaskIdList())
                .build());
    }


    /**
     * 裁剪分配班组(同安))
     *
     * @param putVo
     * @return
     */
    @Override
    public Boolean taCropAllocationTeam(ModelSamplingTaskAllocationPutVo putVo) {

        List<ModelSamplingTask> modelSamplingTasks = getModelSamplingTasks(putVo.getWorkTeamIdList(), "请选择班组", putVo);

        //查询裁剪流程(下面校验完成不能分配)
        List<ModelSamplingTaskProocess> samplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder()
                .processCode(DataProcessConfigType.CROP.getCode())
                .sampleingTaskIdList(putVo.getSampleingTaskIdList())
                .build());
        Map<String, List<ModelSamplingTaskProocess>> taskProcessGroup = samplingTaskProocesses.stream()
                .collect(Collectors.groupingBy(ModelSamplingTaskProocess::getSampleingTaskId));

        //查询任务分配裁剪班组
        Map<String, List<ModelSamplingTaskAllocation>> tastIdGroupTeamMap;
        List<ModelSamplingTaskAllocation> samplingTaskAllocations = biz.queryList(ModelSamplingTaskAllocationQueryDto.builder()
                .processCode(DataProcessConfigType.CROP.getCode())
                .sampleingTaskIdList(putVo.getSampleingTaskIdList())
                .build());
        if (CollUtil.isNotEmpty(samplingTaskAllocations)) {
            tastIdGroupTeamMap = samplingTaskAllocations.stream().collect(Collectors.groupingBy(ModelSamplingTaskAllocation::getSampleingTaskId));
        } else {
            tastIdGroupTeamMap = new HashMap<>();
        }

        //查询用户
        List<WorkTeam> workTeams = workTeamBiz.queryList(WorkTeamQueryDto.builder().idList(putVo.getWorkTeamIdList()).build());
        Map<String, String> teamMap = workTeams.stream().collect(Collectors.toMap(WorkTeam::getId, WorkTeam::getTeamName));

        List<ModelSamplingTaskAllocationAddDto> addDtos = new ArrayList<>();
        //需要删除的数据
        List<ModelSamplingTaskAllocation> deleteDtos = new ArrayList<>();
        modelSamplingTasks.forEach(modelSamplingTask -> {
            List<ModelSamplingTaskProocess> taskProocessList = taskProcessGroup.get(modelSamplingTask.getId());
            if (CollUtil.isEmpty(taskProocessList)) {
                //查询不到裁剪流程配置
                return;
            }
            boolean equalsComplete = taskProocessList.get(0).getModelTaskFlag().equals(SamplingTaskProocessStatus.COMPLETE.getCode());
            if (equalsComplete) {
                throw new ServiceException("裁剪任务已结束，请勿分配班组");
            }

            //查询历史已经分配的班组数据
            List<ModelSamplingTaskAllocation> mstAllocations = tastIdGroupTeamMap.get(modelSamplingTask.getId());

            //如果任务中没有班组数据则新增然后跳过,否则继续处理下面的逻辑
            if (CollUtil.isEmpty(mstAllocations)) {
                for (String teamId : putVo.getWorkTeamIdList()) {
                    ModelSamplingTaskAllocationAddDto addDto = ModelSamplingTaskAllocationAddDto.builder()
                            .workTeamId(teamId)
                            .workTeamName(teamMap.get(teamId))
                            .sampleingTaskId(modelSamplingTask.getId())
                            .processCode(DataProcessConfigType.CROP.getCode())
                            .processName(DataProcessConfigType.CROP.getName())
                            .modelId(modelSamplingTask.getModelId())
                            .modelCode(modelSamplingTask.getModelCode())
                            .build();
                    addDtos.add(addDto);
                }

                return;
            }

            //循环遍历如果任务中班组ID和传参中teamId相同的则不处理,不同则删除已经存在的缝制任务；
            //传参中teamId和缝制任务数据中teamId不同则新增,相同则数据不做处理。
            List<String> teamIdList = Optional.ofNullable(mstAllocations).orElse(Collections.emptyList())
                    .stream().map(ModelSamplingTaskAllocation::getWorkTeamId).toList();

            //需要删除的班组任务分配
            List<String> delTeamIdList = teamIdList.stream().filter(teamId -> !putVo.getWorkTeamIdList().contains(teamId)).toList();
            for (String teamId : delTeamIdList) {
                //删除任务分配
                ModelSamplingTaskAllocation modelSamplingTaskAllocation = mstAllocations.stream().filter(mstAllocation ->
                        teamId.equals(mstAllocation.getWorkTeamId())).findFirst().orElse(null);
                if (modelSamplingTaskAllocation != null) {
                    deleteDtos.add(modelSamplingTaskAllocation);
                }
            }

            //需要新增的班组任务分配
            List<String> addTeamIdList = putVo.getWorkTeamIdList().stream().filter(teamId -> !teamIdList.contains(teamId)).toList();
            for (String teamId : addTeamIdList) {
                ModelSamplingTaskAllocationAddDto addDto = ModelSamplingTaskAllocationAddDto.builder()
                        .workTeamId(teamId)
                        .workTeamName(teamMap.get(teamId))
                        .sampleingTaskId(modelSamplingTask.getId())
                        .processCode(DataProcessConfigType.CROP.getCode())
                        .processName(DataProcessConfigType.CROP.getName())
                        .modelId(modelSamplingTask.getModelId())
                        .modelCode(modelSamplingTask.getModelCode())
                        .sewingStageFlag("0")
                        .build();
                addDtos.add(addDto);
            }
        });

        //删除任务分配和新增任务分配
        if (CollUtil.isNotEmpty(deleteDtos)) {
            biz.removeBatchByIds(deleteDtos);
        }

        if (CollUtil.isNotEmpty(addDtos)) {
            biz.batchAdd(addDtos);
        }
        return Boolean.TRUE;
    }

    /**
     * 根据任务id查询缝制分配员工用户信息
     *
     * @param queryVo
     * @return
     */
    @Override
    public List<JSONObject> taskAllocationUserListByTaskId(ModelSamplingTaskAllocationQueryVo queryVo) {

        //校验任务
        if (StrUtil.isBlank(queryVo.getSampleingTaskId())) {
            throw new ServiceException("任务主键必填:sampleingTaskId");
        }

        //查询缝制分配表
        List<ModelSamplingTaskAllocation> samplingTaskAllocations = biz.queryList(ModelSamplingTaskAllocationQueryDto
                .builder()
                .processCode(DataProcessConfigType.SEWING.getCode())
                .sampleingTaskId(queryVo.getSampleingTaskId())
                .personIdList(queryVo.getPersonIdList())
                .build());
        if (CollUtil.isEmpty(samplingTaskAllocations)) {
            throw new ServiceException("缝制未分配人员,请分配员工");
        }

        //遍历返回缝制分配员工数据
        List<JSONObject> returnJSONList = new ArrayList<>();
        samplingTaskAllocations.forEach(taskAllocation -> {
            JSONObject jsonObject = new JSONObject();
            returnJSONList.add(jsonObject);
            jsonObject.put("id", taskAllocation.getPersonId());
            jsonObject.put("personId", taskAllocation.getPersonId());
            jsonObject.put("personName", taskAllocation.getPersonName());
        });
        return returnJSONList;
    }
}
