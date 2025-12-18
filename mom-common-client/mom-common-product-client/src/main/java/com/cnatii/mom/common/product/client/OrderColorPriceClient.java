package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.OrderColorPriceClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 销售订单颜色金额表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_order_color_price", contextId = "OrderColorPriceClient", fallback = OrderColorPriceClientFallback.class)
public interface OrderColorPriceClient {

}
