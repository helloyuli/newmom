package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQuality;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 打样管理样衣质检返工表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSamplingTaskQualityMapper {


    ModelSamplingTaskQualityMapper INSTANCE = Mappers.getMapper(ModelSamplingTaskQualityMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityAddDto }
     */
    ModelSamplingTaskQualityAddDto postVo2Dto(ModelSamplingTaskQualityPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQuality }
     */
    ModelSamplingTaskQuality addDto2Entity(ModelSamplingTaskQualityAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQuality }>
     */
    List<ModelSamplingTaskQuality> addDtoList2Entity(List<ModelSamplingTaskQualityAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityModifyDto }
     */
    ModelSamplingTaskQualityModifyDto putVo2Dto(ModelSamplingTaskQualityPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQuality }
     */
    ModelSamplingTaskQuality modifyDto2Entity(ModelSamplingTaskQualityModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityQueryDto }
     */
    ModelSamplingTaskQualityQueryDto queryVo2Dto(ModelSamplingTaskQualityQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityViewDto }
     */
    ModelSamplingTaskQualityViewDto entity2ViewDto(ModelSamplingTaskQuality source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityViewDto }>
     */
    List<ModelSamplingTaskQualityViewDto> entityList2ViewDtoList(List<ModelSamplingTaskQuality> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityGetVo }
     */
    ModelSamplingTaskQualityGetVo entity2Vo(ModelSamplingTaskQuality source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityGetVo }>
     */
    List<ModelSamplingTaskQualityGetVo> entityList2VoList(List<ModelSamplingTaskQuality> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityGetVo }
     */
    ModelSamplingTaskQualityGetVo viewDto2Vo(ModelSamplingTaskQualityViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityGetVo }>
     */
    List<ModelSamplingTaskQualityGetVo> viewDtoList2Vo(List<ModelSamplingTaskQualityViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSamplingTaskQualityViewDto }>
     */
    PageInfo<ModelSamplingTaskQualityViewDto> entityPage2ViewPage(PageInfo<ModelSamplingTaskQuality> source);

    List<ModelSamplingTaskQualityAddDto> postVoList2Dto(List<ModelSamplingTaskQualityPostVo> source);
}
