package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.StatQuarterAnalysisAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatQuarterAnalysisModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatQuarterAnalysisQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatQuarterAnalysisViewDto;
import com.cnatii.mom.pdm.entity.StatQuarterAnalysis;
import com.cnatii.mom.pdm.vo.input.StatQuarterAnalysisPostVo;
import com.cnatii.mom.pdm.vo.input.StatQuarterAnalysisPutVo;
import com.cnatii.mom.pdm.vo.output.StatQuarterAnalysisGetVo;
import com.cnatii.mom.pdm.vo.query.StatQuarterAnalysisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 季度数据分析中间表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StatQuarterAnalysisMapper {


    StatQuarterAnalysisMapper INSTANCE = Mappers.getMapper(StatQuarterAnalysisMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link StatQuarterAnalysisAddDto }
     */
    StatQuarterAnalysisAddDto postVo2Dto(StatQuarterAnalysisPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link StatQuarterAnalysis }
     */
    StatQuarterAnalysis addDto2Entity(StatQuarterAnalysisAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link StatQuarterAnalysis }>
     */
    List<StatQuarterAnalysis> addDtoList2Entity(List<StatQuarterAnalysisAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link StatQuarterAnalysisModifyDto }
     */
    StatQuarterAnalysisModifyDto putVo2Dto(StatQuarterAnalysisPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link StatQuarterAnalysis }
     */
    StatQuarterAnalysis modifyDto2Entity(StatQuarterAnalysisModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link StatQuarterAnalysisQueryDto }
     */
    StatQuarterAnalysisQueryDto queryVo2Dto(StatQuarterAnalysisQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link StatQuarterAnalysisViewDto }
     */
    StatQuarterAnalysisViewDto entity2ViewDto(StatQuarterAnalysis source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatQuarterAnalysisViewDto }>
     */
    List<StatQuarterAnalysisViewDto> entityList2ViewDtoList(List<StatQuarterAnalysis> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StatQuarterAnalysisGetVo }
     */
    StatQuarterAnalysisGetVo entity2Vo(StatQuarterAnalysis source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatQuarterAnalysisGetVo }>
     */
    List<StatQuarterAnalysisGetVo> entityList2VoList(List<StatQuarterAnalysis> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link StatQuarterAnalysisGetVo }
     */
    StatQuarterAnalysisGetVo viewDto2Vo(StatQuarterAnalysisViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatQuarterAnalysisGetVo }>
     */
    List<StatQuarterAnalysisGetVo> viewDtoList2Vo(List<StatQuarterAnalysisViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link StatQuarterAnalysisViewDto }>
     */
    PageInfo<StatQuarterAnalysisViewDto> entityPage2ViewPage(PageInfo<StatQuarterAnalysis> source);
}
