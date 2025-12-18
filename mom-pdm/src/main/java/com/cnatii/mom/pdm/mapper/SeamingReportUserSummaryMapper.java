package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SeamingReportUserSummaryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryViewDto;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummary;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryPostVo;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryPutVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportUserSummaryGetVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportUserSummaryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 缝制报工用户汇总表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SeamingReportUserSummaryMapper {


    SeamingReportUserSummaryMapper INSTANCE = Mappers.getMapper(SeamingReportUserSummaryMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryAddDto }
     */
    SeamingReportUserSummaryAddDto postVo2Dto(SeamingReportUserSummaryPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummary }
     */
    SeamingReportUserSummary addDto2Entity(SeamingReportUserSummaryAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportUserSummary }>
     */
    List<SeamingReportUserSummary> addDtoList2Entity(List<SeamingReportUserSummaryAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryModifyDto }
     */
    SeamingReportUserSummaryModifyDto putVo2Dto(SeamingReportUserSummaryPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummary }
     */
    SeamingReportUserSummary modifyDto2Entity(SeamingReportUserSummaryModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryQueryDto }
     */
    SeamingReportUserSummaryQueryDto queryVo2Dto(SeamingReportUserSummaryQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryViewDto }
     */
    SeamingReportUserSummaryViewDto entity2ViewDto(SeamingReportUserSummary source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportUserSummaryViewDto }>
     */
    List<SeamingReportUserSummaryViewDto> entityList2ViewDtoList(List<SeamingReportUserSummary> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryGetVo }
     */
    SeamingReportUserSummaryGetVo entity2Vo(SeamingReportUserSummary source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportUserSummaryGetVo }>
     */
    List<SeamingReportUserSummaryGetVo> entityList2VoList(List<SeamingReportUserSummary> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryGetVo }
     */
    SeamingReportUserSummaryGetVo viewDto2Vo(SeamingReportUserSummaryViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportUserSummaryGetVo }>
     */
    List<SeamingReportUserSummaryGetVo> viewDtoList2Vo(List<SeamingReportUserSummaryViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SeamingReportUserSummaryViewDto }>
     */
    PageInfo<SeamingReportUserSummaryViewDto> entityPage2ViewPage(PageInfo<SeamingReportUserSummary> source);
}
