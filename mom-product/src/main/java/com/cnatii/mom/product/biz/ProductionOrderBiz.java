package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ProductionOrder;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProductionOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 生产订单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
public interface ProductionOrderBiz extends IService<ProductionOrder> {

    /**
     * 新增生产订单表信息
     *
     * @param addProductionOrderDto 新增生产订单表信息
     * @return 新增生产订单表信息
     */
    Boolean add(ProductionOrderAddDto addProductionOrderDto);


    /**
     * 批量新增生产订单表信息
     *
     * @param addProductionOrderDtoList 批量新增生产订单表信息
     * @return 批量新增生产订单表信息
     */
    Boolean batchAdd(List<ProductionOrderAddDto> addProductionOrderDtoList);


    /**
     * 更新生产订单表信息
     *
     * @param modifyProductionOrderDto 更新生产订单表信息
     * @return 更新生产订单表信息
     */
    Boolean update(ProductionOrderModifyDto modifyProductionOrderDto);


    /**
     * 删除生产订单表信息
     *
     * @param id 生产订单表Id
     * @return 删除生产订单表信息
     */
    Boolean delete(String id);


    /**
     * 根据生产订单表ID查询生产订单表信息
     *
     * @param id 生产订单表ID
     * @return 根据生产订单表ID查询生产订单表信息
     */
    ProductionOrder queryById(String id);


    /**
     * 根据条件查询生产订单表 信息
     *
     * @param queryProductionOrderDto 查询生产订单表dto
     * @return 生产订单表 信息
     */
    ProductionOrder queryByModel(ProductionOrderQueryDto queryProductionOrderDto);


    /**
     * 查询生产订单表列表（不分页）
     *
     * @param queryProductionOrderDto 查询生产订单表dto
     * @return 生产订单表列表
     */
    List<ProductionOrder> queryList(ProductionOrderQueryDto queryProductionOrderDto);


    /**
     * 分页查询生产订单表列表
     *
     * @param queryProductionOrderDto 查询生产订单表dto
     * @return 生产订单表列表
     */
    PageInfo<ProductionOrderViewDto> queryProductionOrderPage(ProductionOrderQueryDto queryProductionOrderDto);

}
