package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelTemplateClientFallback;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

/**
 * <p>
 * 模板管理主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_template", contextId = "ModelTemplateClient", fallback = ModelTemplateClientFallback.class)
public interface ModelTemplateClient {


    /**
     * 查询制版完成且尚未借出的列表记录
     *
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    @PostMapping("/queryNotLendList")
    List<ModelTemplateViewDto> queryNotLendList();
}
