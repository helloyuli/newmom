package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.WaitOrderPoolItemAddDto;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolItemModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolItemQueryDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolItemViewDto;
import com.cnatii.mom.product.entity.WaitOrderPoolItem;
import com.cnatii.mom.product.vo.input.WaitOrderPoolItemPostVo;
import com.cnatii.mom.product.vo.input.WaitOrderPoolItemPutVo;
import com.cnatii.mom.product.vo.output.WaitOrderPoolItemGetVo;
import com.cnatii.mom.product.vo.query.WaitOrderPoolItemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 待排产订单池订单明细表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WaitOrderPoolItemMapper {

    WaitOrderPoolItemMapper INSTANCE = Mappers.getMapper(WaitOrderPoolItemMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WaitOrderPoolItemAddDto }
     */
    WaitOrderPoolItemAddDto postVo2Dto(WaitOrderPoolItemPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link WaitOrderPoolItem }
     */
    WaitOrderPoolItem addDto2Entity(WaitOrderPoolItemAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link WaitOrderPoolItem }>
     */
    List<WaitOrderPoolItem> addDtoList2Entity(List<WaitOrderPoolItemAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WaitOrderPoolItemModifyDto }
     */
    WaitOrderPoolItemModifyDto putVo2Dto(WaitOrderPoolItemPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link WaitOrderPoolItem }
     */
    WaitOrderPoolItem modifyDto2Entity(WaitOrderPoolItemModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WaitOrderPoolItemQueryDto }
     */
    WaitOrderPoolItemQueryDto queryVo2Dto(WaitOrderPoolItemQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WaitOrderPoolItemViewDto }
     */
    WaitOrderPoolItemViewDto entity2ViewDto(WaitOrderPoolItem source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WaitOrderPoolItemViewDto }>
     */
    List<WaitOrderPoolItemViewDto> entityList2ViewDtoList(List<WaitOrderPoolItem> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WaitOrderPoolItemGetVo }
     */
    WaitOrderPoolItemGetVo entity2Vo(WaitOrderPoolItem source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WaitOrderPoolItemGetVo }>
     */
    List<WaitOrderPoolItemGetVo> entityList2VoList(List<WaitOrderPoolItem> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WaitOrderPoolItemGetVo }
     */
    WaitOrderPoolItemGetVo viewDto2Vo(WaitOrderPoolItemViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WaitOrderPoolItemGetVo }>
     */
    List<WaitOrderPoolItemGetVo> viewDtoList2Vo(List<WaitOrderPoolItemViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WaitOrderPoolItemViewDto }>
     */
    PageInfo<WaitOrderPoolItemViewDto> entityPage2ViewPage(PageInfo<WaitOrderPoolItem> source);

    /**
     * 将vo列表2 dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WaitOrderPoolItemModifyDto }>
     */
    List<WaitOrderPoolItemModifyDto> putVoList2DtoList(List<WaitOrderPoolItemPutVo> source);
}

