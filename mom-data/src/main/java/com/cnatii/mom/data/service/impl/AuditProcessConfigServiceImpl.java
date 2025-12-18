package com.cnatii.mom.data.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountRoleClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessAppointQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.enums.data.AuditProcessConfigEnum;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.data.biz.AuditProcessAppointBiz;
import com.cnatii.mom.data.biz.AuditProcessConfigBiz;
import com.cnatii.mom.data.entity.AuditProcessAppoint;
import com.cnatii.mom.data.entity.AuditProcessConfig;
import com.cnatii.mom.data.mapper.AuditProcessConfigMapper;
import com.cnatii.mom.data.service.AuditProcessConfigService;
import com.cnatii.mom.data.vo.output.AuditProcessAppointGetVo;
import com.cnatii.mom.data.vo.output.AuditProcessConfigGetNewVo;
import com.cnatii.mom.data.vo.output.AuditProcessConfigGetVo;
import com.cnatii.mom.data.vo.query.AuditProcessConfigQueryVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * <p>
 * 审核流程配置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@Service
public class AuditProcessConfigServiceImpl implements AuditProcessConfigService {


    @Resource
    private AuditProcessConfigBiz auditProcessConfigBiz;

    @Resource
    private AccountRoleClient accountRoleClient;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private AuditProcessAppointBiz appointBiz;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    /**
     * 根据流程类型查询审核流程配置表
     *
     * @param queryAuditProcessConfigDto 查询参数
     * @return 审核流程配置表
     */
    @Override
    public AuditProcessConfigGetNewVo queryAuditProcessByType(AuditProcessConfigQueryDto queryAuditProcessConfigDto) {

        //校验流程配置
        if (StrUtil.isBlank(queryAuditProcessConfigDto.getProcessType())){
            throw new ServiceException("流程类型不能为空:processType");
        }

        //返回数据
        AuditProcessConfigGetNewVo configGetNewVo = new AuditProcessConfigGetNewVo();
        configGetNewVo.setProcessType(queryAuditProcessConfigDto.getProcessType());
        configGetNewVo.setProcessTypeName(AuditProcessConfigEnum.getNameByCode(queryAuditProcessConfigDto.getProcessType()));

        //查询流程配置数据
        AuditProcessConfigQueryDto processConfigQueryDto = AuditProcessConfigQueryDto.builder().processType(queryAuditProcessConfigDto.getProcessType()).build();
        processConfigQueryDto.setSortColumn("+sort");
        List<AuditProcessConfig> auditProcessConfigs = auditProcessConfigBiz.queryList(processConfigQueryDto);
        if (CollUtil.isEmpty(auditProcessConfigs)){
            return configGetNewVo;
        }
        //审核状态
        configGetNewVo.setAuditFlag(auditProcessConfigs.get(0).getAuditFlag());

        // 提取对应人员角色
        List<String> accountRoleIdList = auditProcessConfigs.stream().map(AuditProcessConfig::getAccountRoleId).toList();
        List<AccountUserRoleViewDto> accountUserRoleViewDtoList = accountUserRoleClient
                .queryList(AccountUserRoleQueryDto.builder().roleIdList(accountRoleIdList).build());
        Map<String, List<AccountUserRoleViewDto>> accountUserRoleGruop = new HashMap<>();
        if (CollUtil.isNotEmpty(accountUserRoleViewDtoList)) {
            accountUserRoleGruop = accountUserRoleViewDtoList.stream().collect(Collectors.groupingBy(AccountUserRoleViewDto::getRoleId));
        }

        //流程配置处理
        List<AuditProcessConfigGetVo> auditProcessConfigGetVos = AuditProcessConfigMapper.INSTANCE.entityList2VoList(auditProcessConfigs);
        Map<String, List<AccountUserRoleViewDto>> finalAccountUserRoleGruop = accountUserRoleGruop;
        auditProcessConfigGetVos.forEach(auditProcessConfigGetVo -> {
            auditProcessConfigGetVo.setKey(auditProcessConfigGetVo.getId());
            //指定人员状态
            auditProcessConfigGetVo.setAppointStatusName(auditProcessConfigGetVo.getAppointStatus() != null && auditProcessConfigGetVo.getAppointStatus() ? "是" : "否");
            //审核类型
            auditProcessConfigGetVo.setAuditTypeName(auditProcessConfigGetVo.getAuditType() != null && auditProcessConfigGetVo.getAuditType() ? "或签" : "会签");

            // 审核人列表
            if (StrUtil.isNotBlank(auditProcessConfigGetVo.getAppointUserId())) {
                auditProcessConfigGetVo.setAppointUserIdList(Arrays.asList(auditProcessConfigGetVo.getAppointUserId().split(",")));
            }

            // 角色人员下拉
            setPullDownData(auditProcessConfigGetVo, finalAccountUserRoleGruop);

            //提醒方式穿换一下给前端
            if (StrUtil.isNotBlank(auditProcessConfigGetVo.getReminderMethod())){
                auditProcessConfigGetVo.setReminderMethodList(JSON.parseArray(auditProcessConfigGetVo.getReminderMethod(), String.class));
                String reminderMethod = auditProcessConfigGetVo.getReminderMethodList().stream().map(m -> Channel.getNameByCode(Integer.valueOf(m))).collect(Collectors.joining(","));
                auditProcessConfigGetVo.setReminderMethod(reminderMethod);
            }
        });

        configGetNewVo.setAuditProcessConfigList(auditProcessConfigGetVos);
        return configGetNewVo;
    }

