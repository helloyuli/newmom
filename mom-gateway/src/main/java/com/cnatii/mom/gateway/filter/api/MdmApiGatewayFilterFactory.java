package com.cnatii.mom.gateway.filter.api;

import cn.hutool.core.date.DateUtil;
import com.alibaba.nacos.common.utils.StringUtils;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.gateway.constant.GatewayConstant;
import com.cnatii.mom.gateway.utils.ThreeDes;
import com.cnatii.mom.gateway.utils.WebFluxUtils;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractNameValueGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

/**
 * @className: MdmApiGatewayFilterFactory
 * @description: MDM 过滤器
 * @author: laiweifeng
 * @date: 2023/6/29
 **/
@Component
public class MdmApiGatewayFilterFactory extends AbstractNameValueGatewayFilterFactory {

    private static final String MDM_API = "mdm";


    @Override
    public GatewayFilter apply(NameValueConfig config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();
            ServerHttpRequest.Builder mutate = request.mutate();
            exchange.getAttributes().put(GatewayConstant.HEADER_CLIENT, MDM_API);
            String token = WebFluxUtils.getHeaderValue(exchange, "token");
            if (StringUtils.isBlank(token)) {
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return Mono.empty();
            }
            String encString = ThreeDes.getEncString(config.getName() + DateUtil.today(), config.getValue());
            if (!token.equals(encString)) {
                return WebFluxUtils.response(exchange,
                        RestResult.fail("MDM 验签失败"));
            }
            removeHeader(mutate, GatewayConstant.HEADER_TOKEN);
            return chain.filter(exchange.mutate().request(mutate.build()).build());
        };
    }

    private void removeHeader(ServerHttpRequest.Builder mutate, String name) {
        mutate.headers(httpHeaders -> httpHeaders.remove(name)).build();
    }
}
