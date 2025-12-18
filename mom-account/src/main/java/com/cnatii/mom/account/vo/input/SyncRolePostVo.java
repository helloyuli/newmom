package com.cnatii.mom.account.vo.input;

import com.cnatii.mom.common.account.dto.view.*;
import lombok.Data;

import java.util.List;

/**
 * 同步角色请求对象
 *
 * @author WangY
 * @date 2024/07/31
 */
@Data
public class SyncRolePostVo {


    /**
     * 角色添加列表
     */
    private List<AccountRoleViewDto> roleAddList;

    /**
     * 角色更新列表
     */
    private List<AccountRoleViewDto> roleUpdateList;

    /**
     * 用户角色添加列表
     */
    private List<AccountUserRoleViewDto> userRoleAddList;

    /**
     * 用户角色更新列表
     */
    private List<AccountUserRoleViewDto> userRoleUpdateList;

    /**
     * 角色详细信息添加列表
     */
    private List<AccountRoleDetailViewDto> roleDetailAddList;

    /**
     * 角色详细信息更新列表
     */
    private List<AccountRoleDetailViewDto> roleDetailUpdateList;

    /**
     * 角色详细信息按钮添加列表
     */
    private List<RoleDetailButtonViewDto> roleDetailButtonAddList;

    /**
     * 角色详细信息按钮更新列表
     */
    private List<RoleDetailButtonViewDto> roleDetailButtonUpdateList;

    /**
     * 角色详细信息列添加列表
     */
    private List<RoleDetailColumnViewDto> roleDetailColumnAddList;

    /**
     * 角色详细信息列更新列表
     */
    private List<RoleDetailColumnViewDto> roleDetailColumnUpdateList;
}
