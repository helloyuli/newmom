package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.BiweeklyPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanViewDto;
import com.cnatii.mom.product.entity.BiweeklyPlan;
import com.cnatii.mom.product.vo.input.BiweeklyPlanPostVo;
import com.cnatii.mom.product.vo.input.BiweeklyPlanPutVo;
import com.cnatii.mom.product.vo.output.BiweeklyPlanGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 双周计划表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BiweeklyPlanMapper {

    BiweeklyPlanMapper INSTANCE = Mappers.getMapper(BiweeklyPlanMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanAddDto }
     */
    BiweeklyPlanAddDto postVo2Dto(BiweeklyPlanPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link BiweeklyPlan }
     */
    BiweeklyPlan addDto2Entity(BiweeklyPlanAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlan }>
     */
    List<BiweeklyPlan> addDtoList2Entity(List<BiweeklyPlanAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanModifyDto }
     */
    BiweeklyPlanModifyDto putVo2Dto(BiweeklyPlanPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link BiweeklyPlan }
     */
    BiweeklyPlan modifyDto2Entity(BiweeklyPlanModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanQueryDto }
     */
    BiweeklyPlanQueryDto queryVo2Dto(BiweeklyPlanQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanViewDto }
     */
    BiweeklyPlanViewDto entity2ViewDto(BiweeklyPlan source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanViewDto }>
     */
    List<BiweeklyPlanViewDto> entityList2ViewDtoList(List<BiweeklyPlan> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link BiweeklyPlanGetVo }
     */
    BiweeklyPlanGetVo entity2Vo(BiweeklyPlan source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanGetVo }>
     */
    List<BiweeklyPlanGetVo> entityList2VoList(List<BiweeklyPlan> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link BiweeklyPlanGetVo }
     */
    BiweeklyPlanGetVo viewDto2Vo(BiweeklyPlanViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanGetVo }>
     */
    List<BiweeklyPlanGetVo> viewDtoList2Vo(List<BiweeklyPlanViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link BiweeklyPlanViewDto }>
     */
    PageInfo<BiweeklyPlanViewDto> entityPage2ViewPage(PageInfo<BiweeklyPlan> source);


}
