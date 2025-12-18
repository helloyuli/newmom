package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.MasterPlanQuarterItemAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterItemModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterItemQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterItemViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarterItem;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterItemPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterItemPutVo;
import com.cnatii.mom.product.vo.output.MasterPlanQuarterItemGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanQuarterItemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划-季度计划明细 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanQuarterItemMapper {


    MasterPlanQuarterItemMapper INSTANCE = Mappers.getMapper(MasterPlanQuarterItemMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterItemAddDto }
     */
    MasterPlanQuarterItemAddDto postVo2Dto(MasterPlanQuarterItemPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterItem }
     */
    MasterPlanQuarterItem addDto2Entity(MasterPlanQuarterItemAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterItem }>
     */
    List<MasterPlanQuarterItem> addDtoList2Entity(List<MasterPlanQuarterItemAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterItemModifyDto }
     */
    MasterPlanQuarterItemModifyDto putVo2Dto(MasterPlanQuarterItemPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterItem }
     */
    MasterPlanQuarterItem modifyDto2Entity(MasterPlanQuarterItemModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterItemQueryDto }
     */
    MasterPlanQuarterItemQueryDto queryVo2Dto(MasterPlanQuarterItemQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterItemViewDto }
     */
    MasterPlanQuarterItemViewDto entity2ViewDto(MasterPlanQuarterItem source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterItemViewDto }>
     */
    List<MasterPlanQuarterItemViewDto> entityList2ViewDtoList(List<MasterPlanQuarterItem> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterItemGetVo }
     */
    MasterPlanQuarterItemGetVo entity2Vo(MasterPlanQuarterItem source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterItemGetVo }>
     */
    List<MasterPlanQuarterItemGetVo> entityList2VoList(List<MasterPlanQuarterItem> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterItemGetVo }
     */
    MasterPlanQuarterItemGetVo viewDto2Vo(MasterPlanQuarterItemViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterItemGetVo }>
     */
    List<MasterPlanQuarterItemGetVo> viewDtoList2Vo(List<MasterPlanQuarterItemViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanQuarterItemViewDto }>
     */
    PageInfo<MasterPlanQuarterItemViewDto> entityPage2ViewPage(PageInfo<MasterPlanQuarterItem> source);
}
