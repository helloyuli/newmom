package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityMeasureDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureDetailViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQualityMeasureDetail;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasureDetailPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasureDetailPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureDetailGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityMeasureDetailQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 任务质检款式尺寸详情表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSamplingTaskQualityMeasureDetailMapper {


    ModelSamplingTaskQualityMeasureDetailMapper INSTANCE = Mappers.getMapper(ModelSamplingTaskQualityMeasureDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureDetailAddDto }
     */
    ModelSamplingTaskQualityMeasureDetailAddDto postVo2Dto(ModelSamplingTaskQualityMeasureDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureDetail }
     */
    ModelSamplingTaskQualityMeasureDetail addDto2Entity(ModelSamplingTaskQualityMeasureDetailAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityMeasureDetail }>
     */
    List<ModelSamplingTaskQualityMeasureDetail> addDtoList2Entity(List<ModelSamplingTaskQualityMeasureDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureDetailModifyDto }
     */
    ModelSamplingTaskQualityMeasureDetailModifyDto putVo2Dto(ModelSamplingTaskQualityMeasureDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureDetail }
     */
    ModelSamplingTaskQualityMeasureDetail modifyDto2Entity(ModelSamplingTaskQualityMeasureDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureDetailQueryDto }
     */
    ModelSamplingTaskQualityMeasureDetailQueryDto queryVo2Dto(ModelSamplingTaskQualityMeasureDetailQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureDetailViewDto }
     */
    ModelSamplingTaskQualityMeasureDetailViewDto entity2ViewDto(ModelSamplingTaskQualityMeasureDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityMeasureDetailViewDto }>
     */
    List<ModelSamplingTaskQualityMeasureDetailViewDto> entityList2ViewDtoList(List<ModelSamplingTaskQualityMeasureDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureDetailGetVo }
     */
    ModelSamplingTaskQualityMeasureDetailGetVo entity2Vo(ModelSamplingTaskQualityMeasureDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityMeasureDetailGetVo }>
     */
    List<ModelSamplingTaskQualityMeasureDetailGetVo> entityList2VoList(List<ModelSamplingTaskQualityMeasureDetail> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQualityMeasureDetailGetVo }
     */
    ModelSamplingTaskQualityMeasureDetailGetVo viewDto2Vo(ModelSamplingTaskQualityMeasureDetailViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityMeasureDetailGetVo }>
     */
    List<ModelSamplingTaskQualityMeasureDetailGetVo> viewDtoList2Vo(List<ModelSamplingTaskQualityMeasureDetailViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSamplingTaskQualityMeasureDetailViewDto }>
     */
    PageInfo<ModelSamplingTaskQualityMeasureDetailViewDto> entityPage2ViewPage(PageInfo<ModelSamplingTaskQualityMeasureDetail> source);

    /**
     * putVo列表转modifyDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskQualityMeasureDetailModifyDto }>
     */
    List<ModelSamplingTaskQualityMeasureDetailModifyDto> putVoList2DtoList(List<ModelSamplingTaskQualityMeasureDetailPutVo> source);

    List<ModelSamplingTaskQualityMeasureDetailAddDto> putVoList2AddDtoList(List<ModelSamplingTaskQualityMeasureDetailPutVo> source);
}
