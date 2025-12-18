package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelTemplateLendDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 模板管理出借记录详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_template_lend_detail", contextId = "ModelTemplateLendDetailClient", fallback = ModelTemplateLendDetailClientFallback.class)
public interface ModelTemplateLendDetailClient {

}
