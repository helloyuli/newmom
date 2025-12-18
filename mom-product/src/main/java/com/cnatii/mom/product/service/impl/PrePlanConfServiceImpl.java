package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.PreJobAddDto;
import com.cnatii.mom.common.product.dto.add.PrePlanConfPrintAddDto;
import com.cnatii.mom.common.product.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.PrePlanConfViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.PrePlan;
import com.cnatii.mom.product.entity.PrePlanConf;
import com.cnatii.mom.product.entity.PrePlanSize;
import com.cnatii.mom.product.entity.WorkFile;
import com.cnatii.mom.product.mapper.PrePlanConfMapper;
import com.cnatii.mom.product.service.PrePlanConfService;
import com.cnatii.mom.product.vo.output.PrePlanConfGetVo;
import com.cnatii.mom.product.vo.query.PrePlanConfQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 产前计划-计划配置 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Service
public class PrePlanConfServiceImpl implements PrePlanConfService {

    @Resource
    private WorkFileBiz workFileBiz;
    @Resource
    private PrePlanConfBiz biz;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private PrePlanBiz prePlanBiz;
    @Resource
    private PrePlanConfPrintBiz prePlanConfPrintBiz;
    @Resource
    private PrePlanSizeBiz prePlanSizeBiz;
    @Resource
    private PreJobBiz preJobBiz;
    @Resource
    private PrePlanConfBiz prePlanConfBiz;
    @Resource
    private CommonLogic commonLogic;
    @Resource
    private AccountUserRoleClient accountUserRoleClient;
    @Resource
    private MessageClient messageClient;


    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/16 11:10:38
     */
    @Override
    public Boolean update(PrePlanConfModifyDto modifyDto) {

        // 保存附件信息
        if (CollUtil.isNotEmpty(modifyDto.getFileUrl())) {
            String fileUrl = modifyDto.getFileUrl().get(0);
            List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkId(modifyDto.getId()).build());
            if (CollUtil.isEmpty(workFiles)) {
                WorkFileAddDto w = new WorkFileAddDto();
                w.setTenantId(TenantEnum.CHANGTING.getCode());
                w.setLinkId(modifyDto.getId());
                w.setFileNode(WorkFileNode.PRE_PLAN_CONF_ATTACHMENT.getCode());
                if (fileUrl.endsWith(".jpg") || fileUrl.endsWith(".png")) {
                    w.setFileType(WorkFileType.IMAGE.getCode());
                } else {
                    w.setFileType(WorkFileType.FILE.getCode());
                }
                w.setUrl(fileUrl);
                workFileBiz.add(w);
            } else {
                workFiles.get(0).setUrl(fileUrl);
                workFileBiz.updateById(workFiles.get(0));
            }
        }

