package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelWorkSchemeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkSchemeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkSchemeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkSchemeViewDto;
import com.cnatii.mom.product.entity.ModelWorkScheme;
import com.cnatii.mom.product.vo.input.ModelWorkSchemePostVo;
import com.cnatii.mom.product.vo.input.ModelWorkSchemePutVo;
import com.cnatii.mom.product.vo.output.ModelWorkSchemeGetVo;
import com.cnatii.mom.product.vo.query.ModelWorkSchemeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式-加工方案 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelWorkSchemeMapper {

    ModelWorkSchemeMapper INSTANCE = Mappers.getMapper(ModelWorkSchemeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkSchemeAddDto }
     */
    ModelWorkSchemeAddDto postVo2Dto(ModelWorkSchemePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelWorkScheme }
     */
    ModelWorkScheme addDto2Entity(ModelWorkSchemeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkScheme }>
     */
    List<ModelWorkScheme> addDtoList2Entity(List<ModelWorkSchemeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkSchemeModifyDto }
     */
    ModelWorkSchemeModifyDto putVo2Dto(ModelWorkSchemePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelWorkScheme }
     */
    ModelWorkScheme modifyDto2Entity(ModelWorkSchemeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkSchemeQueryDto }
     */
    ModelWorkSchemeQueryDto queryVo2Dto(ModelWorkSchemeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelWorkSchemeViewDto }
     */
    ModelWorkSchemeViewDto entity2ViewDto(ModelWorkScheme source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkSchemeViewDto }>
     */
    List<ModelWorkSchemeViewDto> entityList2ViewDtoList(List<ModelWorkScheme> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelWorkSchemeGetVo }
     */
    ModelWorkSchemeGetVo entity2Vo(ModelWorkScheme source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkSchemeGetVo }>
     */
    List<ModelWorkSchemeGetVo> entityList2VoList(List<ModelWorkScheme> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelWorkSchemeGetVo }
     */
    ModelWorkSchemeGetVo viewDto2Vo(ModelWorkSchemeViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkSchemeGetVo }>
     */
    List<ModelWorkSchemeGetVo> viewDtoList2Vo(List<ModelWorkSchemeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelWorkSchemeViewDto }>
     */
    PageInfo<ModelWorkSchemeViewDto> entityPage2ViewPage(PageInfo<ModelWorkScheme> source);
}
