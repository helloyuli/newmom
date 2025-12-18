package com.cnatii.mom.auth.domain.vo;

import lombok.Data;

/**
 * 登录配置
 *
 * @author zhujie
 */
@Data
public class AuthConfigVo {
    /**
     * 是否开启本地登录
     */
    private Boolean localLogin;
    /**
     * 登录地址
     */
    private String loginUrl;
}
