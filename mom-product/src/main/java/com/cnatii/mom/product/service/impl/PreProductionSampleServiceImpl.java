package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.TaskNodeEnum;
import com.cnatii.mom.common.enums.product.TaskStatusEnum;
import com.cnatii.mom.common.enums.product.TaskTypeEnum;
import com.cnatii.mom.common.product.dto.modify.PreProductionSampleModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.query.PreProductionSampleQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.cnatii.mom.common.product.dto.view.PreProductionSampleViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.PreJobBiz;
import com.cnatii.mom.product.biz.PrePlanSizeBiz;
import com.cnatii.mom.product.biz.PreProductionSampleBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.PreJob;
import com.cnatii.mom.product.entity.PrePlanSize;
import com.cnatii.mom.product.entity.PreProductionSample;
import com.cnatii.mom.product.service.PreProductionSampleService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 产前样技术 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Service
@RequiredArgsConstructor
public class PreProductionSampleServiceImpl implements PreProductionSampleService {

    private final PreProductionSampleBiz preProductionSampleBiz;
    private final ModelBiz modelBiz;
    private final PreJobBiz preJobBiz;
    private final PrePlanSizeBiz prePlanSizeBiz;
    @Resource
    private final AccountUserClient accountUserClient;

    /**
     * 分页查询产前样技术列表
     * @param queryPreProductionSampleDto 查询产前样技术dto
     * @return
     */
    @Override
    public PageInfo<PreProductionSampleViewDto> queryPreProductionSamplePage(PreProductionSampleQueryDto queryPreProductionSampleDto) {

        // 1.处理查询条件
        if (buildQueryConditions(queryPreProductionSampleDto)){
            return null;
        }

        PageInfo<PreProductionSampleViewDto> pageInfoList = preProductionSampleBiz.queryPreProductionSamplePage(queryPreProductionSampleDto);
        if (pageInfoList == null) {
            return null;
        }

        // 2.返回数据处理
        buildPageResult(pageInfoList);
        return pageInfoList;
    }

