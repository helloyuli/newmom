package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SampleClothingQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingQualityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingQualityViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingQuality;
import com.cnatii.mom.pdm.vo.input.SampleClothingQualityPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingQualityPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingQualityGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingQualityQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 样衣品质分析 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SampleClothingQualityMapper {

    SampleClothingQualityMapper INSTANCE = Mappers.getMapper(SampleClothingQualityMapper.class);

    SampleClothingQualityAddDto postVo2Dto(SampleClothingQualityPostVo source);

    SampleClothingQuality addDto2Entity(SampleClothingQualityAddDto source);

    List<SampleClothingQuality> addDtoList2Entity(List<SampleClothingQualityAddDto> source);

    SampleClothingQualityModifyDto putVo2Dto(SampleClothingQualityPutVo source);

    SampleClothingQuality modifyDto2Entity(SampleClothingQualityModifyDto source);

    SampleClothingQualityQueryDto queryVo2Dto(SampleClothingQualityQueryVo source);

    SampleClothingQualityViewDto entity2ViewDto(SampleClothingQuality source);

    List<SampleClothingQualityViewDto> entityList2ViewDtoList(List<SampleClothingQuality> source);

    SampleClothingQualityGetVo entity2Vo(SampleClothingQuality source);

    List<SampleClothingQualityGetVo> entityList2VoList(List<SampleClothingQuality> source);

    SampleClothingQualityGetVo viewDto2Vo(SampleClothingQualityViewDto source);

    List<SampleClothingQualityGetVo> viewDtoList2Vo(List<SampleClothingQualityViewDto> source);

    PageInfo<SampleClothingQualityViewDto> entityPage2ViewPage(PageInfo<SampleClothingQuality> source);
}
