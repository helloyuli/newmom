package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.add.ModelColourGroupCopyDto;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * <p>
 * 款式基础信息-关联色域
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Component
public class ProductModelColourGroupClientFallback implements ProductModelColourGroupClient {

    @Override
    public List<ModelColourGroupViewDto> queryList(ModelColourGroupQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public ModelColourGroupViewDto queryModel(ModelColourGroupQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Map<String, String> queryArticleNoIndexPartCode(ModelColourGroupQueryDto queryDto) {
        return new HashMap<>();
    }

    @Override
    public boolean copyModelColourGroup(ModelColourGroupCopyDto build) {
        throw new RuntimeException();
    }

    @Override
    public Boolean updateBatchById(List<ModelColourGroupModifyDto> queryDtoList) {
        throw new RuntimeException();
    }
}
