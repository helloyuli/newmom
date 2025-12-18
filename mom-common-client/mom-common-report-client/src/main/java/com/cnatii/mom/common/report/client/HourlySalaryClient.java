package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.HourlySalaryClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 计时工资表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_hourly_salary", contextId = "HourlySalaryClient", fallback = HourlySalaryClientFallback.class)
public interface HourlySalaryClient {

}
