package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SchedulingPlanQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanViewDto;
import com.cnatii.mom.pdm.entity.SchedulingPlan;
import com.cnatii.mom.pdm.vo.input.SchedulingPlanPostVo;
import com.cnatii.mom.pdm.vo.input.SchedulingPlanPutVo;
import com.cnatii.mom.pdm.vo.output.SchedulingPlanGetVo;
import com.cnatii.mom.pdm.vo.query.SchedulingPlanQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 排产计划主表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SchedulingPlanMapper {

    SchedulingPlanMapper INSTANCE = Mappers.getMapper(SchedulingPlanMapper.class);

    SchedulingPlanAddDto postVo2Dto(SchedulingPlanPostVo source);

    SchedulingPlan addDto2Entity(SchedulingPlanAddDto source);

    List<SchedulingPlan> addDtoList2Entity(List<SchedulingPlanAddDto> source);

    SchedulingPlanModifyDto putVo2Dto(SchedulingPlanPutVo source);

    SchedulingPlan modifyDto2Entity(SchedulingPlanModifyDto source);

    SchedulingPlanQueryDto queryVo2Dto(SchedulingPlanQueryVo source);

    SchedulingPlanViewDto entity2ViewDto(SchedulingPlan source);

    List<SchedulingPlanViewDto> entityList2ViewDtoList(List<SchedulingPlan> source);

    SchedulingPlanGetVo entity2Vo(SchedulingPlan source);

    List<SchedulingPlanGetVo> entityList2VoList(List<SchedulingPlan> source);

    SchedulingPlanGetVo viewDto2Vo(SchedulingPlanViewDto source);

    List<SchedulingPlanGetVo> viewDtoList2Vo(List<SchedulingPlanViewDto> source);

    PageInfo<SchedulingPlanViewDto> entityPage2ViewPage(PageInfo<SchedulingPlan> source);
}
