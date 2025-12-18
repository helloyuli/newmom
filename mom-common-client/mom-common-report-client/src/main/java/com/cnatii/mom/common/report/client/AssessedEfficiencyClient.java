package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.AssessedEfficiencyClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 核定效率维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-22
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_assessed_efficiency", contextId = "AssessedEfficiencyClient", fallback = AssessedEfficiencyClientFallback.class)
public interface AssessedEfficiencyClient {

}
