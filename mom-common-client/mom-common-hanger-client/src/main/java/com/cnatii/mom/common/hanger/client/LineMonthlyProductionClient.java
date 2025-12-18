package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.LineMonthlyProductionClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 吊挂产线月计划产值表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_line_monthly_production", contextId = "LineMonthlyProductionClient", fallback = LineMonthlyProductionClientFallback.class)
public interface LineMonthlyProductionClient {

}
