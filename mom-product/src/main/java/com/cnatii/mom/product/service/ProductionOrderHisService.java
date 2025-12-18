package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.ProductionOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderHisViewDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderViewDto;

import java.util.List;

/**
 * <p>
 * 生产订单变更记录 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
public interface ProductionOrderHisService {


    /**
     * 创建生产订单变更记录
     *
     * @param productionOrderViewDto 生产订单视图dto
     */
    void createProductionOrderHis(ProductionOrderViewDto productionOrderViewDto);


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ProductionOrderHisViewDto }>
     */
    List<ProductionOrderHisViewDto> queryList(ProductionOrderHisQueryDto queryDto);
}
