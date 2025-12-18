package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.DevelopCalendarAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopCalendarModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopCalendarQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopCalendarViewDto;
import com.cnatii.mom.pdm.entity.DevelopCalendar;
import com.cnatii.mom.pdm.vo.input.DevelopCalendarPostVo;
import com.cnatii.mom.pdm.vo.input.DevelopCalendarPutVo;
import com.cnatii.mom.pdm.vo.output.DevelopCalendarGetVo;
import com.cnatii.mom.pdm.vo.query.DevelopCalendarQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 开发日历 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DevelopCalendarMapper {

    DevelopCalendarMapper INSTANCE = Mappers.getMapper(DevelopCalendarMapper.class);

    DevelopCalendarAddDto postVo2Dto(DevelopCalendarPostVo source);

    DevelopCalendar addDto2Entity(DevelopCalendarAddDto source);

    List<DevelopCalendar> addDtoList2Entity(List<DevelopCalendarAddDto> source);

    DevelopCalendarModifyDto putVo2Dto(DevelopCalendarPutVo source);

    DevelopCalendar modifyDto2Entity(DevelopCalendarModifyDto source);

    DevelopCalendarQueryDto queryVo2Dto(DevelopCalendarQueryVo source);

    DevelopCalendarViewDto entity2ViewDto(DevelopCalendar source);

    List<DevelopCalendarViewDto> entityList2ViewDtoList(List<DevelopCalendar> source);

    DevelopCalendarGetVo entity2Vo(DevelopCalendar source);

    List<DevelopCalendarGetVo> entityList2VoList(List<DevelopCalendar> source);

    DevelopCalendarGetVo viewDto2Vo(DevelopCalendarViewDto source);

    List<DevelopCalendarGetVo> viewDtoList2Vo(List<DevelopCalendarViewDto> source);

    PageInfo<DevelopCalendarViewDto> entityPage2ViewPage(PageInfo<DevelopCalendar> source);
}
