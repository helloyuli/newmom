package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.MakingOrderClient;
import com.cnatii.mom.common.product.dto.query.MakingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 生产制单表
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
@Component
public class MakingOrderClientFallback implements MakingOrderClient {

    @Override
    public List<MakingOrderViewDto> queryList(MakingOrderQueryDto queryDto) {
        return List.of();
    }
}
