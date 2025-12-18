package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SeamingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportViewDto;
import com.cnatii.mom.pdm.entity.SeamingReport;
import com.cnatii.mom.pdm.vo.input.SeamingReportPostVo;
import com.cnatii.mom.pdm.vo.input.SeamingReportPutVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportExportVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportGetVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 缝制报工表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SeamingReportMapper {

    SeamingReportMapper INSTANCE = Mappers.getMapper(SeamingReportMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SeamingReportAddDto }
     */
    SeamingReportAddDto postVo2Dto(SeamingReportPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SeamingReport }
     */
    SeamingReport addDto2Entity(SeamingReportAddDto source);

    SeamingReportModifyDto addDto2ModifyDto(SeamingReportAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReport }>
     */
    List<SeamingReport> addDtoList2Entity(List<SeamingReportAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SeamingReportModifyDto }
     */
    SeamingReportModifyDto putVo2Dto(SeamingReportPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SeamingReport }
     */
    SeamingReport modifyDto2Entity(SeamingReportModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SeamingReportQueryDto }
     */
    SeamingReportQueryDto queryVo2Dto(SeamingReportQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SeamingReportViewDto }
     */
    SeamingReportViewDto entity2ViewDto(SeamingReport source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportViewDto }>
     */
    List<SeamingReportViewDto> entityList2ViewDtoList(List<SeamingReport> source);

    List<SeamingReportModifyDto> entityList2ModifyDtoList(List<SeamingReport> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SeamingReportGetVo }
     */
    SeamingReportGetVo entity2Vo(SeamingReport source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportGetVo }>
     */
    List<SeamingReportGetVo> entityList2VoList(List<SeamingReport> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SeamingReportGetVo }
     */
    SeamingReportGetVo viewDto2Vo(SeamingReportViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportGetVo }>
     */
    List<SeamingReportGetVo> viewDtoList2Vo(List<SeamingReportViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SeamingReportViewDto }>
     */
    PageInfo<SeamingReportViewDto> entityPage2ViewPage(PageInfo<SeamingReport> source);

    List<SeamingReportModifyDto> putVoList2Dto(List<SeamingReportPutVo> source);

    List<SeamingReport> modifyDtoList2Entity(List<SeamingReportModifyDto> source);

    /**
     * getVo转换exportVo
     *
     * @param source 来源
     * @return {@link SeamingReportExportVo }
     */
    SeamingReportExportVo getVo2ExportVo(SeamingReportGetVo source);

    /**
     * getVo列表转换exportVo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeamingReportExportVo }>
     */
    List<SeamingReportExportVo> getVoList2ExportVoList(List<SeamingReportGetVo> source);
}
