package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisDispatch;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisDispatchGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工序派工货号表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisDispatchMapper {


    ModelAnalysisDispatchMapper INSTANCE = Mappers.getMapper(ModelAnalysisDispatchMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchAddDto }
     */
    ModelAnalysisDispatchAddDto postVo2Dto(ModelAnalysisDispatchPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatch }
     */
    ModelAnalysisDispatch addDto2Entity(ModelAnalysisDispatchAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatch }>
     */
    List<ModelAnalysisDispatch> addDtoList2Entity(List<ModelAnalysisDispatchAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchModifyDto }
     */
    ModelAnalysisDispatchModifyDto putVo2Dto(ModelAnalysisDispatchPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatch }
     */
    ModelAnalysisDispatch modifyDto2Entity(ModelAnalysisDispatchModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchQueryDto }
     */
    ModelAnalysisDispatchQueryDto queryVo2Dto(ModelAnalysisDispatchQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchViewDto }
     */
    ModelAnalysisDispatchViewDto entity2ViewDto(ModelAnalysisDispatch source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchViewDto }>
     */
    List<ModelAnalysisDispatchViewDto> entityList2ViewDtoList(List<ModelAnalysisDispatch> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchGetVo }
     */
    ModelAnalysisDispatchGetVo entity2Vo(ModelAnalysisDispatch source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchGetVo }>
     */
    List<ModelAnalysisDispatchGetVo> entityList2VoList(List<ModelAnalysisDispatch> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisDispatchGetVo }
     */
    ModelAnalysisDispatchGetVo viewDto2Vo(ModelAnalysisDispatchViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisDispatchGetVo }>
     */
    List<ModelAnalysisDispatchGetVo> viewDtoList2Vo(List<ModelAnalysisDispatchViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelAnalysisDispatchViewDto }>
     */
    PageInfo<ModelAnalysisDispatchViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisDispatch> source);
}
