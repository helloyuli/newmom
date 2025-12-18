package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessByArticleNoViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisWorkshopViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.vo.input.ModelAnalysisProcessPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisProcessPutVo;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.ModelAnalysisProcessQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式工序法分析工序表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelAnalysisProcessMapper {

    ModelAnalysisProcessMapper INSTANCE = Mappers.getMapper(ModelAnalysisProcessMapper.class);

    /**
     * postVo2Dto
     *
     * @param source
     * @return
     */
    ModelAnalysisProcessAddDto postVo2Dto(ModelAnalysisProcessPostVo source);

    /**
     * addDto2Entity
     *
     * @param source
     * @return
     */
    ModelAnalysisProcess addDto2Entity(ModelAnalysisProcessAddDto source);

    /**
     * addDtoList2Entity
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcess> addDtoList2Entity(List<ModelAnalysisProcessAddDto> source);

    /**
     * entity2AddDtoList
     *
     * @param source 来源
     * @return
     */
    ModelAnalysisProcessAddDto entity2AddDto(ModelAnalysisProcess source);

    /**
     * putVo2Dto
     *
     * @param source
     * @return
     */
    ModelAnalysisProcessModifyDto putVo2Dto(ModelAnalysisProcessPutVo source);

    /**
     * putVoList2EntityList
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcess> putVoList2EntityList(List<ModelAnalysisProcessPutVo> source);

    /**
     * modifyDto2Entity
     *
     * @param source
     * @return
     */
    ModelAnalysisProcess modifyDto2Entity(ModelAnalysisProcessModifyDto source);

    /**
     * queryVo2Dto
     *
     * @param source
     * @return
     */
    ModelAnalysisProcessQueryDto queryVo2Dto(ModelAnalysisProcessQueryVo source);

    /**
     * entity2ViewDto
     *
     * @param source
     * @return
     */
    ModelAnalysisProcessViewDto entity2ViewDto(ModelAnalysisProcess source);

    /**
     * entityList2ViewDtoList
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcessViewDto> entityList2ViewDtoList(List<ModelAnalysisProcess> source);

    /**
     * entity2Vo
     *
     * @param source
     * @return
     */
    ModelAnalysisProcessGetVo entity2Vo(ModelAnalysisProcess source);

    /**
     * entityList2VoList
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcessGetVo> entityList2VoList(List<ModelAnalysisProcess> source);

    /**
     * viewDto2Vo
     *
     * @param source
     * @return
     */
    ModelAnalysisProcessGetVo viewDto2Vo(ModelAnalysisProcessViewDto source);

    /**
     * viewDtoList2Vo
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcessGetVo> viewDtoList2Vo(List<ModelAnalysisProcessViewDto> source);

    /**
     * entityPage2ViewPage
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcess> viewDtoList2EntityList(List<ModelAnalysisProcessViewDto> source);

    /**
     * entityPage2ViewPage
     *
     * @param source
     * @return
     */
    PageInfo<ModelAnalysisProcessViewDto> entityPage2ViewPage(PageInfo<ModelAnalysisProcess> source);

    /**
     * dataDto2ProductDto
     *
     * @param source
     * @return
     */
    ModelAnalysisProcessAddDto dataDto2ProductDto(DataProcessLibViewDto source);

    /**
     * entityList2ExportList
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcessExportVo> entityList2ExportList(List<ModelAnalysisProcess> source);

    /**
     * entityList2ExportArrangeList
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcessArrangeExportVo> entityList2ExportArrangeList(List<ModelAnalysisProcess> source);

    /**
     * workshopViewDtoList2Vo
     *
     * @param viewDtoList
     * @return
     */
    List<ModelAnalysisWorkshopGetVo> workshopViewDtoList2Vo(List<ModelAnalysisWorkshopViewDto> viewDtoList);

    /**
     * articleNoProcessViewDtoList2Vo
     *
     * @param viewDtoList
     * @return
     */
    List<ModelAnalysisProcessByArticleNoGetVo> articleNoProcessViewDtoList2Vo(List<ModelAnalysisProcessByArticleNoViewDto> viewDtoList);

    /**
     * viewDtoList2WagesExportList
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcessWagesExportVo> viewDtoList2WagesExportList(List<ModelAnalysisProcessViewDto> source);

    /**
     * viewDtoList2WagesExportList
     *
     * @param source
     * @return
     */
    List<ModelVersionProcessWagesExportVo> viewDtoList2VersionExportList(List<ModelAnalysisProcessViewDto> source);

    /**
     * viewDtoList2ExportList
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcessExportVo> viewDtoList2ExportList(List<ModelAnalysisProcessViewDto> source);

    /**
     * viewDtoList2ExportTaList
     *
     * @param source
     * @return
     */
    List<ModelAnalysisProcessTaExportVo> viewDtoList2ExportTaList(List<ModelAnalysisProcessViewDto> source);

    /**
     * dataVo2AddDto
     *
     * @param source
     * @return
     */
    ModelAnalysisProcessAddDto dataVo2AddDto(DataProcessLibViewDto source);


    /**
     *  dataVo2UpdateDto
     *
     * @param source 来源
     * @return {@link DataProcessLibAddDto }
     */
    DataProcessLibAddDto addDtoVo2dataVo(ModelAnalysisProcessAddDto source);
}
