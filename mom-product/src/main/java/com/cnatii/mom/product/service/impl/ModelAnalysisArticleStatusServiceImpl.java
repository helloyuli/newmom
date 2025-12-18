package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.AuditProcessConfigClient;
import com.cnatii.mom.common.data.client.AuditProcessConfigConfirmClient;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.data.AuditModel;
import com.cnatii.mom.common.enums.data.AuditProcessConfigEnum;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleAuditHisAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleStatusAddDto;
import com.cnatii.mom.common.product.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleStatusModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.ModelAnalysisArticleStatusService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 工价创建货号状态表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@Service
public class ModelAnalysisArticleStatusServiceImpl implements ModelAnalysisArticleStatusService {

    @Resource
    private ModelAnalysisBiz modelAnalysisBiz;

    @Resource
    private ModelAnalysisArticleStatusBiz modelAnalysisArticleStatusBiz;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private WorkFileBiz workFileBiz;

    @Resource
    private HangerLineClient hangerLineClient;

    @Resource
    private ModelAnalysisArticleAuditHisBiz modelAnalysisArticleAuditHisBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Resource
    private ModelAnalysisProcessBiz modelAnalysisProcessBiz;

    @Resource
    private MessageClient messageClient;

    @Resource
    private AuditProcessConfigClient configClient;

    @Resource
    private AuditProcessConfigConfirmClient configConfirmClient;

