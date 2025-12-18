package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PurchaseDetailRateClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 采购订单详情料率表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_purchase_detail_rate", contextId = "PurchaseDetailRateClient", fallback = PurchaseDetailRateClientFallback.class)
public interface PurchaseDetailRateClient {

}
