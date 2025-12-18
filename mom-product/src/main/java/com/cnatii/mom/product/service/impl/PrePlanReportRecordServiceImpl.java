package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.PreJobStatus;
import com.cnatii.mom.common.product.dto.add.PrePlanReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.PrePlanReportRecordViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.PrePlanReportRecordMapper;
import com.cnatii.mom.product.service.PrePlanReportRecordService;
import com.cnatii.mom.product.vo.input.PrePlanReportRecordPostVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 报工记录表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Service
public class PrePlanReportRecordServiceImpl implements PrePlanReportRecordService {

    @Resource
    private PrePlanReportRecordBiz biz;

    @Resource
    private PrePlanConfPrintBiz prePlanConfPrintBiz;

    @Resource
    private PreJobBiz preJobBiz;

    @Resource
    private PrePlanSizeBiz prePlanSizeBiz;
    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private ModelBiz modelBiz;


    /**
     * 添加报工记录
     *
     * @param addDto 添加dto
     */
    @Override
    public void add(PrePlanReportRecordAddDto addDto) {
        //获取菲票的详细信息
        PrePlanConfPrint prePlanConfPrint = prePlanConfPrintBiz.queryById(addDto.getPlanConfPrintId());
        if (prePlanConfPrint == null) {
            throw new CheckedException("查不到对应菲票的信息");
        }
        addDto.setPlanId(prePlanConfPrint.getPlanId());
        addDto.setModelId(prePlanConfPrint.getModelId());
        addDto.setPlanSizeId(prePlanConfPrint.getPlanSizeId());
        addDto.setJobId(prePlanConfPrint.getJobId());
        addDto.setProcessCode(prePlanConfPrint.getProcessCode());
        addDto.setProcessName(prePlanConfPrint.getProcessName());
        addDto.setPlanConfPrintId(prePlanConfPrint.getId());
        addDto.setReportTime(LocalDateTime.now());
        addDto.setReportUserId(LoginHelper.getUserId());
        addDto.setReportUserName(LoginHelper.getNickname());
        biz.add(addDto);

        // 更新菲票的状态为已完成
        prePlanConfPrint.setFinishFlag(1);
        prePlanConfPrintBiz.updateById(prePlanConfPrint);

        PreJob preJob = preJobBiz.queryById(prePlanConfPrint.getJobId());
        // 获取当前菲票对应的产前任务所有菲票数量总和
        List<PrePlanConfPrint> prePlanConfPrints = prePlanConfPrintBiz.queryList(PrePlanConfPrintQueryDto.builder().jobId(prePlanConfPrint.getJobId()).finishFlag(0).build());
        if (CollUtil.isEmpty(prePlanConfPrints)){
            // 更新产前任务的状态已经完成
            preJob.setStatus(2);
        }else {
            // 更新产前任务的状态为进行中
            preJob.setStatus(1);
        }
    }

    /**
     * 批量创建
     *
     * @param postPrePlanReportRecordVoList post for plan report record 在 list 中
     * @author lifuhao
     * @date 2024/12/12 14:53:40
     */
    @Override
    public void batchCreate(List<PrePlanReportRecordPostVo> postPrePlanReportRecordVoList) {

        if (CollUtil.isEmpty(postPrePlanReportRecordVoList)){
            return;
        }
        List<PrePlanConfPrint> prePlanConfPrints = new ArrayList<>();
        Map<String, List<PrePlanConfPrint>> prePlanConfPrintMap = new HashMap<>();
        List<String> planConfPrintIdList = postPrePlanReportRecordVoList.stream().map(PrePlanReportRecordPostVo::getPlanConfPrintId).distinct().toList();
        if (CollUtil.isNotEmpty(planConfPrintIdList)){
            prePlanConfPrints = prePlanConfPrintBiz.queryList(PrePlanConfPrintQueryDto.builder().idList(planConfPrintIdList).build());
            if (CollUtil.isEmpty(prePlanConfPrints)){
                return;
            }
            prePlanConfPrintMap = prePlanConfPrints.stream().collect(Collectors.groupingBy(PrePlanConfPrint::getId));
        }

        // 处理批量报工数据
        batchAddRecord(postPrePlanReportRecordVoList, prePlanConfPrintMap);

        // 反查报工数据 更新菲票状态
        updatePreConfPrint(planConfPrintIdList, prePlanConfPrints);

        // 更新对应产前任务的状态
        updatePreJob(prePlanConfPrints);


    }

