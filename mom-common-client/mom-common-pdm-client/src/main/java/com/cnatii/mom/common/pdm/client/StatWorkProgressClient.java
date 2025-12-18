package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.StatWorkProgressClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 工作进度统计中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_stat_work_progress", contextId = "StatWorkProgressClient", fallback = StatWorkProgressClientFallback.class)
public interface StatWorkProgressClient {

}
