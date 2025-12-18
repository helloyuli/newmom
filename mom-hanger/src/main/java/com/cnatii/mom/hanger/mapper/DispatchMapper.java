package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.DispatchAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.hanger.entity.Dispatch;
import com.cnatii.mom.hanger.vo.input.DispatchPostVo;
import com.cnatii.mom.hanger.vo.input.DispatchPutVo;
import com.cnatii.mom.hanger.vo.output.DispatchGetVo;
import com.cnatii.mom.hanger.vo.query.DispatchQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 派工主表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DispatchMapper {

    DispatchMapper INSTANCE = Mappers.getMapper(DispatchMapper.class);

    DispatchAddDto postVo2Dto(DispatchPostVo source);

    Dispatch addDto2Entity(DispatchAddDto source);

    List<Dispatch> addDtoList2Entity(List<DispatchAddDto> source);

    DispatchModifyDto putVo2Dto(DispatchPutVo source);

    Dispatch modifyDto2Entity(DispatchModifyDto source);

    DispatchQueryDto queryVo2Dto(DispatchQueryVo source);

    DispatchViewDto entity2ViewDto(Dispatch source);

    List<DispatchViewDto> entityList2ViewDtoList(List<Dispatch> source);

    DispatchGetVo entity2Vo(Dispatch source);

    List<DispatchGetVo> entityList2VoList(List<Dispatch> source);

    DispatchGetVo viewDto2Vo(DispatchViewDto source);

    List<DispatchGetVo> viewDtoList2Vo(List<DispatchViewDto> source);

    PageInfo<DispatchViewDto> entityPage2ViewPage(PageInfo<Dispatch> source);
}
