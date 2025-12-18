package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelNodeExplainAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelNodeExplainModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelNodeExplainQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelNodeExplainViewDto;
import com.cnatii.mom.pdm.entity.ModelNodeExplain;
import com.cnatii.mom.pdm.vo.input.ModelNodeExplainPostVo;
import com.cnatii.mom.pdm.vo.input.ModelNodeExplainPutVo;
import com.cnatii.mom.pdm.vo.output.ModelNodeExplainGetVo;
import com.cnatii.mom.pdm.vo.query.ModelNodeExplainQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式节点说明 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelNodeExplainMapper {

    ModelNodeExplainMapper INSTANCE = Mappers.getMapper(ModelNodeExplainMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelNodeExplainAddDto }
     */
    ModelNodeExplainAddDto postVo2Dto(ModelNodeExplainPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelNodeExplain }
     */
    ModelNodeExplain addDto2Entity(ModelNodeExplainAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelNodeExplain }>
     */
    List<ModelNodeExplain> addDtoList2Entity(List<ModelNodeExplainAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelNodeExplainModifyDto }
     */
    ModelNodeExplainModifyDto putVo2Dto(ModelNodeExplainPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelNodeExplain }
     */
    ModelNodeExplain modifyDto2Entity(ModelNodeExplainModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelNodeExplainQueryDto }
     */
    ModelNodeExplainQueryDto queryVo2Dto(ModelNodeExplainQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelNodeExplainViewDto }
     */
    ModelNodeExplainViewDto entity2ViewDto(ModelNodeExplain source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelNodeExplainViewDto }>
     */
    List<ModelNodeExplainViewDto> entityList2ViewDtoList(List<ModelNodeExplain> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelNodeExplainGetVo }
     */
    ModelNodeExplainGetVo entity2Vo(ModelNodeExplain source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelNodeExplainGetVo }>
     */
    List<ModelNodeExplainGetVo> entityList2VoList(List<ModelNodeExplain> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelNodeExplainGetVo }
     */
    ModelNodeExplainGetVo viewDto2Vo(ModelNodeExplainViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelNodeExplainGetVo }>
     */
    List<ModelNodeExplainGetVo> viewDtoList2Vo(List<ModelNodeExplainViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelNodeExplainViewDto }>
     */
    PageInfo<ModelNodeExplainViewDto> entityPage2ViewPage(PageInfo<ModelNodeExplain> source);

    ModelNodeExplain postVo2Entity(ModelNodeExplainPostVo source);
}
