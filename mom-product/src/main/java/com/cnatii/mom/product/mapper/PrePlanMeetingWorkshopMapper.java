package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanMeetingWorkshopAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingWorkshopModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingWorkshopQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingWorkshopViewDto;
import com.cnatii.mom.product.entity.PrePlanMeetingWorkshop;
import com.cnatii.mom.product.vo.input.PrePlanMeetingWorkshopPostVo;
import com.cnatii.mom.product.vo.input.PrePlanMeetingWorkshopPutVo;
import com.cnatii.mom.product.vo.output.PrePlanMeetingWorkshopGetVo;
import com.cnatii.mom.product.vo.query.PrePlanMeetingWorkshopQueryVo;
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
public interface PrePlanMeetingWorkshopMapper {

    PrePlanMeetingWorkshopMapper INSTANCE = Mappers.getMapper(PrePlanMeetingWorkshopMapper.class);

    PrePlanMeetingWorkshopAddDto postVo2Dto(PrePlanMeetingWorkshopPostVo source);

    PrePlanMeetingWorkshop addDto2Entity(PrePlanMeetingWorkshopAddDto source);

    List<PrePlanMeetingWorkshop> addDtoList2Entity(List<PrePlanMeetingWorkshopAddDto> source);

    PrePlanMeetingWorkshopModifyDto putVo2Dto(PrePlanMeetingWorkshopPutVo source);

    PrePlanMeetingWorkshop modifyDto2Entity(PrePlanMeetingWorkshopModifyDto source);

    PrePlanMeetingWorkshopQueryDto queryVo2Dto(PrePlanMeetingWorkshopQueryVo source);

    PrePlanMeetingWorkshopViewDto entity2ViewDto(PrePlanMeetingWorkshop source);

    List<PrePlanMeetingWorkshopViewDto> entityList2ViewDtoList(List<PrePlanMeetingWorkshop> source);

    PrePlanMeetingWorkshopGetVo entity2Vo(PrePlanMeetingWorkshop source);

    List<PrePlanMeetingWorkshopGetVo> entityList2VoList(List<PrePlanMeetingWorkshop> source);

    PrePlanMeetingWorkshopGetVo viewDto2Vo(PrePlanMeetingWorkshopViewDto source);

    List<PrePlanMeetingWorkshopGetVo> viewDtoList2Vo(List<PrePlanMeetingWorkshopViewDto> source);

    PageInfo<PrePlanMeetingWorkshopViewDto> entityPage2ViewPage(PageInfo<PrePlanMeetingWorkshop> source);


    List<PrePlanMeetingWorkshopAddDto> modifyDtoList2AddDtoList(List<PrePlanMeetingWorkshopModifyDto> source);
}
