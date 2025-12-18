package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanMeetingAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingViewDto;
import com.cnatii.mom.product.entity.PrePlanMeeting;
import com.cnatii.mom.product.vo.input.PrePlanMeetingPostVo;
import com.cnatii.mom.product.vo.input.PrePlanMeetingPutVo;
import com.cnatii.mom.product.vo.output.PrePlanMeetingGetVo;
import com.cnatii.mom.product.vo.query.PrePlanMeetingQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前计划会议表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanMeetingMapper {

    PrePlanMeetingMapper INSTANCE = Mappers.getMapper(PrePlanMeetingMapper.class);

    PrePlanMeetingAddDto postVo2Dto(PrePlanMeetingPostVo source);

    PrePlanMeeting addDto2Entity(PrePlanMeetingAddDto source);

    List<PrePlanMeeting> addDtoList2Entity(List<PrePlanMeetingAddDto> source);

    PrePlanMeetingModifyDto putVo2Dto(PrePlanMeetingPutVo source);

    PrePlanMeeting modifyDto2Entity(PrePlanMeetingModifyDto source);

    PrePlanMeetingQueryDto queryVo2Dto(PrePlanMeetingQueryVo source);

    PrePlanMeetingViewDto entity2ViewDto(PrePlanMeeting source);

    List<PrePlanMeetingViewDto> entityList2ViewDtoList(List<PrePlanMeeting> source);

    PrePlanMeetingGetVo entity2Vo(PrePlanMeeting source);

    List<PrePlanMeetingGetVo> entityList2VoList(List<PrePlanMeeting> source);

    PrePlanMeetingGetVo viewDto2Vo(PrePlanMeetingViewDto source);

    List<PrePlanMeetingGetVo> viewDtoList2Vo(List<PrePlanMeetingViewDto> source);

    PageInfo<PrePlanMeetingViewDto> entityPage2ViewPage(PageInfo<PrePlanMeeting> source);
}
