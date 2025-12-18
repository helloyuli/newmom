package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductModelSizeClient;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式基础信息-关联尺码
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@Component
public class ProductModelSizeClientFallback implements ProductModelSizeClient {

    @Override
    public ModelSizeViewDto queryByModel(ModelSizeQueryDto queryModelSizeDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ModelSizeViewDto> queryList(ModelSizeQueryDto queryModelSizeDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ModelSizeViewDto> querySizeList(ModelSizeQueryDto queryModelSizeDto) {
        throw new RuntimeException("访问接口异常");
    }
}
