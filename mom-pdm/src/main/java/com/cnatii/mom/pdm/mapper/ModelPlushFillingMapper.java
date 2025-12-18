package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushFillingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingViewDto;
import com.cnatii.mom.pdm.entity.ModelPlushFilling;
import com.cnatii.mom.pdm.vo.input.ModelPlushFillingPostVo;
import com.cnatii.mom.pdm.vo.input.ModelPlushFillingPutVo;
import com.cnatii.mom.pdm.vo.output.ModelPlushFillingGetVo;
import com.cnatii.mom.pdm.vo.poi.ExportModelPlushFillingDetailsConverVo;
import com.cnatii.mom.pdm.vo.poi.ExportModelPlushFillingDetailsVo;
import com.cnatii.mom.pdm.vo.query.ModelPlushFillingQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式详情充绒表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelPlushFillingMapper {

    ModelPlushFillingMapper INSTANCE = Mappers.getMapper(ModelPlushFillingMapper.class);

    ModelPlushFillingAddDto postVo2Dto(ModelPlushFillingPostVo source);

    ModelPlushFilling addDto2Entity(ModelPlushFillingAddDto source);

    List<ModelPlushFilling> addDtoList2Entity(List<ModelPlushFillingAddDto> source);

    ModelPlushFillingModifyDto putVo2Dto(ModelPlushFillingPutVo source);

    ModelPlushFilling modifyDto2Entity(ModelPlushFillingModifyDto source);

    ModelPlushFillingQueryDto queryVo2Dto(ModelPlushFillingQueryVo source);

    ModelPlushFillingViewDto entity2ViewDto(ModelPlushFilling source);

    List<ModelPlushFillingViewDto> entityList2ViewDtoList(List<ModelPlushFilling> source);

    ModelPlushFillingGetVo entity2Vo(ModelPlushFilling source);

    List<ModelPlushFillingGetVo> entityList2VoList(List<ModelPlushFilling> source);

    ModelPlushFillingGetVo viewDto2Vo(ModelPlushFillingViewDto source);

    List<ModelPlushFillingGetVo> viewDtoList2Vo(List<ModelPlushFillingViewDto> source);

    PageInfo<ModelPlushFillingViewDto> entityPage2ViewPage(PageInfo<ModelPlushFilling> source);

    List<ExportModelPlushFillingDetailsVo> converList2VoList(List<ExportModelPlushFillingDetailsConverVo> converVoList);
}
