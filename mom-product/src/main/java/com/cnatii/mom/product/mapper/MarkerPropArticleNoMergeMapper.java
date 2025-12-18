package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.MarkerPropArticleNoMergeAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropArticleNoMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropArticleNoMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropArticleNoMergeViewDto;
import com.cnatii.mom.product.entity.MarkerPropArticleNoMerge;
import com.cnatii.mom.product.vo.input.MarkerPropArticleNoMergePostVo;
import com.cnatii.mom.product.vo.input.MarkerPropArticleNoMergePutVo;
import com.cnatii.mom.product.vo.output.MarkerPropArticleNoMergeGetVo;
import com.cnatii.mom.product.vo.query.MarkerPropArticleNoMergeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 唛架配比货号合并裁剪主表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MarkerPropArticleNoMergeMapper {


    MarkerPropArticleNoMergeMapper INSTANCE = Mappers.getMapper(MarkerPropArticleNoMergeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropArticleNoMergeAddDto }
     */
    MarkerPropArticleNoMergeAddDto postVo2Dto(MarkerPropArticleNoMergePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MarkerPropArticleNoMerge }
     */
    MarkerPropArticleNoMerge addDto2Entity(MarkerPropArticleNoMergeAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropArticleNoMerge }>
     */
    List<MarkerPropArticleNoMerge> addDtoList2Entity(List<MarkerPropArticleNoMergeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropArticleNoMergeModifyDto }
     */
    MarkerPropArticleNoMergeModifyDto putVo2Dto(MarkerPropArticleNoMergePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MarkerPropArticleNoMerge }
     */
    MarkerPropArticleNoMerge modifyDto2Entity(MarkerPropArticleNoMergeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropArticleNoMergeQueryDto }
     */
    MarkerPropArticleNoMergeQueryDto queryVo2Dto(MarkerPropArticleNoMergeQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MarkerPropArticleNoMergeViewDto }
     */
    MarkerPropArticleNoMergeViewDto entity2ViewDto(MarkerPropArticleNoMerge source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropArticleNoMergeViewDto }>
     */
    List<MarkerPropArticleNoMergeViewDto> entityList2ViewDtoList(List<MarkerPropArticleNoMerge> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MarkerPropArticleNoMergeGetVo }
     */
    MarkerPropArticleNoMergeGetVo entity2Vo(MarkerPropArticleNoMerge source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropArticleNoMergeGetVo }>
     */
    List<MarkerPropArticleNoMergeGetVo> entityList2VoList(List<MarkerPropArticleNoMerge> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MarkerPropArticleNoMergeGetVo }
     */
    MarkerPropArticleNoMergeGetVo viewDto2Vo(MarkerPropArticleNoMergeViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropArticleNoMergeGetVo }>
     */
    List<MarkerPropArticleNoMergeGetVo> viewDtoList2Vo(List<MarkerPropArticleNoMergeViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MarkerPropArticleNoMergeViewDto }>
     */
    PageInfo<MarkerPropArticleNoMergeViewDto> entityPage2ViewPage(PageInfo<MarkerPropArticleNoMerge> source);
}
