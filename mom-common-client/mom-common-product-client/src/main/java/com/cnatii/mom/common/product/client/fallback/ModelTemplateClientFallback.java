package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ModelTemplateClient;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 模板管理主表
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Component
public class ModelTemplateClientFallback implements ModelTemplateClient {

    /**
     * 查询制版完成且尚未借出的列表记录
     *
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    @Override
    public List<ModelTemplateViewDto> queryNotLendList() {
        throw new RuntimeException();
    }
}
