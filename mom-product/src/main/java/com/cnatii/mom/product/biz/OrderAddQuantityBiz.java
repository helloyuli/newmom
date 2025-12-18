package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.OrderAddQuantity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.OrderAddQuantityAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderAddQuantityModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderAddQuantityQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderAddQuantityViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 销售订单加数表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
public interface OrderAddQuantityBiz extends IService<OrderAddQuantity> {

    /**
     * 新增销售订单加数表信息
     *
     * @param addOrderAddQuantityDto 新增销售订单加数表信息
     * @return 新增销售订单加数表信息
     */
    Boolean add(OrderAddQuantityAddDto addOrderAddQuantityDto);


    /**
     * 批量新增销售订单加数表信息
     *
     * @param addOrderAddQuantityDtoList 批量新增销售订单加数表信息
     * @return 批量新增销售订单加数表信息
     */
    List<OrderAddQuantity> batchAdd(List<OrderAddQuantityAddDto> addOrderAddQuantityDtoList);


    /**
     * 更新销售订单加数表信息
     *
     * @param modifyOrderAddQuantityDto 更新销售订单加数表信息
     * @return 更新销售订单加数表信息
     */
    Boolean update(OrderAddQuantityModifyDto modifyOrderAddQuantityDto);


    /**
     * 删除销售订单加数表信息
     *
     * @param id 销售订单加数表Id
     * @return 删除销售订单加数表信息
     */
    Boolean delete(String id);


    /**
     * 根据销售订单加数表ID查询销售订单加数表信息
     *
     * @param id 销售订单加数表ID
     * @return 根据销售订单加数表ID查询销售订单加数表信息
     */
    OrderAddQuantity queryById(String id);


    /**
     * 根据条件查询销售订单加数表 信息
     *
     * @param queryOrderAddQuantityDto 查询销售订单加数表dto
     * @return 销售订单加数表 信息
     */
    OrderAddQuantity queryByModel(OrderAddQuantityQueryDto queryOrderAddQuantityDto);


    /**
     * 查询销售订单加数表列表（不分页）
     *
     * @param queryOrderAddQuantityDto 查询销售订单加数表dto
     * @return 销售订单加数表列表
     */
    List<OrderAddQuantity> queryList(OrderAddQuantityQueryDto queryOrderAddQuantityDto);


    /**
     * 查询销售订单加数表列表（不分页）
     *
     * @param queryOrderAddQuantityDto 查询销售订单加数表dto
     * @return 销售订单加数表列表
     */
    List<OrderAddQuantity> queryOrderAddList(OrderAddQuantityQueryDto queryOrderAddQuantityDto);


    /**
     * 分页查询销售订单加数表列表
     *
     * @param queryOrderAddQuantityDto 查询销售订单加数表dto
     * @return 销售订单加数表列表
     */
    PageInfo<OrderAddQuantityViewDto> queryOrderAddQuantityPage(OrderAddQuantityQueryDto queryOrderAddQuantityDto);

}
