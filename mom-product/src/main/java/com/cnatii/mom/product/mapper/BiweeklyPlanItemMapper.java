package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.BiweeklyPlanItemAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.cnatii.mom.product.entity.BiweeklyPlanItem;
import com.cnatii.mom.product.vo.input.BiweeklyPlanItemPostVo;
import com.cnatii.mom.product.vo.input.BiweeklyPlanItemPutVo;
import com.cnatii.mom.product.vo.output.BiweeklyPlanItemGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanItemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 双周计划明细表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BiweeklyPlanItemMapper {

    BiweeklyPlanItemMapper INSTANCE = Mappers.getMapper(BiweeklyPlanItemMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanItemAddDto }
     */
    BiweeklyPlanItemAddDto postVo2Dto(BiweeklyPlanItemPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link BiweeklyPlanItem }
     */
    BiweeklyPlanItem addDto2Entity(BiweeklyPlanItemAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanItem }>
     */
    List<BiweeklyPlanItem> addDtoList2Entity(List<BiweeklyPlanItemAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanItemModifyDto }
     */
    BiweeklyPlanItemModifyDto putVo2Dto(BiweeklyPlanItemPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link BiweeklyPlanItem }
     */
    BiweeklyPlanItem modifyDto2Entity(BiweeklyPlanItemModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanItemQueryDto }
     */
    BiweeklyPlanItemQueryDto queryVo2Dto(BiweeklyPlanItemQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanItemViewDto }
     */
    BiweeklyPlanItemViewDto entity2ViewDto(BiweeklyPlanItem source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanItemViewDto }>
     */
    List<BiweeklyPlanItemViewDto> entityList2ViewDtoList(List<BiweeklyPlanItem> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link BiweeklyPlanItemGetVo }
     */
    BiweeklyPlanItemGetVo entity2Vo(BiweeklyPlanItem source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanItemGetVo }>
     */
    List<BiweeklyPlanItemGetVo> entityList2VoList(List<BiweeklyPlanItem> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link BiweeklyPlanItemGetVo }
     */
    BiweeklyPlanItemGetVo viewDto2Vo(BiweeklyPlanItemViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanItemGetVo }>
     */
    List<BiweeklyPlanItemGetVo> viewDtoList2Vo(List<BiweeklyPlanItemViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link BiweeklyPlanItemViewDto }>
     */
    PageInfo<BiweeklyPlanItemViewDto> entityPage2ViewPage(PageInfo<BiweeklyPlanItem> source);


    /**
     * 将vo列表2 dto
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanItemModifyDto }>
     */
    List<BiweeklyPlanItemModifyDto> putVoList2Dto(List<BiweeklyPlanItemPutVo> source);


    /**
     * 将modifyDto列表 转换成 entity列表
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanItemModifyDto }>
     */
    List<BiweeklyPlanItem> modifyDtoList2Entity(List<BiweeklyPlanItemModifyDto> source);

}
