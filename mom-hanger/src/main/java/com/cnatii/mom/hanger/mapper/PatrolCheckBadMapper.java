package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.PatrolCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.modify.PatrolCheckBadModifyDto;
import com.cnatii.mom.common.hanger.dto.view.PatrolCheckBadViewDto;
import com.cnatii.mom.hanger.entity.PatrolCheckBad;
import com.cnatii.mom.hanger.vo.input.PatrolCheckBadPostVo;
import com.cnatii.mom.hanger.vo.output.PatrolCheckBadGetVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PatrolCheckBadMapper {

    PatrolCheckBadMapper INSTANCE = Mappers.getMapper(PatrolCheckBadMapper.class);

    PatrolCheckBadAddDto postVo2Dto(PatrolCheckBadPostVo source);

    List<PatrolCheckBadAddDto> postListVo2Dto(List<PatrolCheckBadPostVo> source);

    PatrolCheckBad addDto2Entity(PatrolCheckBadAddDto source);

    List<PatrolCheckBad> addDtoList2Entity(List<PatrolCheckBadAddDto> source);


    PatrolCheckBad modifyDto2Entity(PatrolCheckBadModifyDto source);


    PatrolCheckBadViewDto entity2ViewDto(PatrolCheckBad source);

    List<PatrolCheckBadViewDto> entityList2ViewDtoList(List<PatrolCheckBad> source);

    PatrolCheckBadGetVo entity2Vo(PatrolCheckBad source);

    List<PatrolCheckBadGetVo> entityList2VoList(List<PatrolCheckBad> source);

    PatrolCheckBadGetVo viewDto2Vo(PatrolCheckBadViewDto source);

    List<PatrolCheckBadGetVo> viewDtoList2Vo(List<PatrolCheckBadViewDto> source);

    PageInfo<PatrolCheckBadViewDto> entityPage2ViewPage(PageInfo<PatrolCheckBad> source);
}
