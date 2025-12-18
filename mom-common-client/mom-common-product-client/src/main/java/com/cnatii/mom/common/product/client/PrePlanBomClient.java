package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PrePlanBomClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 产前计划-bom 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_plan_bom", contextId = "PrePlanBomClient", fallback = PrePlanBomClientFallback.class)
public interface PrePlanBomClient {

}
