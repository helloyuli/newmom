package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DeviceTypeThreadClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 设备类型线材配置表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_device_type_thread", contextId = "DeviceTypeThreadClient", fallback = DeviceTypeThreadClientFallback.class)
public interface DeviceTypeThreadClient {

}