        // 查询用户信息
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().build());
        Map<String, AccountUserViewDto> accountUserViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(accountUserViewDtos)) {
            accountUserViewDtoMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
        }

        if (accountUserViewDtoMap.containsKey(modifyDto.getResponsiblePerson())) {
            modifyDto.setResponsiblePersonName(accountUserViewDtoMap.get(modifyDto.getResponsiblePerson()).getName());
        }
        if (accountUserViewDtoMap.containsKey(modifyDto.getConfirmPerson())) {
            modifyDto.setConfirmPersonName(accountUserViewDtoMap.get(modifyDto.getConfirmPerson()).getName());
        }
        // 确认
        prePlanConfConfirm(modifyDto);

        biz.update(modifyDto);
        return Boolean.TRUE;
    }

    /**
     * 流程确认
     *
     * @param modifyDto 修改数据
     * @author lifuhao
     * @date 2024/10/18 14:11:25
     */
    private void prePlanConfConfirm(PrePlanConfModifyDto modifyDto) {
        // 如果包含确认人 说明pc再操作确认功能, 这个时候同时更新当前计划任务表至一下流程
        if (StrUtil.isNotBlank(modifyDto.getConfirmPerson())) {

            // 2.更新当前流程状态
            modifyDto.setStatus(PrePlanConfigStatus.FINISHED.getByteCode());
            biz.update(modifyDto);

            // 如果操作是培训 生成培训样的产前任务
            createProgress(modifyDto);
        }
    }

    /**
     * 生成培训样的产前任务
     *
     * @param modifyDto 生成培训样的产前任务
     * @author lifuhao
     * @date 2024/11/21 19:50:16
     */
    private void createProgress(PrePlanConfModifyDto modifyDto) {
        if ("培训进度".equals(modifyDto.getProcessName())) {
            PrePlan prePlan = prePlanBiz.queryById(modifyDto.getPlanId());
            String preJobId = IdUtil.getSnowflakeNextIdStr();
            PreJobAddDto pj = new PreJobAddDto();
            BeanUtils.copyProperties(prePlan, pj);
            pj.setId(preJobId);
            pj.setJobNo("PX" + String.format("%06d", preJobBiz.queryList(PreJobQueryDto.builder().build()).size() + 1));
            pj.setProcessCode(PreJobType.PREPLAN_TRAINING_SAMPLES.getCode());
            pj.setProcessName(PreJobType.PREPLAN_TRAINING_SAMPLES.getCode());
            pj.setStatus(PreJobStatus.TO_BEGIN.getCode());
            preJobBiz.add(pj);

            // 获取产前计划的尺码信息
            List<PrePlanConfPrintAddDto> prePlanConfPrintAddDtos = new ArrayList<>();
            List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().planId(prePlan.getId()).build());
            for (PrePlanSize prePlanSize : prePlanSizes) {
                // 生成菲票信息
                if (prePlanSize.getPreProductSampleNum() != null && prePlanSize.getPreProductSampleNum() > 0) {
                    PrePlanConfPrintAddDto pcp = new PrePlanConfPrintAddDto();
                    pcp.setTenantId(TenantEnum.CHANGTING.getCode());
                    pcp.setPlanId(prePlanSize.getPlanId());
                    pcp.setModelId(prePlanSize.getModelId());
                    pcp.setPlanSizeId(prePlanSize.getId());
                    pcp.setJobId(preJobId);
                    pcp.setProcessCode(PreJobType.PREPLAN_TRAINING_SAMPLES.getCode());
                    pcp.setProcessName(PreJobType.PREPLAN_TRAINING_SAMPLES.getName());
                    pcp.setPrintNum(0);
                    pcp.setQuantity(prePlanSize.getPreProductSampleNum());
                    prePlanConfPrintAddDtos.add(pcp);
                }
            }

            if (CollUtil.isNotEmpty(prePlanConfPrintAddDtos)) {
                prePlanConfPrintBiz.batchAdd(prePlanConfPrintAddDtos);
            }
        }
    }

    private PrePlanConf getNextPrePlanConf(PrePlanConfModifyDto modifyDto, String processCode) {
        String nextCode = PrePlanConfType.getNextCode(processCode);
        if (nextCode == null) {
            return null;
        }
        List<PrePlanConf> prePlanConfs = biz.queryList(PrePlanConfQueryDto.builder()
                .planId(modifyDto.getPlanId())
                .processCode(nextCode).activeFlag(true)
                .status((byte) 0).build());
        if (CollUtil.isEmpty(prePlanConfs)) {
            getNextPrePlanConf(modifyDto, nextCode);
        }
        return prePlanConfs.get(0);
    }

    /**
     * 查询列表
     *
     * @param queryPrePlanConfDto 查询预计划conf-dto
     * @return {@link List }<{@link PrePlanConfViewDto }>
     * @author lifuhao
     * @date 2024/10/16 13:44:37
     */
    @Override
    public List<PrePlanConfViewDto> queryList(PrePlanConfQueryDto queryPrePlanConfDto) {

        List<PrePlanConf> prePlanConfs = biz.queryList(queryPrePlanConfDto);
        if (CollUtil.isEmpty(prePlanConfs)) {
            return null;
        }
        List<PrePlanConfViewDto> prePlanConfViewDtos = PrePlanConfMapper.INSTANCE.entityList2ViewDtoList(prePlanConfs);
        List<String> prePlanConfIds = prePlanConfViewDtos.stream().map(PrePlanConfViewDto::getId).distinct().collect(Collectors.toList());

        // 获取附件键值对
        Map<String, List<WorkFile>> workFileMap = new HashMap<>();
        if (CollUtil.isNotEmpty(prePlanConfIds)) {
            List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(prePlanConfIds).build());
            if (CollUtil.isNotEmpty(workFiles)) {
                workFileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
            }
        }

        // 填充返回信息
        for (PrePlanConfViewDto prePlanConfViewDto : prePlanConfViewDtos) {
            if (workFileMap.containsKey(prePlanConfViewDto.getId())) {
                prePlanConfViewDto.setFileUrl(Arrays.asList(workFileMap.get(prePlanConfViewDto.getId()).get(0).getUrl()));
            }
            prePlanConfViewDto.setStatusName(prePlanConfViewDto.getStatus() == 0 ? "未完成" : "已完成");
            prePlanConfViewDto.setBtnsStatus(prePlanConfViewDto.getStatus() == 0 ? 0 : 1);
        }

        return prePlanConfViewDtos;
    }

    /**
     * 移动端 -我的代办 产前任务
     *
     * @param queryPrePlanConfVo 查询计划conf-vo
     * @return {@link RestResult }<{@link List }<{@link PrePlanConfGetVo }>>
     * @author lifuhao
     * @date 2024/10/18 09:48:55
     */
    @Override
    public PageInfo<PrePlanConfViewDto> myPrePlanConfTask(PrePlanConfQueryVo queryPrePlanConfVo) {

        // 当前登录人
        String userId = LoginHelper.getUserId();

        List<String> processCodeList = Arrays.stream(queryPrePlanConfVo.getProcessCode().split(",")).toList();

        // 获取当前节点的数据
//        PageInfo<PrePlanConfJobViewDto> prePlanConfs = prePlanConfJobBiz.queryPrePlanConfJobPage(PrePlanConfJobQueryDto.builder()
//                .processCodeList(processCodeList)
//                .responsiblePerson(userId).build());

        PageInfo<PrePlanConfViewDto> prePlanConfs = prePlanConfBiz.queryPrePlanConfPage(PrePlanConfQueryDto.builder()
                .responsiblePerson(userId).activeFlag(true)
                .status((byte) 0).processCodeList(processCodeList).build());
        if (prePlanConfs == null) {
            return null;
        }


        List<String> prePlanIdList = prePlanConfs.getList().stream().map(PrePlanConfViewDto::getPlanId).distinct().toList();

        // 获取对应计划配置的附件信息
        Map<String, List<WorkFile>> workFileMap = new HashMap<>();
        // 产前计划 计划配置键值对
//        Map<String, List<PrePlanConf>> prePlanConfMap = new HashMap<>();
//        List<PrePlanConf> planConfs = biz.queryList(PrePlanConfQueryDto.builder().planIdList(prePlanIdList).build());
//        if (CollUtil.isEmpty(planConfs)){
//            prePlanConfMap = planConfs.stream().collect(Collectors.groupingBy(p -> p.getProcessCode()+"-"+p.getPlanId()));
        List<String> plamConfIdList = prePlanConfs.getList().stream().map(PrePlanConfViewDto::getId).distinct().toList();
        List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(plamConfIdList).build());
        if (CollUtil.isNotEmpty(workFiles)) {
            workFileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
        }
