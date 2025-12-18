package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.OrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.vo.input.OrderDetailsPostVo;
import com.cnatii.mom.product.vo.input.OrderDetailsPutVo;
import com.cnatii.mom.product.vo.output.OrderDetailsGetVo;
import com.cnatii.mom.product.vo.query.OrderDetailsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 销售订单详情表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OrderDetailsMapper {

    OrderDetailsMapper INSTANCE = Mappers.getMapper(OrderDetailsMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OrderDetailsAddDto }
     */
    OrderDetailsAddDto postVo2Dto(OrderDetailsPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OrderDetails }
     */
    OrderDetails addDto2Entity(OrderDetailsAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OrderDetails }>
     */
    List<OrderDetails> addDtoList2Entity(List<OrderDetailsAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OrderDetailsModifyDto }
     */
    OrderDetailsModifyDto putVo2Dto(OrderDetailsPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OrderDetails }
     */
    OrderDetails modifyDto2Entity(OrderDetailsModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OrderDetailsQueryDto }
     */
    OrderDetailsQueryDto queryVo2Dto(OrderDetailsQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OrderDetailsViewDto }
     */
    OrderDetailsViewDto entity2ViewDto(OrderDetails source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    List<OrderDetailsViewDto> entityList2ViewDtoList(List<OrderDetails> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OrderDetailsGetVo }
     */
    OrderDetailsGetVo entity2Vo(OrderDetails source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderDetailsGetVo }>
     */
    List<OrderDetailsGetVo> entityList2VoList(List<OrderDetails> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OrderDetailsGetVo }
     */
    OrderDetailsGetVo viewDto2Vo(OrderDetailsViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderDetailsGetVo }>
     */
    List<OrderDetailsGetVo> viewDtoList2Vo(List<OrderDetailsViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OrderDetailsViewDto }>
     */
    PageInfo<OrderDetailsViewDto> entityPage2ViewPage(PageInfo<OrderDetails> source);
}
