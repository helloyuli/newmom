package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.HourlySalaryAddDto;
import com.cnatii.mom.common.report.dto.modify.HourlySalaryModifyDto;
import com.cnatii.mom.common.report.dto.query.HourlySalaryQueryDto;
import com.cnatii.mom.common.report.dto.view.HourlySalaryViewDto;
import com.cnatii.mom.report.entity.HourlySalary;
import com.cnatii.mom.report.vo.input.HourlySalaryPostVo;
import com.cnatii.mom.report.vo.input.HourlySalaryPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiHourlySalary;
import com.cnatii.mom.report.vo.output.HourlySalaryGetVo;
import com.cnatii.mom.report.vo.query.HourlySalaryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 计时工资表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface HourlySalaryMapper {

    HourlySalaryMapper INSTANCE = Mappers.getMapper(HourlySalaryMapper.class);

    HourlySalaryAddDto postVo2Dto(HourlySalaryPostVo source);

    HourlySalary addDto2Entity(HourlySalaryAddDto source);

    List<HourlySalary> addDtoList2Entity(List<HourlySalaryAddDto> source);

    HourlySalaryModifyDto putVo2Dto(HourlySalaryPutVo source);

    HourlySalary modifyDto2Entity(HourlySalaryModifyDto source);

    HourlySalaryQueryDto queryVo2Dto(HourlySalaryQueryVo source);

    HourlySalaryViewDto entity2ViewDto(HourlySalary source);

    List<HourlySalaryViewDto> entityList2ViewDtoList(List<HourlySalary> source);

    HourlySalaryGetVo entity2Vo(HourlySalary source);

    List<HourlySalaryGetVo> entityList2VoList(List<HourlySalary> source);

    HourlySalaryGetVo viewDto2Vo(HourlySalaryViewDto source);

    List<HourlySalaryGetVo> viewDtoList2Vo(List<HourlySalaryViewDto> source);

    PageInfo<HourlySalaryViewDto> entityPage2ViewPage(PageInfo<HourlySalary> source);

    List<HourlySalaryAddDto> easyPoiList2AddList(List<EasyPoiHourlySalary> source);

    List<EasyPoiHourlySalary> entityList2EasyPoiList(List<HourlySalary> source);
}
