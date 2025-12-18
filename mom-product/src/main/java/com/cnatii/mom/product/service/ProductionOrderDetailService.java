package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.ProductionOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderDetailViewDto;

import java.util.List;

/**
 * <p>
 * 生产订单详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
public interface ProductionOrderDetailService {


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ProductionOrderDetailViewDto }>
     */
    List<ProductionOrderDetailViewDto> queryDetailList(ProductionOrderDetailQueryDto queryDto);

    /**
     * 查询可生产数量
     *
     * @param queryDto 查询dto
     * @return {@link Object }
     */
    Object queryAllowProductNum(ProductionOrderDetailQueryDto queryDto);

}
