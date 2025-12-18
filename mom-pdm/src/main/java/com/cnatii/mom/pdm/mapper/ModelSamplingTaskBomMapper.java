package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskBomAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskBomQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskBomViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskBom;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskBomPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskBomPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskBomGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskBomQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 开发订单打样物料数据 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSamplingTaskBomMapper {

    ModelSamplingTaskBomMapper INSTANCE = Mappers.getMapper(ModelSamplingTaskBomMapper.class);

    ModelSamplingTaskBomAddDto postVo2Dto(ModelSamplingTaskBomPostVo source);

    ModelSamplingTaskBom addDto2Entity(ModelSamplingTaskBomAddDto source);

    List<ModelSamplingTaskBom> addDtoList2Entity(List<ModelSamplingTaskBomAddDto> source);

    ModelSamplingTaskBomModifyDto putVo2Dto(ModelSamplingTaskBomPutVo source);

    ModelSamplingTaskBom modifyDto2Entity(ModelSamplingTaskBomModifyDto source);

    ModelSamplingTaskBomQueryDto queryVo2Dto(ModelSamplingTaskBomQueryVo source);

    ModelSamplingTaskBomViewDto entity2ViewDto(ModelSamplingTaskBom source);

    List<ModelSamplingTaskBomViewDto> entityList2ViewDtoList(List<ModelSamplingTaskBom> source);

    ModelSamplingTaskBomGetVo entity2Vo(ModelSamplingTaskBom source);

    List<ModelSamplingTaskBomGetVo> entityList2VoList(List<ModelSamplingTaskBom> source);

    ModelSamplingTaskBomGetVo viewDto2Vo(ModelSamplingTaskBomViewDto source);

    List<ModelSamplingTaskBomGetVo> viewDtoList2Vo(List<ModelSamplingTaskBomViewDto> source);

    PageInfo<ModelSamplingTaskBomViewDto> entityPage2ViewPage(PageInfo<ModelSamplingTaskBom> source);
}
