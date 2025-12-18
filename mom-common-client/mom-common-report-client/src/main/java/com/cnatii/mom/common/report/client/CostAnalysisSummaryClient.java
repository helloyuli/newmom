package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.CostAnalysisSummaryClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 成本分析汇总表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_cost_analysis_summary", contextId = "CostAnalysisSummaryClient", fallback = CostAnalysisSummaryClientFallback.class)
public interface CostAnalysisSummaryClient {

}
