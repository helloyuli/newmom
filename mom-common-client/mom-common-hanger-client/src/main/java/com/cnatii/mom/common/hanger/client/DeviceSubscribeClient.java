package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.DeviceSubscribeClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 设备订阅表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/deviceSubscribe", contextId = "DeviceSubscribeClient", fallback = DeviceSubscribeClientFallback.class)
public interface DeviceSubscribeClient {

}
