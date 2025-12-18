package com.cnatii.mom.common.core.domain.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Set;

/**
 * 用户信息
 *
 * @author ruoyi
 */
@Data
@NoArgsConstructor
public class LoginUserRole implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 用户ID
     */
    private String userId;
    /**
     * 工号
     */
    private String userWorkNo;

    /**
     * 角色权限
     */
    private Set<String> rolePermission;
    /**
     * 菜单权限
     */
    private Set<String> menuPermission;
    /**
     * 角色对象
     */
    private List<RoleDTO> roles;
    /**
     * 角色名称
     */
    private List<String> roleNames;
    /**
     * 所有拥有权限的接口(当前用户所拥有角色按钮的接口集合)
     * */
    private List<String> urlList;
    /**
     * 用户是否开启接口权限开关
     */
    private Integer urlRoleSwitch;
    /**
     * 菜单接口权限开关(0:不需要鉴权 1:需要鉴权 2:没有角色 3:有角色没菜单  4:有角色有菜单)
     */
    private Integer menuRoleSwitch;
}
