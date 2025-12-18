package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.OrderProductionLinkAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderProductionLinkModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderProductionLinkQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderProductionLinkViewDto;
import com.cnatii.mom.product.entity.OrderProductionLink;
import com.cnatii.mom.product.vo.input.OrderProductionLinkPostVo;
import com.cnatii.mom.product.vo.input.OrderProductionLinkPutVo;
import com.cnatii.mom.product.vo.output.OrderProductionLinkGetVo;
import com.cnatii.mom.product.vo.query.OrderProductionLinkQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 销售订单关联生产订单表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-08-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OrderProductionLinkMapper {


    OrderProductionLinkMapper INSTANCE = Mappers.getMapper(OrderProductionLinkMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OrderProductionLinkAddDto }
     */
    OrderProductionLinkAddDto postVo2Dto(OrderProductionLinkPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OrderProductionLink }
     */
    OrderProductionLink addDto2Entity(OrderProductionLinkAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OrderProductionLink }>
     */
    List<OrderProductionLink> addDtoList2Entity(List<OrderProductionLinkAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OrderProductionLinkModifyDto }
     */
    OrderProductionLinkModifyDto putVo2Dto(OrderProductionLinkPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OrderProductionLink }
     */
    OrderProductionLink modifyDto2Entity(OrderProductionLinkModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OrderProductionLinkQueryDto }
     */
    OrderProductionLinkQueryDto queryVo2Dto(OrderProductionLinkQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link OrderProductionLinkViewDto }
     */
    OrderProductionLinkViewDto entity2ViewDto(OrderProductionLink source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderProductionLinkViewDto }>
     */
    List<OrderProductionLinkViewDto> entityList2ViewDtoList(List<OrderProductionLink> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OrderProductionLinkGetVo }
     */
    OrderProductionLinkGetVo entity2Vo(OrderProductionLink source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderProductionLinkGetVo }>
     */
    List<OrderProductionLinkGetVo> entityList2VoList(List<OrderProductionLink> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link OrderProductionLinkGetVo }
     */
    OrderProductionLinkGetVo viewDto2Vo(OrderProductionLinkViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderProductionLinkGetVo }>
     */
    List<OrderProductionLinkGetVo> viewDtoList2Vo(List<OrderProductionLinkViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OrderProductionLinkViewDto }>
     */
    PageInfo<OrderProductionLinkViewDto> entityPage2ViewPage(PageInfo<OrderProductionLink> source);
}
