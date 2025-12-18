package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.SchedulingPlanClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 排产计划主表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_scheduling_plan", contextId = "SchedulingPlanClient", fallback = SchedulingPlanClientFallback.class)
public interface SchedulingPlanClient {

}
