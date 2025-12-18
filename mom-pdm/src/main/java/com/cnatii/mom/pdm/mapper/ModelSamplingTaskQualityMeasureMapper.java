package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityMeasureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQualityMeasure;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasurePostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasurePutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityMeasureQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 任务质检款式尺寸尺码表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSamplingTaskQualityMeasureMapper {


    ModelSamplingTaskQualityMeasureMapper INSTANCE = Mappers.getMapper(ModelSamplingTaskQualityMeasureMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureAddDto }
     */
    ModelSamplingTaskQualityMeasureAddDto postVo2Dto(ModelSamplingTaskQualityMeasurePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasure }
     */
    ModelSamplingTaskQualityMeasure addDto2Entity(ModelSamplingTaskQualityMeasureAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityMeasure }>
     */
    List<ModelSamplingTaskQualityMeasure> addDtoList2Entity(List<ModelSamplingTaskQualityMeasureAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureModifyDto }
     */
    ModelSamplingTaskQualityMeasureModifyDto putVo2Dto(ModelSamplingTaskQualityMeasurePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasure }
     */
    ModelSamplingTaskQualityMeasure modifyDto2Entity(ModelSamplingTaskQualityMeasureModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureQueryDto }
     */
    ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto(ModelSamplingTaskQualityMeasureQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureViewDto }
     */
    ModelSamplingTaskQualityMeasureViewDto entity2ViewDto(ModelSamplingTaskQualityMeasure source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityMeasureViewDto }>
     */
    List<ModelSamplingTaskQualityMeasureViewDto> entityList2ViewDtoList(List<ModelSamplingTaskQualityMeasure> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureGetVo }
     */
    ModelSamplingTaskQualityMeasureGetVo entity2Vo(ModelSamplingTaskQualityMeasure source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityMeasureGetVo }>
     */
    List<ModelSamplingTaskQualityMeasureGetVo> entityList2VoList(List<ModelSamplingTaskQualityMeasure> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureGetVo }
     */
    ModelSamplingTaskQualityMeasureGetVo viewDto2Vo(ModelSamplingTaskQualityMeasureViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityMeasureGetVo }>
     */
    List<ModelSamplingTaskQualityMeasureGetVo> viewDtoList2Vo(List<ModelSamplingTaskQualityMeasureViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSamplingTaskQualityMeasureViewDto }>
     */
    PageInfo<ModelSamplingTaskQualityMeasureViewDto> entityPage2ViewPage(PageInfo<ModelSamplingTaskQualityMeasure> source);


    ModelSamplingTaskQualityMeasureAddDto putVo2AddDto(ModelSamplingTaskQualityMeasurePutVo source);
}
