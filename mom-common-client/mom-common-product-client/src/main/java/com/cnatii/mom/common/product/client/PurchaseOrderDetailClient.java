package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PurchaseOrderDetailClientFallback;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 采购订单明细表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productPurchaseOrderDetail", contextId = "PurchaseOrderDetailClient", fallback = PurchaseOrderDetailClientFallback.class)
public interface PurchaseOrderDetailClient {

    @PostMapping("/queryList")
    List<PurchaseOrderDetailViewDto> queryList(@RequestBody @Valid PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto);

}
