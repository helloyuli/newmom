package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductModelWorkshopTimeClient;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopTimeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopTimeViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段时间
 * </p>
 *
 * @author hcy
 * @since 2023-11-16
 */
@Component
public class ProductModelWorkshopTimeClientFallback implements ProductModelWorkshopTimeClient {

    @Override
    public List<ModelWorkshopTimeViewDto> queryList(ModelWorkshopTimeQueryDto queryDto) {
        return null;
    }
}