    /**
     *  设置角色人员下拉
     *
     * @param auditProcessConfigGetVo 审批
     * @param finalAccountUserRoleGruop 角色人员
     */
    private void setPullDownData(AuditProcessConfigGetVo auditProcessConfigGetVo, Map<String, List<AccountUserRoleViewDto>> finalAccountUserRoleGruop) {
        JSONObject options = new JSONObject();
        List<AccountUserRoleViewDto> userRoleViewDtoList = finalAccountUserRoleGruop.get(auditProcessConfigGetVo.getAccountRoleId());
        if (CollUtil.isNotEmpty(userRoleViewDtoList)) {
            List<Map<String, Object>> roleUserList = userRoleViewDtoList.stream()
                    .map(userRoleViewDto -> {
                        Map<String, Object> roleUser = new HashMap<>(3);
                        roleUser.put("value", userRoleViewDto.getUserId());
                        roleUser.put("label", userRoleViewDto.getUserName());
                        return roleUser;
                    })
                    .collect(Collectors.toList());

            options.put("options", roleUserList);
            if (!auditProcessConfigGetVo.getAppointStatus()) {
                options.put("disabled", true);
            } else {
                options.put("disabled", false);
            }
        } else {
            // 空列表处理
            options.put("options", new ArrayList<>());
        }
        auditProcessConfigGetVo.setAppointUserIdList_cellConfig(options);
    }


