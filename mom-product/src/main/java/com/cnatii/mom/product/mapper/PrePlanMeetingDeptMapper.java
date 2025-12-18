package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanMeetingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingDeptViewDto;
import com.cnatii.mom.product.entity.PrePlanMeetingDept;
import com.cnatii.mom.product.vo.input.PrePlanMeetingDeptPostVo;
import com.cnatii.mom.product.vo.input.PrePlanMeetingDeptPutVo;
import com.cnatii.mom.product.vo.output.PrePlanMeetingDeptGetVo;
import com.cnatii.mom.product.vo.query.PrePlanMeetingDeptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-03-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanMeetingDeptMapper {

    PrePlanMeetingDeptMapper INSTANCE = Mappers.getMapper(PrePlanMeetingDeptMapper.class);

    PrePlanMeetingDeptAddDto postVo2Dto(PrePlanMeetingDeptPostVo source);

    PrePlanMeetingDept addDto2Entity(PrePlanMeetingDeptAddDto source);

    List<PrePlanMeetingDept> addDtoList2Entity(List<PrePlanMeetingDeptAddDto> source);

    PrePlanMeetingDeptModifyDto putVo2Dto(PrePlanMeetingDeptPutVo source);

    PrePlanMeetingDept modifyDto2Entity(PrePlanMeetingDeptModifyDto source);

    PrePlanMeetingDeptQueryDto queryVo2Dto(PrePlanMeetingDeptQueryVo source);

    PrePlanMeetingDeptViewDto entity2ViewDto(PrePlanMeetingDept source);

    List<PrePlanMeetingDeptViewDto> entityList2ViewDtoList(List<PrePlanMeetingDept> source);

    PrePlanMeetingDeptGetVo entity2Vo(PrePlanMeetingDept source);

    List<PrePlanMeetingDeptGetVo> entityList2VoList(List<PrePlanMeetingDept> source);

    PrePlanMeetingDeptGetVo viewDto2Vo(PrePlanMeetingDeptViewDto source);

    List<PrePlanMeetingDeptGetVo> viewDtoList2Vo(List<PrePlanMeetingDeptViewDto> source);

    PageInfo<PrePlanMeetingDeptViewDto> entityPage2ViewPage(PageInfo<PrePlanMeetingDept> source);

    List<PrePlanMeetingDeptAddDto> modifyDtoList2AddDtoList(List<PrePlanMeetingDeptModifyDto> source);
}
