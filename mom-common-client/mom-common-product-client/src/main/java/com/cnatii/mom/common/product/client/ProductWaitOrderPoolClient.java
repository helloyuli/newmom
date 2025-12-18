package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductWaitOrderPoolClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 待排产订单池主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_wait_order_pool", contextId = "ProductWaitOrderPoolClient", fallback = ProductWaitOrderPoolClientFallback.class)
public interface ProductWaitOrderPoolClient {

}
