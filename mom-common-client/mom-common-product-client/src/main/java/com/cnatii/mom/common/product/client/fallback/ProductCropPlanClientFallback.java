package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductCropPlanClient;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 裁剪计划主表
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Component
public class ProductCropPlanClientFallback implements ProductCropPlanClient {

    @Override
    public ProductCropPlanViewDto queryByModel(ProductCropPlanQueryDto queryCropPlanDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public ProductCropPlanViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ProductCropPlanViewDto> queryList(ProductCropPlanQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public ProductCropPlanViewDto querySumById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public HashMap<String, String> queryCountry(ProductCropPlanQueryDto cropPlanQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public HashMap<String, HashMap<String, String>> queryCountryObj(ProductCropPlanQueryDto cropPlanQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<String> queryPlanIdByCountry(ProductCropPlanQueryDto cropPlanQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<String> queryPlanIdList(ProductCropPlanQueryDto cropPlanQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public HashMap<String, String> queryBatch(ProductCropPlanQueryDto cropPlanQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public ProductCropPlanViewDto queryOriginalPlan(ProductCropPlanQueryDto cropPlanQueryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
