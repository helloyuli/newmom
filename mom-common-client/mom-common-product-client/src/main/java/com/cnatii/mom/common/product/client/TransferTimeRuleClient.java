package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.TransferTimeRuleClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 转款时间规则 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_transfer_time_rule", contextId = "TransferTimeRuleClient", fallback = TransferTimeRuleClientFallback.class)
public interface TransferTimeRuleClient {

}
