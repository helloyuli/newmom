package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcess;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchProcessPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchProcessPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisDispatchProcessGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工序派工工序表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisDispatchProcessMapper {


    ModelAnalysisDispatchProcessMapper INSTANCE = Mappers.getMapper(ModelAnalysisDispatchProcessMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessAddDto }
     */
    ModelAnalysisDispatchProcessAddDto postVo2Dto(ModelAnalysisDispatchProcessPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcess }
     */
    ModelAnalysisDispatchProcess addDto2Entity(ModelAnalysisDispatchProcessAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchProcess }>
     */
    List<ModelAnalysisDispatchProcess> addDtoList2Entity(List<ModelAnalysisDispatchProcessAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessModifyDto }
     */
    ModelAnalysisDispatchProcessModifyDto putVo2Dto(ModelAnalysisDispatchProcessPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcess }
     */
    ModelAnalysisDispatchProcess modifyDto2Entity(ModelAnalysisDispatchProcessModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessQueryDto }
     */
    ModelAnalysisDispatchProcessQueryDto queryVo2Dto(ModelAnalysisDispatchProcessQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessViewDto }
     */
    ModelAnalysisDispatchProcessViewDto entity2ViewDto(ModelAnalysisDispatchProcess source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchProcessViewDto }>
     */
    List<ModelAnalysisDispatchProcessViewDto> entityList2ViewDtoList(List<ModelAnalysisDispatchProcess> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessGetVo }
     */
    ModelAnalysisDispatchProcessGetVo entity2Vo(ModelAnalysisDispatchProcess source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchProcessGetVo }>
     */
    List<ModelAnalysisDispatchProcessGetVo> entityList2VoList(List<ModelAnalysisDispatchProcess> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchProcessGetVo }
     */
    ModelAnalysisDispatchProcessGetVo viewDto2Vo(ModelAnalysisDispatchProcessViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchProcessGetVo }>
     */
    List<ModelAnalysisDispatchProcessGetVo> viewDtoList2Vo(List<ModelAnalysisDispatchProcessViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelAnalysisDispatchProcessViewDto }>
     */
    PageInfo<ModelAnalysisDispatchProcessViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisDispatchProcess> source);
}
