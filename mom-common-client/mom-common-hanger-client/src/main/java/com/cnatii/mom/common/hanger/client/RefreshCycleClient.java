package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.RefreshCycleClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 衣架周期检测表 服务类
 * </p>
 *
 * @author csy
 * @since 2024-01-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/refreshCycle", contextId = "RefreshCycleClient", fallback = RefreshCycleClientFallback.class)
public interface RefreshCycleClient {

}
