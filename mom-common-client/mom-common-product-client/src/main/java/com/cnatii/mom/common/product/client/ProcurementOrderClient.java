package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProcurementOrderClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 采购销售订单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_procurement_order", contextId = "ProcurementOrderClient", fallback = ProcurementOrderClientFallback.class)
public interface ProcurementOrderClient {

}
