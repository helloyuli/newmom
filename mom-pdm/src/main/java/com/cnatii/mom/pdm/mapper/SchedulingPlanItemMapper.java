package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanItemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanItemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SchedulingPlanItemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanItemViewDto;
import com.cnatii.mom.pdm.entity.SchedulingPlanItem;
import com.cnatii.mom.pdm.vo.input.SchedulingPlanItemPostVo;
import com.cnatii.mom.pdm.vo.input.SchedulingPlanItemPutVo;
import com.cnatii.mom.pdm.vo.output.SchedulingPlanItemGetVo;
import com.cnatii.mom.pdm.vo.query.SchedulingPlanItemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 排产计划明细表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SchedulingPlanItemMapper {

    SchedulingPlanItemMapper INSTANCE = Mappers.getMapper(SchedulingPlanItemMapper.class);

    SchedulingPlanItemAddDto postVo2Dto(SchedulingPlanItemPostVo source);

    SchedulingPlanItem addDto2Entity(SchedulingPlanItemAddDto source);

    List<SchedulingPlanItem> addDtoList2Entity(List<SchedulingPlanItemAddDto> source);

    SchedulingPlanItemModifyDto putVo2Dto(SchedulingPlanItemPutVo source);

    SchedulingPlanItem modifyDto2Entity(SchedulingPlanItemModifyDto source);

    SchedulingPlanItemQueryDto queryVo2Dto(SchedulingPlanItemQueryVo source);

    SchedulingPlanItemViewDto entity2ViewDto(SchedulingPlanItem source);

    List<SchedulingPlanItemViewDto> entityList2ViewDtoList(List<SchedulingPlanItem> source);

    SchedulingPlanItemGetVo entity2Vo(SchedulingPlanItem source);

    List<SchedulingPlanItemGetVo> entityList2VoList(List<SchedulingPlanItem> source);

    SchedulingPlanItemGetVo viewDto2Vo(SchedulingPlanItemViewDto source);

    List<SchedulingPlanItemGetVo> viewDtoList2Vo(List<SchedulingPlanItemViewDto> source);

    PageInfo<SchedulingPlanItemViewDto> entityPage2ViewPage(PageInfo<SchedulingPlanItem> source);
}
