package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.AssessedEfficiencyAddDto;
import com.cnatii.mom.common.report.dto.modify.AssessedEfficiencyModifyDto;
import com.cnatii.mom.common.report.dto.query.AssessedEfficiencyQueryDto;
import com.cnatii.mom.common.report.dto.view.AssessedEfficiencyViewDto;
import com.cnatii.mom.report.entity.AssessedEfficiency;
import com.cnatii.mom.report.vo.input.AssessedEfficiencyPostVo;
import com.cnatii.mom.report.vo.input.AssessedEfficiencyPutVo;
import com.cnatii.mom.report.vo.output.AssessedEfficiencyGetVo;
import com.cnatii.mom.report.vo.query.AssessedEfficiencyQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 核定效率维护表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-08-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AssessedEfficiencyMapper {

    AssessedEfficiencyMapper INSTANCE = Mappers.getMapper(AssessedEfficiencyMapper.class);

    AssessedEfficiencyAddDto postVo2Dto(AssessedEfficiencyPostVo source);

    AssessedEfficiency addDto2Entity(AssessedEfficiencyAddDto source);

    List<AssessedEfficiency> addDtoList2Entity(List<AssessedEfficiencyAddDto> source);

    AssessedEfficiencyModifyDto putVo2Dto(AssessedEfficiencyPutVo source);

    AssessedEfficiency modifyDto2Entity(AssessedEfficiencyModifyDto source);

    AssessedEfficiencyQueryDto queryVo2Dto(AssessedEfficiencyQueryVo source);

    AssessedEfficiencyViewDto entity2ViewDto(AssessedEfficiency source);

    List<AssessedEfficiencyViewDto> entityList2ViewDtoList(List<AssessedEfficiency> source);

    AssessedEfficiencyGetVo entity2Vo(AssessedEfficiency source);

    List<AssessedEfficiencyGetVo> entityList2VoList(List<AssessedEfficiency> source);

    AssessedEfficiencyGetVo viewDto2Vo(AssessedEfficiencyViewDto source);

    List<AssessedEfficiencyGetVo> viewDtoList2Vo(List<AssessedEfficiencyViewDto> source);

    PageInfo<AssessedEfficiencyViewDto> entityPage2ViewPage(PageInfo<AssessedEfficiency> source);
}
