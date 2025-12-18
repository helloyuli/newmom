package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.LineUsageProcessItemClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 线用量工序明细 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_line_usage_process_item", contextId = "LineUsageProcessItemClient", fallback = LineUsageProcessItemClientFallback.class)
public interface LineUsageProcessItemClient {

}
