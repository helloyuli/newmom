package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.SchedulingProductionClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 预排产数量 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_scheduling_production", contextId = "SchedulingProductionClient", fallback = SchedulingProductionClientFallback.class)
public interface SchedulingProductionClient {

}
