package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.MarkerPropBedNumClient;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 唛架配比床次尺码数量表
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Component
public class MarkerPropBedNumClientFallback implements MarkerPropBedNumClient {

    @Override
    public List<MarkerPropBedNumViewDto> queryList(MarkerPropBedNumQueryDto queryDto) {
        return List.of();
    }
}
