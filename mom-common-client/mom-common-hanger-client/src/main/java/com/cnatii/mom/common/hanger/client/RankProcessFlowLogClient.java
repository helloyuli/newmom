package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.RankProcessFlowLogClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 款式工序流日志表 服务类
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_rank_process_flow_log", contextId = "RankProcessFlowLogClient", fallback = RankProcessFlowLogClientFallback.class)
public interface RankProcessFlowLogClient {

}
