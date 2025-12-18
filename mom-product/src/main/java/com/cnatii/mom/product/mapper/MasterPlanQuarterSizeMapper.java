package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.MasterPlanQuarterSizeAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterSizeModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterSizeQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterSizeViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarterSize;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterSizePostVo;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterSizePutVo;
import com.cnatii.mom.product.vo.output.MasterPlanQuarterSizeGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanQuarterSizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划-季度计划尺码 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanQuarterSizeMapper {


    MasterPlanQuarterSizeMapper INSTANCE = Mappers.getMapper(MasterPlanQuarterSizeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeAddDto }
     */
    MasterPlanQuarterSizeAddDto postVo2Dto(MasterPlanQuarterSizePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSize }
     */
    MasterPlanQuarterSize addDto2Entity(MasterPlanQuarterSizeAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterSize }>
     */
    List<MasterPlanQuarterSize> addDtoList2Entity(List<MasterPlanQuarterSizeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeModifyDto }
     */
    MasterPlanQuarterSizeModifyDto putVo2Dto(MasterPlanQuarterSizePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSize }
     */
    MasterPlanQuarterSize modifyDto2Entity(MasterPlanQuarterSizeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeQueryDto }
     */
    MasterPlanQuarterSizeQueryDto queryVo2Dto(MasterPlanQuarterSizeQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeViewDto }
     */
    MasterPlanQuarterSizeViewDto entity2ViewDto(MasterPlanQuarterSize source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterSizeViewDto }>
     */
    List<MasterPlanQuarterSizeViewDto> entityList2ViewDtoList(List<MasterPlanQuarterSize> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeGetVo }
     */
    MasterPlanQuarterSizeGetVo entity2Vo(MasterPlanQuarterSize source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterSizeGetVo }>
     */
    List<MasterPlanQuarterSizeGetVo> entityList2VoList(List<MasterPlanQuarterSize> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeGetVo }
     */
    MasterPlanQuarterSizeGetVo viewDto2Vo(MasterPlanQuarterSizeViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterSizeGetVo }>
     */
    List<MasterPlanQuarterSizeGetVo> viewDtoList2Vo(List<MasterPlanQuarterSizeViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanQuarterSizeViewDto }>
     */
    PageInfo<MasterPlanQuarterSizeViewDto> entityPage2ViewPage(PageInfo<MasterPlanQuarterSize> source);
}
