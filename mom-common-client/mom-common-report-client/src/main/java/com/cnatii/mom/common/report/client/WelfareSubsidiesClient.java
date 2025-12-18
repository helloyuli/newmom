package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.WelfareSubsidiesClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 固定薪及非福利性补贴 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_welfare_subsidies", contextId = "WelfareSubsidiesClient", fallback = WelfareSubsidiesClientFallback.class)
public interface WelfareSubsidiesClient {

}
