package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.MasterPlanMonthlyItemAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanMonthlyItemModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyItemQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyItemListViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyItemViewDto;
import com.cnatii.mom.product.entity.MasterPlanMonthlyItem;
import com.cnatii.mom.product.vo.input.MasterPlanMonthlyItemPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanMonthlyItemPutVo;
import com.cnatii.mom.product.vo.output.MasterPlanMonthlyItemGetVo;
import com.cnatii.mom.product.vo.output.MasterPlanMonthlyItemListGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyItemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划-月度计划明细 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanMonthlyItemMapper {


    MasterPlanMonthlyItemMapper INSTANCE = Mappers.getMapper(MasterPlanMonthlyItemMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemAddDto }
     */
    MasterPlanMonthlyItemAddDto postVo2Dto(MasterPlanMonthlyItemPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItem }
     */
    MasterPlanMonthlyItem addDto2Entity(MasterPlanMonthlyItemAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyItem }>
     */
    List<MasterPlanMonthlyItem> addDtoList2Entity(List<MasterPlanMonthlyItemAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemModifyDto }
     */
    MasterPlanMonthlyItemModifyDto putVo2Dto(MasterPlanMonthlyItemPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItem }
     */
    MasterPlanMonthlyItem modifyDto2Entity(MasterPlanMonthlyItemModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemQueryDto }
     */
    MasterPlanMonthlyItemQueryDto queryVo2Dto(MasterPlanMonthlyItemQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemViewDto }
     */
    MasterPlanMonthlyItemViewDto entity2ViewDto(MasterPlanMonthlyItem source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyItemViewDto }>
     */
    List<MasterPlanMonthlyItemViewDto> entityList2ViewDtoList(List<MasterPlanMonthlyItem> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemGetVo }
     */
    MasterPlanMonthlyItemGetVo entity2Vo(MasterPlanMonthlyItem source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyItemGetVo }>
     */
    List<MasterPlanMonthlyItemGetVo> entityList2VoList(List<MasterPlanMonthlyItem> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemGetVo }
     */
    MasterPlanMonthlyItemGetVo viewDto2Vo(MasterPlanMonthlyItemViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyItemGetVo }>
     */
    List<MasterPlanMonthlyItemGetVo> viewDtoList2Vo(List<MasterPlanMonthlyItemViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanMonthlyItemViewDto }>
     */
    PageInfo<MasterPlanMonthlyItemViewDto> entityPage2ViewPage(PageInfo<MasterPlanMonthlyItem> source);

    /**
     * viewDto列表转vo列表
     *
     * @param list 来源
     * @return {@link List }<{@link MasterPlanMonthlyItemListGetVo }>
     */
    List<MasterPlanMonthlyItemListGetVo> viewListDtoList2Vo(List<MasterPlanMonthlyItemListViewDto> list);

    /**
     * 列表实体转viewDto列表
     *
     * @param infoList 来源
     * @return {@link List }<{@link MasterPlanMonthlyItemListViewDto }>
     */
    List<MasterPlanMonthlyItemListViewDto> entityList2ListViewDtoList(List<MasterPlanMonthlyItem> infoList);

    /**
     * viewDto列表转viewPage
     *
     * @param pageList 来源
     * @return {@link PageInfo }<{@link MasterPlanMonthlyItemListGetVo }>
     */
    PageInfo<MasterPlanMonthlyItemListViewDto> viewDtoPage2ViewPage(PageInfo<MasterPlanMonthlyItemViewDto> pageList);
}
