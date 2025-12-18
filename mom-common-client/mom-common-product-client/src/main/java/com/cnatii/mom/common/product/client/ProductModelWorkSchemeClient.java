package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductModelWorkSchemeClientFallback;
import com.cnatii.mom.common.product.dto.query.ModelWorkSchemeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkSchemeViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * <p>
 * 款式-加工方案 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productModelWorkScheme", contextId = "ProductModelWorkSchemeClient", fallback = ProductModelWorkSchemeClientFallback.class)
public interface ProductModelWorkSchemeClient {

    @PostMapping(value = "/queryList")
    List<ModelWorkSchemeViewDto> queryList(@RequestBody ModelWorkSchemeQueryDto queryDto);
}
