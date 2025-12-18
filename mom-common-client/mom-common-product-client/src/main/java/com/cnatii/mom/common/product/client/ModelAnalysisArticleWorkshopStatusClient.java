package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelAnalysisArticleWorkshopStatusClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 工价创建货号工段状态表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_analysis_article_workshop_status", contextId = "ModelAnalysisArticleWorkshopStatusClient", fallback = ModelAnalysisArticleWorkshopStatusClientFallback.class)
public interface ModelAnalysisArticleWorkshopStatusClient {

}
