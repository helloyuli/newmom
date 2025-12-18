package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleStatusAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleStatusModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleStatusViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisArticleStatus;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleStatusPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleStatusPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisArticleStatusGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisArticleStatusQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工价创建货号状态表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisArticleStatusMapper {

    ModelAnalysisArticleStatusMapper INSTANCE = Mappers.getMapper(ModelAnalysisArticleStatusMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisArticleStatusAddDto }
     */
    ModelAnalysisArticleStatusAddDto postVo2Dto(ModelAnalysisArticleStatusPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisArticleStatus }
     */
    ModelAnalysisArticleStatus addDto2Entity(ModelAnalysisArticleStatusAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisArticleStatus }>
     */
    List<ModelAnalysisArticleStatus> addDtoList2Entity(List<ModelAnalysisArticleStatusAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisArticleStatusModifyDto }
     */
    ModelAnalysisArticleStatusModifyDto putVo2Dto(ModelAnalysisArticleStatusPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelAnalysisArticleStatus }
     */
    ModelAnalysisArticleStatus modifyDto2Entity(ModelAnalysisArticleStatusModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelAnalysisArticleStatusQueryDto }
     */
    ModelAnalysisArticleStatusQueryDto queryVo2Dto(ModelAnalysisArticleStatusQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelAnalysisArticleStatusViewDto }
     */
    ModelAnalysisArticleStatusViewDto entity2ViewDto(ModelAnalysisArticleStatus source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    List<ModelAnalysisArticleStatusViewDto> entityList2ViewDtoList(List<ModelAnalysisArticleStatus> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisArticleStatusGetVo }
     */
    ModelAnalysisArticleStatusGetVo entity2Vo(ModelAnalysisArticleStatus source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisArticleStatusGetVo }>
     */
    List<ModelAnalysisArticleStatusGetVo> entityList2VoList(List<ModelAnalysisArticleStatus> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelAnalysisArticleStatusGetVo }
     */
    ModelAnalysisArticleStatusGetVo viewDto2Vo(ModelAnalysisArticleStatusViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelAnalysisArticleStatusGetVo }>
     */
    List<ModelAnalysisArticleStatusGetVo> viewDtoList2Vo(List<ModelAnalysisArticleStatusViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    PageInfo<ModelAnalysisArticleStatusViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisArticleStatus> source);
}
