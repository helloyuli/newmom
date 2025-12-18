package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.StatAnnualStatisticsClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 研发年度统计中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_stat_annual_statistics", contextId = "StatAnnualStatisticsClient", fallback = StatAnnualStatisticsClientFallback.class)
public interface StatAnnualStatisticsClient {

}
