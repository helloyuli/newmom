package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelPlushBasicSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushBasicSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushBasicSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushBasicSizeViewDto;
import com.cnatii.mom.pdm.entity.ModelPlushBasicSize;
import com.cnatii.mom.pdm.vo.input.ModelPlushBasicSizePostVo;
import com.cnatii.mom.pdm.vo.input.ModelPlushBasicSizePutVo;
import com.cnatii.mom.pdm.vo.output.ModelPlushBasicSizeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelPlushBasicSizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式基码充绒量表 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-01-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelPlushBasicSizeMapper {

    ModelPlushBasicSizeMapper INSTANCE = Mappers.getMapper(ModelPlushBasicSizeMapper.class);

    ModelPlushBasicSizeAddDto postVo2Dto(ModelPlushBasicSizePostVo source);

    ModelPlushBasicSize addDto2Entity(ModelPlushBasicSizeAddDto source);

    List<ModelPlushBasicSize> addDtoList2Entity(List<ModelPlushBasicSizeAddDto> source);

    ModelPlushBasicSizeModifyDto putVo2Dto(ModelPlushBasicSizePutVo source);

    ModelPlushBasicSize modifyDto2Entity(ModelPlushBasicSizeModifyDto source);

    ModelPlushBasicSizeQueryDto queryVo2Dto(ModelPlushBasicSizeQueryVo source);

    ModelPlushBasicSizeViewDto entity2ViewDto(ModelPlushBasicSize source);

    List<ModelPlushBasicSizeViewDto> entityList2ViewDtoList(List<ModelPlushBasicSize> source);

    ModelPlushBasicSizeGetVo entity2Vo(ModelPlushBasicSize source);

    List<ModelPlushBasicSizeGetVo> entityList2VoList(List<ModelPlushBasicSize> source);

    ModelPlushBasicSizeGetVo viewDto2Vo(ModelPlushBasicSizeViewDto source);

    List<ModelPlushBasicSizeGetVo> viewDtoList2Vo(List<ModelPlushBasicSizeViewDto> source);

    PageInfo<ModelPlushBasicSizeViewDto> entityPage2ViewPage(PageInfo<ModelPlushBasicSize> source);
}
