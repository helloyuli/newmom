package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductTransferPlanClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 转款计划表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_transfer_plan", contextId = "ProductTransferPlanClient", fallback = ProductTransferPlanClientFallback.class)
public interface ProductTransferPlanClient {

}
