package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.YieldAutoCommitLogAddDto;
import com.cnatii.mom.common.report.dto.query.YieldAutoCommitLogQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldAutoCommitLogViewDto;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.entity.YieldAutoCommitLog;
import com.cnatii.mom.report.vo.output.YieldAutoCommitLogGetVo;
import com.cnatii.mom.report.vo.query.YieldAutoCommitLogQueryVo;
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
 * @since 2024-11-28
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface YieldAutoCommitLogMapper {

    YieldAutoCommitLogMapper INSTANCE = Mappers.getMapper(YieldAutoCommitLogMapper.class);

    YieldAutoCommitLog approve2Entity(YieldApprove source);

    YieldAutoCommitLog addDto2Entity(YieldAutoCommitLogAddDto source);

    List<YieldAutoCommitLog> addDtoList2Entity(List<YieldAutoCommitLogAddDto> source);

    YieldAutoCommitLogQueryDto queryVo2Dto(YieldAutoCommitLogQueryVo source);

    YieldAutoCommitLogViewDto entity2ViewDto(YieldAutoCommitLog source);

    List<YieldAutoCommitLogViewDto> entityList2ViewDtoList(List<YieldAutoCommitLog> source);

    YieldAutoCommitLogGetVo entity2Vo(YieldAutoCommitLog source);

    List<YieldAutoCommitLogGetVo> entityList2VoList(List<YieldAutoCommitLog> source);

    YieldAutoCommitLogGetVo viewDto2Vo(YieldAutoCommitLogViewDto source);

    List<YieldAutoCommitLogGetVo> viewDtoList2Vo(List<YieldAutoCommitLogViewDto> source);

    PageInfo<YieldAutoCommitLogViewDto> entityPage2ViewPage(PageInfo<YieldAutoCommitLog> source);
}
