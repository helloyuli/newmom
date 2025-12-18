package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SeamingReportUserSummaryHoursWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryHoursWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryHoursWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryHoursWagesViewDto;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummaryHoursWages;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryHoursWagesPostVo;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryHoursWagesPutVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportUserSummaryHoursWagesGetVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportUserSummaryHoursWagesQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 缝制报工用户特殊工时表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SeamingReportUserSummaryHoursWagesMapper {


    SeamingReportUserSummaryHoursWagesMapper INSTANCE = Mappers.getMapper(SeamingReportUserSummaryHoursWagesMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryHoursWagesAddDto }
     */
    SeamingReportUserSummaryHoursWagesAddDto postVo2Dto(SeamingReportUserSummaryHoursWagesPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryHoursWages }
     */
    SeamingReportUserSummaryHoursWages addDto2Entity(SeamingReportUserSummaryHoursWagesAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportUserSummaryHoursWages }>
     */
    List<SeamingReportUserSummaryHoursWages> addDtoList2Entity(List<SeamingReportUserSummaryHoursWagesAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryHoursWagesModifyDto }
     */
    SeamingReportUserSummaryHoursWagesModifyDto putVo2Dto(SeamingReportUserSummaryHoursWagesPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryHoursWages }
     */
    SeamingReportUserSummaryHoursWages modifyDto2Entity(SeamingReportUserSummaryHoursWagesModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryHoursWagesQueryDto }
     */
    SeamingReportUserSummaryHoursWagesQueryDto queryVo2Dto(SeamingReportUserSummaryHoursWagesQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryHoursWagesViewDto }
     */
    SeamingReportUserSummaryHoursWagesViewDto entity2ViewDto(SeamingReportUserSummaryHoursWages source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportUserSummaryHoursWagesViewDto }>
     */
    List<SeamingReportUserSummaryHoursWagesViewDto> entityList2ViewDtoList(List<SeamingReportUserSummaryHoursWages> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryHoursWagesGetVo }
     */
    SeamingReportUserSummaryHoursWagesGetVo entity2Vo(SeamingReportUserSummaryHoursWages source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportUserSummaryHoursWagesGetVo }>
     */
    List<SeamingReportUserSummaryHoursWagesGetVo> entityList2VoList(List<SeamingReportUserSummaryHoursWages> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link SeamingReportUserSummaryHoursWagesGetVo }
     */
    SeamingReportUserSummaryHoursWagesGetVo viewDto2Vo(SeamingReportUserSummaryHoursWagesViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportUserSummaryHoursWagesGetVo }>
     */
    List<SeamingReportUserSummaryHoursWagesGetVo> viewDtoList2Vo(List<SeamingReportUserSummaryHoursWagesViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SeamingReportUserSummaryHoursWagesViewDto }>
     */
    PageInfo<SeamingReportUserSummaryHoursWagesViewDto> entityPage2ViewPage(PageInfo<SeamingReportUserSummaryHoursWages> source);

    List<SeamingReportUserSummaryHoursWagesModifyDto> putListVo2ListDto(List<SeamingReportUserSummaryHoursWagesPutVo> source);
}
