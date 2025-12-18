package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProcurementArticleAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcurementArticleModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcurementArticleQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcurementArticleViewDto;
import com.cnatii.mom.product.entity.ProcurementArticle;
import com.cnatii.mom.product.vo.input.ProcurementArticlePostVo;
import com.cnatii.mom.product.vo.input.ProcurementArticlePutVo;
import com.cnatii.mom.product.vo.output.ProcurementArticleGetVo;
import com.cnatii.mom.product.vo.query.ProcurementArticleQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 待采购订单货号表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-05-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProcurementArticleMapper {

    ProcurementArticleMapper INSTANCE = Mappers.getMapper(ProcurementArticleMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProcurementArticleAddDto }
     */
    ProcurementArticleAddDto postVo2Dto(ProcurementArticlePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProcurementArticle }
     */
    ProcurementArticle addDto2Entity(ProcurementArticleAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProcurementArticle }>
     */
    List<ProcurementArticle> addDtoList2Entity(List<ProcurementArticleAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProcurementArticleModifyDto }
     */
    ProcurementArticleModifyDto putVo2Dto(ProcurementArticlePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProcurementArticle }
     */
    ProcurementArticle modifyDto2Entity(ProcurementArticleModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProcurementArticleQueryDto }
     */
    ProcurementArticleQueryDto queryVo2Dto(ProcurementArticleQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ProcurementArticleViewDto }
     */
    ProcurementArticleViewDto entity2ViewDto(ProcurementArticle source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcurementArticleViewDto }>
     */
    List<ProcurementArticleViewDto> entityList2ViewDtoList(List<ProcurementArticle> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProcurementArticleGetVo }
     */
    ProcurementArticleGetVo entity2Vo(ProcurementArticle source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcurementArticleGetVo }>
     */
    List<ProcurementArticleGetVo> entityList2VoList(List<ProcurementArticle> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ProcurementArticleGetVo }
     */
    ProcurementArticleGetVo viewDto2Vo(ProcurementArticleViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcurementArticleGetVo }>
     */
    List<ProcurementArticleGetVo> viewDtoList2Vo(List<ProcurementArticleViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProcurementArticleViewDto }>
     */
    PageInfo<ProcurementArticleViewDto> entityPage2ViewPage(PageInfo<ProcurementArticle> source);
}
