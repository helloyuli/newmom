package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.BrandStandardRatioClient;
import com.cnatii.mom.common.data.dto.query.BrandStandardRatioQueryDto;
import com.cnatii.mom.common.data.dto.view.BrandStandardRatioViewDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 品牌订单标准比例表
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@Component
public class BrandStandardRatioClientFallback implements BrandStandardRatioClient {

    @Override
    public List<BrandStandardRatioViewDto> queryList(BrandStandardRatioQueryDto queryDto) {
        return new ArrayList<>();
    }
}
