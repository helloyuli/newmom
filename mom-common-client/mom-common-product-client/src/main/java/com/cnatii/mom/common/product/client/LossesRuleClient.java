package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.LossesRuleClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 面料采购损耗 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_losses_rule", contextId = "LossesRuleClient", fallback = LossesRuleClientFallback.class)
public interface LossesRuleClient {

}
