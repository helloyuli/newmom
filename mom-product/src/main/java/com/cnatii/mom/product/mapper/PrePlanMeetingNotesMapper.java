package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanMeetingNotesAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingNotesModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingNotesQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingNotesViewDto;
import com.cnatii.mom.product.entity.PrePlanMeetingNotes;
import com.cnatii.mom.product.vo.input.PrePlanMeetingNotesPostVo;
import com.cnatii.mom.product.vo.input.PrePlanMeetingNotesPutVo;
import com.cnatii.mom.product.vo.output.PrePlanMeetingNotesGetVo;
import com.cnatii.mom.product.vo.query.PrePlanMeetingNotesQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 会议注意事项表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanMeetingNotesMapper {

    PrePlanMeetingNotesMapper INSTANCE = Mappers.getMapper(PrePlanMeetingNotesMapper.class);

    PrePlanMeetingNotesAddDto postVo2Dto(PrePlanMeetingNotesPostVo source);

    PrePlanMeetingNotes addDto2Entity(PrePlanMeetingNotesAddDto source);

    List<PrePlanMeetingNotes> addDtoList2Entity(List<PrePlanMeetingNotesAddDto> source);

    PrePlanMeetingNotesModifyDto putVo2Dto(PrePlanMeetingNotesPutVo source);

    PrePlanMeetingNotes modifyDto2Entity(PrePlanMeetingNotesModifyDto source);

    PrePlanMeetingNotesQueryDto queryVo2Dto(PrePlanMeetingNotesQueryVo source);

    PrePlanMeetingNotesViewDto entity2ViewDto(PrePlanMeetingNotes source);

    List<PrePlanMeetingNotesViewDto> entityList2ViewDtoList(List<PrePlanMeetingNotes> source);

    PrePlanMeetingNotesGetVo entity2Vo(PrePlanMeetingNotes source);

    List<PrePlanMeetingNotesGetVo> entityList2VoList(List<PrePlanMeetingNotes> source);

    PrePlanMeetingNotesGetVo viewDto2Vo(PrePlanMeetingNotesViewDto source);

    List<PrePlanMeetingNotesGetVo> viewDtoList2Vo(List<PrePlanMeetingNotesViewDto> source);

    PageInfo<PrePlanMeetingNotesViewDto> entityPage2ViewPage(PageInfo<PrePlanMeetingNotes> source);
}
