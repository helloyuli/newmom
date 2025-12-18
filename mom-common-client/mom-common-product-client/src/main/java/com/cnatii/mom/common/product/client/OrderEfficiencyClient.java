package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.OrderEfficiencyClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 订单时效信息 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_order_efficiency", contextId = "OrderEfficiencyClient", fallback = OrderEfficiencyClientFallback.class)
public interface OrderEfficiencyClient {

}
