package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.ClothingTypeClient;
import com.cnatii.mom.common.data.dto.query.ClothingTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.ClothingTypeViewDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 针布类别
 * </p>
 *
 * @author fyname
 * @since 2023-12-01
 */
@Component
public class ClothingTypeClientFallback implements ClothingTypeClient {

    @Override
    public ClothingTypeViewDto queryModel(ClothingTypeQueryDto queryDto) {
        throw new RuntimeException();
    }
}
