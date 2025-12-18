package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.EmployeeAwardPenaltyAddDto;
import com.cnatii.mom.common.report.dto.modify.EmployeeAwardPenaltyModifyDto;
import com.cnatii.mom.common.report.dto.query.EmployeeAwardPenaltyQueryDto;
import com.cnatii.mom.common.report.dto.view.EmployeeAwardPenaltyViewDto;
import com.cnatii.mom.report.entity.EmployeeAwardPenalty;
import com.cnatii.mom.report.vo.input.EmployeeAwardPenaltyPostVo;
import com.cnatii.mom.report.vo.input.EmployeeAwardPenaltyPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiEmployeeAwardPenalty;
import com.cnatii.mom.report.vo.output.EmployeeAwardPenaltyGetVo;
import com.cnatii.mom.report.vo.query.EmployeeAwardPenaltyQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 员工奖罚表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface EmployeeAwardPenaltyMapper {

    EmployeeAwardPenaltyMapper INSTANCE = Mappers.getMapper(EmployeeAwardPenaltyMapper.class);

    EmployeeAwardPenaltyAddDto postVo2Dto(EmployeeAwardPenaltyPostVo source);

    EmployeeAwardPenalty addDto2Entity(EmployeeAwardPenaltyAddDto source);

    List<EmployeeAwardPenalty> addDtoList2Entity(List<EmployeeAwardPenaltyAddDto> source);

    EmployeeAwardPenaltyModifyDto putVo2Dto(EmployeeAwardPenaltyPutVo source);

    EmployeeAwardPenalty modifyDto2Entity(EmployeeAwardPenaltyModifyDto source);

    EmployeeAwardPenaltyQueryDto queryVo2Dto(EmployeeAwardPenaltyQueryVo source);

    EmployeeAwardPenaltyViewDto entity2ViewDto(EmployeeAwardPenalty source);

    List<EmployeeAwardPenaltyViewDto> entityList2ViewDtoList(List<EmployeeAwardPenalty> source);

    EmployeeAwardPenaltyGetVo entity2Vo(EmployeeAwardPenalty source);

    List<EmployeeAwardPenaltyGetVo> entityList2VoList(List<EmployeeAwardPenalty> source);

    EmployeeAwardPenaltyGetVo viewDto2Vo(EmployeeAwardPenaltyViewDto source);

    List<EmployeeAwardPenaltyGetVo> viewDtoList2Vo(List<EmployeeAwardPenaltyViewDto> source);

    PageInfo<EmployeeAwardPenaltyViewDto> entityPage2ViewPage(PageInfo<EmployeeAwardPenalty> source);

    List<EmployeeAwardPenaltyAddDto> easyPoiList2AddList(List<EasyPoiEmployeeAwardPenalty> source);

    List<EasyPoiEmployeeAwardPenalty> entityList2EasyPoiList(List<EmployeeAwardPenalty> source);
}
