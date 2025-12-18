package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.ProcessFlowLogClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 款式工序流日志表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_process_flow_log", contextId = "ProcessFlowLogClient", fallback = ProcessFlowLogClientFallback.class)
public interface ProcessFlowLogClient {

}
