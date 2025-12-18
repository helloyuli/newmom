package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ShippingOrderClientFallback;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 发货单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_shipping_order", contextId = "ShippingOrderClient", fallback = ShippingOrderClientFallback.class)
public interface ShippingOrderClient {

    @PostMapping("/queryList")
    List<ShippingOrderViewDto> queryList(@RequestBody ShippingOrderQueryDto shippingOrderQueryDto);

    /**
     * 供应商回传发货明细信息
     *
     * @param shippingOrderDetailsAddDtos
     * @return
     */
    @PostMapping("/addShippingOrder")
    RestResult<String> addShippingOrder(@RequestBody List<ShippingOrderDetailsAddDto> shippingOrderDetailsAddDtos);
}
