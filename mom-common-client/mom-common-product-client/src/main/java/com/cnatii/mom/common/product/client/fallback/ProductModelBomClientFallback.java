package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;


/**
 * <p>
 * 款式基础信息-BOM表
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Component
public class ProductModelBomClientFallback implements ProductModelBomClient {


    @Override
    public HashMap<String, HashMap<String, String>> queryModelBomInstructMap(ModelBomQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ModelBomViewDto> queryList(ModelBomQueryDto modelBomQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void updateBatch(List<ModelBomModifyDto> bomList) {
        throw new RuntimeException();
    }
}
