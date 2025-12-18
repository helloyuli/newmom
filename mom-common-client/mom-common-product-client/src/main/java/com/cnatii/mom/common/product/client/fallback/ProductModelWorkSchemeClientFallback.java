package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductModelWorkSchemeClient;
import com.cnatii.mom.common.product.dto.query.ModelWorkSchemeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkSchemeViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式-加工方案
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@Component
public class ProductModelWorkSchemeClientFallback implements ProductModelWorkSchemeClient {

    @Override
    public List<ModelWorkSchemeViewDto> queryList(ModelWorkSchemeQueryDto queryDto) {
        throw new RuntimeException();
    }
}
