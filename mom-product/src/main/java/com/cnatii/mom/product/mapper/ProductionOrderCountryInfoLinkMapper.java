package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProductionOrderCountryInfoLinkAddDto;
import com.cnatii.mom.product.entity.ProductionOrderCountryInfoLink;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * <p>
 * 生产订单关联国家视图链接 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductionOrderCountryInfoLinkMapper {

    ProductionOrderCountryInfoLinkMapper INSTANCE = Mappers.getMapper(ProductionOrderCountryInfoLinkMapper.class);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionOrderCountryInfoLink }
     */
    ProductionOrderCountryInfoLink addDto2Entity(ProductionOrderCountryInfoLinkAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderCountryInfoLink }>
     */
    List<ProductionOrderCountryInfoLink> addDtoList2Entity(List<ProductionOrderCountryInfoLinkAddDto> source);
}