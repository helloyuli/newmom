package com.cnatii.mom.account.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.account.biz.RoleBiz;
import com.cnatii.mom.account.biz.UserBiz;
import com.cnatii.mom.account.biz.UserRoleBiz;
import com.cnatii.mom.account.entity.Role;
import com.cnatii.mom.account.entity.User;
import com.cnatii.mom.account.entity.UserRole;
import com.cnatii.mom.account.mapper.UserRoleMapper;
import com.cnatii.mom.account.service.RoleLogService;
import com.cnatii.mom.account.service.UserRoleService;
import com.cnatii.mom.common.account.dto.add.AccountUserRoleAddDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.account.OperateType;
import com.cnatii.mom.common.enums.account.RoleExpireType;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 用户角色权限表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class UserRoleServiceImpl implements UserRoleService {

    private final UserRoleBiz biz;

    private final RoleLogService roleLogService;

    private final UserBiz userBiz;

    private final RoleBiz roleBiz;

    /**
     * 更新权限过期时间
     *
     * @param accountUserRoleAddDto 帐户用户角色添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateExpireTime(AccountUserRoleAddDto accountUserRoleAddDto) {


        biz.update(new LambdaUpdateWrapper<UserRole>()
                .set(UserRole::getRoleExpireTime, accountUserRoleAddDto.getRoleExpireTime())
                .eq(UserRole::getUserId, accountUserRoleAddDto.getUserId())
                .eq(UserRole::getRoleId, accountUserRoleAddDto.getRoleId()));

        //记录日志
        User user = userBiz.queryById(accountUserRoleAddDto.getUserId());
        Role role = roleBiz.queryById(accountUserRoleAddDto.getRoleId());

        roleLogService.initAndSave(role.getId(), OperateType.ROLE.getCode(), "员工(" + user.getName() + ")的权限(" + role.getName() + ")调整权限失效时间为(" + accountUserRoleAddDto.getRoleExpireTime().toString() + ")");

        return true;
    }

    /**
     * 关联单独用户
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean associationLoneUser(AccountUserRoleAddDto addDto) {
        addDto.setRoleExpireTime(LocalDateTimeUtil.offset(LocalDateTime.now(), 1, ChronoUnit.YEARS));
        //记录日志
        User user = userBiz.queryById(addDto.getUserId());
        Role role = roleBiz.queryById(addDto.getRoleId());

        roleLogService.initAndSave(role.getId(), OperateType.PERSON.getCode(), "员工(" + user.getName() + ")添加角色(" + role.getName() + ")");

        return biz.add(addDto);
    }

    @Override
    public Boolean associationUser(String roleId, List<String> userIdList) {
        //重复性校验
        List<UserRole> userRoles = biz.queryList(AccountUserRoleQueryDto.builder().roleId(roleId).build());
        if (CollUtil.isNotEmpty(userRoles)) {
            List<UserRole> existUserList = userRoles.stream().filter(i -> userIdList.contains(i.getUserId())).toList();
            if (CollUtil.isNotEmpty(existUserList)) {
                List<String> existUserIdList = existUserList.stream().map(UserRole::getUserId).distinct().toList();
                List<User> users = userBiz.queryList(AccountUserQueryDto.builder().idList(existUserIdList).build());
                throw new CheckedException("以下用户:" + users.stream().map(User::getName).collect(Collectors.joining(",")) + "已经拥有当前角色");
            }
        }

        List<AccountUserRoleAddDto> addList = new ArrayList<>();
        for (int i = 0; i < userIdList.size(); i++) {
            AccountUserRoleAddDto tmpAddVo = new AccountUserRoleAddDto();
            tmpAddVo.setTenantId(LoginHelper.getTenantId());
            tmpAddVo.setCreator(LoginHelper.getUserId());
            tmpAddVo.setUpdater(LoginHelper.getUserId());
            tmpAddVo.setRoleId(roleId);
            tmpAddVo.setUserId(userIdList.get(i));
            tmpAddVo.setRoleExpireTime(LocalDateTimeUtil.offset(LocalDateTime.now(), 1, ChronoUnit.YEARS));
            addList.add(tmpAddVo);
        }

        if (CollUtil.isNotEmpty(addList)) {
            return biz.batchAdd(addList);
        }
        //添加日志
        List<User> users = userBiz.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
        String userNameStr = null;
        if (CollUtil.isNotEmpty(users)) {
            userNameStr = users.stream().map(User::getName).collect(Collectors.joining(","));
        }
        Role role = roleBiz.queryById(roleId);
        //记录日志
        roleLogService.initAndSave(roleId, OperateType.PERSON.getCode(), "员工(" + userNameStr + ")添加角色(" + role.getName() + ")");

        return true;
    }

    @Override
    public Boolean removeUserRole(String roleId, String userId) {
        List<UserRole> userRoleList = biz.queryList(AccountUserRoleQueryDto.builder().roleId(roleId).eqUserId(userId).build());
        if (CollectionUtil.isEmpty(userRoleList)) {
            log.error("roleId:{}, userId:{}", roleId, userId);
            throw new ServiceException("用户和角色关联信息不存在");
        }
        UserRole e = userRoleList.iterator().next();

        //获取用户信息
        User user = userBiz.queryById(userId);
        //获取权限信息
        Role role = roleBiz.queryById(roleId);
        //记录日志
        roleLogService.initAndSave(roleId, OperateType.PERSON.getCode(), "用户(" + user.getName() + ")移除权限(" + role.getName() + ")");

        return biz.remove(new QueryWrapper<UserRole>().lambda().eq(UserRole::getId, e.getId()));
    }

    /**
     * 分页查询用户权限详情
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link AccountUserRoleViewDto}>
     */
    @Override
    public PageInfo<AccountUserRoleViewDto> queryPage(AccountUserRoleQueryDto queryDto) {
        initQuery(queryDto);
        PageInfo<AccountUserRoleViewDto> pageInfo = biz.queryAccountUserRolePage(queryDto);

        if (pageInfo != null) {
            initListResult(pageInfo.getList());
        }
        return pageInfo;
    }

    /**
     * 初始化查询条件
     *
     * @param queryDto 查询dto
     */
    private void initQuery(AccountUserRoleQueryDto queryDto) {
        if (queryDto.getRoleExpireType() != null) {
            if (RoleExpireType.ONE_MONTH.getCode().equals(queryDto.getRoleExpireType())) {
                queryDto.setRoleExpireTimeTo(LocalDateTimeUtil.offset(LocalDateTime.now(), 1, ChronoUnit.MONTHS));
            } else if (RoleExpireType.THREE_MONTH.getCode().equals(queryDto.getRoleExpireType())) {
                queryDto.setRoleExpireTimeTo(LocalDateTimeUtil.offset(LocalDateTime.now(), 3, ChronoUnit.MONTHS));
            } else if (RoleExpireType.SIX_MONTH.getCode().equals(queryDto.getRoleExpireType())) {
                queryDto.setRoleExpireTimeTo(LocalDateTimeUtil.offset(LocalDateTime.now(), 6, ChronoUnit.MONTHS));
            } else if (RoleExpireType.ONE_YEAR.getCode().equals(queryDto.getRoleExpireType())) {
                queryDto.setRoleExpireTimeTo(LocalDateTimeUtil.offset(LocalDateTime.now(), 1, ChronoUnit.YEARS));
            } else {
                throw new CheckedException("查询的参数非法");
            }
        }
    }


    /**
     * 一键续期权限
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean batchExtendRoleExpireTime(AccountUserRoleAddDto addDto) {
        //查询权限详情记录
        List<UserRole> userRoles = biz.queryList(AccountUserRoleQueryDto.builder().idList(addDto.getIdList()).build());
        if (CollUtil.isNotEmpty(userRoles)) {
            for (UserRole userRole : userRoles) {
                //续期一年
                userRole.setRoleExpireTime(LocalDateTimeUtil.offset(LocalDateTime.now(), 1, ChronoUnit.YEARS));
            }
            //更新到数据库
            biz.updateBatchById(userRoles);
        }

        return true;
    }


    /**
     * 查询用户角色权限表列表（不分页）
     *
     * @param queryAccountUserRoleDto 查询dto
     * @return {@link List }<{@link UserRole }>
     */
    @Override
    public List<AccountUserRoleViewDto> queryList(AccountUserRoleQueryDto queryAccountUserRoleDto) {
        List<UserRole> userRoles = biz.queryList(queryAccountUserRoleDto);
        if (CollUtil.isEmpty(userRoles)) {
            return null;
        }
        List<AccountUserRoleViewDto> userRoleViewDtos = UserRoleMapper.INSTANCE.entityList2ViewDtoList(userRoles);
        initListResult(userRoleViewDtos);

        return userRoleViewDtos;
    }

    /**
     * 通过权限查询用户下拉
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link JSONObject }>
     */
    @Override
    public List<JSONObject> optionsUserByRole(AccountUserRoleQueryDto queryDto) {
        List<AccountUserRoleViewDto> userRoleViewDtos = this.queryList(queryDto);
        if (CollUtil.isEmpty(userRoleViewDtos)) {
            return null;
        }
        List<JSONObject> jsonObjects = new ArrayList<>();
        for (AccountUserRoleViewDto userRoleViewDto : userRoleViewDtos) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.set("id", userRoleViewDto.getUserId());
            jsonObject.set("name", userRoleViewDto.getUserName());
            jsonObject.set("value", userRoleViewDto.getRoleId());
            jsonObjects.add(jsonObject);
        }

        return jsonObjects;
    }


    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void initListResult(List<AccountUserRoleViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {

            List<String> userIdList = list.stream().map(AccountUserRoleViewDto::getUserId).distinct().toList();
            Map<String, User> userMap = null;
            if (CollUtil.isNotEmpty(userIdList)) {
                List<User> users = userBiz.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
                if (CollUtil.isNotEmpty(users)) {
                    userMap = users.stream().collect(Collectors.toMap(User::getId, Function.identity()));
                }
            }

            List<String> roleIdList = list.stream().map(AccountUserRoleViewDto::getRoleId).distinct().toList();
            Map<String, Role> roleMap = null;
            if (CollUtil.isNotEmpty(roleIdList)) {
                List<Role> roles = roleBiz.queryList(AccountRoleQueryDto.builder().idList(roleIdList).build());
                if (CollUtil.isNotEmpty(roles)) {
                    roleMap = roles.stream().collect(Collectors.toMap(Role::getId, Function.identity()));
                }
            }

            for (AccountUserRoleViewDto viewDto : list) {
                if (CollUtil.isNotEmpty(userMap) && StrUtil.isNotBlank(viewDto.getUserId())) {
                    User user = userMap.get(viewDto.getUserId());
                    if (user != null) {
                        viewDto.setUserName(user.getName());
                        viewDto.setWorkNo(user.getWorkNo());
                    }
                }

                if (CollUtil.isNotEmpty(roleMap) && StrUtil.isNotBlank(viewDto.getRoleId())) {
                    Role role = roleMap.get(viewDto.getRoleId());
                    if (role != null) {
                        viewDto.setRoleName(role.getName());
                    }
                }
            }
        }
    }
}
