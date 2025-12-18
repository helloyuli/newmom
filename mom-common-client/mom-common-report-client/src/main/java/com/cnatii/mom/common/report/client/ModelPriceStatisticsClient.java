package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.ModelPriceStatisticsClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 货号工价统计表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_model_price_statistics", contextId = "ModelPriceStatisticsClient", fallback = ModelPriceStatisticsClientFallback.class)
public interface ModelPriceStatisticsClient {

}
