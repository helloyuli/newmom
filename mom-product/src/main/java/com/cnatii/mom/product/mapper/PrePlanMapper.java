package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanViewDto;
import com.cnatii.mom.product.entity.PrePlan;
import com.cnatii.mom.product.vo.input.PrePlanPostVo;
import com.cnatii.mom.product.vo.input.PrePlanPutVo;
import com.cnatii.mom.product.vo.output.PrePlanGetVo;
import com.cnatii.mom.product.vo.query.PrePlanQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前计划 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanMapper {

    PrePlanMapper INSTANCE = Mappers.getMapper(PrePlanMapper.class);

    PrePlanAddDto postVo2Dto(PrePlanPostVo source);

    PrePlan addDto2Entity(PrePlanAddDto source);

    List<PrePlan> addDtoList2Entity(List<PrePlanAddDto> source);

    PrePlanModifyDto putVo2Dto(PrePlanPutVo source);

    PrePlan modifyDto2Entity(PrePlanModifyDto source);

    PrePlanQueryDto queryVo2Dto(PrePlanQueryVo source);

    PrePlanViewDto entity2ViewDto(PrePlan source);

    List<PrePlanViewDto> entityList2ViewDtoList(List<PrePlan> source);

    PrePlanGetVo entity2Vo(PrePlan source);

    List<PrePlanGetVo> entityList2VoList(List<PrePlan> source);

    PrePlanGetVo viewDto2Vo(PrePlanViewDto source);

    List<PrePlanGetVo> viewDtoList2Vo(List<PrePlanViewDto> source);

    PageInfo<PrePlanViewDto> entityPage2ViewPage(PageInfo<PrePlan> source);
}
