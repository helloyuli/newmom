package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisVersionAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisVersionModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisVersionQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisVersionViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisVersion;
import com.cnatii.mom.product.vo.input.ModelAnalysisVersionPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisVersionPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisVersionGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisVersionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式分析版本表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisVersionMapper {


    ModelAnalysisVersionMapper INSTANCE = Mappers.getMapper(ModelAnalysisVersionMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisVersionAddDto }
     */
    ModelAnalysisVersionAddDto postVo2Dto(ModelAnalysisVersionPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisVersion }
     */
    ModelAnalysisVersion addDto2Entity(ModelAnalysisVersionAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisVersion }>
     */
    List<ModelAnalysisVersion> addDtoList2Entity(List<ModelAnalysisVersionAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisVersionModifyDto }
     */
    ModelAnalysisVersionModifyDto putVo2Dto(ModelAnalysisVersionPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisVersion }
     */
    ModelAnalysisVersion modifyDto2Entity(ModelAnalysisVersionModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisVersionQueryDto }
     */
    ModelAnalysisVersionQueryDto queryVo2Dto(ModelAnalysisVersionQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisVersionViewDto }
     */
    ModelAnalysisVersionViewDto entity2ViewDto(ModelAnalysisVersion source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisVersionViewDto }>
     */
    List<ModelAnalysisVersionViewDto> entityList2ViewDtoList(List<ModelAnalysisVersion> source);


    /**
     * 实体列表转换addDto列表
     *
     * @param source  来源
     * @return {@link List }<{@link ModelAnalysisVersionAddDto }>
     */
    List<ModelAnalysisVersionAddDto> entityList2AddDtoList(List<ModelAnalysisVersion> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisVersionGetVo }
     */
    ModelAnalysisVersionGetVo entity2Vo(ModelAnalysisVersion source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisVersionGetVo }>
     */
    List<ModelAnalysisVersionGetVo> entityList2VoList(List<ModelAnalysisVersion> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisVersionGetVo }
     */
    ModelAnalysisVersionGetVo viewDto2Vo(ModelAnalysisVersionViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisVersionGetVo }>
     */
    List<ModelAnalysisVersionGetVo> viewDtoList2Vo(List<ModelAnalysisVersionViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelAnalysisVersionViewDto }>
     */
    PageInfo<ModelAnalysisVersionViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisVersion> source);
}
