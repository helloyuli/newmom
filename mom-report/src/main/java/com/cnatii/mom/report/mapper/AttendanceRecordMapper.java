package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.AttendanceRecordAddDto;
import com.cnatii.mom.common.report.dto.modify.AttendanceRecordModifyDto;
import com.cnatii.mom.common.report.dto.query.AttendanceRecordQueryDto;
import com.cnatii.mom.common.report.dto.view.AttendanceRecordViewDto;
import com.cnatii.mom.report.entity.AttendanceRecord;
import com.cnatii.mom.report.vo.input.AttendanceRecordPostVo;
import com.cnatii.mom.report.vo.input.AttendanceRecordPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiAttendanceRecord;
import com.cnatii.mom.report.vo.output.AttendanceRecordGetVo;
import com.cnatii.mom.report.vo.query.AttendanceRecordQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人力考勤表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AttendanceRecordMapper {

    AttendanceRecordMapper INSTANCE = Mappers.getMapper(AttendanceRecordMapper.class);

    AttendanceRecordAddDto postVo2Dto(AttendanceRecordPostVo source);

    AttendanceRecord addDto2Entity(AttendanceRecordAddDto source);

    List<AttendanceRecord> addDtoList2Entity(List<AttendanceRecordAddDto> source);

    AttendanceRecordModifyDto putVo2Dto(AttendanceRecordPutVo source);

    AttendanceRecord modifyDto2Entity(AttendanceRecordModifyDto source);

    AttendanceRecordQueryDto queryVo2Dto(AttendanceRecordQueryVo source);

    AttendanceRecordViewDto entity2ViewDto(AttendanceRecord source);

    List<AttendanceRecordViewDto> entityList2ViewDtoList(List<AttendanceRecord> source);

    AttendanceRecordGetVo entity2Vo(AttendanceRecord source);

    List<AttendanceRecordGetVo> entityList2VoList(List<AttendanceRecord> source);

    AttendanceRecordGetVo viewDto2Vo(AttendanceRecordViewDto source);

    List<AttendanceRecordGetVo> viewDtoList2Vo(List<AttendanceRecordViewDto> source);

    PageInfo<AttendanceRecordViewDto> entityPage2ViewPage(PageInfo<AttendanceRecord> source);

    List<AttendanceRecordAddDto> easyPoiList2AddList(List<EasyPoiAttendanceRecord> source);

    List<EasyPoiAttendanceRecord> entityList2EasyPoiList(List<AttendanceRecord> source);
}
