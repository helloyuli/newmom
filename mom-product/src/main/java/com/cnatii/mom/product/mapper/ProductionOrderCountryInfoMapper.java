package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProductionOrderCountryInfoAddDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountryInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryInfoViewDto;
import com.cnatii.mom.product.entity.ProductionOrderCountryInfo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiProductionOrderCountryDto;
import com.cnatii.mom.product.vo.output.ProductionOrderCountryInfoGetVo;
import com.cnatii.mom.product.vo.query.ProductionOrderCountryInfoQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * <p>
 * 生产订单关联国家视图 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductionOrderCountryInfoMapper {

    ProductionOrderCountryInfoMapper INSTANCE = Mappers.getMapper(ProductionOrderCountryInfoMapper.class);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionOrderCountryInfo }
     */
    ProductionOrderCountryInfo addDto2Entity(ProductionOrderCountryInfoAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderCountryInfo }>
     */
    List<ProductionOrderCountryInfo> addDtoList2Entity(List<ProductionOrderCountryInfoAddDto> source);

    /**
     * entity转换viewDto
     *
     * @param viewDto 来源
     * @return {@link ProductionOrderCountryInfoViewDto }
     */
    ProductionOrderCountryInfoViewDto entity2ViewDto(ProductionOrderCountryInfo viewDto);

    /**
     * entity列表转换viewDto列表
     *
     * @param srcPageInfo 来源
     * @return {@link List }<{@link ProductionOrderCountryInfoViewDto }>
     */
    PageInfo<ProductionOrderCountryInfoViewDto> entityPage2ViewPage(PageInfo<ProductionOrderCountryInfo> srcPageInfo);

    /**
     * viewDto列表转换vo
     *
     * @param list 来源
     * @return {@link List }<{@link ProductionOrderCountryInfoGetVo }>
     */
    List<ProductionOrderCountryInfoGetVo> viewDtoList2Vo(List<ProductionOrderCountryInfoViewDto> list);

    /**
     * queryVo转换dto
     *
     * @param queryProductionOrderCountryVo 来源
     * @return {@link ProductionOrderCountryInfoQueryDto }
     */
    ProductionOrderCountryInfoQueryDto queryVo2Dto(@Valid ProductionOrderCountryInfoQueryVo queryProductionOrderCountryVo);

    /**
     * viewDto转换vo
     *
     * @param viewDto 来源
     * @return {@link ProductionOrderCountryInfoGetVo }
     */
    ProductionOrderCountryInfoGetVo viewDto2Vo(ProductionOrderCountryInfoViewDto viewDto);

    /**
     * viewDto转换导出Dto
     *
     * @param viewDto 来源
     * @return {@link EasyPoiProductionOrderCountryDto }
     */
    EasyPoiProductionOrderCountryDto viewDto2ExportDto(ProductionOrderCountryInfoViewDto viewDto);

    /**
     * viewDto列表转换导出Dto列表
     *
     * @param list 来源
     * @return {@link List }<{@link EasyPoiProductionOrderCountryDto }>
     */
    List<EasyPoiProductionOrderCountryDto> viewDtoList2ExportDtoList(List<ProductionOrderCountryInfoViewDto> list);

    /**
     * entity转换addDto
     *
     * @param existInfo 来源
     * @return {@link ProductionOrderCountryInfoAddDto }
     */
    ProductionOrderCountryInfoAddDto entity2AddDto(ProductionOrderCountryInfo existInfo);
}