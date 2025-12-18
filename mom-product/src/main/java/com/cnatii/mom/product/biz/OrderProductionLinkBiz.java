package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.OrderProductionLink;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.OrderProductionLinkAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderProductionLinkModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderProductionLinkQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderProductionLinkViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 销售订单关联生产订单表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-08-13
 */
public interface OrderProductionLinkBiz extends IService<OrderProductionLink> {

    /**
     * 新增销售订单关联生产订单表信息
     *
     * @param addOrderProductionLinkDto 新增销售订单关联生产订单表信息
     * @return 新增销售订单关联生产订单表信息
     */
    Boolean add(OrderProductionLinkAddDto addOrderProductionLinkDto);


    /**
     * 批量新增销售订单关联生产订单表信息
     *
     * @param addOrderProductionLinkDtoList 批量新增销售订单关联生产订单表信息
     * @return 批量新增销售订单关联生产订单表信息
     */
    Boolean batchAdd(List<OrderProductionLinkAddDto> addOrderProductionLinkDtoList);


    /**
     * 更新销售订单关联生产订单表信息
     *
     * @param modifyOrderProductionLinkDto 更新销售订单关联生产订单表信息
     * @return 更新销售订单关联生产订单表信息
     */
    Boolean update(OrderProductionLinkModifyDto modifyOrderProductionLinkDto);


    /**
     * 删除销售订单关联生产订单表信息
     *
     * @param id 销售订单关联生产订单表Id
     * @return 删除销售订单关联生产订单表信息
     */
    Boolean delete(String id);


    /**
     * 根据销售订单关联生产订单表ID查询销售订单关联生产订单表信息
     *
     * @param id 销售订单关联生产订单表ID
     * @return 根据销售订单关联生产订单表ID查询销售订单关联生产订单表信息
     */
    OrderProductionLink queryById(String id);


    /**
     * 根据条件查询销售订单关联生产订单表 信息
     *
     * @param queryOrderProductionLinkDto 查询销售订单关联生产订单表dto
     * @return 销售订单关联生产订单表 信息
     */
    OrderProductionLink queryByModel(OrderProductionLinkQueryDto queryOrderProductionLinkDto);


    /**
     * 查询销售订单关联生产订单表列表（不分页）
     *
     * @param queryOrderProductionLinkDto 查询销售订单关联生产订单表dto
     * @return 销售订单关联生产订单表列表
     */
    List<OrderProductionLink> queryList(OrderProductionLinkQueryDto queryOrderProductionLinkDto);


    /**
     * 分页查询销售订单关联生产订单表列表
     *
     * @param queryOrderProductionLinkDto 查询销售订单关联生产订单表dto
     * @return 销售订单关联生产订单表列表
     */
    PageInfo<OrderProductionLinkViewDto> queryOrderProductionLinkPage(OrderProductionLinkQueryDto queryOrderProductionLinkDto);

}
