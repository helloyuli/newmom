package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductMasterPlanClient;
import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanViewDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 主计划表
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
@Component
public class ProductMasterPlanClientFallback implements ProductMasterPlanClient {

    @Override
    public List<MasterPlanViewDto> queryList(MasterPlanQueryDto masterPlanQueryVo) {
        return new ArrayList<>();
    }
}
