package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductModelWorkshopAllocationClientFallback;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopAllocationQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopAllocationViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段分配表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_workshop_allocation", contextId = "ProductModelWorkshopAllocationClient", fallback = ProductModelWorkshopAllocationClientFallback.class)
public interface ProductModelWorkshopAllocationClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelWorkshopAllocationViewDto }>
     */
    @PostMapping("/queryList")
    List<ModelWorkshopAllocationViewDto> queryList(@RequestBody ModelWorkshopAllocationQueryDto queryDto);
}
