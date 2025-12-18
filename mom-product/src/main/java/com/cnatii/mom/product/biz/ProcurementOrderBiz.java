package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ProcurementOrder;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProcurementOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcurementOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcurementOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcurementOrderViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 采购销售订单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
public interface ProcurementOrderBiz extends IService<ProcurementOrder> {

    /**
     * 新增采购销售订单信息
     *
     * @param addProcurementOrderDto 新增采购销售订单信息
     * @return 新增采购销售订单信息
     */
    ProcurementOrder add(ProcurementOrderAddDto addProcurementOrderDto);


    /**
     * 批量新增采购销售订单信息
     *
     * @param addProcurementOrderDtoList 批量新增采购销售订单信息
     * @return 批量新增采购销售订单信息
     */
    List<ProcurementOrder> batchAdd(List<ProcurementOrderAddDto> addProcurementOrderDtoList);


    /**
     * 更新采购销售订单信息
     *
     * @param modifyProcurementOrderDto 更新采购销售订单信息
     * @return 更新采购销售订单信息
     */
    Boolean update(ProcurementOrderModifyDto modifyProcurementOrderDto);


    /**
     * 删除采购销售订单信息
     *
     * @param id 采购销售订单Id
     * @return 删除采购销售订单信息
     */
    Boolean delete(String id);


    /**
     * 根据采购销售订单ID查询采购销售订单信息
     *
     * @param id 采购销售订单ID
     * @return 根据采购销售订单ID查询采购销售订单信息
     */
    ProcurementOrder queryById(String id);


    /**
     * 根据条件查询采购销售订单 信息
     *
     * @param queryProcurementOrderDto 查询采购销售订单dto
     * @return 采购销售订单 信息
     */
    ProcurementOrder queryByModel(ProcurementOrderQueryDto queryProcurementOrderDto);


    /**
     * 查询采购销售订单列表（不分页）
     *
     * @param queryProcurementOrderDto 查询采购销售订单dto
     * @return 采购销售订单列表
     */
    List<ProcurementOrder> queryList(ProcurementOrderQueryDto queryProcurementOrderDto);


    /**
     * 分页查询采购销售订单列表
     *
     * @param queryProcurementOrderDto 查询采购销售订单dto
     * @return 采购销售订单列表
     */
    PageInfo<ProcurementOrderViewDto> queryProcurementOrderPage(ProcurementOrderQueryDto queryProcurementOrderDto);



    PageInfo<ProcurementOrderViewDto> queryOrderPage(ProcurementOrderQueryDto queryDto);
}
