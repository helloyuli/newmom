package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.StationOrbitClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 吊挂站位轨道配置 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_station_orbit", contextId = "StationOrbitClient", fallback = StationOrbitClientFallback.class)
public interface StationOrbitClient {

}
