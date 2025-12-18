package com.cnatii.mom.account.service;

import cn.hutool.json.JSONObject;
import com.cnatii.mom.account.entity.UserRole;
import com.cnatii.mom.common.account.dto.add.AccountUserRoleAddDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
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
public interface UserRoleService {


    /**
     * 更新权限过期时间
     *
     * @param accountUserRoleAddDto 帐户用户角色添加dto
     * @return {@link Boolean}
     */
    Boolean updateExpireTime(AccountUserRoleAddDto accountUserRoleAddDto);


    /**
     * 关联单独用户
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean associationLoneUser(AccountUserRoleAddDto addDto);

    /**
     * 关联员工
     *
     * @param roleId
     * @param userIdList
     * @return
     */
    Boolean associationUser(String roleId, List<String> userIdList);

    /**
     * 删除用户角色
     *
     * @param roleId 角色id
     * @param userId 用户id
     * @return {@link Boolean}
     */
    Boolean removeUserRole(String roleId, String userId);


    /**
     * 分页查询用户权限详情
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link AccountUserRoleViewDto}>
     */
    PageInfo<AccountUserRoleViewDto> queryPage(AccountUserRoleQueryDto queryDto);


    /**
     * 一键续期权限
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean batchExtendRoleExpireTime(AccountUserRoleAddDto addDto);

    /**
     * 查询用户角色权限表列表（不分页）
     *
     * @param queryAccountUserRoleDto 查询dto
     * @return {@link List }<{@link UserRole }>
     */
    List<AccountUserRoleViewDto> queryList(AccountUserRoleQueryDto queryAccountUserRoleDto);

    /**
     * 通过权限查询用户下拉
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link JSONObject }>
     */
    List<JSONObject> optionsUserByRole(AccountUserRoleQueryDto queryDto);
}
