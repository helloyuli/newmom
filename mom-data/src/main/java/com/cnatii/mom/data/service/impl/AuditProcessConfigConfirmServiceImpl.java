package com.cnatii.mom.data.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessAppointQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.data.biz.AuditProcessAppointBiz;
import com.cnatii.mom.data.biz.AuditProcessConfigBiz;
import com.cnatii.mom.data.biz.AuditProcessConfigConfirmBiz;
import com.cnatii.mom.data.entity.AuditProcessAppoint;
import com.cnatii.mom.data.entity.AuditProcessConfig;
import com.cnatii.mom.data.entity.AuditProcessConfigConfirm;
import com.cnatii.mom.data.service.AuditProcessConfigConfirmService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 审核流程配置确认表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
@Service
public class AuditProcessConfigConfirmServiceImpl implements AuditProcessConfigConfirmService {


    @Resource
    private  AuditProcessConfigConfirmBiz configConfirmBiz;

    @Resource
    private AuditProcessAppointBiz appointBiz;
    @Resource
    private  AuditProcessConfigBiz configBiz;
    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Resource
    private AccountUserClient accountUserClient;

    /**
     * 查询进度
     * @param queryDto
     * @return
     */
    @Override
    public String queryAuditProcessList(AuditProcessConfigConfirmQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getProcessType())) {
            //没有流程不处理
            return null;
        }

        List<JSONObject> returnList = new ArrayList<>();
        //todo 这里是否加判断条件待定

        //查询审核数据
        AuditProcessConfigConfirmQueryDto confirmQueryDto = AuditProcessConfigConfirmQueryDto.builder()
                .correlationId(queryDto.getCorrelationId())
                .processType(queryDto.getProcessType())
                .build();
        confirmQueryDto.setSortColumn("-create_time");
        List<AuditProcessConfigConfirm> configConfirms = configConfirmBiz.queryList(confirmQueryDto);

        if (CollUtil.isEmpty(configConfirms)) {
            return JSONObject.toJSONString(returnList);
        }

        // 查询审核流程配置
        //查询角色数据
        AuditProcessConfigQueryDto configQueryDto = AuditProcessConfigQueryDto.builder().processType(queryDto.getProcessType()).build();
        configQueryDto.setSortColumn("+sort,+create_time");
        List<AuditProcessConfig> auditProcessConfigs = configBiz.queryList(configQueryDto);
        if (CollUtil.isEmpty(auditProcessConfigs)) {
            return JSONObject.toJSONString(returnList);
        }

        Map<String, AuditProcessConfig> auditProcessConfigMap = auditProcessConfigs.stream()
                .collect(Collectors.toMap(AuditProcessConfig::getId, Function.identity()));

        for (AuditProcessConfigConfirm configConfirm : configConfirms) {
            AuditProcessConfig auditProcessConfig = auditProcessConfigMap.get(configConfirm.getAuditProcessConfigId());
            if (auditProcessConfig == null) {
                continue;
            }

            JSONObject jsonObject = new JSONObject();
            jsonObject.put("key", IdUtil.getSnowflakeNextIdStr());
            jsonObject.put("title", auditProcessConfig.getAccountRoleName());
            if (configConfirm.getAuditStatus()) {
                jsonObject.put("status", "finish");
            } else {
                jsonObject.put("status", "error");
            }

            List<JSONObject> description = new ArrayList<>();
            description.add(createDescriptionObject(configConfirm.getAuditUserName()));
            description.add(createDescriptionObjectWithValue("审核结果", configConfirm.getAuditStatus() ? "通过" : "驳回"));
            description.add(createDescriptionObjectWithValue("审核时间", configConfirm.getCreateTime()));

            if (StrUtil.isNotBlank(configConfirm.getMemo())) {
                description.add(createDescriptionObjectWithValue("意见", configConfirm.getMemo()));
            }


            jsonObject.put("description", description);
            returnList.add(jsonObject);


        }

        JSONArray descriptionArray = new JSONArray();
        descriptionArray.add(createDescriptionObject("创建任务"));
        descriptionArray.add(createDescriptionObject(queryDto.getCreateName()));
        descriptionArray.add(createDescriptionObjectWithValue("创建时间", queryDto.getStartCreateTime()));

        // 创建初始节点的 JSONObject
        JSONObject initialNode = new JSONObject();
        initialNode.put("key", queryDto.getCorrelationId());
        initialNode.put("title", "创建任务");
        initialNode.put("value", queryDto.getCreateName());
        initialNode.put("status", "finish");
        initialNode.put("description", descriptionArray);

        returnList.add(initialNode);



        return JSONObject.toJSONString(returnList);
    }


    /**
     *  创建描述对象
     *
     * @param name  描述名称
     * @return {@link JSONObject }
     */
    private JSONObject createDescriptionObject(String name) {
        JSONObject obj = new JSONObject();
        obj.put("name", name);
        return obj;
    }

    /**
     *  创建描述对象
     *
     * @param name 描述名称
     * @param value 描述值
     * @return {@link JSONObject }
     */
    private JSONObject createDescriptionObjectWithValue(String name, Object value) {
        JSONObject obj = new JSONObject();
        obj.put("name", name);
        // 处理LocalDateTime类型
        if (value instanceof LocalDateTime) {
            obj.put("value", ((LocalDateTime) value).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        } else if (value instanceof LocalDate) {
            // 处理Date类型
            obj.put("value", ((LocalDate) value).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        } else {
            obj.put("value", value);
        }
        return obj;
    }

    /**
     * 确认保存流程配置
     * @param addDto
     * @return
     */
    @Override
    public String saveGetNextStep(AuditProcessConfigConfirmAddDto addDto) {
        //查询该用户当前角色
        List<AccountUserRoleViewDto> roleViewDtos = accountUserRoleClient.queryList(AccountUserRoleQueryDto.builder()
                .eqUserId(LoginHelper.getUserId())
                .build());
        //交接角色
        if (CollUtil.isEmpty(roleViewDtos)){
            throw new ServiceException("当前员工未配置角色");
        }

        //1. 点击审核后弹出二次确认弹窗，确认后等待其他同节点员工审核后进入下一节点审核
        //2. 全部节点全部人员审核后任务状态变为：已审核
        //审核查询审核配置
        AuditProcessConfigQueryDto configQueryDto = AuditProcessConfigQueryDto.builder().build();
        configQueryDto.setProcessType(addDto.getProcessType());
        configQueryDto.setSortColumn("+sort");
        List<AuditProcessConfig> auditProcessConfigs = configBiz.queryList(configQueryDto);

        //过滤当前角色审核节点
        AuditProcessConfig configProcessNode = auditProcessConfigs.stream().filter(processConfigViewDto -> processConfigViewDto.getId().equals(addDto.getAuditProcessConfigId())).findFirst().orElse(null);
        if (configProcessNode == null){
            throw new ServiceException("当前审核节点和审核角色未配置上");
        }

        //校验角色
        List<String> roleIdList = roleViewDtos.stream().map(AccountUserRoleViewDto::getRoleId).distinct().toList();
        //过滤配置中的角色
        if (!roleIdList.contains(configProcessNode.getAccountRoleId())) {
            throw new ServiceException("当前员工角色,未在审核配置角色中");
        }

        //校验是否指定人员配置
        checkUser(addDto, configProcessNode);
        //查询该节点、审核历史
        //判断该用户角色，历史是否已审核，已审核不需要审核
        List<String> auditUserIdList = getAuditUserIdList(addDto, configProcessNode);
        //流程名称设置
        addDto.setProcessCode(configProcessNode.getProcessCode());
        addDto.setProcessName(configProcessNode.getProcessName());

        //新增审核、确认
        configConfirmBiz.add(addDto);
        if (!addDto.getAuditStatus()){
            //如果审核拒绝，不进行下一步校验处理
            return null;
        }


        //校验当前角色是否是最后一个，且已完成审核
        if (!configProcessNode.getAuditFlag()) {
            //关闭审核的话直接->进入下一流程处理
            return null;
        }else if ((!configProcessNode.getAppointStatus()
                || configProcessNode.getAuditType()
                || new HashSet<>(auditUserIdList).containsAll(Arrays.stream(configProcessNode.getAppointUserId().split(",")).toList()))
                && configProcessNode.getId().equals(auditProcessConfigs.get(auditProcessConfigs.size() - 1).getId())) {
            //(不指定人员|或签|会签，查询全部审核人是否审核完成)、且最后一个节点
            //直接结束最后一个节点
            return null;
        } else if ((!configProcessNode.getAppointStatus()
                || configProcessNode.getAuditType()
                || new HashSet<>(auditUserIdList).containsAll(Arrays.stream(configProcessNode.getAppointUserId().split(",")).toList()))
                && !configProcessNode.getId().equals(auditProcessConfigs.get(auditProcessConfigs.size() - 1).getId())) {
            //(不指定人员|或签|会签，查询全部审核人是否审核完成)、且不是最后一个节点
            //校验下一个流程节点
            AuditProcessConfig configDto = auditProcessConfigs.stream()
                    .filter(processConfig -> processConfig.getSort() > configProcessNode.getSort())
                    .findFirst()
                    .orElse(null);
            if (configDto != null){
                //更新下一个流程节点
                return configDto.getId();
            }else {
                return null;
            }
        }
        //没达到要求直接达到最后一步
        return null;
    }

    private void checkUser(AuditProcessConfigConfirmAddDto addDto, AuditProcessConfig configProcessNode) {
        if (!configProcessNode.getAppointStatus()){
            //查询对应业务数据指定的人员
            List<AuditProcessAppoint> auditProcessAppoints = appointBiz.queryList(AuditProcessAppointQueryDto.builder().auditProcessConfigId(configProcessNode.getId()).correlationId(addDto.getCorrelationId()).build());
            if (CollUtil.isEmpty(auditProcessAppoints)){
                throw new ServiceException("基础配置未指定人员,对应业务也未指定人员");
            }

            //校验当前审核人是否和指定审核人匹配
            String auditUserId = auditProcessAppoints.get(0).getAuditUserId();
            if (!auditUserId.equals(Objects.requireNonNull(LoginHelper.getUserId()))){
                throw new ServiceException("当前员工不在指定审核员工中");
            }
        }else if (!configProcessNode.getAppointUserId().contains(Objects.requireNonNull(LoginHelper.getUserId()))){
            //校验如果角色是指定人员审核，则判断当前员工是否在指定人员中
            throw new ServiceException("当前员工不在指定审核员工中");
        }
    }

    private List<String> getAuditUserIdList(AuditProcessConfigConfirmAddDto addDto, AuditProcessConfig configProcessNode) {
        List<String> auditUserIdList;
        List<AuditProcessConfigConfirm> configConfirmList = configConfirmBiz.queryList(AuditProcessConfigConfirmQueryDto.builder().auditStatus(Boolean.TRUE).correlationId(addDto.getCorrelationId()).auditProcessConfigId(configProcessNode.getId()).build());
        if (CollUtil.isNotEmpty(configConfirmList)){
            auditUserIdList = configConfirmList.stream().map(AuditProcessConfigConfirm::getAuditUserId).collect(Collectors.toList());
            if (auditUserIdList.contains(LoginHelper.getUserId())){
                throw new ServiceException("当前用户已审核过");
            }
        }else {
            auditUserIdList = new ArrayList<>();
        }
        //当前用户也审核
        auditUserIdList.add(LoginHelper.getUserId());
        return auditUserIdList;
    }

    /**
     * 获取下一步流程节点
     *
     * @param addDto 添加参数
     * @return {@link AuditProcessConfigConfirmViewDto }
     */
    @Override
    public AuditProcessConfigConfirmViewDto saveGetNexProcessNodes(AuditProcessConfigConfirmAddDto addDto) {
        //查询该用户当前角色
        String userId = LoginHelper.getUserId();
        addDto.setAuditUserId(userId);
        addDto.setAuditUserName(LoginHelper.getNickname());
        List<AccountUserRoleViewDto> roleViewDtoList = accountUserRoleClient.queryList(AccountUserRoleQueryDto
                .builder().eqUserId(userId).build());
        //交接角色
        if (CollUtil.isEmpty(roleViewDtoList)) {
            throw new ServiceException("当前员工未配置角色");
        }

        //审核查询审核配置
        AuditProcessConfigQueryDto configQueryDto = AuditProcessConfigQueryDto.builder().build();
        configQueryDto.setProcessType(addDto.getProcessType());
        configQueryDto.setSortColumn("+sort");
        configQueryDto.setAuditFlag(true);
        List<AuditProcessConfig> auditProcessConfigs = configBiz.queryList(configQueryDto);

        if (StrUtil.isBlank(addDto.getAuditProcessConfigId())){
            return buildAuditProcessConfigConfirmViewDto(auditProcessConfigs.get(0), addDto);
        }

        //过滤当前角色审核节点
        AuditProcessConfig currentProcessNode = auditProcessConfigs.stream()
                .filter(config -> config.getId().equals(addDto.getAuditProcessConfigId()))
                .findFirst()
                .orElseThrow(() -> new ServiceException("当前审核节点和审核角色未配置上"));

        // 查询当前节点对应
        List<String> roleIdList = roleViewDtoList.stream().map(AccountUserRoleViewDto::getRoleId).distinct().toList();
        if (!roleIdList.contains(currentProcessNode.getAccountRoleId())) {
            throw new ServiceException("当前员工角色,未在审核配置角色中");
        }

        List<AuditProcessAppoint> auditProcessAppoints = appointBiz.queryList(AuditProcessAppointQueryDto
                .builder()
                .processType(addDto.getProcessType())
                .correlationId(addDto.getCorrelationId())
                .build());
        Map<String, AuditProcessAppoint> auditProcessAppointMap = new HashMap<>();
        if (CollUtil.isNotEmpty(auditProcessAppoints)) {
            auditProcessAppointMap = auditProcessAppoints.stream().collect(Collectors.toMap(AuditProcessAppoint::getAuditProcessConfigId, Function.identity()));
        }

        // 查询对应的审核节点是否存在指定员工，不存在反查指定表
        if (!currentProcessNode.getAppointStatus()) {
            AuditProcessAppoint auditProcessAppoint = auditProcessAppoints.stream()
                    .filter(audit -> audit.getAuditProcessConfigId().equals(addDto.getAuditProcessConfigId()))
                    .findFirst().orElseThrow(() -> new ServiceException("当前审核配置节点找不到对应的审核人"));
            String auditUserId = auditProcessAppoint.getAuditUserId();
            if (auditUserId == null || !auditUserId.contains(Objects.requireNonNull(userId))) {
                throw new ServiceException("当前员工不在指定审核员工中");
            }
            currentProcessNode.setAppointUserId(auditUserId);
            currentProcessNode.setAppointUserName(auditProcessAppoint.getAuditUserName());
        } else if (!currentProcessNode.getAppointUserId().contains(Objects.requireNonNull(userId))) {
            //校验如果角色是指定人员审核，则判断当前员工是否在指定人员中
            throw new ServiceException("当前员工不在指定审核员工中");
        }

        // 查询对应的确认记录表
        List<String> userIdList = new ArrayList<>();
        List<AuditProcessConfigConfirm> configConfirmList = configConfirmBiz.queryList(AuditProcessConfigConfirmQueryDto
                .builder().auditStatus(Boolean.TRUE).correlationId(addDto.getCorrelationId()).processType(addDto.getProcessType())
                .auditProcessConfigId(currentProcessNode.getId()).build());
        if (CollUtil.isNotEmpty(configConfirmList)) {
            List<String> auditUserId = configConfirmList.stream().map(AuditProcessConfigConfirm::getAuditUserId).toList();
            if (auditUserId.contains(userId)) {
                throw new ServiceException("当前用户已经审核过，无需再次审核");
            }
            userIdList.addAll(auditUserId);
        }
        userIdList.add(userId);


        //流程名称设置
        addDto.setProcessCode(currentProcessNode.getProcessCode());
        addDto.setProcessName(currentProcessNode.getProcessName());

        //新增审核、确认
        configConfirmBiz.add(addDto);
        if (!addDto.getAuditStatus()) {
            //如果审核拒绝，不进行下一步校验处理
            return null;
        }


        // 获取下一审批节点的情况;
        // 第一，当前节点是多人审批，然后状态是或签进入下一点， 如果是会签的话，状态还是当前节点；
        // 第二，当前节点是最后节点，并且是最后一个审批，直接返回null;
        // 第三，当前当前节点是审核拒绝，上面逻辑有考虑
        // 获取下一审批节点的情况
        if (currentProcessNode.getAuditType()) {
            // 或签：任一用户审批通过即进入下一节点
            return processNextNodeForOrSign(auditProcessConfigs, currentProcessNode, addDto, auditProcessAppointMap);
        } else {
            // 会签：所有用户审批通过才进入下一节点
            return processNextNodeForCountersignature(currentProcessNode, auditProcessConfigs, userIdList, addDto, auditProcessAppointMap);
        }

    }


    /**
     * 处理或签情况
     *
     * @param auditProcessConfigs 审核配置
     * @param currentProcessNode 当前节点
     * @param addDto 添加参数
     * @return {@link AuditProcessConfigConfirmViewDto }
     */
    private AuditProcessConfigConfirmViewDto processNextNodeForOrSign(List<AuditProcessConfig> auditProcessConfigs,
                                                                      AuditProcessConfig currentProcessNode,
                                                                      AuditProcessConfigConfirmAddDto addDto,
                                                                      Map<String, AuditProcessAppoint> auditProcessAppointMap) {
        AuditProcessConfig nextConfig = getAuditProcessConfig(auditProcessConfigs, currentProcessNode, auditProcessAppointMap);
        return nextConfig != null ? buildAuditProcessConfigConfirmViewDto(nextConfig, addDto) : null;
    }


    /**
     * 处理会签情况
     *
     * @param currentProcessNode 当前节点
     * @param auditProcessConfigs 所有节点
     * @param userIdList 会签用户
     * @param addDto 添加参数
     * @return {@link AuditProcessConfigConfirmViewDto }
     */
    private AuditProcessConfigConfirmViewDto processNextNodeForCountersignature(AuditProcessConfig currentProcessNode,
                                                                                List<AuditProcessConfig> auditProcessConfigs,
                                                                                List<String> userIdList,
                                                                                AuditProcessConfigConfirmAddDto addDto,
                                                                                Map<String, AuditProcessAppoint> auditProcessAppointMap) {
        if (!currentProcessNode.getAppointStatus()) {
            AuditProcessAppoint auditProcessAppoint = auditProcessAppointMap.get(currentProcessNode.getId());
            if (auditProcessAppoint == null) {
                throw new ServiceException("当前审核配置节点找不到对应的审核人");
            }
            currentProcessNode.setAppointUserId(auditProcessAppoint.getAuditUserId());
        }
        List<String> appointUserIdList = Arrays.asList(currentProcessNode.getAppointUserId().split(","));
        Set<String> approvedUserSet = new HashSet<>(userIdList);

        if (approvedUserSet.containsAll(appointUserIdList)) {
            // 所有指定用户都已审批完成，进入下一节点
            AuditProcessConfig nextConfig = getAuditProcessConfig(auditProcessConfigs, currentProcessNode, auditProcessAppointMap);
            return nextConfig != null ? buildAuditProcessConfigConfirmViewDto(nextConfig, addDto) : null;
        } else {
            // 还有用户未审批，返回当前节点待审批人员信息
            List<String> pendingUserIds = appointUserIdList.stream()
                    .filter(user -> !approvedUserSet.contains(user))
                    .collect(Collectors.toList());

            List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto
                    .builder().idList(pendingUserIds).build());

            if (CollUtil.isEmpty(userViewDtoList)) {
                throw new ServiceException("查询不到下一审核人");
            }

            String idStr = userViewDtoList.stream().map(AccountUserViewDto::getId).collect(Collectors.joining(","));
            String nameStr = userViewDtoList.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(","));

            return AuditProcessConfigConfirmViewDto
                    .builder()
                    .auditProcessConfigId(currentProcessNode.getId())
                    .correlationId(addDto.getCorrelationId())
                    .processCode(currentProcessNode.getProcessCode())
                    .processName(currentProcessNode.getProcessName())
                    .processType(currentProcessNode.getProcessType())
                    .auditUserId(idStr)
                    .auditUserName(nameStr)
                    .reminderMethod(currentProcessNode.getReminderMethod())
                    .build();
        }
    }


    /**
     * 构建审核流程确认视图对象
     *
     * @param config 审核流程配置
     * @param addDto 新增审核流程确认表信息
     * @return {@link AuditProcessConfigConfirmViewDto }
     */
    private AuditProcessConfigConfirmViewDto buildAuditProcessConfigConfirmViewDto(AuditProcessConfig config,
                                                                                   AuditProcessConfigConfirmAddDto addDto) {
        return AuditProcessConfigConfirmViewDto
                .builder()
                .auditProcessConfigId(config.getId())
                .correlationId(addDto.getCorrelationId())
                .processCode(config.getProcessCode())
                .processName(config.getProcessName())
                .processType(config.getProcessType())
                .auditUserId(config.getAppointUserId())
                .auditUserName(config.getAppointUserName())
                .reminderMethod(config.getReminderMethod())
                .build();
    }

    /**
     * 获取下一流程节点
     *
     * @param auditProcessConfigs 审核配置
     * @param currentProcessNode 当前流程节点
     * @return {@link AuditProcessConfig }
     */
    private AuditProcessConfig getAuditProcessConfig(List<AuditProcessConfig> auditProcessConfigs,
                                                     AuditProcessConfig currentProcessNode,
                                                     Map<String, AuditProcessAppoint> auditProcessAppointMap) {

        AuditProcessConfig config = auditProcessConfigs.stream()
                .filter(processConfig -> processConfig.getSort() > currentProcessNode.getSort())
                .findFirst()
                .orElse(null);
        if (config != null && !config.getAppointStatus()) {
            AuditProcessAppoint auditProcessAppoint = auditProcessAppointMap.get(config.getId());
            if (auditProcessAppoint != null) {
                config.setAppointUserId(auditProcessAppoint.getAuditUserId());
                config.setAppointUserName(auditProcessAppoint.getAuditUserName());
            }
        }

        return config;
    }
}
