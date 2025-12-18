package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductBiweeklyPlanClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 双周计划表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_biweekly_plan", contextId = "ProductBiweeklyPlanClient", fallback = ProductBiweeklyPlanClientFallback.class)
public interface ProductBiweeklyPlanClient {

}
