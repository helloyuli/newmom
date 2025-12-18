package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProductionOrderCountryAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderCountryModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountryQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryProductOrderViewDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryViewDto;
import com.cnatii.mom.product.entity.Order;
import com.cnatii.mom.product.entity.ProductionOrderCountry;
import com.cnatii.mom.product.vo.input.ProductionOrderCountryPostVo;
import com.cnatii.mom.product.vo.input.ProductionOrderCountryPutVo;
import com.cnatii.mom.product.vo.output.ProductionOrderCountryGetVo;
import com.cnatii.mom.product.vo.query.ProductionOrderCountryQueryVo;
import com.github.pagehelper.PageInfo;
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
public interface ProductionOrderCountryMapper {


    ProductionOrderCountryMapper INSTANCE = Mappers.getMapper(ProductionOrderCountryMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderCountryAddDto }
     */
    ProductionOrderCountryAddDto postVo2Dto(ProductionOrderCountryPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionOrderCountry }
     */
    ProductionOrderCountry addDto2Entity(ProductionOrderCountryAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderCountry }>
     */
    List<ProductionOrderCountry> addDtoList2Entity(List<ProductionOrderCountryAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderCountryModifyDto }
     */
    ProductionOrderCountryModifyDto putVo2Dto(ProductionOrderCountryPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionOrderCountry }
     */
    ProductionOrderCountry modifyDto2Entity(ProductionOrderCountryModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderCountryQueryDto }
     */
    ProductionOrderCountryQueryDto queryVo2Dto(ProductionOrderCountryQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ProductionOrderCountryViewDto }
     */
    ProductionOrderCountryViewDto entity2ViewDto(ProductionOrderCountry source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderCountryViewDto }>
     */
    List<ProductionOrderCountryViewDto> entityList2ViewDtoList(List<ProductionOrderCountry> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProductionOrderCountryGetVo }
     */
    ProductionOrderCountryGetVo entity2Vo(ProductionOrderCountry source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderCountryGetVo }>
     */
    List<ProductionOrderCountryGetVo> entityList2VoList(List<ProductionOrderCountry> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ProductionOrderCountryGetVo }
     */
    ProductionOrderCountryGetVo viewDto2Vo(ProductionOrderCountryViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderCountryGetVo }>
     */
    List<ProductionOrderCountryGetVo> viewDtoList2Vo(List<ProductionOrderCountryViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProductionOrderCountryViewDto }>
     */
    PageInfo<ProductionOrderCountryViewDto> entityPage2ViewPage(PageInfo<ProductionOrderCountry> source);

    /**
     * 订单列表转订单视图列表
     *
     * @param orders 订单列表
     * @return {@link List }<{@link ProductionOrderCountryProductOrderViewDto }>
     */
    List<ProductionOrderCountryProductOrderViewDto> productOrderList2ProductOrderViewDtoList(List<Order> orders);
}
