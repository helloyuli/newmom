package com.cnatii.mom.third.thirdparty.aop;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

/**
 * @className: AopConfig
 * @description: AopConfig 配置类
 * @author: zhuangwj
 * @date: 2025/9/28
 **/
@Data
@Configuration
@RefreshScope
@ConfigurationProperties(prefix = "thirdparty.aop")
public class AopConfig {

	private String url;

	private String mdmKey;

	private String appCode;

	private String appKey;

	private String appSecret;

}
