package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataStyleClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataStyleClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.data.entity.StyleClassify;
import com.cnatii.mom.data.vo.input.StyleClassifyPostVo;
import com.cnatii.mom.data.vo.input.StyleClassifyPutVo;
import com.cnatii.mom.data.vo.output.StyleClassifyGetVo;
import com.cnatii.mom.data.vo.query.StyleClassifyQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式分类 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper
public interface StyleClassifyMapper {

    StyleClassifyMapper INSTANCE = Mappers.getMapper(StyleClassifyMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataStyleClassifyAddDto }
     */
    DataStyleClassifyAddDto postVo2Dto(StyleClassifyPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link StyleClassify }
     */
    StyleClassify addDto2Entity(DataStyleClassifyAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link StyleClassify }>
     */
    List<StyleClassify> addDtoList2Entity(List<DataStyleClassifyAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataStyleClassifyModifyDto }
     */
    DataStyleClassifyModifyDto putVo2Dto(StyleClassifyPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link StyleClassify }
     */
    StyleClassify modifyDto2Entity(DataStyleClassifyModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataStyleClassifyQueryDto }
     */
    DataStyleClassifyQueryDto queryVo2Dto(StyleClassifyQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataStyleClassifyViewDto }
     */
    DataStyleClassifyViewDto entity2ViewDto(StyleClassify source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataStyleClassifyViewDto }>
     */
    List<DataStyleClassifyViewDto> entityList2ViewDtoList(List<StyleClassify> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StyleClassifyGetVo }
     */
    StyleClassifyGetVo entity2Vo(StyleClassify source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StyleClassifyGetVo }>
     */
    List<StyleClassifyGetVo> entityList2VoList(List<StyleClassify> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link StyleClassifyGetVo }
     */
    StyleClassifyGetVo viewDto2Vo(DataStyleClassifyViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StyleClassifyGetVo }>
     */
    List<StyleClassifyGetVo> viewDtoList2Vo(List<DataStyleClassifyViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataStyleClassifyViewDto }>
     */
    PageInfo<DataStyleClassifyViewDto> entityPage2ViewPage(PageInfo<StyleClassify> source);
}
