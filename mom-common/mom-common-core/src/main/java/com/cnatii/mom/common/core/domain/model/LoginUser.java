package com.cnatii.mom.common.core.domain.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户信息
 *
 * @author ruoyi
 */
@Data
@NoArgsConstructor
public class LoginUser implements Serializable {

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
     * 部门ID
     */
    private String deptId;

    /**
     * 用户类型
     */
    private String userType;

    /**
     * 用户客户端类型
     */
    private String userClientType;
    /**
     * 授权类型
     */
    private String grantType;

    /**
     * 用户名
     */
    private String username;

    /**
     * 用户昵称
     */
    private String nickname;

    /**
     * 密码
     */
    private String password;
    /**
     * 账号状态(0-正常,1-禁用,2-冻结)
     */
    private Integer status;

    /**
     * 是否部门负责人标识
     */
    private Byte leaderFlag;
    /**
     * 获取登录id
     */
    public String getLoginId() {
        if (userId == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        return userClientType + ":" + userId;
    }


//
//
//    /**
//     * 用户唯一标识
//     */
//    private String token;
//
//    /**
//     * 登录时间
//     */
//    private Long loginTime;
//
//    /**
//     * 过期时间
//     */
//    private Long expireTime;
//
//
//    /**
//     * 登录IP地址
//     */
//    private String ipaddr;
//
//    /**
//     * 登录地点
//     */
//    private String loginLocation;
//
//    /**
//     * 浏览器类型
//     */
//    private String browser;
//
//    /**
//     * 操作系统
//     */
//    private String os;
//
//    /**
//     * 菜单权限
//     */
//    private Set<String> menuPermission;
//
//    /**
//     * 角色权限
//     */
//    private Set<String> rolePermission;
//    /**
//     * 角色对象
//     */
//    private List<RoleDTO> roles;
//
//    /**
//     * 角色名称
//     */
//    private List<String> roleNames;
//    /**
//     * 站位编码
//     */
//    private String stationCode;
//
//
//    /**
//     * 所有拥有权限的接口(当前用户所拥有角色按钮的接口集合)
//     * */
//    private List<String> urlList;
//    /**
//     * 用户是否开启接口权限开关
//     */
//    private Integer urlRoleSwitch;
//
//
//    /**
//     * 菜单接口权限开关
//     */
//    private Integer menuRoleSwitch;
//
//    /**
//     * 打开菜单权限接口(需要验证的菜单下的接口集合)
//     */
//    List<String> openMenuUrlList;

}
