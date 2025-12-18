package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.PatrolCheckAddDto;
import com.cnatii.mom.common.hanger.dto.modify.PatrolCheckModifyDto;
import com.cnatii.mom.common.hanger.dto.query.PatrolCheckQueryDto;
import com.cnatii.mom.common.hanger.dto.view.PatrolCheckViewDto;
import com.cnatii.mom.hanger.entity.PatrolCheck;
import com.cnatii.mom.hanger.vo.input.PatrolCheckPostVo;
import com.cnatii.mom.hanger.vo.input.PatrolCheckPutVo;
import com.cnatii.mom.hanger.vo.output.PatrolCheckGetVo;
import com.cnatii.mom.hanger.vo.query.PatrolCheckQueryVo;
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
public interface PatrolCheckMapper {

    PatrolCheckMapper INSTANCE = Mappers.getMapper(PatrolCheckMapper.class);

    PatrolCheckAddDto postVo2Dto(PatrolCheckPostVo source);

    PatrolCheck addDto2Entity(PatrolCheckAddDto source);

    List<PatrolCheck> addDtoList2Entity(List<PatrolCheckAddDto> source);

    PatrolCheckModifyDto putVo2Dto(PatrolCheckPutVo source);

    PatrolCheck modifyDto2Entity(PatrolCheckModifyDto source);

    PatrolCheckQueryDto queryVo2Dto(PatrolCheckQueryVo source);

    PatrolCheckViewDto entity2ViewDto(PatrolCheck source);

    List<PatrolCheckViewDto> entityList2ViewDtoList(List<PatrolCheck> source);

    PatrolCheckGetVo entity2Vo(PatrolCheck source);

    List<PatrolCheckGetVo> entityList2VoList(List<PatrolCheck> source);

    PatrolCheckGetVo viewDto2Vo(PatrolCheckViewDto source);

    List<PatrolCheckGetVo> viewDtoList2Vo(List<PatrolCheckViewDto> source);

    PageInfo<PatrolCheckViewDto> entityPage2ViewPage(PageInfo<PatrolCheck> source);
}
