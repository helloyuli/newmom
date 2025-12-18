package com.cnatii.mom.common.account.dto.modify;

import lombok.Data;

/**
 * 角色详细信息删除
 *
 * @author WangY
 * @date 2024/03/11
 */
@Data
public class RoleDetailDeleteDto {

    /**
     * 角色权限主键
     * */
    private String roleId;

    /**
     * 菜单主键
     * */
    private String menuId;

}
