package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.LineUsageSummaryClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 线用量核算 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_line_usage_summary", contextId = "LineUsageSummaryClient", fallback = LineUsageSummaryClientFallback.class)
public interface LineUsageSummaryClient {

}