    /**
     * 保存或编辑流程配置(安装流程配置类型编辑)
     *
     * @param auditProcessConfig 审批
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean saveOrUpdateByProcessType(AuditProcessConfigGetNewVo auditProcessConfig) {
        if (StrUtil.isBlank(auditProcessConfig.getProcessType())) {
            throw new ServiceException("流程配置为空");
        }

        //删除全部审核流程配置
        //查询流程配置数据
        AuditProcessConfigQueryDto processConfigQueryDto = AuditProcessConfigQueryDto.builder().processType(auditProcessConfig.getProcessType()).build();
        List<AuditProcessConfig> auditProcessConfigs = auditProcessConfigBiz.queryList(processConfigQueryDto);

        //清空该流程配置数据
        if (CollUtil.isEmpty(auditProcessConfig.getAuditProcessConfigList()) && CollUtil.isNotEmpty(auditProcessConfigs)) {
            //删除全部审核流程配置
            auditProcessConfigBiz.removeBatchByIds(auditProcessConfigs);
            return true;
        }

        List<AuditProcessConfigGetVo> auditProcessConfigList = auditProcessConfig.getAuditProcessConfigList();
        //查询角色
        Map<String, String> roleName = getRoleName(auditProcessConfigList);
        //查询用户
        Map<String, String> userName = getUserName(auditProcessConfigList);
        //全部角色id
        List<String> checkRoleIdList = new ArrayList<String>();

        //删除配置id
        List<String> deleteConfigIdList;
        if (CollUtil.isNotEmpty(auditProcessConfigs)) {
            deleteConfigIdList = auditProcessConfigs.stream().map(AuditProcessConfig::getId).collect(Collectors.toList());
        } else {
            deleteConfigIdList = new ArrayList<>();
        }
        List<AuditProcessConfigAddDto> configAddDtos = new ArrayList<>();
        List<AuditProcessConfig> configUpdateList = new ArrayList<>();

        //排序
        AtomicInteger sortAtomic = new AtomicInteger(1);
        //添加或修改流程配置
        auditProcessConfigList.forEach(auditProcessConfigGetVo -> {
            //校验角色
            checkRoleIdList.add(auditProcessConfigGetVo.getAccountRoleId());
            auditProcessConfigGetVo.setReminderMethod(null);

            Map.Entry<String, String> strNameAndId = getStrNameAndId(auditProcessConfigGetVo.getAppointUserIdList(), userName);
            String nameStr = strNameAndId.getValue();
            String idStr = strNameAndId.getKey();
            if (StrUtil.isNotBlank(auditProcessConfigGetVo.getId())) {
                //已存在删除对应的 id
                deleteConfigIdList.remove(auditProcessConfigGetVo.getId());
                //更新数据
                updateAuditProcessConfig(auditProcessConfig, auditProcessConfigGetVo, configUpdateList, roleName, nameStr, idStr, sortAtomic);
            } else {
                //新增
                addAuditProcessConfig(auditProcessConfig, auditProcessConfigGetVo, roleName, nameStr, idStr, sortAtomic, configAddDtos);
            }
        });

        //校验角色数据
        if (CollUtil.isNotEmpty(checkRoleIdList) && checkRoleIdList.size() != new HashSet<>(checkRoleIdList).size()) {
            //角色重复
            throw new ServiceException("角色重复");
        }

        //更新数据
        boolean updateFlag = false;
        Boolean addFlag = false;
        Boolean delFlag = false;
        if (CollUtil.isNotEmpty(configUpdateList)) {
            updateFlag = auditProcessConfigBiz.updateBatchById(configUpdateList);
        }


        //新增数据
        if (CollUtil.isNotEmpty(configAddDtos)) {
            addFlag = auditProcessConfigBiz.batchAdd(configAddDtos);
        }

        //删除数据
        if (CollUtil.isNotEmpty(deleteConfigIdList)) {
            delFlag =  auditProcessConfigBiz.removeBatchByIds(deleteConfigIdList);
        }

        return updateFlag || addFlag || delFlag;
    }

    /**
     * 添加审核流程配置
     *
     * @param auditProcessConfig      配置
     * @param auditProcessConfigGetVo 审批
     * @param roleName                角色名称集合
     * @param nameStr                 名称集合
     * @param idStr                   id集合
     * @param sortAtomic              排序
     * @param configAddDtos           添加数据
     */
    private void addAuditProcessConfig(AuditProcessConfigGetNewVo auditProcessConfig, AuditProcessConfigGetVo auditProcessConfigGetVo, Map<String, String> roleName, String nameStr, String idStr, AtomicInteger sortAtomic, List<AuditProcessConfigAddDto> configAddDtos) {
        AuditProcessConfigAddDto processConfigAddDto = BeanUtil.copyProperties(auditProcessConfigGetVo, AuditProcessConfigAddDto.class);
        processConfigAddDto.setProcessType(auditProcessConfig.getProcessType());
        processConfigAddDto.setAccountRoleName(roleName.get(processConfigAddDto.getAccountRoleId()));

        if (processConfigAddDto.getAppointStatus()) {
            if (StrUtil.isBlank(nameStr) || StrUtil.isBlank(idStr)) {
                throw new ServiceException(auditProcessConfigGetVo.getAuditTypeName() + " ：对应角色请选择审批人");
            }
            processConfigAddDto.setAppointUserName(nameStr);
            processConfigAddDto.setAppointUserId(idStr);
        } else {
            processConfigAddDto.setAppointUserId("");
            processConfigAddDto.setAppointUserName("");
        }

        //提醒方式
        if (CollUtil.isNotEmpty(auditProcessConfigGetVo.getReminderMethodList())) {
            processConfigAddDto.setReminderMethod(JSON.toJSONString(auditProcessConfigGetVo.getReminderMethodList()));
        } else {
            processConfigAddDto.setReminderMethod("");
        }
        processConfigAddDto.setAuditFlag(auditProcessConfig.getAuditFlag());
        processConfigAddDto.setSort(sortAtomic.getAndIncrement());

        configAddDtos.add(processConfigAddDto);
    }

