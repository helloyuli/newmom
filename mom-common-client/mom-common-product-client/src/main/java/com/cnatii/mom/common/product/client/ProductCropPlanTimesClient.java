package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductCropPlanTimesClientFallback;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 裁剪计划裁次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productCropPlanTimes", contextId = "ProductCropPlanTimesClient", fallback = ProductCropPlanTimesClientFallback.class)
public interface ProductCropPlanTimesClient {

    /**
     * 裁次列表查询接口
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ProductCropPlanTimesViewDto}>
     */
    @PostMapping("/queryList")
    List<ProductCropPlanTimesViewDto> queryList(@RequestBody ProductCropPlanTimesQueryDto queryDto);


    /**
     * 通过条件查询指定裁次数据
     *
     * @param queryDto 查询dto
     * @return {@link ProductCropPlanTimesViewDto}
     */
    @PostMapping("/queryModel")
    ProductCropPlanTimesViewDto queryModel(@RequestBody ProductCropPlanTimesQueryDto queryDto);

    /**
     * 查询
     *
     * @param queryDto 查询dto
     * @return {@link InstructSettingSortViewDto }
     */
    @PostMapping("/queryCountry")
    InstructSettingSortViewDto queryCountry(@RequestBody ProductCropPlanTimesQueryDto queryDto);
}
