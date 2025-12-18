package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.MatchingDaySummaryAddDto;
import com.cnatii.mom.common.report.dto.modify.MatchingDaySummaryModifyDto;
import com.cnatii.mom.common.report.dto.query.MatchingDaySummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.MatchingDaySummaryViewDto;
import com.cnatii.mom.report.entity.MatchingDaySummary;
import com.cnatii.mom.report.vo.input.MatchingDaySummaryPostVo;
import com.cnatii.mom.report.vo.input.MatchingDaySummaryPutVo;
import com.cnatii.mom.report.vo.output.MatchingDaySummaryGetVo;
import com.cnatii.mom.report.vo.query.MatchingDaySummaryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 配套日产量报表 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MatchingDaySummaryMapper {


    MatchingDaySummaryMapper INSTANCE = Mappers.getMapper(MatchingDaySummaryMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MatchingDaySummaryAddDto }
     */
    MatchingDaySummaryAddDto postVo2Dto(MatchingDaySummaryPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MatchingDaySummary }
     */
    MatchingDaySummary addDto2Entity(MatchingDaySummaryAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MatchingDaySummary }>
     */
    List<MatchingDaySummary> addDtoList2Entity(List<MatchingDaySummaryAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MatchingDaySummaryModifyDto }
     */
    MatchingDaySummaryModifyDto putVo2Dto(MatchingDaySummaryPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MatchingDaySummary }
     */
    MatchingDaySummary modifyDto2Entity(MatchingDaySummaryModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MatchingDaySummaryQueryDto }
     */
    MatchingDaySummaryQueryDto queryVo2Dto(MatchingDaySummaryQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MatchingDaySummaryViewDto }
     */
    MatchingDaySummaryViewDto entity2ViewDto(MatchingDaySummary source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatchingDaySummaryViewDto }>
     */
    List<MatchingDaySummaryViewDto> entityList2ViewDtoList(List<MatchingDaySummary> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MatchingDaySummaryGetVo }
     */
    MatchingDaySummaryGetVo entity2Vo(MatchingDaySummary source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatchingDaySummaryGetVo }>
     */
    List<MatchingDaySummaryGetVo> entityList2VoList(List<MatchingDaySummary> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MatchingDaySummaryGetVo }
     */
    MatchingDaySummaryGetVo viewDto2Vo(MatchingDaySummaryViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatchingDaySummaryGetVo }>
     */
    List<MatchingDaySummaryGetVo> viewDtoList2Vo(List<MatchingDaySummaryViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MatchingDaySummaryViewDto }>
     */
    PageInfo<MatchingDaySummaryViewDto> entityPage2ViewPage(PageInfo<MatchingDaySummary> source);
}
