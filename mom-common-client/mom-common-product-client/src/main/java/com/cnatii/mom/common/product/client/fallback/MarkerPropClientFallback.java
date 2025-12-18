package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.MarkerPropClient;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 唛架配比主表
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Component
public class MarkerPropClientFallback implements MarkerPropClient {

    @Override
    public List<MarkerPropViewDto> queryList(MarkerPropQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
