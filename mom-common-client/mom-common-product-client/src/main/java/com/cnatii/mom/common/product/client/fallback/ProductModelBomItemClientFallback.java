package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductModelBomItemClient;
import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式BOM-关联明细
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
@Component
public class ProductModelBomItemClientFallback implements ProductModelBomItemClient {

    @Override
    public List<ModelBomItemViewDto> queryList(ModelBomItemQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
