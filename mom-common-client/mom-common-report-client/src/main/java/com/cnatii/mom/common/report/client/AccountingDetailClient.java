package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.AccountingDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 核算明细表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_accounting_detail", contextId = "AccountingDetailClient", fallback = AccountingDetailClientFallback.class)
public interface AccountingDetailClient {

}