//        }

        // 产前计划键值对
        List<PrePlan> prePlans = prePlanBiz.queryList(PrePlanQueryDto.builder().idList(prePlanIdList).build());
        Map<String, PrePlan> prePlanMap = new HashMap<>();
        if (CollUtil.isNotEmpty(prePlans)) {
            prePlanMap = prePlans.stream().collect(Collectors.toMap(PrePlan::getId, Function.identity()));
        }

        // 填充返回信息
        for (PrePlanConfViewDto p : prePlanConfs.getList()) {
            if (prePlanMap.containsKey(p.getPlanId())) {
                PrePlan prePlan = prePlanMap.get(p.getPlanId());
                p.setBrandName(prePlan.getBrandName());
                p.setQuarterDictionaryDetailName(prePlan.getQuarterDictionaryDetailName());
                p.setStyleClassifyName(prePlan.getStyleClassifyName());
                p.setModelCode(prePlan.getModelCode());
                p.setPlanNo(prePlan.getPlanNo());
            }
            // 附件信息封装
//            if (prePlanConfMap.containsKey(p.getProcessCode()+"-"+p.getPlanId())){
//                List<PrePlanConf> prePlanConfList = prePlanConfMap.get(p.getProcessCode()+"-"+p.getPlanId());
//                PrePlanConf prePlanConf = prePlanConfList.get(0);
//                p.setPlanFinishDate(prePlanConf.getPlanFinishDate());
            if (workFileMap.containsKey(p.getId())) {
                List<WorkFile> workFileList = workFileMap.get(p.getId());
                if (StrUtil.isNotBlank(workFileList.get(0).getUrl())) {
                    p.setImgUrlList(Arrays.asList(workFiles.get(0).getUrl()));
                } else {
                    p.setImgUrlList(new ArrayList<>());
                }
            } else {
                p.setImgUrlList(new ArrayList<>());
            }
//            }
        }
        return prePlanConfs;
    }

    /**
     * 移动端 我的代办 产前任务title
     *
     * @param prePlanConfQueryVo 在中查询计划配置文件
     * @return {@link RestResult }<{@link Object }>
     * @author lifuhao
     * @date 2024/10/18 10:26:10
     */
    @Override
    public RestResult<Object> myPrePlanConfTaskCount(PrePlanConfQueryVo prePlanConfQueryVo) {
        // 查当前登录人id要代办的产前任务
//        List<PrePlanConfJob> prePlanConfJobs = prePlanConfJobBiz.queryList(PrePlanConfJobQueryDto.builder().responsiblePerson(LoginHelper.getUserId()).build());

        // 查询当前登录人未完成的流程节点
        List<PrePlanConf> prePlanConfs = prePlanConfBiz.queryList(PrePlanConfQueryDto.builder()
                .responsiblePerson(LoginHelper.getUserId())
                .status((byte) 0).activeFlag(true).build());

        //没有配置流程配置,说明可以直接返回0数据
        if (CollUtil.isEmpty(prePlanConfs)) {
            //节点任务数量统计
            List<ObjectNode> totalList = new ArrayList<>(3);
            ObjectNode totalNode = JsonUtils.createJson();
            totalNode.put("title", "全部");
            totalList.add(totalNode);
            //全部总数
            totalNode.put("number", String.valueOf(0));
            totalNode.put("processCode", "");
            return RestResult.success(totalList);
        }

        //全部数量汇总统计
        List<ObjectNode> totalList = new ArrayList<>(3);
        ObjectNode totalNode = JsonUtils.createJson();
        totalNode.put("title", "全部");
        totalNode.put("number", String.valueOf(prePlanConfs.size()));
        totalNode.put("processCode", prePlanConfs.stream().map(PrePlanConf::getProcessCode).distinct().collect(Collectors.joining(",")));
        totalList.add(totalNode);

        // 各节点数据处理
        // 根据节点类型分组
        Map<String, List<PrePlanConf>> prePlanConfJobMap = prePlanConfs.stream().collect(Collectors.groupingBy(PrePlanConf::getProcessCode));
        prePlanConfJobMap.forEach((k, v) -> {
            ObjectNode node = JsonUtils.createJson();
            node.put("title", PrePlanConfType.getNameByCode(k));
            node.put("number", String.valueOf(v.size()));
            node.put("processCode", k);
            totalList.add(node);
        });

        // 返回
        return RestResult.success(totalList);

    }

    /**
     * 我的代办 产前计划流程 确认
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/18 14:06:24
     */
    @Override
    public Boolean myPrePlanConfConfirm(PrePlanConfModifyDto modifyDto) {
        if (StrUtil.isBlank(modifyDto.getPlanId()) || StrUtil.isBlank(modifyDto.getProcessCode())) {
            return Boolean.FALSE;
        }
        List<PrePlanConf> prePlanConfs = biz.queryList(PrePlanConfQueryDto.builder()
                .planId(modifyDto.getPlanId())
                .processCode(modifyDto.getProcessCode()).build());
        if (CollUtil.isNotEmpty(prePlanConfs)) {
            modifyDto = PrePlanConfMapper.INSTANCE.entity2Dto(prePlanConfs.get(0));
        }

        // 查询用户信息
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().build());
        Map<String, AccountUserViewDto> accountUserViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(accountUserViewDtos)) {
            accountUserViewDtoMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
        }
        modifyDto.setConfirmPerson(LoginHelper.getUserId());
        if (accountUserViewDtoMap.containsKey(modifyDto.getResponsiblePerson())) {
            modifyDto.setConfirmPersonName(accountUserViewDtoMap.get(modifyDto.getResponsiblePerson()).getName());
        }
        prePlanConfConfirm(modifyDto);
        biz.update(modifyDto);
        //获取对应款的款式对象
        PrePlan prePlan = prePlanBiz.queryById(modifyDto.getPlanId());
        //如果是内检节点，系统自动推送
        if (DefaultProcessConfig.INTERNAL_CHECK.getName().equals(modifyDto.getProcessName())) {
            //获取公共消息接收人
            List<String> roleNameList = Collections.singletonList(RoleEnum.GYS.getName());
            List<AccountUserViewDto> commonUserNoticeList = accountUserRoleClient.queryUserList(AccountUserRoleQueryDto.builder()
                    .roleNameList(roleNameList).build());
            //拼装消息主体，发送消息
            MessageAddDto tmpAdd = new MessageAddDto();
            tmpAdd.setMsgType(MsgType.NOTICE.getCode());
            tmpAdd.setTopic(prePlan.getModelCode() + "款内检完成");
            tmpAdd.setContent(prePlan.getModelCode() + "款封样内检已完成，请发起产前会，并导入裁片信息");
            tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
            if (CollUtil.isNotEmpty(commonUserNoticeList)) {
                List<String> tmpNoticUserIdList = new ArrayList<>(commonUserNoticeList.stream().map(AccountUserViewDto::getId).distinct().toList());
                tmpAdd.setRecipientList(tmpNoticUserIdList);
            }
            tmpAdd.setJobNotice(Boolean.FALSE);
            messageClient.addMessage(tmpAdd);
        }


        List<PrePlanConf> confList = prePlanConfBiz.queryList(PrePlanConfQueryDto.builder()
                .activeFlag(Boolean.TRUE).planId(modifyDto.getPlanId())
                .sort(modifyDto.getSort()).build());
        if (CollUtil.isNotEmpty(confList)) {
            List<PrePlanConf> notFinishConfJob = confList.stream().filter(i -> !Objects.equals(PrePlanConfigStatus.FINISHED.getByteCode(), i.getStatus())).toList();
            if (CollUtil.isEmpty(notFinishConfJob)) {
                commonLogic.judgeNextNode(modifyDto.getPlanId(), modifyDto.getModelId());
            }
        }
        return Boolean.TRUE;
    }
}
