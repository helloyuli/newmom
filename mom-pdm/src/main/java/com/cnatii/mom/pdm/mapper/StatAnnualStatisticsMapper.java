package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.StatAnnualStatisticsAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatAnnualStatisticsModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatAnnualStatisticsQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatAnnualStatisticsViewDto;
import com.cnatii.mom.pdm.entity.StatAnnualStatistics;
import com.cnatii.mom.pdm.vo.input.StatAnnualStatisticsPostVo;
import com.cnatii.mom.pdm.vo.input.StatAnnualStatisticsPutVo;
import com.cnatii.mom.pdm.vo.output.StatAnnualStatisticsGetVo;
import com.cnatii.mom.pdm.vo.query.StatAnnualStatisticsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 研发年度统计中间表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StatAnnualStatisticsMapper {


    StatAnnualStatisticsMapper INSTANCE = Mappers.getMapper(StatAnnualStatisticsMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link StatAnnualStatisticsAddDto }
     */
    StatAnnualStatisticsAddDto postVo2Dto(StatAnnualStatisticsPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link StatAnnualStatistics }
     */
    StatAnnualStatistics addDto2Entity(StatAnnualStatisticsAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link StatAnnualStatistics }>
     */
    List<StatAnnualStatistics> addDtoList2Entity(List<StatAnnualStatisticsAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link StatAnnualStatisticsModifyDto }
     */
    StatAnnualStatisticsModifyDto putVo2Dto(StatAnnualStatisticsPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link StatAnnualStatistics }
     */
    StatAnnualStatistics modifyDto2Entity(StatAnnualStatisticsModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link StatAnnualStatisticsQueryDto }
     */
    StatAnnualStatisticsQueryDto queryVo2Dto(StatAnnualStatisticsQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link StatAnnualStatisticsViewDto }
     */
    StatAnnualStatisticsViewDto entity2ViewDto(StatAnnualStatistics source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatAnnualStatisticsViewDto }>
     */
    List<StatAnnualStatisticsViewDto> entityList2ViewDtoList(List<StatAnnualStatistics> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StatAnnualStatisticsGetVo }
     */
    StatAnnualStatisticsGetVo entity2Vo(StatAnnualStatistics source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatAnnualStatisticsGetVo }>
     */
    List<StatAnnualStatisticsGetVo> entityList2VoList(List<StatAnnualStatistics> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link StatAnnualStatisticsGetVo }
     */
    StatAnnualStatisticsGetVo viewDto2Vo(StatAnnualStatisticsViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatAnnualStatisticsGetVo }>
     */
    List<StatAnnualStatisticsGetVo> viewDtoList2Vo(List<StatAnnualStatisticsViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link StatAnnualStatisticsViewDto }>
     */
    PageInfo<StatAnnualStatisticsViewDto> entityPage2ViewPage(PageInfo<StatAnnualStatistics> source);
}
