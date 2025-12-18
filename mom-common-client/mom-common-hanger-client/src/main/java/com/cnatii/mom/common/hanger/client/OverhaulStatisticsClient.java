package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.OverhaulStatisticsClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 吊挂返修处理统计表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_overhaul_statistics", contextId = "com.cnatii.mom.common.hanger.client.OverhaulStatisticsClient", fallback = OverhaulStatisticsClientFallback.class)
public interface OverhaulStatisticsClient {

}
