package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.MasterPlanMonthlyItemSizeAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanMonthlyItemSizeModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyItemSizeQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyItemSizeViewDto;
import com.cnatii.mom.product.entity.MasterPlanMonthlyItemSize;
import com.cnatii.mom.product.vo.input.MasterPlanMonthlyItemSizePostVo;
import com.cnatii.mom.product.vo.input.MasterPlanMonthlyItemSizePutVo;
import com.cnatii.mom.product.vo.output.MasterPlanMonthlyItemSizeGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyItemSizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划-月度计划明细尺码 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanMonthlyItemSizeMapper {


    MasterPlanMonthlyItemSizeMapper INSTANCE = Mappers.getMapper(MasterPlanMonthlyItemSizeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemSizeAddDto }
     */
    MasterPlanMonthlyItemSizeAddDto postVo2Dto(MasterPlanMonthlyItemSizePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemSize }
     */
    MasterPlanMonthlyItemSize addDto2Entity(MasterPlanMonthlyItemSizeAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyItemSize }>
     */
    List<MasterPlanMonthlyItemSize> addDtoList2Entity(List<MasterPlanMonthlyItemSizeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemSizeModifyDto }
     */
    MasterPlanMonthlyItemSizeModifyDto putVo2Dto(MasterPlanMonthlyItemSizePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemSize }
     */
    MasterPlanMonthlyItemSize modifyDto2Entity(MasterPlanMonthlyItemSizeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemSizeQueryDto }
     */
    MasterPlanMonthlyItemSizeQueryDto queryVo2Dto(MasterPlanMonthlyItemSizeQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemSizeViewDto }
     */
    MasterPlanMonthlyItemSizeViewDto entity2ViewDto(MasterPlanMonthlyItemSize source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyItemSizeViewDto }>
     */
    List<MasterPlanMonthlyItemSizeViewDto> entityList2ViewDtoList(List<MasterPlanMonthlyItemSize> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemSizeGetVo }
     */
    MasterPlanMonthlyItemSizeGetVo entity2Vo(MasterPlanMonthlyItemSize source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyItemSizeGetVo }>
     */
    List<MasterPlanMonthlyItemSizeGetVo> entityList2VoList(List<MasterPlanMonthlyItemSize> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyItemSizeGetVo }
     */
    MasterPlanMonthlyItemSizeGetVo viewDto2Vo(MasterPlanMonthlyItemSizeViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyItemSizeGetVo }>
     */
    List<MasterPlanMonthlyItemSizeGetVo> viewDtoList2Vo(List<MasterPlanMonthlyItemSizeViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanMonthlyItemSizeViewDto }>
     */
    PageInfo<MasterPlanMonthlyItemSizeViewDto> entityPage2ViewPage(PageInfo<MasterPlanMonthlyItemSize> source);
}
