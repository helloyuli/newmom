package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelDispatchClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 款式信息-派工 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_dispatch", contextId = "ModelDispatchClient", fallback = ModelDispatchClientFallback.class)
public interface ModelDispatchClient {

}
