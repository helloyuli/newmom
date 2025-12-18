package com.cnatii.mom.auth.domain.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 登录验证信息
 *
 * @author Michelle.Chung
 */
@Data
public class LoginVo {

    /**
     * 授权令牌
     */
    @JsonProperty("access_token")
    private String accessToken;

    /**
     * 刷新令牌
     */
    @JsonProperty("refresh_token")
    private String refreshToken;

    /**
     * 授权令牌 access_token 的有效期
     */
    @JsonProperty("expire_in")
    private Long expireIn;

    /**
     * 刷新令牌 refresh_token 的有效期
     */
    @JsonProperty("refresh_expire_in")
    private Long refreshExpireIn;

    /**
     * 应用id
     */
    @JsonProperty("client_id")
    private String clientId;

    /**
     * 令牌权限
     */
    private String scope;

    /**
     * 用户ID
     */
    private String openid;
    /**
     * 用户账号
     */
    private String userName;
    /**
     * 用户名称
     */
    private String nickname;
    /**
     * 租户
     */
    private String tenantId;
    /**
     * 租户
     */
    private String tenantName;
    /**
     * 部门序号
     */
    private String deptId;
    /**
     * 部门名称
     */
    private String deptName;

}
