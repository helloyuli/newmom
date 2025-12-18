package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.vo.input.EasyPoiProgressTrackingVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetNewVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式打样任务表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSamplingTaskMapper {

    ModelSamplingTaskMapper INSTANCE = Mappers.getMapper(ModelSamplingTaskMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskAddDto }
     */
    ModelSamplingTaskAddDto postVo2Dto(ModelSamplingTaskPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTask }
     */
    ModelSamplingTask addDto2Entity(ModelSamplingTaskAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTask }>
     */
    List<ModelSamplingTask> addDtoList2Entity(List<ModelSamplingTaskAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskModifyDto }
     */
    ModelSamplingTaskModifyDto putVo2Dto(ModelSamplingTaskPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTask }
     */
    ModelSamplingTask modifyDto2Entity(ModelSamplingTaskModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskQueryDto }
     */
    List<ModelSamplingTask> modifyDtoList2EntityList(List<ModelSamplingTaskModifyDto> source);

    ModelSamplingTaskQueryDto queryVo2Dto(ModelSamplingTaskQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskViewDto }
     */
    ModelSamplingTaskViewDto entity2ViewDto(ModelSamplingTask source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskViewDto }>
     */
    List<ModelSamplingTaskViewDto> entityList2ViewDtoList(List<ModelSamplingTask> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskGetVo }
     */
    ModelSamplingTaskGetVo entity2Vo(ModelSamplingTask source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskGetVo }>
     */
    List<ModelSamplingTaskGetVo> entityList2VoList(List<ModelSamplingTask> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskGetVo }
     */
    ModelSamplingTaskGetVo viewDto2Vo(ModelSamplingTaskViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskGetVo }>
     */
    List<ModelSamplingTaskGetVo> viewDtoList2Vo(List<ModelSamplingTaskViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSamplingTaskViewDto }>
     */
    PageInfo<ModelSamplingTaskViewDto> entityPage2ViewPage(PageInfo<ModelSamplingTask> source);

    List<EasyPoiProgressTrackingVo> getVoList2ExportList(List<ModelSamplingTaskGetVo> source);

    List<ModelSamplingTaskQualityMeasureGetNewVo> viewDtoList2NewVo(List<ModelSamplingTaskQualityMeasureViewDto> source);
}
