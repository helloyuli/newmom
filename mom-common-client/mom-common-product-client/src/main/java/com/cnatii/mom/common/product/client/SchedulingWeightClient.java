package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.SchedulingWeightClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 预排产权重 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_scheduling_weight", contextId = "SchedulingWeightClient", fallback = SchedulingWeightClientFallback.class)
public interface SchedulingWeightClient {

}
