package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductModelWorkshopCourseClient;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopCourseQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-裁片流向状态表
 * </p>
 *
 * @author hcy
 * @since 2023-11-16
 */
@Component
public class ProductModelWorkshopCourseClientFallback implements ProductModelWorkshopCourseClient {

    @Override
    public List<ModelWorkshopCourseViewDto> queryList(ModelWorkshopCourseQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
