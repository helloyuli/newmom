package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.WarehsRulesClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 入库规则 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_warehs_rules", contextId = "WarehsRulesClient", fallback = WarehsRulesClientFallback.class)
public interface WarehsRulesClient {

}
