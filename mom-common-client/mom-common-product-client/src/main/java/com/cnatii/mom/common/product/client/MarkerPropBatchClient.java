package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.MarkerPropBatchClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 唛架配比批次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productMarkerPropBatch", contextId = "MarkerPropBatchClient", fallback = MarkerPropBatchClientFallback.class)
public interface MarkerPropBatchClient {

}
