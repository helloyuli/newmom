package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.fallback.ProductionOrderDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 生产订单详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@FeignClient(value = "${application.product.name}", path = "/remote/product_production_order_detail", contextId = "ProductionOrderDetailClient", fallback = ProductionOrderDetailClientFallback.class)
public interface ProductionOrderDetailClient {
                                                                                                                                                                                                                                                                    
}
