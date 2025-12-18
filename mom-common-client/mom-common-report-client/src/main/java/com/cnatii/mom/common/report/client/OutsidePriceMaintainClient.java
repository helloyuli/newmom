package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.OutsidePriceMaintainClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 线外工序单价维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_outside_price_maintain", contextId = "OutsidePriceMaintainClient", fallback = OutsidePriceMaintainClientFallback.class)
public interface OutsidePriceMaintainClient {

}
