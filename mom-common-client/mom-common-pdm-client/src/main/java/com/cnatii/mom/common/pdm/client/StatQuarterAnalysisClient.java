package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.StatQuarterAnalysisClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 季度数据分析中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_stat_quarter_analysis", contextId = "StatQuarterAnalysisClient", fallback = StatQuarterAnalysisClientFallback.class)
public interface StatQuarterAnalysisClient {

}
