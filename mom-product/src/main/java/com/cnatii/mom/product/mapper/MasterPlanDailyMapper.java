package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.MasterPlanDailyAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanDailyModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanDailyQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanDailyGanttViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanDailyViewDto;
import com.cnatii.mom.product.entity.MasterPlanDaily;
import com.cnatii.mom.product.vo.input.MasterPlanDailyPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanDailyPutVo;
import com.cnatii.mom.product.vo.output.MasterPlanDailyGanttGetVo;
import com.cnatii.mom.product.vo.output.MasterPlanDailyGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanDailyQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划-日计划 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanDailyMapper {


    MasterPlanDailyMapper INSTANCE = Mappers.getMapper(MasterPlanDailyMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanDailyAddDto }
     */
    MasterPlanDailyAddDto postVo2Dto(MasterPlanDailyPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanDaily }
     */
    MasterPlanDaily addDto2Entity(MasterPlanDailyAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanDaily }>
     */
    List<MasterPlanDaily> addDtoList2Entity(List<MasterPlanDailyAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanDailyModifyDto }
     */
    MasterPlanDailyModifyDto putVo2Dto(MasterPlanDailyPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanDaily }
     */
    MasterPlanDaily modifyDto2Entity(MasterPlanDailyModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanDailyQueryDto }
     */
    MasterPlanDailyQueryDto queryVo2Dto(MasterPlanDailyQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MasterPlanDailyViewDto }
     */
    MasterPlanDailyViewDto entity2ViewDto(MasterPlanDaily source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanDailyViewDto }>
     */
    List<MasterPlanDailyViewDto> entityList2ViewDtoList(List<MasterPlanDaily> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanDailyGetVo }
     */
    MasterPlanDailyGetVo entity2Vo(MasterPlanDaily source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanDailyGetVo }>
     */
    List<MasterPlanDailyGetVo> entityList2VoList(List<MasterPlanDaily> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MasterPlanDailyGetVo }
     */
    MasterPlanDailyGetVo viewDto2Vo(MasterPlanDailyViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanDailyGetVo }>
     */
    List<MasterPlanDailyGetVo> viewDtoList2Vo(List<MasterPlanDailyViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanDailyViewDto }>
     */
    PageInfo<MasterPlanDailyViewDto> entityPage2ViewPage(PageInfo<MasterPlanDaily> source);

    /**
     * viewDto page转viewPage
     *
     * @param pageInfo 来源
     * @return {@link PageInfo }<{@link MasterPlanDailyGanttGetVo }>
     */
    PageInfo<MasterPlanDailyGanttGetVo> entityPage2GattViewPage(PageInfo<MasterPlanDailyGanttViewDto> pageInfo);
}