    /**
     * 更新流程配置
     *
     * @param auditProcessConfig      获取流程配置
     * @param auditProcessConfigGetVo 获取流程配置
     * @param configUpdateList        更新流程配置
     * @param roleName                角色名称
     * @param nameStr                 角色名称
     * @param idStr                   角色id
     * @param sortAtomic              排序
     */
    private void updateAuditProcessConfig(AuditProcessConfigGetNewVo auditProcessConfig, AuditProcessConfigGetVo auditProcessConfigGetVo, List<AuditProcessConfig> configUpdateList, Map<String, String> roleName, String nameStr, String idStr, AtomicInteger sortAtomic) {
        AuditProcessConfig processConfig = BeanUtil.copyProperties(auditProcessConfigGetVo, AuditProcessConfig.class);
        configUpdateList.add(processConfig);
        if (processConfig.getAppointStatus()) {
            processConfig.setAccountRoleName(roleName.get(processConfig.getAccountRoleId()));

            if (StrUtil.isBlank(nameStr) || StrUtil.isBlank(idStr)) {
                throw new ServiceException(auditProcessConfigGetVo.getAuditTypeName() + " ：对应角色请选择审批人");
            }
            processConfig.setAppointUserName(nameStr);
            processConfig.setAppointUserId(idStr);
        } else {
            processConfig.setAppointUserId("");
            processConfig.setAppointUserName("");
        }
        //提醒方式
        if (CollUtil.isNotEmpty(auditProcessConfigGetVo.getReminderMethodList())) {
            processConfig.setReminderMethod(JSON.toJSONString(auditProcessConfigGetVo.getReminderMethodList()));
        } else {
            processConfig.setReminderMethod("");
        }
        processConfig.setAuditFlag(auditProcessConfig.getAuditFlag());
        processConfig.setSort(sortAtomic.getAndIncrement());
    }

    /**
     * 获取角色名称
     *
     * @param auditProcessConfigList 配置列表
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getRoleName(List<AuditProcessConfigGetVo> auditProcessConfigList) {
        List<String> roleIdList = auditProcessConfigList.stream().map(AuditProcessConfigGetVo::getAccountRoleId).toList();
        List<AccountRoleViewDto> accountRoleViewDtoList = accountRoleClient.queryList(AccountRoleQueryDto.builder().idList(roleIdList).build());
        if (CollUtil.isEmpty(accountRoleViewDtoList)) {
            throw new ServiceException("角色不存在");
        }
        return accountRoleViewDtoList.stream().collect(Collectors.toMap(AccountRoleViewDto::getId, AccountRoleViewDto::getName, (k1, k2) -> k1));
    }

    /**
     * 获取用户名称
     *
     * @param auditProcessConfigList 配置列表
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getUserName(List<AuditProcessConfigGetVo> auditProcessConfigList) {
        List<String> userIdList = new ArrayList<>();
        auditProcessConfigList.forEach(config -> {
            if (CollUtil.isEmpty(config.getAppointUserIdList())) {
                return;
            }
            userIdList.addAll(config.getAppointUserIdList());
        });
        List<AccountUserViewDto> accountUserViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
        Map<String, String> userName = new HashMap<>();
        if (CollUtil.isNotEmpty(accountUserViewDtoList)) {
            userName.putAll(accountUserViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName, (k1, k2) -> k1)));
        }
        return userName;
    }

    /**
     * 获取审批人ID和name
     *
     * @param appointUserIdList 待审批人id
     * @param userName          待审批人nameMap
     * @return {@link Map.Entry }<{@link String }, {@link String }>
     */
    private Map.Entry<String, String> getStrNameAndId(List<String> appointUserIdList, Map<String, String> userName) {
        if (CollUtil.isEmpty(appointUserIdList)) {
            return new AbstractMap.SimpleEntry<>("", "");
        }

        List<Map.Entry<String, String>> validUsers = appointUserIdList.stream()
                .filter(userId -> StrUtil.isNotBlank(userId) && StrUtil.isNotBlank(userName.get(userId)))
                .map(userId -> new AbstractMap.SimpleEntry<>(userId, userName.get(userId)))
                .collect(Collectors.toList());

        if (CollUtil.isEmpty(validUsers)) {
            return new AbstractMap.SimpleEntry<>("", "");
        }

        String idStr = validUsers.stream()
                .map(Map.Entry::getKey)
                .collect(Collectors.joining(","));

        String nameStr = validUsers.stream()
                .map(Map.Entry::getValue)
                .collect(Collectors.joining(","));

        return new AbstractMap.SimpleEntry<>(idStr, nameStr);
    }


