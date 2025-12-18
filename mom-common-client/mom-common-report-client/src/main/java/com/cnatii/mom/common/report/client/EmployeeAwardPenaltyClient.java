package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.EmployeeAwardPenaltyClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 员工奖罚表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_employee_award_penalty", contextId = "EmployeeAwardPenaltyClient", fallback = EmployeeAwardPenaltyClientFallback.class)
public interface EmployeeAwardPenaltyClient {

}
