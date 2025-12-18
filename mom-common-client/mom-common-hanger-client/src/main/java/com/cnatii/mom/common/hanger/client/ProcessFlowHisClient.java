package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.ProcessFlowHisClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 款式工序流-历史表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_process_flow_his", contextId = "ProcessFlowHisClient", fallback = ProcessFlowHisClientFallback.class)
public interface ProcessFlowHisClient {

}
