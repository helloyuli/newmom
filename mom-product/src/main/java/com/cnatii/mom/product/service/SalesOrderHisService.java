package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.SalesOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.product.dto.view.SalesOrderHisViewDto;

import java.util.List;

/**
 * <p>
 * 销售订单变更记录 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
public interface SalesOrderHisService {


    /**
     * 新增销售订单更新记录
     *
     * @param order 顺序
     */
    void createSalesOrderHis(OrderViewDto order);


    List<SalesOrderHisViewDto> queryList(SalesOrderHisQueryDto queryDto);
}
