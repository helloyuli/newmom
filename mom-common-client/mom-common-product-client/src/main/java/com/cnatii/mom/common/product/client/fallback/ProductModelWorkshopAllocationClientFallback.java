package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductModelWorkshopAllocationClient;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopAllocationQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopAllocationViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段分配表
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@Component
public class ProductModelWorkshopAllocationClientFallback implements ProductModelWorkshopAllocationClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelWorkshopAllocationViewDto }>
     */
    @Override
    public List<ModelWorkshopAllocationViewDto> queryList(ModelWorkshopAllocationQueryDto queryDto) {
        throw new RuntimeException();
    }
}
