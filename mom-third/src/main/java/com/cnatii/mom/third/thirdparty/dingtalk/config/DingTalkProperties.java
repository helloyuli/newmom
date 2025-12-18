package com.cnatii.mom.third.thirdparty.dingtalk.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @className: DingTalkConfig
 * @description:
 * @author: laiweifeng
 * @date: 2024/3/12
 **/
@Data
@Configuration
@ConfigurationProperties(prefix = "thirdparty.dingtalk")
public class DingTalkProperties {

	private String appKey;

	private String appSecret;

	private Long agentId;

	private String corpId;

	private String appId;

}
