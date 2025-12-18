package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.OrderColorPriceAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderColorPriceModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderColorPriceQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderColorPriceViewDto;
import com.cnatii.mom.product.entity.OrderColorPrice;
import com.cnatii.mom.product.vo.input.OrderColorPricePostVo;
import com.cnatii.mom.product.vo.input.OrderColorPricePutVo;
import com.cnatii.mom.product.vo.output.OrderColorPriceGetVo;
import com.cnatii.mom.product.vo.query.OrderColorPriceQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 销售订单颜色金额表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OrderColorPriceMapper {

    OrderColorPriceMapper INSTANCE = Mappers.getMapper(OrderColorPriceMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OrderColorPriceAddDto }
     */
    OrderColorPriceAddDto postVo2Dto(OrderColorPricePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OrderColorPrice }
     */
    OrderColorPrice addDto2Entity(OrderColorPriceAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OrderColorPrice }>
     */
    List<OrderColorPrice> addDtoList2Entity(List<OrderColorPriceAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OrderColorPriceModifyDto }
     */
    OrderColorPriceModifyDto putVo2Dto(OrderColorPricePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OrderColorPrice }
     */
    OrderColorPrice modifyDto2Entity(OrderColorPriceModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OrderColorPriceQueryDto }
     */
    OrderColorPriceQueryDto queryVo2Dto(OrderColorPriceQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OrderColorPriceViewDto }
     */
    OrderColorPriceViewDto entity2ViewDto(OrderColorPrice source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderColorPriceViewDto }>
     */
    List<OrderColorPriceViewDto> entityList2ViewDtoList(List<OrderColorPrice> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OrderColorPriceGetVo }
     */
    OrderColorPriceGetVo entity2Vo(OrderColorPrice source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderColorPriceGetVo }>
     */
    List<OrderColorPriceGetVo> entityList2VoList(List<OrderColorPrice> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OrderColorPriceGetVo }
     */
    OrderColorPriceGetVo viewDto2Vo(OrderColorPriceViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderColorPriceGetVo }>
     */
    List<OrderColorPriceGetVo> viewDtoList2Vo(List<OrderColorPriceViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OrderColorPriceViewDto }>
     */
    PageInfo<OrderColorPriceViewDto> entityPage2ViewPage(PageInfo<OrderColorPrice> source);
}
