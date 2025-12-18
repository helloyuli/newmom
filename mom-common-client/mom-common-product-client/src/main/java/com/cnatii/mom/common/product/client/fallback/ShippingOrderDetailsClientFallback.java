package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 发货单详情
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Component
public class ShippingOrderDetailsClientFallback implements ShippingOrderDetailsClient {

    @Override
    public ShippingOrderDetailsViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ShippingOrderDetailsViewDto> queryList(ShippingOrderDetailsQueryDto shippingOrderDetailsQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean update(ShippingOrderDetailsViewDto shippingOrderDetailsViewDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void arrivalDateScheduledTasks() {
        throw new RuntimeException();
    }

    @Override
    public RestResult<String> batchUpdatesupplierQrCode(List<ShippingOrderDetailsAddDto> shippingOrderDetailsViewDtoList) {
        return RestResult.error("服务调用失败，请稍后再试！");
    }
}
