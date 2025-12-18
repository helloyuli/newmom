package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.IndividualTaxDeductionsClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 个税附加专项扣除表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_individual_tax_deductions", contextId = "IndividualTaxDeductionsClient", fallback = IndividualTaxDeductionsClientFallback.class)
public interface IndividualTaxDeductionsClient {

}
