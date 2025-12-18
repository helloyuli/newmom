package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductCropPlanTimesDetailClient;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 裁剪计划裁次详情表
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Component
public class ProductCropPlanTimesDetailClientFallback implements ProductCropPlanTimesDetailClient {

    @Override
    public List<ProductCropPlanTimesDetailViewDto> queryList(ProductCropPlanTimesDetailQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
