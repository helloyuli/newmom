package com.cnatii.mom.third.config;

import feign.Request;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GuliFeignConfig {
    /**
     * 超时时间配置
     */
    @Bean
    public Request.Options options(){
        return new Request.Options(6000,6000000);
    }

}