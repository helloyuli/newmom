package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelWorkshopCourseAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopCourseModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopCourseQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.product.entity.ModelWorkshopCourse;
import com.cnatii.mom.product.vo.input.ModelWorkshopCoursePostVo;
import com.cnatii.mom.product.vo.input.ModelWorkshopCoursePutVo;
import com.cnatii.mom.product.vo.output.ModelWorkshopCourseGetVo;
import com.cnatii.mom.product.vo.query.ModelWorkshopCourseQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式-加工方案-裁片流向状态表 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelWorkshopCourseMapper {

    ModelWorkshopCourseMapper INSTANCE = Mappers.getMapper(ModelWorkshopCourseMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkshopCourseAddDto }
     */
    ModelWorkshopCourseAddDto postVo2Dto(ModelWorkshopCoursePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelWorkshopCourse }
     */
    ModelWorkshopCourse addDto2Entity(ModelWorkshopCourseAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopCourse }>
     */
    List<ModelWorkshopCourse> addDtoList2Entity(List<ModelWorkshopCourseAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkshopCourseModifyDto }
     */
    ModelWorkshopCourseModifyDto putVo2Dto(ModelWorkshopCoursePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelWorkshopCourse }
     */
    ModelWorkshopCourse modifyDto2Entity(ModelWorkshopCourseModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkshopCourseQueryDto }
     */
    ModelWorkshopCourseQueryDto queryVo2Dto(ModelWorkshopCourseQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelWorkshopCourseViewDto }
     */
    ModelWorkshopCourseViewDto entity2ViewDto(ModelWorkshopCourse source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopCourseViewDto }>
     */
    List<ModelWorkshopCourseViewDto> entityList2ViewDtoList(List<ModelWorkshopCourse> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelWorkshopCourseGetVo }
     */
    ModelWorkshopCourseGetVo entity2Vo(ModelWorkshopCourse source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopCourseGetVo }>
     */
    List<ModelWorkshopCourseGetVo> entityList2VoList(List<ModelWorkshopCourse> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelWorkshopCourseGetVo }
     */
    ModelWorkshopCourseGetVo viewDto2Vo(ModelWorkshopCourseViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopCourseGetVo }>
     */
    List<ModelWorkshopCourseGetVo> viewDtoList2Vo(List<ModelWorkshopCourseViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelWorkshopCourseViewDto }>
     */
    PageInfo<ModelWorkshopCourseViewDto> entityPage2ViewPage(PageInfo<ModelWorkshopCourse> source);
}
