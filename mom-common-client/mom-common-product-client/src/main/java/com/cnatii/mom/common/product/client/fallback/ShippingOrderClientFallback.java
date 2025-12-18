package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.client.ShippingOrderClient;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 发货单主表
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Component
public class ShippingOrderClientFallback implements ShippingOrderClient {

    @Override
    public List<ShippingOrderViewDto> queryList(ShippingOrderQueryDto shippingOrderQueryDto) {
        return new ArrayList<>();
    }

    @Override
    public RestResult<String> addShippingOrder(List<ShippingOrderDetailsAddDto> shippingOrderDetailsAddDtos) {
        return RestResult.error("服务调用失败，请稍后再试！");
    }
}
