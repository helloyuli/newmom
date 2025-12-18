package com.cnatii.mom.auth.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

/**
 * iam配置
 *
 * @author zhuangwj
 */
@Data
@Configuration
@RefreshScope
@ConfigurationProperties(prefix = "iam")
public class IamConfigProperties {
    /**
     * IAM客户端id
     */
    private String clientId;
    /**
     * IAM客户端公钥
     */
    private String publicKey;
    /**
     * IAM客户端密钥
     */
    private String clientSecret;
    /**
     * IAM基地址
     */
    private String iamBaseUrl;
    /**
     * 内网Web
     */
    private String redirectUrlWebInternal;
    /**
     * pad
     */
    private String redirectUrlPad;
    /**
     * winForm
     */
    private String redirectUrlWinForm;
    /**
     * 外网Web
     */
    private String redirectUrlWebExternal;
    /**
     * 移动端
     */
    private String redirectUrlApp;
    /**
     * 是否开启本地登录
     */
    private Boolean localLogin = false;
    /**
     * 是否开启本地密码登录
     */
    private Boolean localPasswordLogin = true;
}
