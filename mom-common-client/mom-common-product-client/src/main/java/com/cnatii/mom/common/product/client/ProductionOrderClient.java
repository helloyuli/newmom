package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.fallback.ProductionOrderClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 生产订单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@FeignClient(value = "${application.product.name}", path = "/remote/product_production_order", contextId = "ProductionOrderClient", fallback = ProductionOrderClientFallback.class)
public interface ProductionOrderClient {
                                                                                                                                                                                                                                                                    
}
