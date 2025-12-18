package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.DispatchLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchLogViewDto;
import com.cnatii.mom.hanger.entity.DispatchLog;
import com.cnatii.mom.hanger.vo.input.DispatchLogPostVo;
import com.cnatii.mom.hanger.vo.input.DispatchLogPutVo;
import com.cnatii.mom.hanger.vo.output.DispatchLogGetVo;
import com.cnatii.mom.hanger.vo.query.DispatchLogQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 派工日志表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DispatchLogMapper {

        DispatchLogMapper INSTANCE = Mappers.getMapper(DispatchLogMapper.class);

        DispatchLogAddDto postVo2Dto(DispatchLogPostVo source);

    DispatchLog addDto2Entity(DispatchLogAddDto source);

    List<DispatchLog> addDtoList2Entity(List<DispatchLogAddDto> source);

        DispatchLogModifyDto putVo2Dto(DispatchLogPutVo source);
    DispatchLog modifyDto2Entity(DispatchLogModifyDto source);

        DispatchLogQueryDto queryVo2Dto(DispatchLogQueryVo source);

        DispatchLogViewDto entity2ViewDto(DispatchLog source);

    List<DispatchLogViewDto> entityList2ViewDtoList(List<DispatchLog> source);

        DispatchLogGetVo entity2Vo(DispatchLog source);

    List<DispatchLogGetVo> entityList2VoList(List<DispatchLog> source);

        DispatchLogGetVo viewDto2Vo(DispatchLogViewDto source);

    List<DispatchLogGetVo> viewDtoList2Vo(List<DispatchLogViewDto> source);

    PageInfo<DispatchLogViewDto> entityPage2ViewPage(PageInfo<DispatchLog> source);
}
