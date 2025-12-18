package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.product.dto.add.PreJobAddDto;
import com.cnatii.mom.common.product.dto.add.PrePlanConfPrintAddDto;
import com.cnatii.mom.common.product.dto.add.PrePlanInspectAddDto;
import com.cnatii.mom.common.product.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanInspectModifyDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.query.PrePlanInspectQueryDto;
import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.cnatii.mom.common.product.dto.view.PrePlanInspectViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.PrePlanInspectService;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 封样品检 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Service
@RequiredArgsConstructor
public class PrePlanInspectServiceImpl implements PrePlanInspectService {

    private final PrePlanInspectBiz biz;
    private final WorkFileBiz workFileBiz;
    private final PreJobBiz preJobBiz;
    private final PrePlanSizeBiz prePlanSizeBiz;
    private final PrePlanConfPrintBiz prePlanConfPrintBiz;
    private final AccountUserClient accountUserClient;


    /**
     * 内部或外部检查
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/17 19:19:45
     */
    @Override
    public Boolean internalOrExternalInspec(PrePlanInspectModifyDto modifyDto) {

        // 附件处理
        if (CollUtil.isNotEmpty(modifyDto.getInternalInspecFileUrl())){
            fileAdd(modifyDto,WorkFileNode.PRE_PLAN_INSPECT_INTERNAL.getCode());
        }
        if (CollUtil.isNotEmpty(modifyDto.getExternalInspecFileUrl())){
            fileAdd(modifyDto,WorkFileNode.PRE_PLAN_INSPECT_EXTERNAL.getCode());
        }

        Map<String, AccountUserViewDto> accountUserViewDtoMap = new HashMap<>();
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().build());
        if (CollUtil.isNotEmpty(accountUserViewDtos)){
            accountUserViewDtoMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
        }

        if (accountUserViewDtoMap.containsKey(modifyDto.getInternalInspecPerson())){
            modifyDto.setInternalInspecPersonName(accountUserViewDtoMap.get(modifyDto.getInternalInspecPerson()).getName());
        }
        if (accountUserViewDtoMap.containsKey(modifyDto.getExternalInspecPerson())){
            modifyDto.setExternalInspecPersonName(accountUserViewDtoMap.get(modifyDto.getExternalInspecPerson()).getName());
        }
        biz.update(modifyDto);

        // 内检和外检验都合格 当最终检测为合格时，创建“产前样”的产前任务
        PrePlanInspect prePlanInspect = biz.queryById(modifyDto.getId());
        if(PrePlanInspectType.QUALIFIED.getCode().equals(prePlanInspect.getInternalInspecResult())
                && PrePlanInspectType.QUALIFIED.getCode().equals(prePlanInspect.getExternalInspecResult())){
            String preJobId = IdUtil.getSnowflakeNextIdStr();
            PreJobAddDto pj = new PreJobAddDto();
            BeanUtils.copyProperties(prePlanInspect,pj);
            pj.setId(preJobId);
            pj.setJobNo("PX"+String.format("%06d", preJobBiz.queryList(PreJobQueryDto.builder().build()).size()+1));
            pj.setProcessCode(PreJobType.PREPLAN_PRODUCTION_SAMPLE.getCode());
            pj.setProcessName(PreJobType.PREPLAN_PRODUCTION_SAMPLE.getName());
            pj.setStatus(PreJobStatus.TO_BEGIN.getCode());
            preJobBiz.add(pj);

            // 获取产前计划的尺码信息
            List<PrePlanConfPrintAddDto> prePlanConfPrintAddDtos = new ArrayList<>();
            List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().planId(prePlanInspect.getPlanId()).build());
            for (PrePlanSize prePlanSize : prePlanSizes) {
                // 生成菲票信息
                if (prePlanSize.getPreProductSampleNum() != null && prePlanSize.getPreProductSampleNum() > 0){
                    PrePlanConfPrintAddDto pcp = new PrePlanConfPrintAddDto();
                    pcp.setTenantId(TenantEnum.CHANGTING.getCode());
                    pcp.setPlanId(prePlanSize.getPlanId());
                    pcp.setModelId(prePlanSize.getModelId());
                    pcp.setPlanSizeId(prePlanSize.getId());
                    pcp.setJobId(preJobId);
                    pcp.setProcessCode(PreJobType.PREPLAN_PRODUCTION_SAMPLE.getCode());
                    pcp.setProcessName(PreJobType.PREPLAN_PRODUCTION_SAMPLE.getName());
                    pcp.setPrintNum(0);
                    pcp.setQuantity(prePlanSize.getPreProductSampleNum());
                    prePlanConfPrintAddDtos.add(pcp);
                }
            }

