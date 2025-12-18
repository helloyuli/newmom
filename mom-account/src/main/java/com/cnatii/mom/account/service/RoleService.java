package com.cnatii.mom.account.service;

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
public interface RoleService {


    /**
     * 权限列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link AccountRoleViewDto}>
     */
    List<AccountRoleViewDto> queryList(AccountRoleQueryDto queryDto);


    /**
     * 权限分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link AccountRoleViewDto}>
     */
    PageInfo<AccountRoleViewDto> queryPage(AccountRoleQueryDto queryDto);

}
