package com.cnatii.mom.account.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.account.entity.Role;
import com.cnatii.mom.common.account.dto.add.AccountRoleAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountRoleModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 角色权限表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
public interface RoleBiz extends IService<Role> {

    /**
     * 新增角色权限表信息
     *
     * @param addAccountRoleDto 新增角色权限表信息
     * @return 新增角色权限表信息
     */
    Boolean add(AccountRoleAddDto addAccountRoleDto);


    /**
     * 批量新增角色权限表信息
     *
     * @param addAccountRoleDtoList 批量新增角色权限表信息
     * @return 批量新增角色权限表信息
     */
    Boolean batchAdd(List<AccountRoleAddDto> addAccountRoleDtoList);


    /**
     * 更新角色权限表信息
     *
     * @param modifyAccountRoleDto 更新角色权限表信息
     * @return 更新角色权限表信息
     */
    Boolean update(AccountRoleModifyDto modifyAccountRoleDto);


    /**
     * 删除角色权限表信息
     *
     * @param id 角色权限表Id
     * @return 删除角色权限表信息
     */
    Boolean delete(String id);


    /**
     * 根据角色权限表ID查询角色权限表信息
     *
     * @param id 角色权限表ID
     * @return 根据角色权限表ID查询角色权限表信息
     */
    Role queryById(String id);


    /**
     * 根据条件查询角色权限表 信息
     *
     * @param queryAccountRoleDto 查询角色权限表dto
     * @return 角色权限表 信息
     */
    Role queryByModel(AccountRoleQueryDto queryAccountRoleDto);


    /**
     * 查询角色权限表列表（不分页）
     *
     * @param queryAccountRoleDto 查询角色权限表dto
     * @return 角色权限表列表
     */
    List<Role> queryList(AccountRoleQueryDto queryAccountRoleDto);


    /**
     * 查询删除列表
     *
     * @param queryAccountRoleDto 查询帐户角色dto
     * @return {@link List }<{@link Role }>
     */
    List<Role> queryDeleteList(AccountRoleQueryDto queryAccountRoleDto);


    /**
     * 分页查询角色权限表列表
     *
     * @param queryAccountRoleDto 查询角色权限表dto
     * @return 角色权限表列表
     */
    PageInfo<AccountRoleViewDto> queryAccountRolePage(AccountRoleQueryDto queryAccountRoleDto);

}
