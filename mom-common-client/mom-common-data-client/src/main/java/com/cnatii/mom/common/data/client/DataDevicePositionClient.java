package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataDevicePositionClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 设备位置表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/devicePosition", contextId = "DataDevicePositionClient", fallback = DataDevicePositionClientFallback.class)
public interface DataDevicePositionClient {

}
