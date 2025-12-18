package com.cnatii.mom.hanger.properties;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * 衣拿配置
 *
 * @author wdhcr
 */
@Data
@Component
@RefreshScope
@ConfigurationProperties(prefix = "ina")
public class InaProperties {

    /**
     * 调用衣拿url
     */
    private String apiUrl ;

    /**
     * 目前拿不到请求的ip, 因为anta环境现在使用的是k8s, 无法获取到真实的ip
     */
    private String requestIp ;

    /**
     * 工厂标识
     */
    private String site ;

    /**
     * 前缀ip
     */
    private String prefixIp ;

    /**
     * 图标api url
     */
    private String iconApiUrl ;

    /**
     * 存储api url
     */
    private String storageApiUrl ;

}
