package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.LineUsageSummaryAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageSummaryModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageSummaryQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageSummaryViewDto;
import com.cnatii.mom.product.entity.LineUsageSummary;
import com.cnatii.mom.product.vo.input.LineUsageSummaryPostVo;
import com.cnatii.mom.product.vo.input.LineUsageSummaryPutVo;
import com.cnatii.mom.product.vo.output.LineUsageSummaryGetVo;
import com.cnatii.mom.product.vo.query.LineUsageSummaryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 线用量核算 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LineUsageSummaryMapper {


        LineUsageSummaryMapper INSTANCE = Mappers.getMapper(LineUsageSummaryMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageSummaryAddDto }
     */
        LineUsageSummaryAddDto postVo2Dto(LineUsageSummaryPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link LineUsageSummary }
     */
        LineUsageSummary addDto2Entity(LineUsageSummaryAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageSummary }>
     */
    List<LineUsageSummary> addDtoList2Entity(List<LineUsageSummaryAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageSummaryModifyDto }
     */
        LineUsageSummaryModifyDto putVo2Dto(LineUsageSummaryPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link LineUsageSummary }
     */
        LineUsageSummary modifyDto2Entity(LineUsageSummaryModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LineUsageSummaryQueryDto }
     */
        LineUsageSummaryQueryDto queryVo2Dto(LineUsageSummaryQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link LineUsageSummaryViewDto }
     */
        LineUsageSummaryViewDto entity2ViewDto(LineUsageSummary source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageSummaryViewDto }>
     */
    List<LineUsageSummaryViewDto> entityList2ViewDtoList(List<LineUsageSummary> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link LineUsageSummaryGetVo }
     */
        LineUsageSummaryGetVo entity2Vo(LineUsageSummary source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageSummaryGetVo }>
     */
    List<LineUsageSummaryGetVo> entityList2VoList(List<LineUsageSummary> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link LineUsageSummaryGetVo }
     */
        LineUsageSummaryGetVo viewDto2Vo(LineUsageSummaryViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LineUsageSummaryGetVo }>
     */
    List<LineUsageSummaryGetVo> viewDtoList2Vo(List<LineUsageSummaryViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LineUsageSummaryViewDto }>
     */
    PageInfo<LineUsageSummaryViewDto> entityPage2ViewPage(PageInfo<LineUsageSummary> source);
}
