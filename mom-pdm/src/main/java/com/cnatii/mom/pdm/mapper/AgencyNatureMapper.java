package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.AgencyNatureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyNatureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyNatureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyNatureViewDto;
import com.cnatii.mom.pdm.entity.AgencyNature;
import com.cnatii.mom.pdm.vo.input.AgencyNaturePostVo;
import com.cnatii.mom.pdm.vo.input.AgencyNaturePutVo;
import com.cnatii.mom.pdm.vo.output.AgencyNatureGetVo;
import com.cnatii.mom.pdm.vo.query.AgencyNatureQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 研发机构属性库 转换器
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AgencyNatureMapper {

    AgencyNatureMapper INSTANCE = Mappers.getMapper(AgencyNatureMapper.class);

    AgencyNatureAddDto postVo2Dto(AgencyNaturePostVo source);

    List<AgencyNatureAddDto> postVoList2DtoList(List<AgencyNaturePostVo> sourceList);

    AgencyNature addDto2Entity(AgencyNatureAddDto source);

    List<AgencyNature> addDtoList2Entity(List<AgencyNatureAddDto> source);

    AgencyNatureModifyDto putVo2Dto(AgencyNaturePutVo source);

    AgencyNature modifyDto2Entity(AgencyNatureModifyDto source);

    AgencyNatureQueryDto queryVo2Dto(AgencyNatureQueryVo source);

    AgencyNatureViewDto entity2ViewDto(AgencyNature source);

    List<AgencyNatureViewDto> entityList2ViewDtoList(List<AgencyNature> source);

    AgencyNatureGetVo entity2Vo(AgencyNature source);

    List<AgencyNatureGetVo> entityList2VoList(List<AgencyNature> source);

    AgencyNatureGetVo viewDto2Vo(AgencyNatureViewDto source);

    List<AgencyNatureGetVo> viewDtoList2Vo(List<AgencyNatureViewDto> source);

    PageInfo<AgencyNatureViewDto> entityPage2ViewPage(PageInfo<AgencyNature> source);
}
