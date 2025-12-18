package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.entity.ModelAnalysisVersion;
import com.cnatii.mom.product.vo.input.ModelAnalysisPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式工序法分析表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisMapper {

    ModelAnalysisMapper INSTANCE = Mappers.getMapper(ModelAnalysisMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisAddDto }
     */
    ModelAnalysisAddDto postVo2Dto(ModelAnalysisPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysis }
     */
    ModelAnalysis addDto2Entity(ModelAnalysisAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysis }>
     */
    List<ModelAnalysis> addDtoList2Entity(List<ModelAnalysisAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisModifyDto }
     */
    ModelAnalysisModifyDto putVo2Dto(ModelAnalysisPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysis }
     */
    ModelAnalysis modifyDto2Entity(ModelAnalysisModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisQueryDto }
     */
    ModelAnalysisQueryDto queryVo2Dto(ModelAnalysisQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelAnalysisViewDto }
     */
    ModelAnalysisViewDto entity2ViewDto(ModelAnalysis source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisViewDto }>
     */
    List<ModelAnalysisViewDto> entityList2ViewDtoList(List<ModelAnalysis> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisGetVo }
     */
    ModelAnalysisGetVo entity2Vo(ModelAnalysis source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisGetVo }>
     */
    List<ModelAnalysisGetVo> entityList2VoList(List<ModelAnalysis> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisGetVo }
     */
    ModelAnalysisGetVo viewDto2Vo(ModelAnalysisViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisGetVo }>
     */
    List<ModelAnalysisGetVo> viewDtoList2Vo(List<ModelAnalysisViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    PageInfo<ModelAnalysisViewDto> entityPage2ViewPage(PageInfo<ModelAnalysis> source);
}
