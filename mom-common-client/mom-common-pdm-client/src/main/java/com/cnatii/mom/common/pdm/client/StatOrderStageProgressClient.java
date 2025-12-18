package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.StatOrderStageProgressClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 订单阶段进度中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_stat_order_stage_progress", contextId = "StatOrderStageProgressClient", fallback = StatOrderStageProgressClientFallback.class)
public interface StatOrderStageProgressClient {

}
