package com.cnatii.mom.gateway.config;

import io.netty.channel.ChannelOption;
import org.springframework.boot.autoconfigure.web.ServerProperties;
import org.springframework.boot.autoconfigure.web.reactive.ReactiveWebServerFactoryCustomizer;
import org.springframework.boot.web.embedded.netty.NettyReactiveWebServerFactory;
import org.springframework.boot.web.reactive.server.ConfigurableReactiveWebServerFactory;
import org.springframework.stereotype.Component;

/**
 * Netty服务器通道选项自定义配置
 * 解决tcp连接不会自动断开导致文件句柄过多的问题
 */
@Component
public class NettyServerChannelOptionCustomization extends ReactiveWebServerFactoryCustomizer {

    public NettyServerChannelOptionCustomization(ServerProperties serverProperties) {
        super(serverProperties);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void customize(ConfigurableReactiveWebServerFactory factory) {
        super.customize(factory);
        NettyReactiveWebServerFactory nettyFactory = (NettyReactiveWebServerFactory) factory;
        nettyFactory.setResourceFactory(null);
        nettyFactory.addServerCustomizers(server -> server
                .tcpConfiguration(tcpServer -> tcpServer.childOption(ChannelOption.SO_KEEPALIVE, true)));
    }
}
