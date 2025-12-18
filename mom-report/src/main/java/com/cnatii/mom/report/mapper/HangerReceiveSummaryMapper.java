package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.report.entity.HangerReceiveSummary;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 领裁日志 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface HangerReceiveSummaryMapper {

    HangerReceiveSummaryMapper INSTANCE = Mappers.getMapper(HangerReceiveSummaryMapper.class);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link HangerReceiveSummaryViewDto }>
     */
    PageInfo<HangerReceiveSummaryViewDto> entityPage2ViewPage(PageInfo<HangerReceiveSummary> source);

    List<HangerReceiveSummaryViewDto> entityPage2View(List<HangerReceiveSummary> source);

}
