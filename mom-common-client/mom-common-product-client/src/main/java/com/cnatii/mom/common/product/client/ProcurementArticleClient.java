package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProcurementArticleClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 待采购订单货号表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_procurement_article", contextId = "ProcurementArticleClient", fallback = ProcurementArticleClientFallback.class)
public interface ProcurementArticleClient {

}
