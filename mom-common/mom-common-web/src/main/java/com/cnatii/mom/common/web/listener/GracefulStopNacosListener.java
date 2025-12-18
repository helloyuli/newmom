package com.cnatii.mom.common.web.listener;

import com.alibaba.cloud.nacos.registry.NacosAutoServiceRegistration;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(Integer.MIN_VALUE)
@Slf4j
public class GracefulStopNacosListener implements ApplicationListener<ContextClosedEvent> {
    @Resource
    private NacosAutoServiceRegistration nacosAutoServiceRegistration;

    @SneakyThrows
    @Override
    public void onApplicationEvent(ContextClosedEvent event) {
        log.info("应用停止事件开始");
        if (nacosAutoServiceRegistration.isRunning()) {
            nacosAutoServiceRegistration.stop();
            log.info("NacosAutoServiceRegistration stop");
            Thread.sleep(1000L * 30L);
        }
        log.info("应用停止事件结束");
    }
}
