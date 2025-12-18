package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductCropPlanTimesClient;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 裁剪计划裁次表
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Component
public class ProductCropPlanTimesClientFallback implements ProductCropPlanTimesClient {

    @Override
    public List<ProductCropPlanTimesViewDto> queryList(ProductCropPlanTimesQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public ProductCropPlanTimesViewDto queryModel(ProductCropPlanTimesQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public InstructSettingSortViewDto queryCountry(ProductCropPlanTimesQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
