package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.OrderEfficiencyAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderEfficiencyModifyDto;
import com.cnatii.mom.common.product.dto.modify.TeamPositioningModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderEfficiencyQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderEfficiencyViewDto;
import com.cnatii.mom.product.entity.OrderEfficiency;
import com.cnatii.mom.product.vo.input.OrderEfficiencyPostVo;
import com.cnatii.mom.product.vo.input.OrderEfficiencyPutVo;
import com.cnatii.mom.product.vo.output.OrderEfficiencyGetVo;
import com.cnatii.mom.product.vo.query.OrderEfficiencyQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 订单时效信息 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OrderEfficiencyMapper {

    OrderEfficiencyMapper INSTANCE = Mappers.getMapper(OrderEfficiencyMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OrderEfficiencyAddDto }
     */
    OrderEfficiencyAddDto postVo2Dto(OrderEfficiencyPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OrderEfficiency }
     */
    OrderEfficiency addDto2Entity(OrderEfficiencyAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OrderEfficiency }>
     */
    List<OrderEfficiency> addDtoList2Entity(List<OrderEfficiencyAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OrderEfficiencyModifyDto }
     */
    OrderEfficiencyModifyDto putVo2Dto(OrderEfficiencyPutVo source);

    /**
     * dto列表2放入vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderEfficiencyPutVo }>
     */
    List<OrderEfficiencyPutVo> dtoList2PutVoList(List<OrderEfficiencyModifyDto> source);

    /**
     * 将vo列表2 dto列表
     *
     * @param putVos 把你
     * @return {@link List }<{@link OrderEfficiency }>
     */
    List<OrderEfficiency> putVoList2DtoList(List<OrderEfficiencyPutVo> putVos);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OrderEfficiency }
     */
    OrderEfficiency modifyDto2Entity(OrderEfficiencyModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OrderEfficiencyQueryDto }
     */
    OrderEfficiencyQueryDto queryVo2Dto(OrderEfficiencyQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OrderEfficiencyViewDto }
     */
    OrderEfficiencyViewDto entity2ViewDto(OrderEfficiency source);

    /**
     * 实体列表2 dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderEfficiencyAddDto }>
     */
    List<OrderEfficiencyAddDto> entityList2DtoList(List<OrderEfficiency> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OrderEfficiencyGetVo }
     */
    OrderEfficiencyGetVo entity2Vo(OrderEfficiency source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderEfficiencyGetVo }>
     */
    List<OrderEfficiencyGetVo> entityList2VoList(List<OrderEfficiency> source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderEfficiencyViewDto }>
     */
    List<OrderEfficiencyViewDto> entityList2ViewDtoList(List<OrderEfficiency> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OrderEfficiencyGetVo }
     */
    OrderEfficiencyGetVo viewDto2Vo(OrderEfficiencyViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderEfficiencyGetVo }>
     */
    List<OrderEfficiencyGetVo> viewDtoList2Vo(List<OrderEfficiencyViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OrderEfficiencyViewDto }>
     */
    PageInfo<OrderEfficiencyViewDto> entityPage2ViewPage(PageInfo<OrderEfficiency> source);
}
