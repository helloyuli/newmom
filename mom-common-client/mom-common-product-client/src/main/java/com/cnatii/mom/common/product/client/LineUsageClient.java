package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.LineUsageClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 线用量 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_line_usage", contextId = "LineUsageClient", fallback = LineUsageClientFallback.class)
public interface LineUsageClient {

}