    /**
     * 批量生成报工记录表 (同安)
     * @param prePlanReportRecordModifyDtos 生成报工记录表dto
     * @return
     */
    @Override
    public Boolean taBatchAdd(List<PrePlanReportRecordModifyDto> prePlanReportRecordModifyDtos) {

        // 1.提交参数校验
        parameterValidation(prePlanReportRecordModifyDtos);

        // 2.业务校验逻辑
        List<String> jobIdList = prePlanReportRecordModifyDtos.stream().map(PrePlanReportRecordModifyDto::getJobId).distinct().toList();
        List<String> getModelIdList = prePlanReportRecordModifyDtos.stream().map(PrePlanReportRecordModifyDto::getModelId).distinct().toList();
        List<String> planSizeIdList = prePlanReportRecordModifyDtos.stream().map(PrePlanReportRecordModifyDto::getPlanSizeId).distinct().toList();
        List<String> reportUserIdList = prePlanReportRecordModifyDtos.stream().map(PrePlanReportRecordModifyDto::getReportUserId).distinct().toList();
        if (CollUtil.isEmpty(jobIdList) || CollUtil.isEmpty(getModelIdList) || CollUtil.isEmpty(planSizeIdList) || CollUtil.isEmpty(reportUserIdList)){
            throw new ServiceException("产前任务id/款式id/尺码id/报工人不能为空");
        }

        // 3.查询产前任务尺码数量汇总
        List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().preJobIdList(jobIdList).idList(planSizeIdList).build());
        if (CollUtil.isEmpty(planSizeIdList)){
            throw new ServiceException("尺码信息不存在");
        }
        Integer sizeSumNum = prePlanSizes.stream().map(PrePlanSize::getSumNum).reduce(Integer::sum).orElse(0);

        // 4.查询已经报工的数据
        Integer reportCount;
        List<PrePlanReportRecord> prePlanReportRecords = biz.queryList(PrePlanReportRecordQueryDto.builder().jobIdList(jobIdList).build());
        if (CollUtil.isNotEmpty(prePlanReportRecords)) {
            reportCount = prePlanReportRecords.stream().map(PrePlanReportRecord::getReorptCount).reduce(Integer::sum).orElse(0);
        } else {
            reportCount = 0;
        }
        Integer thisReportCount = prePlanReportRecordModifyDtos.stream().map(PrePlanReportRecordModifyDto::getReorptCount).reduce(Integer::sum).orElse(0);

        // 5.校验报工数量 是否超过尺码总数
        if (sizeSumNum < thisReportCount + reportCount) {
            throw new ServiceException("当前尺码总数:" + sizeSumNum + "已报工数量:" + reportCount + " 当前提交报工数量:" + thisReportCount + "不允许超报！");
        }

        // 6.获取员工名称键值对
        Map<String, String> accountUserMap = getUserNameMap(reportUserIdList);

        // 7.更新产前任务完成状态
        updatePreJobStatus(jobIdList, sizeSumNum, reportCount, thisReportCount);


        // 8.批量生成报工记录表
        List<PrePlanReportRecordAddDto> addPrePlanReportRecordDtoList = new ArrayList<>();
        for (PrePlanReportRecordModifyDto prePlanReportRecordModifyDto : prePlanReportRecordModifyDtos) {
            addPrePlanReportRecordDtoList.add(PrePlanReportRecordAddDto.builder()
                    .tenantId(prePlanReportRecordModifyDto.getTenantId())
                    .modelId(prePlanReportRecordModifyDto.getModelId())
                    .planSizeId(prePlanReportRecordModifyDto.getPlanSizeId())
                    .jobId(prePlanReportRecordModifyDto.getJobId())
                    .reportTime(LocalDateTime.now())
                    .reportUserId(prePlanReportRecordModifyDto.getReportUserId())
                    .reportUserName(accountUserMap.getOrDefault(prePlanReportRecordModifyDto.getReportUserId(), null))
                    .reorptCount(prePlanReportRecordModifyDto.getReorptCount())
                    .memo(prePlanReportRecordModifyDto.getMemo())
                    .build());
        }
        
        if (CollUtil.isNotEmpty(addPrePlanReportRecordDtoList)) {
            biz.batchAdd(addPrePlanReportRecordDtoList);
        }


