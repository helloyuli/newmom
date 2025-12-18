package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelAnalysisComponentClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 款式工序法分析部件表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_analysis_component", contextId = "ModelAnalysisComponentClient", fallback = ModelAnalysisComponentClientFallback.class)
public interface ModelAnalysisComponentClient {

}