    /**
     * 返回数据处理
     * @param pageInfoList
     */
    private void buildPageResult(PageInfo<PreProductionSampleViewDto> pageInfoList) {
        List<PreProductionSampleViewDto> preProductionSampleViewDtoList = pageInfoList.getList();
        Set<String> userIdList = new HashSet<>();
        preProductionSampleViewDtoList.stream().forEach(preProductionSampleViewDto -> {
            userIdList.addAll(Arrays.stream(preProductionSampleViewDto.getAssigneePeoples().split(",")).toList());
            userIdList.add(preProductionSampleViewDto.getCompletePeople());
        });

        // 1.查询用户信息
        Map<String, String> userMap = new HashMap<>();
        if (CollUtil.isNotEmpty(userIdList)){
            List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList.stream().toList()).build());
            if (CollUtil.isNotEmpty(accountUserViewDtos)) {
                userMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName));
            }
        }

        // 2.查询产前任务
        List<String> preJobIdList = preProductionSampleViewDtoList.stream().map(PreProductionSampleViewDto::getPreJobId).distinct().toList();
        Map<String, List<PreJob>> preJobMap = new HashMap<>();
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().idList(preJobIdList).build());
        if (CollUtil.isNotEmpty(preJobs)) {
            preJobMap = preJobs.stream().collect(Collectors.groupingBy(PreJob::getId));
        }
        // 3.查询产前会任务尺码数据
        Map<String, List<PrePlanSize>> prePlanSizeMap = new HashMap<>();
        List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().preJobIdList(preJobIdList).build());
        if (CollUtil.isNotEmpty(prePlanSizes)) {
            prePlanSizeMap = prePlanSizes.stream().collect(Collectors.groupingBy(PrePlanSize::getPreJobId));
        }

        // 4.数据封装处理
        Map<String, List<PreJob>> finalPreJobMap = preJobMap;
        Map<String, List<PrePlanSize>> finalPrePlanSizeMap = prePlanSizeMap;
        Map<String, String> finalUserMap = userMap;
        preProductionSampleViewDtoList.forEach(dto -> {
            if (finalPreJobMap.containsKey(dto.getPreJobId())) {
                PreJob preJob = finalPreJobMap.get(dto.getPreJobId()).get(0);
                dto.setJobNo(preJob.getJobNo());
                dto.setTaskTypeName(TaskTypeEnum.getNameByCode(preJob.getTaskType()));
                dto.setUrgentOrderStatusName(preJob.getUrgentOrderStatus() ? "急单" : "正常");
                dto.setModelCode(preJob.getModelCode());
                dto.setColor(preJob.getColor());
                dto.setStyleClassifyName(preJob.getStyleClassifyName());
                dto.setBrandName(preJob.getBrandName());
                dto.setQuarterDictionaryDetailName(preJob.getQuarterDictionaryDetailName());
                dto.setStageDictionaryDetailName(preJob.getStageDictionaryDetailName());
                dto.setRequiredDate(preJob.getRequiredDate());
                if (finalPrePlanSizeMap.containsKey(preJob.getId())) {
                    String taskSizeNumbers = finalPrePlanSizeMap.get(preJob.getId())
                            .stream()
                            .map(prePlanSize -> prePlanSize.getMeasure() + "-" + prePlanSize.getSumNum())
                            .collect(Collectors.joining(","));
                    dto.setTaskSizeNumbers(taskSizeNumbers);
                }
            }
            dto.setTaskStatusName(TaskStatusEnum.getNameByCode(dto.getTaskStatus()));
            dto.setTsakNodeName(TaskNodeEnum.getNameByCode(dto.getTsakNode()));
            String assigneePeoplesName = Arrays.stream(dto.getAssigneePeoples().split(","))
                    .map(userId -> finalUserMap.getOrDefault(userId, ""))
                    .collect(Collectors.joining(","));
            dto.setAssigneePeoplesName(assigneePeoplesName);
            dto.setCompletePeopleName(finalUserMap.getOrDefault(dto.getCompletePeople(), ""));
            dto.setBtnsStatus(dto.getTaskStatus());
        });
    }

    /**
     * 处理查询条件
     * @param queryPreProductionSampleDto
     * @return
     */
    private boolean buildQueryConditions(PreProductionSampleQueryDto queryPreProductionSampleDto) {
        if (StrUtil.isNotBlank(queryPreProductionSampleDto.getLikeModelCode()) || StrUtil.isNotBlank(queryPreProductionSampleDto.getStyleClassifyId())
                || StrUtil.isNotBlank(queryPreProductionSampleDto.getBrandId()) || StrUtil.isNotBlank(queryPreProductionSampleDto.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(queryPreProductionSampleDto.getStageDictionaryDetailCode())) {

            ModelQueryDto modelQueryDto = ModelQueryDto.builder().likeModelCode(queryPreProductionSampleDto.getLikeModelCode())
                    .styleClassifyId(queryPreProductionSampleDto.getStyleClassifyId()).brandId(queryPreProductionSampleDto.getBrandId())
                    .quarterDictionaryDetailCode(queryPreProductionSampleDto.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailCode(queryPreProductionSampleDto.getStageDictionaryDetailCode()).build();
            List<Model> models = modelBiz.queryList(modelQueryDto);
            if (CollUtil.isEmpty(models)) {
                return true;
            }
            queryPreProductionSampleDto.setModelIdList(models.stream().map(Model::getId).toList());
        }
        return false;
    }

    /**
     * 批量分配
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean batchAllocation(PreProductionSampleModifyDto modifyDto) {

        // 单个分配
        if (StrUtil.isNotBlank(modifyDto.getId())){
            modifyDto.setIdList(List.of(modifyDto.getId()));
        }

        if (CollUtil.isEmpty(modifyDto.getIdList())){
            throw new ServiceException("请选择要分配的产前样");
        }
        if (CollUtil.isEmpty(modifyDto.getAssigneePeoplesList())){
            throw new ServiceException("请选择要分配的人员信息");
        }

        List<PreProductionSample> preProductionSamples = preProductionSampleBiz.queryList(PreProductionSampleQueryDto.builder().idList(modifyDto.getIdList()).build());

        for (PreProductionSample preProductionSample : preProductionSamples) {
            preProductionSample.setAssigneePeoples(modifyDto.getAssigneePeoplesList().stream().collect(Collectors.joining(",")));
            preProductionSample.setTaskStatus(TaskStatusEnum.ASSIGNED.getCode());
        }

        if (CollUtil.isNotEmpty(preProductionSamples)){
            preProductionSampleBiz.updateBatchById(preProductionSamples);
        }

        return Boolean.TRUE;
    }

    /**
     * 批量完成
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean batchCompletion(PreProductionSampleModifyDto modifyDto) {
        // 单个完成
        if (StrUtil.isNotBlank(modifyDto.getId())){
            modifyDto.setIdList(List.of(modifyDto.getId()));
        }

        if (CollUtil.isEmpty(modifyDto.getIdList())){
            throw new ServiceException("请选择要完成的产前样");
        }
        List<PreProductionSample> preProductionSamples = preProductionSampleBiz.queryList(PreProductionSampleQueryDto.builder().idList(modifyDto.getIdList()).build());
        preProductionSamples.forEach(f -> {
            f.setCompletePeople(LoginHelper.getUserId());
            f.setCompleteTime(LocalDateTime.now());
            f.setTaskStatus(TaskStatusEnum.COMPLETED.getCode());
        });

        if (CollUtil.isNotEmpty(preProductionSamples)){
            preProductionSampleBiz.updateBatchById(preProductionSamples);
        }

        return Boolean.TRUE;
    }
}
