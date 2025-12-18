package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisComponentAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisComponentModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisComponentQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisComponentViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisComponent;
import com.cnatii.mom.product.vo.input.ModelAnalysisComponentPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisComponentPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisComponentGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisComponentQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式工序法分析部件表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisComponentMapper {

    ModelAnalysisComponentMapper INSTANCE = Mappers.getMapper(ModelAnalysisComponentMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisComponentAddDto }
     */
    ModelAnalysisComponentAddDto postVo2Dto(ModelAnalysisComponentPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisComponent }
     */
    ModelAnalysisComponent addDto2Entity(ModelAnalysisComponentAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisComponent }>
     */
    List<ModelAnalysisComponent> addDtoList2Entity(List<ModelAnalysisComponentAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisComponentModifyDto }
     */
    ModelAnalysisComponentModifyDto putVo2Dto(ModelAnalysisComponentPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisComponent }
     */
    ModelAnalysisComponent modifyDto2Entity(ModelAnalysisComponentModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisComponentQueryDto }
     */
    ModelAnalysisComponentQueryDto queryVo2Dto(ModelAnalysisComponentQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelAnalysisComponentViewDto }
     */
    ModelAnalysisComponentViewDto entity2ViewDto(ModelAnalysisComponent source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisComponentViewDto }>
     */
    List<ModelAnalysisComponentViewDto> entityList2ViewDtoList(List<ModelAnalysisComponent> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisComponentGetVo }
     */
    ModelAnalysisComponentGetVo entity2Vo(ModelAnalysisComponent source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisComponentGetVo }>
     */
    List<ModelAnalysisComponentGetVo> entityList2VoList(List<ModelAnalysisComponent> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisComponentGetVo }
     */
    ModelAnalysisComponentGetVo viewDto2Vo(ModelAnalysisComponentViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisComponentGetVo }>
     */
    List<ModelAnalysisComponentGetVo> viewDtoList2Vo(List<ModelAnalysisComponentViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelAnalysisComponentViewDto }>
     */
    PageInfo<ModelAnalysisComponentViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisComponent> source);
}
