package com.cnatii.mom.third.thirdparty.sap;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

/**
 * @className: SapConfig
 * @description: Sap 配置信息
 * @author: zhuangwj
 * @date: 2021/7/13
 **/
@Data
@Configuration
@ConfigurationProperties(prefix = "thirdparty.sap")
public class SapConfig {

    private String url;
    private String reqSysEvri;
    private String reqTarSys;
    private  String reqSrcSys;
}
