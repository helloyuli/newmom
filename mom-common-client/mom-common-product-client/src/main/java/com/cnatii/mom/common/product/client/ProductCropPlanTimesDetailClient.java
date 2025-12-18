package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductCropPlanTimesDetailClientFallback;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 裁剪计划裁次详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productCropPlanTimesDetail", contextId = "ProductCropPlanTimesDetailClient", fallback = ProductCropPlanTimesDetailClientFallback.class)
public interface ProductCropPlanTimesDetailClient {


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ProductCropPlanTimesDetailViewDto }>
     */
    @PostMapping("/queryList")
    List<ProductCropPlanTimesDetailViewDto> queryList(@RequestBody ProductCropPlanTimesDetailQueryDto queryDto);
}
