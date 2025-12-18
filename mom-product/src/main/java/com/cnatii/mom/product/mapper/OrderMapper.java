package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.OrderAddDto;
import com.cnatii.mom.common.product.dto.add.OrderSyncAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.product.entity.Order;
import com.cnatii.mom.product.vo.input.*;
import com.cnatii.mom.product.vo.input.poi.EasyPoiOrderViewDto;
import com.cnatii.mom.product.vo.output.OrderGetVo;
import com.cnatii.mom.product.vo.query.OrderQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 销售订单表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OrderMapper {

    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OrderAddDto }
     */
    OrderAddDto postVo2Dto(OrderPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Order }
     */
    Order addDto2Entity(OrderAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Order }>
     */
    List<Order> addDtoList2Entity(List<OrderAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OrderModifyDto }
     */
    OrderModifyDto putVo2Dto(OrderPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Order }
     */
    Order modifyDto2Entity(OrderModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OrderQueryDto }
     */
    OrderQueryDto queryVo2Dto(OrderQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OrderViewDto }
     */
    OrderViewDto entity2ViewDto(Order source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderViewDto }>
     */
    List<OrderViewDto> entityList2ViewDtoList(List<Order> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OrderGetVo }
     */
    OrderGetVo entity2Vo(Order source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderGetVo }>
     */
    List<OrderGetVo> entityList2VoList(List<Order> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OrderGetVo }
     */
    OrderGetVo viewDto2Vo(OrderViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderGetVo }>
     */
    List<OrderGetVo> viewDtoList2Vo(List<OrderViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OrderViewDto }>
     */
    PageInfo<OrderViewDto> entityPage2ViewPage(PageInfo<Order> source);

    /**
     * 同步vo2 dto
     *
     * @param source 来源
     * @return {@link OrderSyncAddDto }
     */
    OrderSyncAddDto syncVo2Dto(OrderSyncPostVo source);


    /**
     * 同安同步对象转换为ESCM同步对象
     *
     * @param source 来源
     * @return {@link OrderSyncAddDto }
     */
    OrderSyncAddDto taSyncVo2SyncAddDto(OrderSyncTaPostVo source);

    /**
     *  安同步对象转换为ESCM同步对象
     *
     * @param source  来源
     * @return {@link OrderSyncAddDto }
     */
    OrderSyncAddDto fobPostV2SyncAddDto(OrderFobPostVo source);

    /**
     * 订单视图列表转换为easyPoi订单列表
     *
     * @param exportDataList 来源
     * @return {@link List }<{@link EasyPoiOrderViewDto }>
     */
    List<EasyPoiOrderViewDto> viewList2EasyPoiOrderList(List<OrderViewDto> exportDataList);
}
