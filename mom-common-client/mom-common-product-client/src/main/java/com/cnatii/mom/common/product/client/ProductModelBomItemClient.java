package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductModelBomItemClientFallback;
import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 款式BOM-关联明细 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_bom_item", contextId = "ProductModelBomItemClient", fallback = ProductModelBomItemClientFallback.class)
public interface ProductModelBomItemClient {

    /**
     * 查询列表
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<ModelBomItemViewDto> queryList(@RequestBody ModelBomItemQueryDto queryDto);
}
