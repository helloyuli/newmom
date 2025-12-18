package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.OrderAddQuantityAddDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.product.entity.OrderAddQuantity;
import com.cnatii.mom.product.entity.ProductionOrder;

import java.util.List;

/**
 * <p>
 * 销售订单加数表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
public interface OrderAddQuantityService {

    /**
     * 增加订单加数
     *
     * @param orderList       订单列表
     * @param productionOrder 生产订单
     * @return {@link List }<{@link OrderAddQuantityAddDto }>
     */
    List<OrderAddQuantity> addOrderAddQuantity(List<OrderViewDto> orderList, ProductionOrder productionOrder);
}
