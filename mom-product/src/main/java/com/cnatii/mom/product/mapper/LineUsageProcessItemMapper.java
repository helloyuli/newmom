package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.LineUsageProcessItemAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageProcessItemModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageProcessItemQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageProcessItemViewDto;
import com.cnatii.mom.product.dto.view.LineUsageProcessItemListViewDto;
import com.cnatii.mom.product.entity.LineUsageProcessItem;
import com.cnatii.mom.product.vo.input.LineUsageProcessItemListPostVo;
import com.cnatii.mom.product.vo.input.LineUsageProcessItemPostVo;
import com.cnatii.mom.product.vo.input.LineUsageProcessItemPutVo;
import com.cnatii.mom.product.vo.output.LineUsageProcessItemGetVo;
import com.cnatii.mom.product.vo.output.LineUsageProcessItemListGetVo;
import com.cnatii.mom.product.vo.query.LineUsageProcessItemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 线用量工序明细 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LineUsageProcessItemMapper {
 

    LineUsageProcessItemMapper INSTANCE = Mappers.getMapper(LineUsageProcessItemMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageProcessItemAddDto }
     */
    LineUsageProcessItemAddDto postVo2Dto(LineUsageProcessItemPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link LineUsageProcessItem }
     */
    LineUsageProcessItem addDto2Entity(LineUsageProcessItemAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageProcessItem }>
     */
    List<LineUsageProcessItem> addDtoList2Entity(List<LineUsageProcessItemAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageProcessItemModifyDto }
     */
    LineUsageProcessItemModifyDto putVo2Dto(LineUsageProcessItemPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link LineUsageProcessItem }
     */
    LineUsageProcessItem modifyDto2Entity(LineUsageProcessItemModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageProcessItemQueryDto }
     */
    LineUsageProcessItemQueryDto queryVo2Dto(LineUsageProcessItemQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link LineUsageProcessItemViewDto }
     */
    LineUsageProcessItemViewDto entity2ViewDto(LineUsageProcessItem source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageProcessItemViewDto }>
     */
    List<LineUsageProcessItemViewDto> entityList2ViewDtoList(List<LineUsageProcessItem> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link LineUsageProcessItemGetVo }
     */
    LineUsageProcessItemGetVo entity2Vo(LineUsageProcessItem source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageProcessItemGetVo }>
     */
    List<LineUsageProcessItemGetVo> entityList2VoList(List<LineUsageProcessItem> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link LineUsageProcessItemGetVo }
     */
    LineUsageProcessItemGetVo viewDto2Vo(LineUsageProcessItemViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageProcessItemGetVo }>
     */
    List<LineUsageProcessItemGetVo> viewDtoList2Vo(List<LineUsageProcessItemViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LineUsageProcessItemViewDto }>
     */
    PageInfo<LineUsageProcessItemViewDto> entityPage2ViewPage(PageInfo<LineUsageProcessItem> source);

    /**
     * listViewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageProcessItemGetVo }>
     */
    List<LineUsageProcessItemListGetVo> viewListDtoList2Vo(List<LineUsageProcessItemListViewDto> source);

    /**
     * viewDtoPage转换listViewDtoPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LineUsageProcessItemListViewDto }>
     */
    PageInfo<LineUsageProcessItemListViewDto> viewDtoPage2ViewPage(PageInfo<LineUsageProcessItemViewDto> source);

    /**
     * postVo列表转换listViewDto列表
     *
     * @param convertPostVo 来源
     * @return {@link List }<{@link LineUsageProcessItemListViewDto }>
     */
    List<LineUsageProcessItemListViewDto> convertPostVo2ListView(List<LineUsageProcessItemListPostVo> convertPostVo);
}
