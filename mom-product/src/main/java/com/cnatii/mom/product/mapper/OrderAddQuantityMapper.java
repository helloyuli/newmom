package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.OrderAddQuantityAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderAddQuantityModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderAddQuantityQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderAddQuantityViewDto;
import com.cnatii.mom.product.entity.OrderAddQuantity;
import com.cnatii.mom.product.vo.input.OrderAddQuantityPostVo;
import com.cnatii.mom.product.vo.input.OrderAddQuantityPutVo;
import com.cnatii.mom.product.vo.output.OrderAddQuantityGetVo;
import com.cnatii.mom.product.vo.query.OrderAddQuantityQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 销售订单加数表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OrderAddQuantityMapper {


    OrderAddQuantityMapper INSTANCE = Mappers.getMapper(OrderAddQuantityMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OrderAddQuantityAddDto }
     */
    OrderAddQuantityAddDto postVo2Dto(OrderAddQuantityPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OrderAddQuantity }
     */
    OrderAddQuantity addDto2Entity(OrderAddQuantityAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OrderAddQuantity }>
     */
    List<OrderAddQuantity> addDtoList2Entity(List<OrderAddQuantityAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OrderAddQuantityModifyDto }
     */
    OrderAddQuantityModifyDto putVo2Dto(OrderAddQuantityPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OrderAddQuantity }
     */
    OrderAddQuantity modifyDto2Entity(OrderAddQuantityModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OrderAddQuantityQueryDto }
     */
    OrderAddQuantityQueryDto queryVo2Dto(OrderAddQuantityQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link OrderAddQuantityViewDto }
     */
    OrderAddQuantityViewDto entity2ViewDto(OrderAddQuantity source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderAddQuantityViewDto }>
     */
    List<OrderAddQuantityViewDto> entityList2ViewDtoList(List<OrderAddQuantity> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OrderAddQuantityGetVo }
     */
    OrderAddQuantityGetVo entity2Vo(OrderAddQuantity source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderAddQuantityGetVo }>
     */
    List<OrderAddQuantityGetVo> entityList2VoList(List<OrderAddQuantity> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link OrderAddQuantityGetVo }
     */
    OrderAddQuantityGetVo viewDto2Vo(OrderAddQuantityViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderAddQuantityGetVo }>
     */
    List<OrderAddQuantityGetVo> viewDtoList2Vo(List<OrderAddQuantityViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OrderAddQuantityViewDto }>
     */
    PageInfo<OrderAddQuantityViewDto> entityPage2ViewPage(PageInfo<OrderAddQuantity> source);
}
