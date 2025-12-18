package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProductionOrderCountryAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderCountryModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountryQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryViewDto;
import com.cnatii.mom.product.entity.ProductionOrderCountry;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 生产订单关联国家 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
public interface ProductionOrderCountryBiz extends IService<ProductionOrderCountry> {

    /**
     * 新增生产订单关联国家信息
     *
     * @param addProductionOrderCountryDto 新增生产订单关联国家信息
     * @return 新增生产订单关联国家信息
     */
    Boolean add(ProductionOrderCountryAddDto addProductionOrderCountryDto);


    /**
     * 批量新增生产订单关联国家信息
     *
     * @param addProductionOrderCountryDtoList 批量新增生产订单关联国家信息
     * @return 批量新增生产订单关联国家信息
     */
    Boolean batchAdd(List<ProductionOrderCountryAddDto> addProductionOrderCountryDtoList);

    /**
     * 批量新增生产订单关联国家信息
     *
     * @param addProductionOrderCountryDtoList 批量新增生产订单关联国家信息
     * @return 批量新增生产订单关联国家信息
     */
    List<ProductionOrderCountry> batchAddList(List<ProductionOrderCountryAddDto> addProductionOrderCountryDtoList);


    /**
     * 更新生产订单关联国家信息
     *
     * @param modifyProductionOrderCountryDto 更新生产订单关联国家信息
     * @return 更新生产订单关联国家信息
     */
    Boolean update(ProductionOrderCountryModifyDto modifyProductionOrderCountryDto);


    /**
     * 删除生产订单关联国家信息
     *
     * @param id 生产订单关联国家Id
     * @return 删除生产订单关联国家信息
     */
    Boolean delete(String id);


    /**
     * 根据生产订单关联国家ID查询生产订单关联国家信息
     *
     * @param id 生产订单关联国家ID
     * @return 根据生产订单关联国家ID查询生产订单关联国家信息
     */
    ProductionOrderCountry queryById(String id);


    /**
     * 根据条件查询生产订单关联国家 信息
     *
     * @param queryProductionOrderCountryDto 查询生产订单关联国家dto
     * @return 生产订单关联国家 信息
     */
    ProductionOrderCountry queryByModel(ProductionOrderCountryQueryDto queryProductionOrderCountryDto);


    /**
     * 查询生产订单关联国家列表（不分页）
     *
     * @param queryProductionOrderCountryDto 查询生产订单关联国家dto
     * @return 生产订单关联国家列表
     */
    List<ProductionOrderCountry> queryList(ProductionOrderCountryQueryDto queryProductionOrderCountryDto);


    /**
     * 分页查询生产订单关联国家列表
     *
     * @param queryProductionOrderCountryDto 查询生产订单关联国家dto
     * @return 生产订单关联国家列表
     */
    PageInfo<ProductionOrderCountryViewDto> queryProductionOrderCountryPage(ProductionOrderCountryQueryDto queryProductionOrderCountryDto);

}
