package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductBiweeklyPlanDateClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 双周计划日期关联表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-17
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_biweekly_plan_date", contextId = "ProductBiweeklyPlanDateClient", fallback = ProductBiweeklyPlanDateClientFallback.class)
public interface ProductBiweeklyPlanDateClient {

}
