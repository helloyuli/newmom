package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductModelWorkshopTimeClientFallback;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopTimeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopTimeViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段时间 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productModelWorkshopTime", contextId = "ProductModelWorkshopTimeClient", fallback = ProductModelWorkshopTimeClientFallback.class)
public interface ProductModelWorkshopTimeClient {
    /**
     * 按照调剂查询裁片流向
     *
     * @param queryDto 查询条件
     * @return 返回列表
     */
    @PostMapping(value = "/queryList")
    List<ModelWorkshopTimeViewDto> queryList(@RequestBody ModelWorkshopTimeQueryDto queryDto);
}
