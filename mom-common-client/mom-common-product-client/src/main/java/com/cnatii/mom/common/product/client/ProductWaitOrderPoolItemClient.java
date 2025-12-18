package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductWaitOrderPoolItemClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 待排产订单池订单明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_wait_order_pool_item", contextId = "ProductWaitOrderPoolItemClient", fallback = ProductWaitOrderPoolItemClientFallback.class)
public interface ProductWaitOrderPoolItemClient {

}
