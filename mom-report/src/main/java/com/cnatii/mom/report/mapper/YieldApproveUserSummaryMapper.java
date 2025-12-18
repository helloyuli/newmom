package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.query.YieldApproveUserSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveUserSummaryViewDto;
import com.cnatii.mom.report.entity.YieldApproveUserSummary;
import com.cnatii.mom.report.vo.output.YieldApproveUserSummaryGetVo;
import com.cnatii.mom.report.vo.query.YieldApproveUserSummaryQueryVo;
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
public interface YieldApproveUserSummaryMapper {

    YieldApproveUserSummaryMapper INSTANCE = Mappers.getMapper(YieldApproveUserSummaryMapper.class);


    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link YieldApproveUserSummaryQueryDto }
     */
    YieldApproveUserSummaryQueryDto queryVo2Dto(YieldApproveUserSummaryQueryVo source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link YieldApproveUserSummaryViewDto }>
     */
    List<YieldApproveUserSummaryViewDto> entityList2ViewDtoList(List<YieldApproveUserSummary> source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link YieldApproveUserSummaryGetVo }>
     */
    List<YieldApproveUserSummaryGetVo> viewDtoList2Vo(List<YieldApproveUserSummaryViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link YieldApproveUserSummaryViewDto }>
     */
    PageInfo<YieldApproveUserSummaryViewDto> entityPage2ViewPage(PageInfo<YieldApproveUserSummary> source);
}
