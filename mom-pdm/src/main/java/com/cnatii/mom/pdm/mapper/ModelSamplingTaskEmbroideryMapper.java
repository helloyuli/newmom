package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskEmbroideryViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskEmbroidery;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskEmbroideryPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskEmbroideryPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskEmbroideryGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskEmbroideryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 开发订单印绣花任务表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSamplingTaskEmbroideryMapper {

    ModelSamplingTaskEmbroideryMapper INSTANCE = Mappers.getMapper(ModelSamplingTaskEmbroideryMapper.class);

    ModelSamplingTaskEmbroideryAddDto postVo2Dto(ModelSamplingTaskEmbroideryPostVo source);

    ModelSamplingTaskEmbroidery addDto2Entity(ModelSamplingTaskEmbroideryAddDto source);

    List<ModelSamplingTaskEmbroidery> addDtoList2Entity(List<ModelSamplingTaskEmbroideryAddDto> source);

    ModelSamplingTaskEmbroideryModifyDto putVo2Dto(ModelSamplingTaskEmbroideryPutVo source);

    ModelSamplingTaskEmbroidery modifyDto2Entity(ModelSamplingTaskEmbroideryModifyDto source);

    ModelSamplingTaskEmbroideryQueryDto queryVo2Dto(ModelSamplingTaskEmbroideryQueryVo source);

    ModelSamplingTaskEmbroideryViewDto entity2ViewDto(ModelSamplingTaskEmbroidery source);

    List<ModelSamplingTaskEmbroideryViewDto> entityList2ViewDtoList(List<ModelSamplingTaskEmbroidery> source);

    ModelSamplingTaskEmbroideryGetVo entity2Vo(ModelSamplingTaskEmbroidery source);

    List<ModelSamplingTaskEmbroideryGetVo> entityList2VoList(List<ModelSamplingTaskEmbroidery> source);

    ModelSamplingTaskEmbroideryGetVo viewDto2Vo(ModelSamplingTaskEmbroideryViewDto source);

    List<ModelSamplingTaskEmbroideryGetVo> viewDtoList2Vo(List<ModelSamplingTaskEmbroideryViewDto> source);

    PageInfo<ModelSamplingTaskEmbroideryViewDto> entityPage2ViewPage(PageInfo<ModelSamplingTaskEmbroidery> source);
}
