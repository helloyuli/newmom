package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelTemplateDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 模板管理明细表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_template_detail", contextId = "ModelTemplateDetailClient", fallback = ModelTemplateDetailClientFallback.class)
public interface ModelTemplateDetailClient {

}
