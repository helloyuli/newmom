package com.cnatii.mom.account.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.account.entity.UserRole;
import com.cnatii.mom.common.account.dto.add.AccountUserRoleAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserRoleModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 用户角色权限表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
public interface UserRoleBiz extends IService<UserRole> {

    /**
     * 新增用户角色权限表信息
     *
     * @param addAccountUserRoleDto 新增用户角色权限表信息
     * @return 新增用户角色权限表信息
     */
    Boolean add(AccountUserRoleAddDto addAccountUserRoleDto);


    /**
     * 批量新增用户角色权限表信息
     *
     * @param addAccountUserRoleDtoList 批量新增用户角色权限表信息
     * @return 批量新增用户角色权限表信息
     */
    Boolean batchAdd(List<AccountUserRoleAddDto> addAccountUserRoleDtoList);


    /**
     * 更新用户角色权限表信息
     *
     * @param modifyAccountUserRoleDto 更新用户角色权限表信息
     * @return 更新用户角色权限表信息
     */
    Boolean update(AccountUserRoleModifyDto modifyAccountUserRoleDto);


    /**
     * 删除用户角色权限表信息
     *
     * @param id 用户角色权限表Id
     * @return 删除用户角色权限表信息
     */
    Boolean delete(String id);


    /**
     * 根据用户角色权限表ID查询用户角色权限表信息
     *
     * @param id 用户角色权限表ID
     * @return 根据用户角色权限表ID查询用户角色权限表信息
     */
    UserRole queryById(String id);


    /**
     * 根据条件查询用户角色权限表 信息
     *
     * @param queryAccountUserRoleDto 查询用户角色权限表dto
     * @return 用户角色权限表 信息
     */
    UserRole queryByModel(AccountUserRoleQueryDto queryAccountUserRoleDto);


    /**
     * 查询用户角色权限表列表（不分页）
     *
     * @param queryAccountUserRoleDto 查询用户角色权限表dto
     * @return 用户角色权限表列表
     */
    List<UserRole> queryList(AccountUserRoleQueryDto queryAccountUserRoleDto);


    /**
     * 分页查询用户角色权限表列表
     *
     * @param queryAccountUserRoleDto 查询用户角色权限表dto
     * @return 用户角色权限表列表
     */
    PageInfo<AccountUserRoleViewDto> queryAccountUserRolePage(AccountUserRoleQueryDto queryAccountUserRoleDto);


    /**
     * 查询用户列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AccountUserViewDto }>
     */
    List<AccountUserViewDto> queryUserList(AccountUserRoleQueryDto queryDto);
}
