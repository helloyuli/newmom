package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductModelPartClient;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * <p>
 * 款式基础信息-部位表
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Component
public class ProductModelPartClientFallback implements ProductModelPartClient {

    @Override
    public List<ModelPartViewDto> queryALL() {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ModelPartViewDto> queryList(ModelPartQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<String> queryPrintStatusPart(ModelPartQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
