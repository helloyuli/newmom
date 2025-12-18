package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.OrderClient;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.query.ZZMesSyncParam;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 销售订单表
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Component
public class OrderClientFallback implements OrderClient {
    @Override
    public String syncByZZMes(String jobTenantId, ZZMesSyncParam queryOrderDto) {
        throw new RuntimeException();
    }

    @Override
    public List<OrderViewDto> queryPage(OrderQueryDto queryOrderDto) {
        return new ArrayList<>();
    }

    @Override
    public List<OrderViewDto> queryList(OrderQueryDto queryOrderDto) {
        throw new RuntimeException();
    }
}