            if (CollUtil.isNotEmpty(prePlanConfPrintAddDtos)){
                prePlanConfPrintBiz.batchAdd(prePlanConfPrintAddDtos);
            }
        }
        return Boolean.TRUE;
    }

    /**
     * 文件添加
     *
     * @param modifyDto 修改数据
     * @param fileNode  文件节点
     * @author lifuhao
     * @date 2024/10/18 13:04:36
     */
    private void fileAdd(PrePlanInspectModifyDto modifyDto,String fileNode) {
        String fielUrl = "";
        if (WorkFileNode.PRE_PLAN_INSPECT_INTERNAL.getCode().equals(fileNode)){
            fielUrl = modifyDto.getInternalInspecFileUrl().get(0);
        }else {
            fielUrl = modifyDto.getExternalInspecFileUrl().get(0);
        }
        List<WorkFile> workFiles =  workFileBiz.queryList(WorkFileQueryDto.builder().linkId(modifyDto.getId()).fileNode(fileNode).build());
        if (CollUtil.isEmpty(workFiles)){
            WorkFileAddDto w = new WorkFileAddDto();
            w.setTenantId(TenantEnum.CHANGTING.getCode());
            w.setLinkId(modifyDto.getId());
            w.setFileNode(fileNode);
            if (fielUrl.endsWith(".jpg")||fielUrl.endsWith(".png")){
                w.setFileType(WorkFileType.IMAGE.getCode());
            }else {
                w.setFileType(WorkFileType.FILE.getCode());
            }
            w.setUrl(fielUrl);
            workFileBiz.add(w);
        }else {
            workFiles.get(0).setUrl(fielUrl);
            workFileBiz.updateById(workFiles.get(0));
        }
    }

    /**
     * 查询预计划检查页面
     *
     * @param queryPrePlanInspectDto 查询预计划检查数据
     * @return {@link PageInfo }<{@link PrePlanInspectViewDto }>
     * @author lifuhao
     * @date 2024/10/18 09:11:43
     */
    @Override
    public PageInfo<PrePlanInspectViewDto> queryPrePlanInspectPage(PrePlanInspectQueryDto queryPrePlanInspectDto) {
        PageInfo<PrePlanInspectViewDto> prePlanInspectViewDtoPageInfo = biz.queryPrePlanInspectPage(queryPrePlanInspectDto);
        if (prePlanInspectViewDtoPageInfo != null){
            Map<String, List<WorkFile>> workFileMap = new HashMap<>();
            List<String> prePlanIds = prePlanInspectViewDtoPageInfo.getList().stream().map(PrePlanInspectViewDto::getId).distinct().toList();
            List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(prePlanIds).build());
            if (CollUtil.isNotEmpty(workFiles)){
                 workFileMap = workFiles.stream().collect(Collectors.groupingBy(w -> w.getLinkId() + "-" + w.getFileNode()));
            }

            for (PrePlanInspectViewDto prePlanInspectViewDto : prePlanInspectViewDtoPageInfo.getList()) {
                prePlanInspectViewDto.setInternalInspecResultName(PrePlanInspectType.getNameByCode(prePlanInspectViewDto.getInternalInspecResult()));
                prePlanInspectViewDto.setExternalInspecResultName(PrePlanInspectType.getNameByCode(prePlanInspectViewDto.getExternalInspecResult()));
                if (workFileMap.containsKey(prePlanInspectViewDto.getId() + "-" + WorkFileNode.PRE_PLAN_INSPECT_INTERNAL.getCode())){
                    String url = workFileMap.get(prePlanInspectViewDto.getId() + "-" + WorkFileNode.PRE_PLAN_INSPECT_INTERNAL.getCode()).get(0).getUrl();
                    prePlanInspectViewDto.setInternalInspecFileUrl(Arrays.asList(url));
                }
                if (workFileMap.containsKey(prePlanInspectViewDto.getId() + "-" + WorkFileNode.PRE_PLAN_INSPECT_EXTERNAL.getCode())){
                    String url = workFileMap.get(prePlanInspectViewDto.getId() + "-" + WorkFileNode.PRE_PLAN_INSPECT_EXTERNAL.getCode()).get(0).getUrl();
                    prePlanInspectViewDto.setExternalInspecFileUrl(Arrays.asList(url));
                }
            }
        }
        return prePlanInspectViewDtoPageInfo;
    }

    /**
     * 批量生成产前品检 (同安)
     * @param addDto
     * @return
     */
    @Override
    public Boolean taBatchAdd(PrePlanInspectAddDto addDto) {

        if (CollUtil.isEmpty(addDto.getPreJobIdList())){
            throw new ServiceException("请选择要新增的数据");
        }
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().idList(addDto.getPreJobIdList()).build());
        if (CollUtil.isEmpty(preJobs)){
            throw new ServiceException("产前任务不存在");
        }

        List<PrePlanInspectAddDto> addPrePlanInspectDtoList = new ArrayList<>();
        for (PreJob preJob : preJobs) {
            PrePlanInspectAddDto inspectAddDto = new PrePlanInspectAddDto();
            BeanUtils.copyProperties(preJob,inspectAddDto);
            inspectAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            inspectAddDto.setPreJobId(preJob.getId());
            inspectAddDto.setInternalInspecResult(PrePlanInspectType.TO_BE_CHECKED.getCode());
            inspectAddDto.setUpdateTime(LocalDateTime.now());
            inspectAddDto.setCreator(null);
            inspectAddDto.setCreateName(null);
            inspectAddDto.setUpdater(null);
            inspectAddDto.setUpdateName(null);
            addPrePlanInspectDtoList.add(inspectAddDto);
        }

        if (CollUtil.isNotEmpty(addPrePlanInspectDtoList)){
            biz.batchAdd(addPrePlanInspectDtoList);
        }
        return Boolean.TRUE;
    }

    /**
     * 分页查询产前品检列表 (同安)
     * @param queryPrePlanInspectDto
     * @return
     */
    @Override
    public PageInfo<PrePlanInspectViewDto> taQueryPage(PrePlanInspectQueryDto queryPrePlanInspectDto) {

        PageInfo<PrePlanInspectViewDto> prePlanInspectViewDtoPageInfo = biz.queryPrePlanInspectPage(queryPrePlanInspectDto);
        if (prePlanInspectViewDtoPageInfo == null){
            return null;
        }

        List<PrePlanInspectViewDto> prePlanInspectViewDtoList = prePlanInspectViewDtoPageInfo.getList();
        Map<String, PreJob> preJobMap = new HashMap<>();
        List<String> preJobIdList = prePlanInspectViewDtoList.stream().map(PrePlanInspectViewDto::getPreJobId).distinct().toList();
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().idList(preJobIdList).build());
        if (CollUtil.isNotEmpty(preJobs)) {
            preJobMap = preJobs.stream().collect(Collectors.toMap(PreJob::getId, Function.identity()));
        }

        Map<String, List<PrePlanSize>> prePlanSizeMap = new HashMap<>();
        List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().preJobIdList(preJobIdList).build());
        if (CollUtil.isNotEmpty(prePlanSizes)) {
            prePlanSizeMap = prePlanSizes.stream().collect(Collectors.groupingBy(PrePlanSize::getPreJobId));
        }

        Map<String, List<WorkFile>> workFileMap = new HashMap<>();
        List<String> prePlanIds = prePlanInspectViewDtoList.stream().map(PrePlanInspectViewDto::getId).distinct().toList();
        List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(prePlanIds).build());
        if (CollUtil.isNotEmpty(workFiles)){
            workFileMap = workFiles.stream().collect(Collectors.groupingBy(w -> w.getLinkId() + "-" + w.getFileNode()));
        }

        for (PrePlanInspectViewDto prePlanInspectViewDto : prePlanInspectViewDtoList) {
            if (preJobMap.containsKey(prePlanInspectViewDto.getPreJobId())){
                PreJob preJob = preJobMap.get(prePlanInspectViewDto.getPreJobId());
                prePlanInspectViewDto.setJobNo(preJob.getJobNo());
                prePlanInspectViewDto.setTaskTypeName(TaskTypeEnum.getNameByCode(preJob.getTaskType()));
                prePlanInspectViewDto.setArticleNo(preJob.getArticleNo());
                prePlanInspectViewDto.setColor(preJob.getColor());
                prePlanInspectViewDto.setStageDictionaryDetailName(preJob.getStageDictionaryDetailName());
            }

            if (prePlanSizeMap.containsKey(prePlanInspectViewDto.getPreJobId())){
                String taskSizeNumbers = prePlanSizeMap.get(prePlanInspectViewDto.getPreJobId())
                        .stream()
                        .map(prePlanSize -> prePlanSize.getMeasure() + "-" + prePlanSize.getSumNum())
                        .collect(Collectors.joining(","));
                prePlanInspectViewDto.setTaskSizeNumbers(taskSizeNumbers);
            }

            prePlanInspectViewDto.setInternalInspecResultName(PrePlanInspectType.getNameByCode(prePlanInspectViewDto.getInternalInspecResult()));
            if (workFileMap.containsKey(prePlanInspectViewDto.getId() + "-" + WorkFileNode.PRE_PLAN_INSPECT_INTERNAL.getCode())){
                String url = workFileMap.get(prePlanInspectViewDto.getId() + "-" + WorkFileNode.PRE_PLAN_INSPECT_INTERNAL.getCode()).get(0).getUrl();
                prePlanInspectViewDto.setInternalInspecFileUrl(Arrays.asList(url));
            }
        }

        return prePlanInspectViewDtoPageInfo;
    }

    /**
     *  检验接口 (同安)  字段复用内检字段
     * @param modifyDto 检验请求数据
     * @return
     */
    @Override
    public Boolean taInternalOrExternalInspec(PrePlanInspectModifyDto modifyDto) {
        // 附件处理
        if (CollUtil.isNotEmpty(modifyDto.getInternalInspecFileUrl())){
            fileAdd(modifyDto,WorkFileNode.PRE_PLAN_INSPECT_INTERNAL.getCode());
        }
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().id(modifyDto.getInternalInspecPerson()).build());
        if (CollUtil.isNotEmpty(accountUserViewDtos)){
            modifyDto.setInternalInspecPersonName(accountUserViewDtos.get(0).getName());
        }
        if (modifyDto.getTaInternalInspecDate() != null){
            modifyDto.setInternalInspecDate(modifyDto.getTaInternalInspecDate().atStartOfDay());
        }
        biz.update(modifyDto);
        return Boolean.TRUE;
    }
}
