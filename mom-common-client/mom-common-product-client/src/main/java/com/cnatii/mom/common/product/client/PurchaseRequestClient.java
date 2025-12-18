package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PurchaseRequestClientFallback;
import com.cnatii.mom.common.product.dto.add.PurchaseRequestAddDto;
import com.cnatii.mom.common.product.dto.query.PurchaseRequestQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseRequestViewDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 采购申请 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_purchase_request", contextId = "PurchaseRequestClient", fallback = PurchaseRequestClientFallback.class)
public interface PurchaseRequestClient {

    @PostMapping("/add")
    Boolean add(@RequestBody @Valid PurchaseRequestAddDto addPurchaseRequestDto);

    @PostMapping("/queryList")
    List<PurchaseRequestViewDto> queryList(PurchaseRequestQueryDto purchaseRequestQueryDto);
}
