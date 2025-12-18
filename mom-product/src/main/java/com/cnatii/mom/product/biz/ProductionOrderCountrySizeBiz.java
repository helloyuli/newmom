package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProductionOrderCountrySizeAddDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountrySizeQueryDto;
import com.cnatii.mom.product.entity.ProductionOrderCountrySize;

import java.util.List;

/**
 * <p>
 * 生产订单关联国家 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
public interface ProductionOrderCountrySizeBiz extends IService<ProductionOrderCountrySize> {

    /**
     * 批量新增生产订单国家尺码信息
     *
     * @param addList 批量新增数据
     * @return 新增结果
     */
    boolean batchAdd(List<ProductionOrderCountrySizeAddDto> addList);


    /**
     * 查询生产订单国家尺码信息
     *
     * @param queryProductionOrderCountryDto 查询生产订单关联国家dto
     * @return 查询结果
     */
    List<ProductionOrderCountrySize> queryList(ProductionOrderCountrySizeQueryDto queryProductionOrderCountryDto);

}
