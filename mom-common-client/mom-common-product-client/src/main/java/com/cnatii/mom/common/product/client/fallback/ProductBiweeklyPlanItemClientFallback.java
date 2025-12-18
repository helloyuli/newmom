package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductBiweeklyPlanItemClient;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * <p>
 * 双周计划明细表
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Component
public class ProductBiweeklyPlanItemClientFallback implements ProductBiweeklyPlanItemClient {

    @Override
    public List<BiweeklyPlanItemViewDto> queryKanBanSyncList(BiweeklyPlanItemQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link BiweeklyPlanItemViewDto }>
     */
    @Override
    public List<BiweeklyPlanItemViewDto> queryList(BiweeklyPlanItemQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean updateBatchById(List<BiweeklyPlanItemModifyDto> updateList) {
        return false;
    }
}
