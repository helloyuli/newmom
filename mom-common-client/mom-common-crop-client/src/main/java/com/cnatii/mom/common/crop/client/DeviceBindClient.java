package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.DeviceBindClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 设备绑定明细表 服务类
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_device_bind", contextId = "DeviceBindClient", fallback = DeviceBindClientFallback.class)
public interface DeviceBindClient {

}
