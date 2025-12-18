package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.PurchaseOrderDetailClient;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * <p>
 * 采购订单明细表
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@Component
public class PurchaseOrderDetailClientFallback implements PurchaseOrderDetailClient {

    @Override
    public List<PurchaseOrderDetailViewDto> queryList(PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto) {
        return null;
    }
}
