package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelAnalysisArticleAuditHisClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 工价审核记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_analysis_article_audit_his", contextId = "ModelAnalysisArticleAuditHisClient", fallback = ModelAnalysisArticleAuditHisClientFallback.class)
public interface ModelAnalysisArticleAuditHisClient {

}
