package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.OverhaulStatisticsAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulStatisticsModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulStatisticsQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulStatisticsViewDto;
import com.cnatii.mom.hanger.entity.OverhaulStatistics;
import com.cnatii.mom.hanger.vo.input.OverhaulStatisticsPostVo;
import com.cnatii.mom.hanger.vo.input.OverhaulStatisticsPutVo;
import com.cnatii.mom.hanger.vo.output.OverhaulStatisticsGetVo;
import com.cnatii.mom.hanger.vo.query.OverhaulStatisticsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂返修处理统计表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-08-19
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OverhaulStatisticsMapper {

    OverhaulStatisticsMapper INSTANCE = Mappers.getMapper(OverhaulStatisticsMapper.class);

    @Mapping(source = "day", target = "reportDate")
    OverhaulStatisticsAddDto postVo2Dto(OverhaulStatisticsPostVo source);

    OverhaulStatistics addDto2Entity(OverhaulStatisticsAddDto source);

    List<OverhaulStatistics> addDtoList2Entity(List<OverhaulStatisticsAddDto> source);

    OverhaulStatisticsModifyDto putVo2Dto(OverhaulStatisticsPutVo source);

    OverhaulStatistics modifyDto2Entity(OverhaulStatisticsModifyDto source);

    OverhaulStatisticsQueryDto queryVo2Dto(OverhaulStatisticsQueryVo source);

    OverhaulStatisticsViewDto entity2ViewDto(OverhaulStatistics source);

    List<OverhaulStatisticsViewDto> entityList2ViewDtoList(List<OverhaulStatistics> source);

    OverhaulStatisticsGetVo entity2Vo(OverhaulStatistics source);

    List<OverhaulStatisticsGetVo> entityList2VoList(List<OverhaulStatistics> source);

    OverhaulStatisticsGetVo viewDto2Vo(OverhaulStatisticsViewDto source);

    List<OverhaulStatisticsGetVo> viewDtoList2Vo(List<OverhaulStatisticsViewDto> source);

    PageInfo<OverhaulStatisticsViewDto> entityPage2ViewPage(PageInfo<OverhaulStatistics> source);
}
