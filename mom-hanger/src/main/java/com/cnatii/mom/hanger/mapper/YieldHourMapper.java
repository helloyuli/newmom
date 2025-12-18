package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.YieldHourAddDto;
import com.cnatii.mom.common.hanger.dto.modify.YieldHourModifyDto;
import com.cnatii.mom.common.hanger.dto.query.YieldHourQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldHourViewDto;
import com.cnatii.mom.hanger.entity.YieldHour;
import com.cnatii.mom.hanger.vo.input.YieldHourPostVo;
import com.cnatii.mom.hanger.vo.input.YieldHourPutVo;
import com.cnatii.mom.hanger.vo.output.YieldHourGetVo;
import com.cnatii.mom.hanger.vo.query.YieldHourQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 时段产量汇总表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-11-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface YieldHourMapper {

        YieldHourMapper INSTANCE = Mappers.getMapper(YieldHourMapper.class);

        YieldHourAddDto postVo2Dto(YieldHourPostVo source);

    YieldHour addDto2Entity(YieldHourAddDto source);

    List<YieldHour> addDtoList2Entity(List<YieldHourAddDto> source);

        YieldHourModifyDto putVo2Dto(YieldHourPutVo source);
    YieldHour modifyDto2Entity(YieldHourModifyDto source);

        YieldHourQueryDto queryVo2Dto(YieldHourQueryVo source);

        YieldHourViewDto entity2ViewDto(YieldHour source);

    List<YieldHourViewDto> entityList2ViewDtoList(List<YieldHour> source);

        YieldHourGetVo entity2Vo(YieldHour source);

    List<YieldHourGetVo> entityList2VoList(List<YieldHour> source);

        YieldHourGetVo viewDto2Vo(YieldHourViewDto source);

    List<YieldHourGetVo> viewDtoList2Vo(List<YieldHourViewDto> source);

    PageInfo<YieldHourViewDto> entityPage2ViewPage(PageInfo<YieldHour> source);
}
