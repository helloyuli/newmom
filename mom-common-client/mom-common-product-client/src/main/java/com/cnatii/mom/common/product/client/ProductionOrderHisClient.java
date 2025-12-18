package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductionOrderHisClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 生产订单变更记录 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@FeignClient(value = "${application.product.name}", configuration = CustomErrorDecoder.class, path = "/remote/product_production_order_his", contextId = "ProductionOrderHisClient", fallback = ProductionOrderHisClientFallback.class)
public interface ProductionOrderHisClient {
                                                                                                                                                                                                                                                                    
}
