package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelAnalysisDispatchProcessClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 工序派工工序表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_analysis_dispatch_process", contextId = "ModelAnalysisDispatchProcessClient", fallback = ModelAnalysisDispatchProcessClientFallback.class)
public interface ModelAnalysisDispatchProcessClient {

}
