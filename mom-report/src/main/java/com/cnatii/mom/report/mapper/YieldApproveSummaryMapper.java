package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.query.YieldApproveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveSummaryViewDto;
import com.cnatii.mom.report.entity.YieldApproveSummary;
import com.cnatii.mom.report.vo.output.YieldApproveSummaryGetVo;
import com.cnatii.mom.report.vo.query.YieldApproveSummaryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂产量上报汇总表 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface YieldApproveSummaryMapper {

    YieldApproveSummaryMapper INSTANCE = Mappers.getMapper(YieldApproveSummaryMapper.class);


    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link YieldApproveSummaryQueryDto }
     */
    YieldApproveSummaryQueryDto queryVo2Dto(YieldApproveSummaryQueryVo source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link YieldApproveSummaryGetVo }>
     */
    List<YieldApproveSummaryGetVo> viewDtoList2Vo(List<YieldApproveSummaryViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link YieldApproveSummaryViewDto }>
     */
    PageInfo<YieldApproveSummaryViewDto> entityPage2ViewPage(PageInfo<YieldApproveSummary> source);
}
