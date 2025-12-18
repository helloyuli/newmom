package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SizeGroupMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupMeasureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupMeasureViewDto;
import com.cnatii.mom.pdm.entity.SizeGroupMeasure;
import com.cnatii.mom.pdm.vo.input.SizeGroupMeasurePostVo;
import com.cnatii.mom.pdm.vo.input.SizeGroupMeasurePutVo;
import com.cnatii.mom.pdm.vo.output.SizeGroupMeasureGetVo;
import com.cnatii.mom.pdm.vo.query.SizeGroupMeasureQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式尺寸库-关联尺码 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SizeGroupMeasureMapper {

    SizeGroupMeasureMapper INSTANCE = Mappers.getMapper(SizeGroupMeasureMapper.class);

    SizeGroupMeasureAddDto postVo2Dto(SizeGroupMeasurePostVo source);

    SizeGroupMeasure addDto2Entity(SizeGroupMeasureAddDto source);

    List<SizeGroupMeasure> addDtoList2Entity(List<SizeGroupMeasureAddDto> source);

    SizeGroupMeasureModifyDto putVo2Dto(SizeGroupMeasurePutVo source);

    SizeGroupMeasure modifyDto2Entity(SizeGroupMeasureModifyDto source);

    SizeGroupMeasureQueryDto queryVo2Dto(SizeGroupMeasureQueryVo source);

    SizeGroupMeasureViewDto entity2ViewDto(SizeGroupMeasure source);

    List<SizeGroupMeasureViewDto> entityList2ViewDtoList(List<SizeGroupMeasure> source);

    SizeGroupMeasureGetVo entity2Vo(SizeGroupMeasure source);

    List<SizeGroupMeasureGetVo> entityList2VoList(List<SizeGroupMeasure> source);

    SizeGroupMeasureGetVo viewDto2Vo(SizeGroupMeasureViewDto source);

    List<SizeGroupMeasureGetVo> viewDtoList2Vo(List<SizeGroupMeasureViewDto> source);

    PageInfo<SizeGroupMeasureViewDto> entityPage2ViewPage(PageInfo<SizeGroupMeasure> source);
}
