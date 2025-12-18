package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.AnalysisProcessDraftsClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 工序分析草稿箱表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_analysis_process_drafts", contextId = "AnalysisProcessDraftsClient", fallback = AnalysisProcessDraftsClientFallback.class)
public interface AnalysisProcessDraftsClient {

}
