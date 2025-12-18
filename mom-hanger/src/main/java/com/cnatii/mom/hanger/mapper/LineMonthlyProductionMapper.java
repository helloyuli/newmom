package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.LineMonthlyProductionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.LineMonthlyProductionModifyDto;
import com.cnatii.mom.common.hanger.dto.query.LineMonthlyProductionQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineMonthlyProductionViewDto;
import com.cnatii.mom.hanger.entity.LineMonthlyProduction;
import com.cnatii.mom.hanger.vo.input.LineMonthlyProductionPostVo;
import com.cnatii.mom.hanger.vo.input.LineMonthlyProductionPutVo;
import com.cnatii.mom.hanger.vo.output.LineMonthlyProductionGetVo;
import com.cnatii.mom.hanger.vo.query.LineMonthlyProductionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂产线月计划产值表 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LineMonthlyProductionMapper {

    LineMonthlyProductionMapper INSTANCE = Mappers.getMapper(LineMonthlyProductionMapper.class);

    LineMonthlyProductionAddDto postVo2Dto(LineMonthlyProductionPostVo source);

    LineMonthlyProduction addDto2Entity(LineMonthlyProductionAddDto source);

    List<LineMonthlyProduction> addDtoList2Entity(List<LineMonthlyProductionAddDto> source);

    LineMonthlyProductionModifyDto putVo2Dto(LineMonthlyProductionPutVo source);

    LineMonthlyProduction modifyDto2Entity(LineMonthlyProductionModifyDto source);

    LineMonthlyProductionQueryDto queryVo2Dto(LineMonthlyProductionQueryVo source);

    LineMonthlyProductionViewDto entity2ViewDto(LineMonthlyProduction source);

    List<LineMonthlyProductionViewDto> entityList2ViewDtoList(List<LineMonthlyProduction> source);

    LineMonthlyProductionGetVo entity2Vo(LineMonthlyProduction source);

    List<LineMonthlyProductionGetVo> entityList2VoList(List<LineMonthlyProduction> source);

    LineMonthlyProductionGetVo viewDto2Vo(LineMonthlyProductionViewDto source);

    List<LineMonthlyProductionGetVo> viewDtoList2Vo(List<LineMonthlyProductionViewDto> source);

    PageInfo<LineMonthlyProductionViewDto> entityPage2ViewPage(PageInfo<LineMonthlyProduction> source);
}
