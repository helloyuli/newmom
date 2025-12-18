package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanInspectAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanInspectModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanInspectQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanInspectViewDto;
import com.cnatii.mom.product.entity.PrePlanInspect;
import com.cnatii.mom.product.vo.input.PrePlanInspectPostVo;
import com.cnatii.mom.product.vo.input.PrePlanInspectPutVo;
import com.cnatii.mom.product.vo.output.PrePlanInspectGetVo;
import com.cnatii.mom.product.vo.query.PrePlanInspectQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 封样品检 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanInspectMapper {

    PrePlanInspectMapper INSTANCE = Mappers.getMapper(PrePlanInspectMapper.class);

    PrePlanInspectAddDto postVo2Dto(PrePlanInspectPostVo source);

    PrePlanInspect addDto2Entity(PrePlanInspectAddDto source);

    List<PrePlanInspect> addDtoList2Entity(List<PrePlanInspectAddDto> source);

    PrePlanInspectModifyDto putVo2Dto(PrePlanInspectPutVo source);

    PrePlanInspect modifyDto2Entity(PrePlanInspectModifyDto source);

    PrePlanInspectQueryDto queryVo2Dto(PrePlanInspectQueryVo source);

    PrePlanInspectViewDto entity2ViewDto(PrePlanInspect source);

    List<PrePlanInspectViewDto> entityList2ViewDtoList(List<PrePlanInspect> source);

    PrePlanInspectGetVo entity2Vo(PrePlanInspect source);

    List<PrePlanInspectGetVo> entityList2VoList(List<PrePlanInspect> source);

    PrePlanInspectGetVo viewDto2Vo(PrePlanInspectViewDto source);

    List<PrePlanInspectGetVo> viewDtoList2Vo(List<PrePlanInspectViewDto> source);

    PageInfo<PrePlanInspectViewDto> entityPage2ViewPage(PageInfo<PrePlanInspect> source);
}
