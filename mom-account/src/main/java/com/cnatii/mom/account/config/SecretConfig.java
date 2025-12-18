package com.cnatii.mom.account.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

/**
 * The type Rsa config.
 *
 * @className: RsaConfig
 * @description: RSA配置类
 * @author: laiweifeng
 * @date: 2024 /9/10
 */
@Data
@Configuration
@RefreshScope
@ConfigurationProperties(prefix = "secret")
public class SecretConfig {
    /**
     * The AES Keys.
     */
    private String aesKey;

}
