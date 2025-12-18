package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.RuleBrandOrderMonitorAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleBrandOrderMonitorModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleBrandOrderMonitorQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleBrandOrderMonitorViewDto;
import com.cnatii.mom.report.entity.RuleBrandOrderMonitor;
import com.cnatii.mom.report.vo.input.RuleBrandOrderMonitorPostVo;
import com.cnatii.mom.report.vo.input.RuleBrandOrderMonitorPutVo;
import com.cnatii.mom.report.vo.output.RuleBrandOrderMonitorGetVo;
import com.cnatii.mom.report.vo.query.RuleBrandOrderMonitorQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 品牌在线监控 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RuleBrandOrderMonitorMapper {

    RuleBrandOrderMonitorMapper INSTANCE = Mappers.getMapper(RuleBrandOrderMonitorMapper.class);

    RuleBrandOrderMonitorAddDto postVo2Dto(RuleBrandOrderMonitorPostVo source);

    RuleBrandOrderMonitor addDto2Entity(RuleBrandOrderMonitorAddDto source);

    List<RuleBrandOrderMonitor> addDtoList2Entity(List<RuleBrandOrderMonitorAddDto> source);

    RuleBrandOrderMonitorModifyDto putVo2Dto(RuleBrandOrderMonitorPutVo source);

    RuleBrandOrderMonitor modifyDto2Entity(RuleBrandOrderMonitorModifyDto source);

    RuleBrandOrderMonitorQueryDto queryVo2Dto(RuleBrandOrderMonitorQueryVo source);

    RuleBrandOrderMonitorViewDto entity2ViewDto(RuleBrandOrderMonitor source);

    List<RuleBrandOrderMonitorViewDto> entityList2ViewDtoList(List<RuleBrandOrderMonitor> source);

    RuleBrandOrderMonitorGetVo entity2Vo(RuleBrandOrderMonitor source);

    List<RuleBrandOrderMonitorGetVo> entityList2VoList(List<RuleBrandOrderMonitor> source);

    RuleBrandOrderMonitorGetVo viewDto2Vo(RuleBrandOrderMonitorViewDto source);

    List<RuleBrandOrderMonitorGetVo> viewDtoList2Vo(List<RuleBrandOrderMonitorViewDto> source);

    PageInfo<RuleBrandOrderMonitorViewDto> entityPage2ViewPage(PageInfo<RuleBrandOrderMonitor> source);
}
