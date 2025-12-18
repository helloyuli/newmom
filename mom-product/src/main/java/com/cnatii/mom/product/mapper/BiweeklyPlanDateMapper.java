package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanDateModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanDateQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanDateViewDto;
import com.cnatii.mom.product.entity.BiweeklyPlanDate;
import com.cnatii.mom.product.vo.input.BiweeklyPlanDatePostVo;
import com.cnatii.mom.product.vo.input.BiweeklyPlanDatePutVo;
import com.cnatii.mom.product.vo.output.BiweeklyPlanDateGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanDateQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 双周计划日期关联表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-01-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BiweeklyPlanDateMapper {

    BiweeklyPlanDateMapper INSTANCE = Mappers.getMapper(BiweeklyPlanDateMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanDateAddDto }
     */
    BiweeklyPlanDateAddDto postVo2Dto(BiweeklyPlanDatePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link BiweeklyPlanDate }
     */
    BiweeklyPlanDate addDto2Entity(BiweeklyPlanDateAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanDate }>
     */
    List<BiweeklyPlanDate> addDtoList2Entity(List<BiweeklyPlanDateAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanDateModifyDto }
     */
    BiweeklyPlanDateModifyDto putVo2Dto(BiweeklyPlanDatePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link BiweeklyPlanDate }
     */
    BiweeklyPlanDate modifyDto2Entity(BiweeklyPlanDateModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanDateQueryDto }
     */
    BiweeklyPlanDateQueryDto queryVo2Dto(BiweeklyPlanDateQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link BiweeklyPlanDateViewDto }
     */
    BiweeklyPlanDateViewDto entity2ViewDto(BiweeklyPlanDate source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanDateViewDto }>
     */
    List<BiweeklyPlanDateViewDto> entityList2ViewDtoList(List<BiweeklyPlanDate> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link BiweeklyPlanDateGetVo }
     */
    BiweeklyPlanDateGetVo entity2Vo(BiweeklyPlanDate source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanDateGetVo }>
     */
    List<BiweeklyPlanDateGetVo> entityList2VoList(List<BiweeklyPlanDate> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link BiweeklyPlanDateGetVo }
     */
    BiweeklyPlanDateGetVo viewDto2Vo(BiweeklyPlanDateViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BiweeklyPlanDateGetVo }>
     */
    List<BiweeklyPlanDateGetVo> viewDtoList2Vo(List<BiweeklyPlanDateViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link BiweeklyPlanDateViewDto }>
     */
    PageInfo<BiweeklyPlanDateViewDto> entityPage2ViewPage(PageInfo<BiweeklyPlanDate> source);
}
