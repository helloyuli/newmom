package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataOrderLevelAddDto;
import com.cnatii.mom.common.data.dto.modify.DataOrderLevelModifyDto;
import com.cnatii.mom.common.data.dto.query.DataOrderLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataOrderLevelViewDto;
import com.cnatii.mom.data.entity.OrderLevel;
import com.cnatii.mom.data.vo.input.OrderLevelPostVo;
import com.cnatii.mom.data.vo.input.OrderLevelPutVo;
import com.cnatii.mom.data.vo.output.OrderLevelGetVo;
import com.cnatii.mom.data.vo.query.OrderLevelQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 订单系数 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OrderLevelMapper {

    OrderLevelMapper INSTANCE = Mappers.getMapper(OrderLevelMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataOrderLevelAddDto }
     */
    DataOrderLevelAddDto postVo2Dto(OrderLevelPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OrderLevel }
     */
    OrderLevel addDto2Entity(DataOrderLevelAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OrderLevel }>
     */
    List<OrderLevel> addDtoList2Entity(List<DataOrderLevelAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataOrderLevelModifyDto }
     */
    DataOrderLevelModifyDto putVo2Dto(OrderLevelPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OrderLevel }
     */
    OrderLevel modifyDto2Entity(DataOrderLevelModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataOrderLevelQueryDto }
     */
    DataOrderLevelQueryDto queryVo2Dto(OrderLevelQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataOrderLevelViewDto }
     */
    DataOrderLevelViewDto entity2ViewDto(OrderLevel source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataOrderLevelViewDto }>
     */
    List<DataOrderLevelViewDto> entityList2ViewDtoList(List<OrderLevel> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OrderLevelGetVo }
     */
    OrderLevelGetVo entity2Vo(OrderLevel source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderLevelGetVo }>
     */
    List<OrderLevelGetVo> entityList2VoList(List<OrderLevel> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OrderLevelGetVo }
     */
    OrderLevelGetVo viewDto2Vo(DataOrderLevelViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OrderLevelGetVo }>
     */
    List<OrderLevelGetVo> viewDtoList2Vo(List<DataOrderLevelViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataOrderLevelViewDto }>
     */
    PageInfo<DataOrderLevelViewDto> entityPage2ViewPage(PageInfo<OrderLevel> source);
}