    /**
     * 校验查询未指定人员
     * @param queryVo
     * @return
     */
    @Override
    public String checkNotAppointProcess(AuditProcessConfigQueryVo queryVo) {
        //校验流程类型
        if (StrUtil.isBlank(queryVo.getProcessType()) || AuditProcessConfigEnum.getNameByCode(queryVo.getProcessType()) == null){
            throw new ServiceException("配置流程类型为空或不正确");
        }
        //查询流程配置
        String errorMessage = "不存在未指定人员角色";
        String successful = "存在未指定人员角色";
        List<AuditProcessConfig> auditProcessConfigs = auditProcessConfigBiz.queryList(AuditProcessConfigQueryDto.builder().auditFlag(true).processType(queryVo.getProcessType()).build());
        if (CollUtil.isEmpty(auditProcessConfigs)) {
            return errorMessage;
        }
        // 存在一种场景就是保存指定表之后，对应的业务接口报错了，然后又去提交了，这个时候就直接让前端调用业务接口
        if (StrUtil.isNotBlank(queryVo.getCorrelationId())) {
            List<AuditProcessAppoint> auditProcessAppoints = appointBiz
                    .queryList(AuditProcessAppointQueryDto.builder().correlationId(queryVo.getCorrelationId()).build());
            if (CollUtil.isNotEmpty(auditProcessAppoints)) {
                return errorMessage;
            }
        }

        //校验是否有不指定人员角色
        //有没有指定用户的角色
        boolean match = auditProcessConfigs.stream().anyMatch(auditProcessConfig -> !auditProcessConfig.getAppointStatus());
        if (match){
            return successful;
        } else {
            return errorMessage;
        }

    }


    /**
     * 查询未指定人员
     * @param queryVo
     * @return
     */
    @Override
    public List<AuditProcessAppointGetVo> queryNotAppointProcess(AuditProcessConfigQueryVo queryVo) {
        //校验流程类型
        if (StrUtil.isBlank(queryVo.getProcessType()) || AuditProcessConfigEnum.getNameByCode(queryVo.getProcessType()) == null){
            throw new ServiceException("配置流程类型为空或不正确");
        }

        //校验业务主键
        if (StrUtil.isBlank(queryVo.getCorrelationId())){
            throw new ServiceException("业务主键必填:correlationId");
        }

        //校验是否保存过
        List<AuditProcessAppoint> auditProcessAppoints = appointBiz.queryList(AuditProcessAppointQueryDto.builder().correlationId(queryVo.getCorrelationId()).processType(queryVo.getProcessType()).build());
        if (CollUtil.isNotEmpty(auditProcessAppoints)){
            throw new ServiceException("已保存过指定人员");
        }

        //查询流程配置
        AuditProcessConfigQueryDto configQueryDto = AuditProcessConfigQueryDto.builder().appointStatus(false).auditFlag(true).processType(queryVo.getProcessType()).build();
        configQueryDto.setSortColumn("+sort");
        List<AuditProcessConfig> auditProcessConfigs = auditProcessConfigBiz.queryList(configQueryDto);
        if (CollUtil.isEmpty(auditProcessConfigs)){
            return null;
        }

        //返回审核角色处理
        List<AuditProcessAppointGetVo> appointGetVos = new ArrayList<>();
        for (AuditProcessConfig auditProcessConfig : auditProcessConfigs) {
            appointGetVos.add(AuditProcessAppointGetVo
                    .builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .auditProcessConfigId(auditProcessConfig.getId())
                    .processType(auditProcessConfig.getProcessType())
                    .correlationId(queryVo.getCorrelationId())
                    .accountRoleId(auditProcessConfig.getAccountRoleId())
                    .accountRoleName(auditProcessConfig.getAccountRoleName())
                    .build());
        }
        return appointGetVos;
    }
}
