package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.PrePlanInspectClient;
import com.cnatii.mom.common.product.dto.modify.PrePlanInspectModifyDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 封样品检
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Component
public class PrePlanInspectClientFallback implements PrePlanInspectClient {

    @Override
    public Boolean updateInspecResult(PrePlanInspectModifyDto inspectModifyDto) {
        throw new RuntimeException();
    }
}
