package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.fallback.OrderAddQuantityClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 销售订单加数表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
@FeignClient(value = "${application.product.name}", path = "/remote/product_order_add_quantity", contextId = "OrderAddQuantityClient", fallback = OrderAddQuantityClientFallback.class)
public interface OrderAddQuantityClient {
                                                                                                                                                                                                                                                                    
}
