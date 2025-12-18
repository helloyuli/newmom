package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.CuttingPriceMaintainClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 裁剪单价维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_cutting_price_maintain", contextId = "CuttingPriceMaintainClient", fallback = CuttingPriceMaintainClientFallback.class)
public interface CuttingPriceMaintainClient {

}
