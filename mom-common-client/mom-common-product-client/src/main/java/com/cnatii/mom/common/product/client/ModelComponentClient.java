package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelComponentClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 款式基础信息-部件表 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_component", contextId = "ModelComponentClient", fallback = ModelComponentClientFallback.class)
public interface ModelComponentClient {

}
