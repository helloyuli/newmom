package com.cnatii.mom.account.service;

import com.cnatii.mom.common.account.dto.add.AccountRoleDetailAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountRoleDetailModifyDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailDeleteDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleDetailQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;

/**
 * <p>
 * 角色权限明细表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
public interface RoleDetailService {


    /**
     * 新增角色明细
     *
     * @param addDto 添加dto
     */
    void create(AccountRoleDetailAddDto addDto);


    /**
     * 权限明细
     *
     * @param roleDetailDeleteDto 角色详细信息删除dto
     * @return {@link Boolean}
     */
    void delete(RoleDetailDeleteDto roleDetailDeleteDto);


    /**
     * 按角色id查询菜单，按钮，显示列的权限主键
     *
     * @param queryDto 查询dto
     * @return {@link AccountRoleViewDto}
     */
    AccountRoleViewDto queryByRoleId(AccountRoleDetailQueryDto queryDto);
}
