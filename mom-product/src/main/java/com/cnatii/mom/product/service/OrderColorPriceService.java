package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.modify.OrderColorPriceModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderColorPriceQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderColorPriceViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 销售订单颜色金额表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface OrderColorPriceService {


    /**
     * 查询订单颜色列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link OrderColorPriceViewDto}>
     */
    List<OrderColorPriceViewDto> queryList(OrderColorPriceQueryDto queryDto);

    /**
     * 分页查询订单颜色列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link OrderColorPriceViewDto}>
     */
    PageInfo<OrderColorPriceViewDto> queryPage(OrderColorPriceQueryDto queryDto);


    /**
     * 更改税率
     *
     * @param modifyDto 修改数据
     */
    void changeTaxRate(OrderColorPriceModifyDto modifyDto);
}
