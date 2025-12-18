package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SampleProductionReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleProductionReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleProductionReportViewDto;
import com.cnatii.mom.pdm.entity.SampleProductionReport;
import com.cnatii.mom.pdm.vo.input.SampleProductionReportPostVo;
import com.cnatii.mom.pdm.vo.input.SampleProductionReportPutVo;
import com.cnatii.mom.pdm.vo.output.SampleProductionReportExportGetVo;
import com.cnatii.mom.pdm.vo.output.SampleProductionReportGetVo;
import com.cnatii.mom.pdm.vo.query.SampleProductionReportQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 样衣产量报表表 转换器
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SampleProductionReportMapper {


        SampleProductionReportMapper INSTANCE = Mappers.getMapper(SampleProductionReportMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SampleProductionReportAddDto }
     */
        SampleProductionReportAddDto postVo2Dto(SampleProductionReportPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SampleProductionReport }
     */
        SampleProductionReport addDto2Entity(SampleProductionReportAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SampleProductionReport }>
     */
    List<SampleProductionReport> addDtoList2Entity(List<SampleProductionReportAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SampleProductionReportModifyDto }
     */
        SampleProductionReportModifyDto putVo2Dto(SampleProductionReportPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SampleProductionReport }
     */
        SampleProductionReport modifyDto2Entity(SampleProductionReportModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SampleProductionReportQueryDto }
     */
        SampleProductionReportQueryDto queryVo2Dto(SampleProductionReportQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link SampleProductionReportViewDto }
     */
        SampleProductionReportViewDto entity2ViewDto(SampleProductionReport source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleProductionReportViewDto }>
     */
    List<SampleProductionReportViewDto> entityList2ViewDtoList(List<SampleProductionReport> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SampleProductionReportGetVo }
     */
        SampleProductionReportGetVo entity2Vo(SampleProductionReport source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleProductionReportGetVo }>
     */
    List<SampleProductionReportGetVo> entityList2VoList(List<SampleProductionReport> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link SampleProductionReportGetVo }
     */
        SampleProductionReportGetVo viewDto2Vo(SampleProductionReportViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleProductionReportGetVo }>
     */
    List<SampleProductionReportGetVo> viewDtoList2Vo(List<SampleProductionReportViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SampleProductionReportViewDto }>
     */
    PageInfo<SampleProductionReportViewDto> entityPage2ViewPage(PageInfo<SampleProductionReport> source);

    List<SampleProductionReportExportGetVo> entityExportVoList(List<SampleProductionReport> source);
}
