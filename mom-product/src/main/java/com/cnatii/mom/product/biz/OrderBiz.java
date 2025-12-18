package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.OrderAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.product.entity.Order;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 销售订单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface OrderBiz extends IService<Order> {

    /**
     * 新增销售订单表信息
     *
     * @param addOrderDto 新增销售订单表信息
     * @return 新增销售订单表信息
     */
    String add(OrderAddDto addOrderDto);


    /**
     * 批量新增销售订单表信息
     *
     * @param addOrderDtoList 批量新增销售订单表信息
     * @return 批量新增销售订单表信息
     */
    List<Order> batchAdd(List<OrderAddDto> addOrderDtoList);


    /**
     * 更新销售订单表信息
     *
     * @param modifyOrderDto 更新销售订单表信息
     * @return 更新销售订单表信息
     */
    Boolean update(OrderModifyDto modifyOrderDto);


    /**
     * 删除销售订单表信息
     *
     * @param id 销售订单表Id
     * @return 删除销售订单表信息
     */
    Boolean delete(String id);


    /**
     * 根据销售订单表ID查询销售订单表信息
     *
     * @param id 销售订单表ID
     * @return 根据销售订单表ID查询销售订单表信息
     */
    Order queryById(String id);


    /**
     * 根据条件查询销售订单表 信息
     *
     * @param queryOrderDto 查询销售订单表dto
     * @return 销售订单表 信息
     */
    Order queryByModel(OrderQueryDto queryOrderDto);


    /**
     * 查询销售订单表列表（不分页）
     *
     * @param queryOrderDto 查询销售订单表dto
     * @return 销售订单表列表
     */
    List<Order> queryList(OrderQueryDto queryOrderDto);


    /**
     * 分页查询销售订单表列表
     *
     * @param queryOrderDto 查询销售订单表dto
     * @return 销售订单表列表
     */
    PageInfo<OrderViewDto> queryOrderPage(OrderQueryDto queryOrderDto);
    
    /**
     * 统计满足条件的款式数量
     *
     * @param queryDto 查询条件
     * @return 款式数量
     */
    Long countModel(OrderQueryDto queryDto);
    
    /**
     * 统计满足条件的订单数量
     *
     * @param queryDto 查询条件
     * @return 订单数量
     */
    Long countOrder(OrderQueryDto queryDto);
    
    /**
     * 统计满足条件的SKU数量
     *
     * @param queryDto 查询条件
     * @return SKU数量
     */
    Long countSku(OrderQueryDto queryDto);

}
