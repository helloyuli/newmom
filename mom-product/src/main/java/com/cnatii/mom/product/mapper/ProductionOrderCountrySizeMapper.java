package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProductionOrderCountrySizeAddDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryProductOrderViewDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountrySizeViewDto;
import com.cnatii.mom.product.entity.ProductionOrderCountrySize;
import com.cnatii.mom.product.vo.output.ProductionOrderCountryProductOrderGetVo;
import com.cnatii.mom.product.vo.output.ProductionOrderCountrySizeGetVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 生产订单关联国家 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductionOrderCountrySizeMapper {


    ProductionOrderCountrySizeMapper INSTANCE = Mappers.getMapper(ProductionOrderCountrySizeMapper.class);

    List<ProductionOrderCountrySize> addDtoList2Entity(List<ProductionOrderCountrySizeAddDto> addProductionOrderCountryDtoList);

    List<ProductionOrderCountrySizeGetVo> viewDto2Vo(List<ProductionOrderCountrySizeViewDto> list);

    List<ProductionOrderCountryProductOrderGetVo> viewDto2ProductOrderVo(List<ProductionOrderCountryProductOrderViewDto> list);
}
