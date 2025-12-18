package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProductionOrderCountryInfoAddDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountryInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryInfoViewDto;
import com.cnatii.mom.product.entity.ProductionOrderCountryInfo;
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
public interface ProductionOrderCountryInfoBiz extends IService<ProductionOrderCountryInfo> {

    /**
     * 批量新增并返回已保存的实体列表
     *
     * @param addDtoList 新增DTO列表
     * @return 已保存的实体列表
     */
    List<ProductionOrderCountryInfo> saveOrUpdateBatchList(List<ProductionOrderCountryInfoAddDto> addDtoList);

    /**
     * 分页查询生产订单关联国家列表
     *
     * @param queryProductionOrderCountryDto 查询参数
     * @return 分页结果
     */
    PageInfo<ProductionOrderCountryInfoViewDto> queryProductionOrderCountryInfoPage(ProductionOrderCountryInfoQueryDto queryProductionOrderCountryDto);

    /**
     * 根据id查询生产订单关联国家列表
     *
     * @param id id
     * @return 生产订单关联国家列表
     */
    ProductionOrderCountryInfo queryById(String id);

    /**
     * 根据条件查询生产订单关联国家 信息
     *
     * @param queryDto 查询生产订单关联国家dto
     * @return 生产订单关联国家 信息
     */
    ProductionOrderCountryInfo queryByModel(ProductionOrderCountryInfoQueryDto queryDto);


    /**
     * 查询生产订单关联国家列表（不分页）
     *
     * @param queryDto 查询生产订单关联国家dto
     * @return 生产订单关联国家列表
     */
    List<ProductionOrderCountryInfo> queryList(ProductionOrderCountryInfoQueryDto queryDto);

}
