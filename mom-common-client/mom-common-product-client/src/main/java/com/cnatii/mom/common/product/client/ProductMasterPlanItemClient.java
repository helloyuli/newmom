package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductMasterPlanItemClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 主计划表订单明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_master_plan_item", contextId = "ProductMasterPlanItemClient", fallback = ProductMasterPlanItemClientFallback.class)
public interface ProductMasterPlanItemClient {

}
