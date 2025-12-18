package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PrePlanReportRecordClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_plan_report_record", contextId = "PrePlanReportRecordClient", fallback = PrePlanReportRecordClientFallback.class)
public interface PrePlanReportRecordClient {

}
