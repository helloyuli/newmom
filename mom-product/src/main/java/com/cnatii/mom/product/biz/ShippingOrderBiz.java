package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ShippingOrder;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ShippingOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 发货单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
public interface ShippingOrderBiz extends IService<ShippingOrder> {

    /**
     * 新增发货单主表信息
     *
     * @param addShippingOrderDto 新增发货单主表信息
     * @return 新增发货单主表信息
     */
    Boolean add(ShippingOrderAddDto addShippingOrderDto);


    /**
     * 批量新增发货单主表信息
     *
     * @param addShippingOrderDtoList 批量新增发货单主表信息
     * @return 批量新增发货单主表信息
     */
    Boolean batchAdd(List<ShippingOrderAddDto> addShippingOrderDtoList);


    /**
     * 更新发货单主表信息
     *
     * @param modifyShippingOrderDto 更新发货单主表信息
     * @return 更新发货单主表信息
     */
    Boolean update(ShippingOrderModifyDto modifyShippingOrderDto);


    /**
     * 删除发货单主表信息
     *
     * @param id 发货单主表Id
     * @return 删除发货单主表信息
     */
    Boolean delete(String id);


    /**
     * 根据发货单主表ID查询发货单主表信息
     *
     * @param id 发货单主表ID
     * @return 根据发货单主表ID查询发货单主表信息
     */
    ShippingOrder queryById(String id);


    /**
     * 根据条件查询发货单主表 信息
     *
     * @param queryShippingOrderDto 查询发货单主表dto
     * @return 发货单主表 信息
     */
    ShippingOrder queryByModel(ShippingOrderQueryDto queryShippingOrderDto);


    /**
     * 查询发货单主表列表（不分页）
     *
     * @param queryShippingOrderDto 查询发货单主表dto
     * @return 发货单主表列表
     */
    List<ShippingOrder> queryList(ShippingOrderQueryDto queryShippingOrderDto);


    /**
     * 分页查询发货单主表列表
     *
     * @param queryShippingOrderDto 查询发货单主表dto
     * @return 发货单主表列表
     */
    PageInfo<ShippingOrderViewDto> queryShippingOrderPage(ShippingOrderQueryDto queryShippingOrderDto);

    /**
     * 新增发货单信息返回id
     * @param shippingOrderAddDto
     * @return
     */
    String addShippingOrderId(ShippingOrderAddDto shippingOrderAddDto);

}
