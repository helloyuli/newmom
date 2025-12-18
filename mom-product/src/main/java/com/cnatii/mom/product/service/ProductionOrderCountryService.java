package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.ProductionOrderCountryInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryInfoViewDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryProductOrderViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 生产订单关联国家 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
public interface ProductionOrderCountryService {

    ProductionOrderCountryInfoViewDto queryProductionOrderCountryInfoById(String id);

    PageInfo<ProductionOrderCountryInfoViewDto> queryProductionOrderCountryInfoPage(ProductionOrderCountryInfoQueryDto queryProductionOrderCountryDto);

    Object queryCountrySizeList(String productionOrderCountryInfoId);

    List<ProductionOrderCountryProductOrderViewDto> queryProductOrderList(String productionOrderCountryInfoId);
    
    Boolean taSyncOrderToSap(ProductionOrderCountryInfoQueryDto orderQueryDto);

    void taExportExcel(HttpServletResponse response, ProductionOrderCountryInfoQueryDto orderQueryDto);
}
