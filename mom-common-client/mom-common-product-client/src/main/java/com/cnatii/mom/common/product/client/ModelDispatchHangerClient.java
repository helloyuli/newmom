package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelDispatchHangerClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 款式信息-车缝派工 服务类
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_dispatch_hanger", contextId = "ModelDispatchHangerClient", fallback = ModelDispatchHangerClientFallback.class)
public interface ModelDispatchHangerClient {

}
