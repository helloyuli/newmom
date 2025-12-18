package com.cnatii.mom.third.thirdparty.escm;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

/**
 * @className: EscmConfig
 * @description: Escm 配置信息
 * @author: zhuangwj
 * @date: 2021/7/13
 **/
@Data
@Configuration
@RefreshScope
@ConfigurationProperties(prefix = "thirdparty.escmbi")
public class EscmBIConfig {
    private String url;
    /**
     * 获取年度
     */
    private int yearNum;
    /**
     * 品牌
     */
    private String brandList;
}
