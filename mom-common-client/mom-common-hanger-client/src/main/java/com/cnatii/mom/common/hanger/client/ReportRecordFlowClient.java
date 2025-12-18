package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.ReportRecordFlowClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 线外单件流报工表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_report_record_flow", contextId = "ReportRecordFlowClient", fallback = ReportRecordFlowClientFallback.class)
public interface ReportRecordFlowClient {

}
