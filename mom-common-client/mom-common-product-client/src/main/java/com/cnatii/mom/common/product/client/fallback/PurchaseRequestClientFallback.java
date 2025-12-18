package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.PurchaseRequestClient;
import com.cnatii.mom.common.product.dto.add.PurchaseRequestAddDto;
import com.cnatii.mom.common.product.dto.query.PurchaseRequestQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseRequestViewDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 采购申请
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Component
public class PurchaseRequestClientFallback implements PurchaseRequestClient {

    @Override
    public Boolean add(PurchaseRequestAddDto addPurchaseRequestDto) {
        return false;
    }

    @Override
    public List<PurchaseRequestViewDto> queryList(PurchaseRequestQueryDto build) {
        return new ArrayList<>();
    }
}