        //查询产前样尺码数量
        List<PrePlanSize> allPrePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().preJobIdList(jobIdList).build());
        Map<String, Integer> preJobReportSumMap = addPrePlanReportRecordDtoList.stream().collect(Collectors.groupingBy(PrePlanReportRecordAddDto::getJobId, Collectors.summingInt(PrePlanReportRecordAddDto::getReorptCount)));
        Map<String, Integer> preJobAndSizeSumMap = allPrePlanSizes.stream().collect(Collectors.groupingBy(PrePlanSize::getPreJobId, Collectors.summingInt(PrePlanSize::getSumNum)));

        //更新判断报工是否大于尺码总数量
        List<PreJob> updatePreJobList = new ArrayList<>();
        preJobAndSizeSumMap.forEach((jobId, allSizeSumNum) -> {
            if (preJobReportSumMap.containsKey(jobId)) {
                Integer reportSumNum = preJobReportSumMap.get(jobId);
                if (reportSumNum >= sizeSumNum) {
                    //更改产前样状态
                    updatePreJobList.add(PreJob.builder()
                            .id(jobId)
                            .status(PreJobStatus.COMPLETED.getCode())
                            .build());
                }
            }
        });
        if (CollUtil.isNotEmpty(updatePreJobList)){
            preJobBiz.updateBatchById(updatePreJobList);
        }



        return Boolean.TRUE;
    }

    /**
     * 分页查询报工记录表列表 (同安)
     * @param queryPrePlanReportRecordDto
     * @return
     */
    @Override
    public PageInfo<PrePlanReportRecordViewDto> taQueryPage(PrePlanReportRecordQueryDto queryPrePlanReportRecordDto) {

        PageInfo<PrePlanReportRecordViewDto> prePlanReportRecordViewDtoPageInfo = biz.queryPrePlanReportRecordPage(queryPrePlanReportRecordDto
                .setReportUserId(LoginHelper.getUserId()));
        if (prePlanReportRecordViewDtoPageInfo == null){
            return null;
        }

        List<String> jobIdList = prePlanReportRecordViewDtoPageInfo.getList().stream().map(PrePlanReportRecordViewDto::getJobId).distinct().toList();

        List<PreJob> preJobList = preJobBiz.queryList(PreJobQueryDto.builder().idList(jobIdList).build());
        Map<String, PreJob> preJobMap = CollUtil.isEmpty(preJobList) ? new HashMap<>() : preJobList.stream().collect(Collectors.toMap(PreJob::getId, Function.identity()));

        // 数据封装
        prePlanReportRecordViewDtoPageInfo.getList().forEach(prePlanReportRecordViewDto -> {
            if (preJobMap.containsKey(prePlanReportRecordViewDto.getJobId())){
                PreJob preJob = preJobMap.get(prePlanReportRecordViewDto.getJobId());
                prePlanReportRecordViewDto.setModelCode(preJob.getModelCode());
                prePlanReportRecordViewDto.setStyleClassifyName(preJob.getStyleClassifyName());
                prePlanReportRecordViewDto.setBrandName(preJob.getBrandName());
                prePlanReportRecordViewDto.setQuarterDictionaryDetailName(preJob.getQuarterDictionaryDetailName());
                prePlanReportRecordViewDto.setStageDictionaryDetailName(preJob.getStageDictionaryDetailName());
                prePlanReportRecordViewDto.setArticleNo(preJob.getArticleNo());
                prePlanReportRecordViewDto.setColor(preJob.getColor());
            }
            prePlanReportRecordViewDto.setReportCount(prePlanReportRecordViewDto.getReorptCount());
        });
        return prePlanReportRecordViewDtoPageInfo;
    }

    /**
     * 提交参数校验
     * @param prePlanReportRecordModifyDtos
     */
    private static void parameterValidation(List<PrePlanReportRecordModifyDto> prePlanReportRecordModifyDtos) {
        if (CollUtil.isEmpty(prePlanReportRecordModifyDtos)){
            throw new ServiceException("参数有误 请联系管理员");
        }
        for (PrePlanReportRecordModifyDto prePlanReportRecordModifyDto : prePlanReportRecordModifyDtos) {
            if (prePlanReportRecordModifyDto.getReorptCount() == null || prePlanReportRecordModifyDto.getReorptCount() < 1){
                throw new ServiceException("请输入正确的报工数量");
            }
        }
    }

    /**
     * 获取员工名称键值对
     * @param reportUserIdList
     * @return
     */
    private Map<String, String> getUserNameMap(List<String> reportUserIdList) {
        Map<String, String> accountUserMap = new HashMap<>();
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(reportUserIdList).build());
        if (CollUtil.isNotEmpty(accountUserViewDtos)){
            accountUserMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName));
        }
        return accountUserMap;
    }

    /**
     * 更新产前任务完成状态
     * @param jobIdList 产前任务id
     * @param sizeSumNum 尺码总数
     * @param reportCount 当前报工数量
     * @param thisReportCount 已报工数量
     */
    private void updatePreJobStatus(List<String> jobIdList, Integer sizeSumNum, Integer reportCount, Integer thisReportCount) {
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().idList(jobIdList).build());
        if (CollUtil.isNotEmpty(preJobs)){
            preJobs.forEach(preJob -> {
                if (sizeSumNum <= reportCount + thisReportCount){
                    preJob.setStatus(PreJobStatus.COMPLETED.getCode());
                }else if (sizeSumNum > reportCount + thisReportCount){
                    preJob.setStatus(PreJobStatus.IN_PROGRESS.getCode());
                }
            });
            preJobBiz.updateBatchById(preJobs);
        }
    }

    private void batchAddRecord(List<PrePlanReportRecordPostVo> postPrePlanReportRecordVoList, Map<String, List<PrePlanConfPrint>> prePlanConfPrintMap) {
        List<PrePlanReportRecordAddDto> addDtoList = new ArrayList<>();
        for (PrePlanReportRecordPostVo prePlanReportRecordPostVo : postPrePlanReportRecordVoList) {
            if (!prePlanConfPrintMap.containsKey(prePlanReportRecordPostVo.getPlanConfPrintId())){
                continue;
            }
            PrePlanConfPrint prePlanConfPrint = prePlanConfPrintMap.get(prePlanReportRecordPostVo.getPlanConfPrintId()).get(0);
            PrePlanReportRecordAddDto addDto = PrePlanReportRecordMapper.INSTANCE.postVo2Dto(prePlanReportRecordPostVo);
            addDto.setPlanId(prePlanConfPrint.getPlanId());
            addDto.setModelId(prePlanConfPrint.getModelId());
            addDto.setPlanSizeId(prePlanConfPrint.getPlanSizeId());
            addDto.setJobId(prePlanConfPrint.getJobId());
            addDto.setProcessCode(prePlanConfPrint.getProcessCode());
            addDto.setProcessName(prePlanConfPrint.getProcessName());
            addDto.setPlanConfPrintId(prePlanConfPrint.getId());
            addDto.setReportTime(LocalDateTime.now());
            addDto.setReportUserId(LoginHelper.getUserId());
            addDto.setReportUserName(LoginHelper.getNickname());
            addDtoList.add(addDto);
        }

        // 报工数据先入库
        biz.batchAdd(addDtoList);
    }

    private void updatePreConfPrint(List<String> planConfPrintIdList, List<PrePlanConfPrint> prePlanConfPrints) {
        List<PrePlanReportRecord> prePlanReportRecords = biz.queryList(PrePlanReportRecordQueryDto.builder().planConfPrintIdList(planConfPrintIdList).build());
        Map<String, Integer> prePlanReportRecordCountMap = new HashMap<>();
        if (CollUtil.isNotEmpty(prePlanReportRecords)){
          prePlanReportRecordCountMap = prePlanReportRecords.stream().collect(Collectors.groupingBy(PrePlanReportRecord::getPlanConfPrintId, Collectors.summingInt(PrePlanReportRecord::getReorptCount)));
        }
        for (PrePlanConfPrint prePlanConfPrint : prePlanConfPrints) {
            if (prePlanReportRecordCountMap.containsKey(prePlanConfPrint.getId())){
                Integer i = prePlanReportRecordCountMap.get(prePlanConfPrint.getId());
                // 当前菲票报工数据数量等于总数量 则更新菲票状态为已完成
                if (i >= prePlanConfPrint.getQuantity()){
                    prePlanConfPrint.setFinishFlag(1);
                }else {
                    prePlanConfPrint.setFinishFlag(0);
                }
            }
        }
        prePlanConfPrintBiz.updateBatchById(prePlanConfPrints);
    }

    private void updatePreJob(List<PrePlanConfPrint> prePlanConfPrints) {
        Map<String, List<PrePlanConfPrint>> confPrintMap = new HashMap<>();
        List<String> jobIdList = prePlanConfPrints.stream().map(PrePlanConfPrint::getJobId).distinct().toList();
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().idList(jobIdList).build());
        if (CollUtil.isNotEmpty(preJobs)){
            List<PrePlanConfPrint> prePlanConfPrintList = prePlanConfPrintBiz
                    .queryList(PrePlanConfPrintQueryDto.builder().jobIdList(preJobs.stream().map(PreJob::getId).collect(Collectors.toList())).finishFlag(0).build());
            if (CollUtil.isNotEmpty(prePlanConfPrintList)){
                confPrintMap = prePlanConfPrintList.stream().collect(Collectors.groupingBy(PrePlanConfPrint::getJobId));
            }
        }
        for (PreJob preJob : preJobs) {
            if (!confPrintMap.containsKey(preJob.getId())){
                preJob.setStatus(2);
            }else {
                preJob.setStatus(1);
            }
        }
        preJobBiz.updateBatchById(preJobs);
    }
}
