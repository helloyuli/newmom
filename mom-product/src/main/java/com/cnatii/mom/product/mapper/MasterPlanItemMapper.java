package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.MasterPlanItemAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.MasterPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanItemViewDto;
import com.cnatii.mom.product.entity.MasterPlanItem;
import com.cnatii.mom.product.vo.input.MasterPlanItemPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanItemPutVo;
import com.cnatii.mom.product.vo.output.MasterPlanItemGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanItemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划表订单明细表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanItemMapper {

    MasterPlanItemMapper INSTANCE = Mappers.getMapper(MasterPlanItemMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanItemAddDto }
     */
    MasterPlanItemAddDto postVo2Dto(MasterPlanItemPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanItem }
     */
    MasterPlanItem addDto2Entity(MasterPlanItemAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanItem }>
     */
    List<MasterPlanItem> addDtoList2Entity(List<MasterPlanItemAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanItemModifyDto }
     */
    MasterPlanItemModifyDto putVo2Dto(MasterPlanItemPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanItem }
     */
    MasterPlanItem modifyDto2Entity(MasterPlanItemModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanItemQueryDto }
     */
    MasterPlanItemQueryDto queryVo2Dto(MasterPlanItemQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MasterPlanItemViewDto }
     */
    MasterPlanItemViewDto entity2ViewDto(MasterPlanItem source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanItemViewDto }>
     */
    List<MasterPlanItemViewDto> entityList2ViewDtoList(List<MasterPlanItem> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanItemGetVo }
     */
    MasterPlanItemGetVo entity2Vo(MasterPlanItem source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanItemGetVo }>
     */
    List<MasterPlanItemGetVo> entityList2VoList(List<MasterPlanItem> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanItemGetVo }
     */
    MasterPlanItemGetVo viewDto2Vo(MasterPlanItemViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanItemGetVo }>
     */
    List<MasterPlanItemGetVo> viewDtoList2Vo(List<MasterPlanItemViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanItemViewDto }>
     */
    PageInfo<MasterPlanItemViewDto> entityPage2ViewPage(PageInfo<MasterPlanItem> source);
}
