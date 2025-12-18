package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelAnalysisVersionClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式分析版本表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_analysis_version", contextId = "ModelAnalysisVersionClient", fallback = ModelAnalysisVersionClientFallback.class)
public interface ModelAnalysisVersionClient {

}
