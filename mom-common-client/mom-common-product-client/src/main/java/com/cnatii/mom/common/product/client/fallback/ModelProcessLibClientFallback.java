package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ModelProcessLibClient;
import com.cnatii.mom.common.product.dto.query.ModelProcessLibQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式信息-工序表
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Component
public class ModelProcessLibClientFallback implements ModelProcessLibClient {

    @Override
    public List<ModelProcessLibViewDto> queryList(ModelProcessLibQueryDto queryModelProcessLibDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ModelProcessLibViewDto> queryAllList(ModelProcessLibQueryDto queryModelProcessLibDto) {
        throw new RuntimeException("访问接口异常");
    }
}
