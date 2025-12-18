package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProductionOrderCountryInfoLinkAddDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountryInfoLinkQueryDto;
import com.cnatii.mom.product.entity.ProductionOrderCountryInfoLink;

import java.util.List;

/**
 * <p>
 * 生产订单关联国家 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
public interface ProductionOrderCountryInfoLinkBiz extends IService<ProductionOrderCountryInfoLink> {

    /**
     * 批量新增
     *
     * @param addDtoList 新增DTO列表
     */
    void batchAdd(List<ProductionOrderCountryInfoLinkAddDto> addDtoList);

    /**
     * 查询列表
     *
     * @param queryDto 查询DTO
     */
    List<ProductionOrderCountryInfoLink> queryList(ProductionOrderCountryInfoLinkQueryDto queryDto);
}
