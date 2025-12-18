package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.RuleBrandCompleteMonitorAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleBrandCompleteMonitorModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleBrandCompleteMonitorQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleBrandCompleteMonitorViewDto;
import com.cnatii.mom.report.entity.RuleBrandCompleteMonitor;
import com.cnatii.mom.report.vo.input.RuleBrandCompleteMonitorPostVo;
import com.cnatii.mom.report.vo.input.RuleBrandCompleteMonitorPutVo;
import com.cnatii.mom.report.vo.output.RuleBrandCompleteMonitorGetVo;
import com.cnatii.mom.report.vo.query.RuleBrandCompleteMonitorQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 品牌完成情况总览 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RuleBrandCompleteMonitorMapper {

    RuleBrandCompleteMonitorMapper INSTANCE = Mappers.getMapper(RuleBrandCompleteMonitorMapper.class);

    RuleBrandCompleteMonitorAddDto postVo2Dto(RuleBrandCompleteMonitorPostVo source);

    RuleBrandCompleteMonitor addDto2Entity(RuleBrandCompleteMonitorAddDto source);

    List<RuleBrandCompleteMonitor> addDtoList2Entity(List<RuleBrandCompleteMonitorAddDto> source);

    RuleBrandCompleteMonitorModifyDto putVo2Dto(RuleBrandCompleteMonitorPutVo source);

    RuleBrandCompleteMonitor modifyDto2Entity(RuleBrandCompleteMonitorModifyDto source);

    RuleBrandCompleteMonitorQueryDto queryVo2Dto(RuleBrandCompleteMonitorQueryVo source);

    RuleBrandCompleteMonitorViewDto entity2ViewDto(RuleBrandCompleteMonitor source);

    List<RuleBrandCompleteMonitorViewDto> entityList2ViewDtoList(List<RuleBrandCompleteMonitor> source);

    RuleBrandCompleteMonitorGetVo entity2Vo(RuleBrandCompleteMonitor source);

    List<RuleBrandCompleteMonitorGetVo> entityList2VoList(List<RuleBrandCompleteMonitor> source);

    RuleBrandCompleteMonitorGetVo viewDto2Vo(RuleBrandCompleteMonitorViewDto source);

    List<RuleBrandCompleteMonitorGetVo> viewDtoList2Vo(List<RuleBrandCompleteMonitorViewDto> source);

    PageInfo<RuleBrandCompleteMonitorViewDto> entityPage2ViewPage(PageInfo<RuleBrandCompleteMonitor> source);
}