    /**
     * 修复历史数据
     */
    @Override
    public Boolean fixHistoryData() {
        //获取所有工价创建的数据
        List<ModelAnalysis> modelAnalyses = modelAnalysisBiz.queryList(ModelAnalysisQueryDto.builder().stage(AnalysisStage.WAGES_CREATE.getCode()).build());
        Map<String, List<ModelColourGroup>> colorGroupMap = null;
        if (CollUtil.isNotEmpty(modelAnalyses)) {
            List<String> modelIdList = modelAnalyses.stream().map(ModelAnalysis::getModelId).distinct().toList();
            if (CollUtil.isNotEmpty(modelIdList)) {
                List<ModelColourGroup> colorGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
                if (CollUtil.isNotEmpty(colorGroupList)) {
                    colorGroupMap = colorGroupList.stream().collect(Collectors.groupingBy(ModelColourGroup::getModelId));
                }
            }
        }
        //获取所有工价创建货号状态表的数据
        List<ModelAnalysisArticleStatus> modelAnalysisArticleStatuses = modelAnalysisArticleStatusBiz.queryList(ModelAnalysisArticleStatusQueryDto.builder().build());
        List<String> existsArticleStatus = null;
        if (CollUtil.isNotEmpty(modelAnalysisArticleStatuses)) {
            existsArticleStatus = modelAnalysisArticleStatuses.stream().map(i -> i.getAnalysisId() + i.getArticleNo()).toList();
        }

        List<ModelAnalysisArticleStatusAddDto> addList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelAnalyses)) {
            for (ModelAnalysis modelAnalysis : modelAnalyses) {
                if (CollUtil.isNotEmpty(colorGroupMap)) {
                    List<ModelColourGroup> tmpColorGroupList = colorGroupMap.get(modelAnalysis.getModelId());
                    if (CollUtil.isNotEmpty(tmpColorGroupList)) {
                        for (ModelColourGroup modelColourGroup : tmpColorGroupList) {
                            if (CollUtil.isNotEmpty(existsArticleStatus) && existsArticleStatus.contains(modelAnalysis.getId() + modelColourGroup.getColourArticleNo())) {
                                continue;
                            }
                            ModelAnalysisArticleStatusAddDto tmpAdd = new ModelAnalysisArticleStatusAddDto();
                            tmpAdd.setModelId(modelAnalysis.getModelId());
                            tmpAdd.setAnalysisId(modelAnalysis.getId());
                            tmpAdd.setArticleNo(modelColourGroup.getColourArticleNo());
                            tmpAdd.setStatus(AnalysisArticleStatus.NO_CREATED.getCode());
                            addList.add(tmpAdd);
                        }
                    }
                }
            }
        }
        if (CollUtil.isNotEmpty(addList)) {
            modelAnalysisArticleStatusBiz.batchAdd(addList);
        }
        return true;
    }

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/16 10:28:24
     */
    @Override
    public Boolean update(ModelAnalysisArticleStatusModifyDto modifyDto) {
        ModelAnalysisArticleStatus modelAnalysisArticleStatus = modelAnalysisArticleStatusBiz.queryById(modifyDto.getId());

        if (StrUtil.isNotBlank(modifyDto.getLineName())) {
            List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().eqLineName(modifyDto.getLineName()).build());
            if (CollUtil.isNotEmpty(hangerLineViewDtos)) {
                modifyDto.setLineId(hangerLineViewDtos.get(0).getId());
            }
        }

        if (StrUtil.isNotBlank(modifyDto.getModelImage())) {
            //更新款式图片
            List<WorkFile> workFileList = workFileBiz.queryList(WorkFileQueryDto.builder().eqFileNode(ProductFileNode.MODEL.getValue()).eqFileType(FileType.IMAGE.getCode()).eqLinkId(modelAnalysisArticleStatus.getModelId()).build());
            if (CollUtil.isNotEmpty(workFileList)) {
                List<String> workFileIdList = workFileList.stream().map(WorkFile::getId).toList();
                workFileBiz.removeBatchByIds(workFileIdList);
            }
            WorkFileAddDto workFileAddDto = WorkFileAddDto.builder().build();
            workFileAddDto.setLinkId(modelAnalysisArticleStatus.getModelId());
            workFileAddDto.setUrl(modifyDto.getModelImage());
            workFileAddDto.setFileNode(ProductFileNode.MODEL.getValue());
            workFileAddDto.setFileType(FileType.IMAGE.getCode());
            workFileBiz.add(workFileAddDto);
        }

        modelAnalysisArticleStatusBiz.update(modifyDto);
        return Boolean.TRUE;
    }

    /**
     * 批量确认
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchConfirm(ModelAnalysisArticleStatusAddDto addDto) {
        List<ModelAnalysisArticleStatus> modelAnalysisArticleStatusList = getAnalysisArticleStatusListAndCheck(addDto);
        List<String> modelIdList = modelAnalysisArticleStatusList.stream().map(ModelAnalysisArticleStatus::getModelId).distinct().toList();
        Map<String, Model> modelMap = getModelMap(modelIdList);

        //修改状态并更新
        for (ModelAnalysisArticleStatus articleStatus : modelAnalysisArticleStatusList) {
            if (AuditEnum.PASS.getCode().equals(addDto.getAuditResult())) {
                articleStatus.setStatus(AnalysisArticleStatus.CREATED_UPLOADED.getCode());
                articleStatus.setAuditStatus(AnalysisArticleAudiStatus.FINISH_AUDIT.getCode());
                articleStatus.setAuditSubmitFlag(BooleanEnum.YES.getIntCode());
                articleStatus.setConfirmPerson(LoginHelper.getUserId());
                articleStatus.setConfirmPersonName(LoginHelper.getNickname());
                articleStatus.setConfirmTime(LocalDateTime.now());
            }
            if (AuditEnum.BACK.getCode().equals(addDto.getAuditResult())) {
                articleStatus.setStatus(AnalysisArticleStatus.BACK.getCode());
            }
            articleStatus.setConfirmMemo(addDto.getConfirmMemo());
        }
        modelAnalysisArticleStatusBiz.updateBatchById(modelAnalysisArticleStatusList);
        //记录Log
        Integer actionType = AnalysisArticleHisActionType.BACK.getCode();
        if (AuditEnum.PASS.getCode().equals(addDto.getAuditResult())) {
            actionType = AnalysisArticleHisActionType.PASS.getCode();
        }

        saveLog(modelAnalysisArticleStatusList, modelMap, AnalysisArticleHisType.CONFIRM.getCode(),
                actionType, "审核意见:" + addDto.getConfirmMemo());
        //获取通知的用户
        List<AccountUserViewDto> userList = accountUserRoleClient.queryUserList(AccountUserRoleQueryDto.builder()
                .roleNameList(CollUtil.toList("")).build());
        List<String> noticeUserIdList;
        //消息通知
        if (CollUtil.isNotEmpty(userList)) {
            noticeUserIdList = userList.stream().map(AccountUserViewDto::getId).distinct().toList();
            List<MessageAddDto> batchNoticeList = new ArrayList<>();
            for (ModelAnalysisArticleStatus articleStatus : modelAnalysisArticleStatusList) {
                if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(articleStatus.getModelId())) {
                    Model model = modelMap.get(articleStatus.getModelId());
                    MessageAddDto tmpAdd = new MessageAddDto();
                    tmpAdd.setTenantId(articleStatus.getTenantId());
                    tmpAdd.setMsgType(MsgType.NOTICE.getCode());
                    tmpAdd.setTopic("工价审核确认完毕通知");
                    String content = model.getModelCode() + "款" + articleStatus.getArticleNo() + "货号" +
                            LoginHelper.getNickname() + "人" + LocalDateTime.now() + "时间确认完毕,请提交审核";
                    tmpAdd.setContent(content);
                    tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
                    tmpAdd.setRecipientList(noticeUserIdList);
                    tmpAdd.setJobNotice(Boolean.FALSE);
                    batchNoticeList.add(tmpAdd);
                }
            }
            messageClient.batchAddMessage(batchNoticeList);
        }
    }

    /**
     * 提交审计
     *
     * @param addDto 添加dto
     */
    @Override
    public void submitAudit(ModelAnalysisArticleStatusAddDto addDto) {
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryById(addDto.getArticleStatusId());
        if (!AnalysisArticleStatus.CREATED_UPLOADED.getCode().equals(articleStatus.getStatus())) {
            throw new CheckedException("当前记录还未确认，请确认后再提交审核。");
        }
        //获得当前款信息
        Model model = modelBiz.queryById(articleStatus.getModelId());
        articleStatus.setAuditSubmitFlag(BooleanEnum.YES.getIntCode());
        modelAnalysisArticleStatusBiz.updateById(articleStatus);
        //记录LOG
        //保存LOG
        saveLogSingle(articleStatus, model, AnalysisArticleHisType.SUBMIT_AUDIT.getCode(),
                AnalysisArticleHisActionType.PASS.getCode(), LoginHelper.getNickname() + "提交审核");
        //通知用户
        List<AccountUserViewDto> userViewDtoList = accountUserRoleClient.queryUserList(AccountUserRoleQueryDto.builder()
                .roleNameList(CollUtil.toList(RoleEnum.PRODUCT_MANAGER.getName())).build());
        if (CollUtil.isNotEmpty(userViewDtoList)) {
            List<String> noticeUserIdList = userViewDtoList.stream().map(AccountUserViewDto::getId).distinct().toList();
            String content = model.getModelCode() + " 款" + articleStatus.getArticleNo() + " 货号" + LoginHelper.getNickname() + " 人" +
                    LocalDateTime.now() + " 时间已确认完毕，请及时审核";
            this.noticeMessage(model.getTenantId(), "工价创建提交审核", content, noticeUserIdList);
        }
    }

    /**
     * 批量提交确认
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchSubmitConfirm(ModelAnalysisArticleStatusAddDto addDto) {
        //校验并获取数据
        List<ModelAnalysisArticleStatus> modelAnalysisArticleStatusList = getAnalysisArticleStatusListAndCheck(addDto);
        List<String> modelIdList = modelAnalysisArticleStatusList.stream().map(ModelAnalysisArticleStatus::getModelId).distinct().toList();
        Map<String, Model> modelMap = getModelMap(modelIdList);
        //修改状态并更新
        for (ModelAnalysisArticleStatus articleStatus : modelAnalysisArticleStatusList) {
            articleStatus.setStatus(AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode());
        }
        modelAnalysisArticleStatusBiz.updateBatchById(modelAnalysisArticleStatusList);
        //保存LOG
        saveLog(modelAnalysisArticleStatusList, modelMap, AnalysisArticleHisType.SUBMIT_CONFIRM.getCode(),
                AnalysisArticleHisActionType.PASS.getCode(), LoginHelper.getNickname() + "提交确认");
    }


    /**
     * 同安-提交审核
     *
     * @param addDto 新增dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void taSubmitAudit(ModelAnalysisArticleStatusAddDto addDto) {
        List<String> articleStatusIdList = addDto.getArticleStatusIdList();
        if (CollUtil.isEmpty(articleStatusIdList)) {
            throw new ServiceException("请选择需要审核的数据！");
        }

        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryById(articleStatusIdList.get(0));
        if (!AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode().equals(articleStatus.getStatus())) {
            throw new CheckedException("当前记录不是待确认状态，无法审核！");
        }
        if (addDto.getAuditResult() == null) {
            throw new CheckedException("请选择审核结果！");
        }

        Boolean auditResult = AuditEnum.BACK.getCode().equals(addDto.getAuditResult()) ? Boolean.FALSE : Boolean.TRUE;

        AuditProcessConfigConfirmAddDto confirmAddDto = AuditProcessConfigConfirmAddDto.builder()
                .model(AuditModel.PRICE_CREATION.getName())
                .processType(AuditProcessConfigEnum.PRICE_CREATION.getCode())
                .correlationId(articleStatus.getId())
                .auditProcessConfigId(articleStatus.getAuditProcessConfigId())
                .auditStatus(auditResult)
                .memo(addDto.getConfirmMemo())
                .build();
        AuditProcessConfigConfirmViewDto confirmViewDto = configConfirmClient.saveGetNexProcessNodes(confirmAddDto);
        // 流程到工价同步
        if (AuditEnum.BACK.getCode().equals(addDto.getAuditResult())) {
            articleStatus.setStatus(AnalysisArticleStatus.BACK.getCode());
            articleStatus.setAuditStatus(AnalysisArticleAudiStatus.PRODUCT_MANAGER_AUDIT.getCode());
            articleStatus.setAuditSubmitFlag(BooleanEnum.NO.getIntCode());
            articleStatus.setPassAuditPath("");
        } else {
            if (confirmViewDto == null) {
                // 审核结束到工价同步
                articleStatus.setStatus(AnalysisArticleStatus.CREATED_UPLOADED.getCode());
                articleStatus.setAuditStatus(AnalysisArticleAudiStatus.FINISH_AUDIT.getCode());
                articleStatus.setAuditSubmitFlag(BooleanEnum.YES.getIntCode());
                articleStatus.setAuditTime(LocalDateTime.now());
            } else {
                articleStatus.setAuditProcessConfigId(confirmViewDto.getAuditProcessConfigId());
                articleStatus.setAuditPerson(confirmViewDto.getAuditUserId());
                articleStatus.setAuditStatus(AnalysisArticleAudiStatus.IE_MANAGER_AUDIT.getCode());
                articleStatus.setAuditPersonName(confirmViewDto.getAuditUserName());
            }
        }
       modelAnalysisArticleStatusBiz.updateById(articleStatus);
    }

    /**
     * 提交确认
     *
     * @param addDto 添加dto
     */
    @Override
    public void submitConfirm(ModelAnalysisArticleStatusAddDto addDto) {
        //校验确认人
        if (CollUtil.isEmpty(addDto.getConfirmPersonIdList())) {
            throw new CheckedException("确认人不能为空");
        }
        //校验并获取数据
        if (StrUtil.isBlank(addDto.getArticleStatusId())) {
            throw new CheckedException("请提交对应款式货号记录表的主键");
        }
        //查询记录
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryById(addDto.getArticleStatusId());
        if (articleStatus == null) {
            throw new CheckedException("查询不到对应有效的记录");
        }
        Model model = modelBiz.queryById(articleStatus.getModelId());
        articleStatus.setStatus(AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode());
        articleStatus.setConfirmPerson(StrUtil.join(",", addDto.getConfirmPersonIdList()));
        modelAnalysisArticleStatusBiz.updateById(articleStatus);
        //获取确认人的信息写入LOG
        String confirmPersonName = "";
        List<AccountUserViewDto> userList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(addDto.getConfirmPersonIdList()).build());
        if (CollUtil.isNotEmpty(userList)) {
            confirmPersonName = userList.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(","));
        }
        //保存LOG
        saveLogSingle(articleStatus, model, AnalysisArticleHisType.SUBMIT_CONFIRM.getCode(),
                AnalysisArticleHisActionType.PASS.getCode(), LoginHelper.getNickname() + "提交确认，以下人员可进行确认:" + confirmPersonName);
        //通知用户
        String content = model.getModelCode() + " 款号" + articleStatus.getArticleNo() + " 货号工价已提交确认，请进入系统进行确认。";
        this.noticeMessage(model.getTenantId(), "工价创建提交确认", content, addDto.getConfirmPersonIdList());
    }


    /**
     * 同安-工价创建提交确认
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void taSubmitConfirm(ModelAnalysisArticleStatusAddDto addDto) {
        //校验并获取数据
        if (StrUtil.isBlank(addDto.getArticleStatusId())) {
            throw new CheckedException("请提交对应款式货号记录表的主键");
        }

        //查询记录
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryById(addDto.getArticleStatusId());
        if (articleStatus == null) {
            throw new CheckedException("查询不到对应有效的记录");
        }

        // 校验是否需要提交到审核中
        if (AnalysisArticleStatus.NO_CREATED.getCode().equals(articleStatus.getStatus())
                && BooleanEnum.YES.getIntCode().equals(articleStatus.getAuditSubmitFlag())) {
            throw new ServiceException("当前状态不符，无法提交");
        }

        // 查询对应审批配置流程
        articleStatus.setAuditSubmitFlag(BooleanEnum.YES.getIntCode());
        articleStatus.setConfirmPerson(LoginHelper.getUserId());
        articleStatus.setConfirmPersonName(LoginHelper.getNickname());
        articleStatus.setConfirmTime(LocalDateTime.now());
        articleStatus.setAuditStatus(AnalysisArticleAudiStatus.IE_MANAGER_AUDIT.getCode());

        AuditProcessConfigViewDto processConfigViewDto = configClient.queryGetFirstStep(AuditProcessConfigQueryDto.builder()
                .processType(AuditProcessConfigEnum.PRICE_CREATION.getCode()).auditFlag(true).correlationId(articleStatus.getId()).build());
        if (processConfigViewDto == null) {
            // 如果为空直接到工价同步页
            articleStatus.setAuditStatus(AnalysisArticleAudiStatus.FINISH_AUDIT.getCode());
            articleStatus.setStatus(AnalysisArticleStatus.CREATED_UPLOADED.getCode());
            modelAnalysisArticleStatusBiz.updateById(articleStatus);
            return;
        }
        // 如果拒绝状态并且审核流程主键不能为空
        if (StrUtil.isNotBlank(articleStatus.getAuditProcessConfigId()) && AnalysisArticleStatus.BACK.getCode().equals(articleStatus.getStatus())) {
            articleStatus.setStatus(AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode());
            modelAnalysisArticleStatusBiz.updateById(articleStatus);
            return;
        }
        // 获取第一个审批人
        // 其实这里的审核状态只需要三种就行了，待审核 和审核中，审核通过；
        articleStatus.setStatus(AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode());
        articleStatus.setAuditProcessConfigId(processConfigViewDto.getId());
        articleStatus.setAuditPerson(processConfigViewDto.getAppointUserId());
        articleStatus.setAuditPersonName(processConfigViewDto.getAppointUserName());

        modelAnalysisArticleStatusBiz.updateById(articleStatus);
    }



    /**
     * 批量审核
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchAudit(ModelAnalysisArticleStatusAddDto addDto) {
        //校验并获取数据
        List<ModelAnalysisArticleStatus> modelAnalysisArticleStatusList = getAnalysisArticleStatusListAndCheck(addDto);
        List<String> modelIdList = modelAnalysisArticleStatusList.stream().map(ModelAnalysisArticleStatus::getModelId).distinct().toList();
        Map<String, Model> modelMap = getModelMap(modelIdList);

        Integer nextAuditStatusCode = AnalysisArticleAudiStatus.getNextAuditStatusCode(addDto.getAuditStatus());

        //修改状态并更新
        for (ModelAnalysisArticleStatus articleStatus : modelAnalysisArticleStatusList) {
            if (AuditEnum.PASS.getCode().equals(addDto.getAuditResult())) {
                if (nextAuditStatusCode == null) {
                    throw new CheckedException("货号:" + articleStatus.getArticleNo() + "审核已完成，无需再审核");
                }
                articleStatus.setAuditStatus(nextAuditStatusCode);
                if (AnalysisArticleAudiStatus.FINISH_AUDIT.getCode().equals(nextAuditStatusCode)) {
                    articleStatus.setAuditPerson(LoginHelper.getUserId());
                    articleStatus.setAuditPersonName(LoginHelper.getNickname());
                }
                articleStatus.setAuditTime(LocalDateTime.now());
            }
            if (AuditEnum.BACK.getCode().equals(addDto.getAuditResult())) {
                articleStatus.setStatus(AnalysisArticleStatus.BACK.getCode());
                articleStatus.setAuditStatus(AnalysisArticleAudiStatus.PRODUCT_MANAGER_AUDIT.getCode());
                articleStatus.setAuditSubmitFlag(BooleanEnum.NO.getIntCode());
                articleStatus.setPassAuditPath("");
                articleStatus.setAuditPerson("");
                articleStatus.setAuditPersonName("");
            }
            articleStatus.setAuditMemo(addDto.getAuditMemo());
        }
        modelAnalysisArticleStatusBiz.updateBatchById(modelAnalysisArticleStatusList);
        //记录Log
        auditSaveLog(addDto, modelAnalysisArticleStatusList, modelMap);
        //获取通知的用户
        List<String> roleNameList = new ArrayList<>();
        if (AnalysisArticleAudiStatus.IE_MANAGER_AUDIT.getCode().equals(nextAuditStatusCode)) {
            roleNameList.add(RoleEnum.IE_MANAGER.getName());
        } else if (AnalysisArticleAudiStatus.PRODUCT_DIRECTOR_AUDIT.getCode().equals(nextAuditStatusCode)) {
            roleNameList.add(RoleEnum.CBH.getName());
            roleNameList.add(RoleEnum.CBJL.getName());
        } else if (AnalysisArticleAudiStatus.FINISH_AUDIT.getCode().equals(nextAuditStatusCode)) {
            return;
        }
        List<AccountUserViewDto> userList = accountUserRoleClient.queryUserList(AccountUserRoleQueryDto.builder()
                .roleNameList(roleNameList).build());
        //消息通知
        if (CollUtil.isNotEmpty(userList)) {
            List<String> noticeUserIdList = userList.stream().map(AccountUserViewDto::getId).distinct().toList();
            List<MessageAddDto> batchNoticeList = new ArrayList<>();
            for (ModelAnalysisArticleStatus articleStatus : modelAnalysisArticleStatusList) {
                if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(articleStatus.getModelId())) {
                    Model model = modelMap.get(articleStatus.getModelId());
                    MessageAddDto tmpAdd = new MessageAddDto();
                    tmpAdd.setTenantId(articleStatus.getTenantId());
                    tmpAdd.setMsgType(MsgType.NOTICE.getCode());
                    tmpAdd.setTopic("工价审核完毕通知");
                    String content = model.getModelCode() + "款" + articleStatus.getArticleNo() + "货号" +
                            LoginHelper.getNickname() + "人" + LocalDateTime.now() + "时间审核完毕,请提交审核";
                    tmpAdd.setContent(content);
                    tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
                    tmpAdd.setRecipientList(noticeUserIdList);
                    tmpAdd.setJobNotice(Boolean.FALSE);
                    batchNoticeList.add(tmpAdd);
                }
            }
            messageClient.batchAddMessage(batchNoticeList);
        }
    }

    /**
     * 审核保存日志
     *
     * @param addDto                         添加dto
     * @param modelAnalysisArticleStatusList 模型分析文章状态列表
     * @param modelMap                       模型地图
     */
    private void auditSaveLog(ModelAnalysisArticleStatusAddDto addDto, List<ModelAnalysisArticleStatus> modelAnalysisArticleStatusList, Map<String, Model> modelMap) {
        Integer actionType = AnalysisArticleHisActionType.BACK.getCode();
        if (AuditEnum.PASS.getCode().equals(addDto.getAuditResult())) {
            actionType = AnalysisArticleHisActionType.PASS.getCode();
        }
        if (AuditEnum.PASS.getCode().equals(addDto.getAuditResult()) && BackConfEnum.BACK_START.getCode().equals(addDto.getBackConf())) {
            actionType = AnalysisArticleHisActionType.BACK_START.getCode();
        }
        String memo = "审核人:" + LoginHelper.getNickname() + " 审核意见:" + addDto.getAuditMemo();
        saveLog(modelAnalysisArticleStatusList, modelMap, AnalysisArticleHisType.AUDIT.getCode(),
                actionType, memo);
    }

    /**
     * 工序备注通知
     *
     * @param queryDto 查询dto
     */
    @Override
    public void noticeMemoProcess(ModelAnalysisProcessQueryDto queryDto) {
        //获取工序列表
        List<ModelAnalysisProcess> processList = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(queryDto.getAnalysisId()).articleNo(queryDto.getArticleNo()).build());
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("当前货号下无工序，请查验");
        }
        //筛选出需要通知的工序
        List<ModelAnalysisProcess> noticeProcessList = processList.stream().filter(i -> StrUtil.isNotBlank(i.getProcessMemo())).toList();
        if (CollUtil.isEmpty(noticeProcessList)) {
            throw new CheckedException("当前货号下无需要通知的工序，请查验");
        }
        noticeResult(queryDto, noticeProcessList, "货号");
    }

    /**
     * 工价创建反审核
     *
     * @param addDto 添加dto
     */
    @Override
    public void counterAudit(ModelAnalysisArticleStatusAddDto addDto) {
        if (StrUtil.isBlank(addDto.getArticleStatusId())) {
            throw new CheckedException("工价货号状态表主键不能为空");
        }
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryById(addDto.getArticleStatusId());
        if (articleStatus == null) {
            throw new CheckedException("工价货号状态表不存在");
        }
        //获取款式信息
        Model model = modelBiz.queryById(articleStatus.getModelId());
        if (model == null) {
            throw new CheckedException("款式不存在");
        }
        articleStatus.setStatus(AnalysisArticleStatus.NO_CREATED.getCode());
        articleStatus.setAuditStatus(AnalysisArticleAudiStatus.PRODUCT_MANAGER_AUDIT.getCode());
        articleStatus.setSyncFlag(BooleanEnum.NO.getIntCode());
        articleStatus.setAuditSubmitFlag(BooleanEnum.NO.getIntCode());
        articleStatus.setPassAuditPath("");
        articleStatus.setAuditPerson("");
        articleStatus.setAuditPersonName("");
        //更新记录
        modelAnalysisArticleStatusBiz.updateById(articleStatus);
        //保存LOG
        saveLogSingle(articleStatus, model, AnalysisArticleHisType.COUNTER_AUDIT.getCode(),
                AnalysisArticleHisActionType.PASS.getCode(), LoginHelper.getNickname() + "提交反审核");
    }


    /**
     * 保存日志
     *
     * @param modelAnalysisArticleStatusList 模型分析文章状态列表
     * @param modelMap                       模型地图
     */
    private void saveLog(List<ModelAnalysisArticleStatus> modelAnalysisArticleStatusList,
                         Map<String, Model> modelMap,
                         Integer type,
                         Integer actionType,
                         String memo) {
        List<ModelAnalysisArticleAuditHisAddDto> logAddDtoList = new ArrayList<>();
        for (ModelAnalysisArticleStatus articleStatus : modelAnalysisArticleStatusList) {
            Model model = null;
            if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(articleStatus.getModelId())) {
                model = modelMap.get(articleStatus.getModelId());
            }
            logAddDtoList.add(initLogInfo(articleStatus, model, type, actionType, memo));
        }
        modelAnalysisArticleAuditHisBiz.batchAdd(logAddDtoList);
    }


    /**
     * 保存单条日志
     *
     * @param articleStatus 物品状态
     * @param model         模型
     * @param type          类型
     * @param actionType    动作类型
     */
    private void saveLogSingle(ModelAnalysisArticleStatus articleStatus,
                               Model model, Integer type,
                               Integer actionType, String memo) {
        modelAnalysisArticleAuditHisBiz.add(initLogInfo(articleStatus, model, type, actionType, memo));
    }

    /**
     * 拼装日志信息
     *
     * @param articleStatus 物品状态
     * @param model         模型地图
     * @return {@link ModelAnalysisArticleAuditHisAddDto }
     */
    private ModelAnalysisArticleAuditHisAddDto initLogInfo(ModelAnalysisArticleStatus articleStatus,
                                                           Model model,
                                                           Integer type,
                                                           Integer actionType,
                                                           String memo) {
        ModelAnalysisArticleAuditHisAddDto logAddDto = ModelAnalysisArticleAuditHisAddDto.builder().build();
        logAddDto.setModelId(articleStatus.getModelId());
        if (model != null) {
            logAddDto.setModelCode(model.getModelCode());
        }
        logAddDto.setArticleNo(articleStatus.getArticleNo());
        logAddDto.setAnalysisId(articleStatus.getAnalysisId());
        logAddDto.setArticleStatusId(articleStatus.getId());
        logAddDto.setType(type);
        logAddDto.setAuditPerson(LoginHelper.getUserId());
        logAddDto.setAuditPersonName(LoginHelper.getNickname());
        logAddDto.setAuditTime(LocalDateTime.now());
        logAddDto.setActionType(actionType);
        logAddDto.setMemo(memo);
        return logAddDto;
    }


    /**
     * 获取款式键值对
     *
     * @param modelIdList 款式主键列表
     * @return {@link Map }<{@link String }, {@link Model }>
     */
    private Map<String, Model> getModelMap(List<String> modelIdList) {
        Map<String, Model> modelMap = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelList)) {
                modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
            }
        }
        return modelMap;
    }

    /**
     * 获取款式工序分析状态表的列表并校验
     *
     * @param addDto 添加dto
     * @return {@link List }<{@link ModelAnalysisArticleStatus }>
     */
    private List<ModelAnalysisArticleStatus> getAnalysisArticleStatusListAndCheck(ModelAnalysisArticleStatusAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getArticleStatusIdList())) {
            throw new CheckedException("请选择对应记录");
        }
        //查询记录
        List<ModelAnalysisArticleStatus> modelAnalysisArticleStatusList = modelAnalysisArticleStatusBiz.queryList(ModelAnalysisArticleStatusQueryDto.builder()
                .idList(addDto.getArticleStatusIdList()).build());
        if (CollUtil.isEmpty(modelAnalysisArticleStatusList)) {
            throw new CheckedException("查询不到对应有效的记录");
        }
        return modelAnalysisArticleStatusList;
    }

    /**
     * 通知消息
     *
     * @param topic            话题
     * @param content          内容
     * @param noticeUserIdList 注意用户id列表
     */
    private void noticeMessage(String tenantId, String topic, String content, List<String> noticeUserIdList) {
        MessageAddDto tmpAdd = new MessageAddDto();
        tmpAdd.setTenantId(tenantId);
        tmpAdd.setMsgType(MsgType.NOTICE.getCode());
        tmpAdd.setTopic(topic);
        tmpAdd.setContent(content);
        tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
        tmpAdd.setRecipientList(noticeUserIdList);
        tmpAdd.setJobNotice(Boolean.FALSE);
        messageClient.addMessage(tmpAdd);
    }


    /**
     * 同安-工价创建审核进度
     *
     * @param articleStatusId 工价创建审核进度
     * @return {@link Object }
     */
    @Override
    public Object taReviewProgress(String articleStatusId) {
        if (StrUtil.isBlank(articleStatusId)) {
            return RestResult.success(null);
        }

        // 查询对应的确认记录
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryById(articleStatusId);
        if (articleStatus == null) {
            throw new ServiceException("查询不到对应有效记录");
        }

        AuditProcessConfigConfirmQueryDto queryDto = AuditProcessConfigConfirmQueryDto.builder()
                .correlationId(articleStatus.getId())
                .createName(articleStatus.getConfirmPersonName())
                .startCreateTime(articleStatus.getConfirmTime())
                .processType(AuditProcessConfigEnum.PRICE_CREATION.getCode())
                .build();
        String queryAuditProcessList = configConfirmClient.queryAuditProcessList(queryDto);

        return JSONObject.parse(queryAuditProcessList);
    }

    /**
     *  同安-工价创建审核
     *
     * @param addDto 新增dto
     */
    @Override
    public void taCounterAudit(ModelAnalysisArticleStatusAddDto addDto) {

        if (StrUtil.isBlank(addDto.getArticleStatusId())) {
            throw new CheckedException("工价货号状态表主键不能为空");
        }
        ModelAnalysisArticleStatus articleStatus = modelAnalysisArticleStatusBiz.queryById(addDto.getArticleStatusId());
        if (articleStatus == null) {
            throw new CheckedException("工价货号状态表不存在");
        }
        //获取款式信息
        articleStatus.setStatus(AnalysisArticleStatus.NO_CREATED.getCode());
        articleStatus.setAuditStatus(AnalysisArticleAudiStatus.PRODUCT_MANAGER_AUDIT.getCode());
        articleStatus.setSyncFlag(BooleanEnum.NO.getIntCode());
        articleStatus.setAuditSubmitFlag(BooleanEnum.NO.getIntCode());
        articleStatus.setAuditProcessConfigId("");
        articleStatus.setPassAuditPath("");
        articleStatus.setAuditPerson("");
        articleStatus.setAuditPersonName("");
        // 删除对应的流程记录
        configConfirmClient.deleteProcess(articleStatus.getId());
        //更新记录
        modelAnalysisArticleStatusBiz.updateById(articleStatus);

    }

    /**
     *  工序备注通知（版本）
     *
     * @param queryDto 查询dto
     */
    @Override
    public void noticeMemoVersionProcess(ModelAnalysisProcessQueryDto queryDto) {
        //获取工序列表
        List<ModelAnalysisProcess> processList = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .eqAnalysisId(queryDto.getAnalysisId()).versionNumber(queryDto.getVersionNumber()).build());
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("当前版本下无工序，请查验");
        }
        //筛选出需要通知的工序
        List<ModelAnalysisProcess> noticeProcessList = processList.stream().filter(i -> StrUtil.isNotBlank(i.getProcessMemo())).toList();
        if (CollUtil.isEmpty(noticeProcessList)) {
            throw new CheckedException("当前版本下无需要通知的工序，请查验");
        }
        noticeResult(queryDto, noticeProcessList, "版本");
    }

    /**
     * 通知结果
     *
     * @param queryDto 查询dto
     * @param noticeProcessList 通知工序列表
     * @param str  str
     */
    private void noticeResult(ModelAnalysisProcessQueryDto queryDto, List<ModelAnalysisProcess> noticeProcessList, String str) {
        if (CollUtil.isEmpty(queryDto.getRecipentList())) {
            throw new CheckedException("通知人不能为空");
        }
        //通知用户
        MessageAddDto tmpAdd = new MessageAddDto();
        tmpAdd.setTenantId(noticeProcessList.get(0).getTenantId());
        tmpAdd.setMsgType(MsgType.NOTICE.getCode());
        tmpAdd.setTopic("工序代码维护");
        String content = queryDto.getArticleNo() + str + "\n" + noticeProcessList.stream().map(i -> i.getProcessName() + "工序新增备注:" + i.getProcessMemo()).collect(Collectors.joining("\n"));
        tmpAdd.setContent(content);
        tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode()));
        tmpAdd.setRecipientList(queryDto.getRecipentList());
        tmpAdd.setJobNotice(Boolean.FALSE);
        messageClient.addMessage(tmpAdd);
    }
}
