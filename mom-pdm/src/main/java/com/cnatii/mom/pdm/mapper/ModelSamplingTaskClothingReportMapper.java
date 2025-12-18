package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskClothingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskClothingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskClothingReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskClothingReportViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskClothingReport;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskClothingReportPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskClothingReportPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskClothingReportGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskClothingReportQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 打样管理样衣质检报工表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSamplingTaskClothingReportMapper {


    ModelSamplingTaskClothingReportMapper INSTANCE = Mappers.getMapper(ModelSamplingTaskClothingReportMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskClothingReportAddDto }
     */
    ModelSamplingTaskClothingReportAddDto postVo2Dto(ModelSamplingTaskClothingReportPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskClothingReport }
     */
    ModelSamplingTaskClothingReport addDto2Entity(ModelSamplingTaskClothingReportAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskClothingReport }>
     */
    List<ModelSamplingTaskClothingReport> addDtoList2Entity(List<ModelSamplingTaskClothingReportAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskClothingReportModifyDto }
     */
    ModelSamplingTaskClothingReportModifyDto putVo2Dto(ModelSamplingTaskClothingReportPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskClothingReport }
     */
    ModelSamplingTaskClothingReport modifyDto2Entity(ModelSamplingTaskClothingReportModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskClothingReportQueryDto }
     */
    ModelSamplingTaskClothingReportQueryDto queryVo2Dto(ModelSamplingTaskClothingReportQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskClothingReportViewDto }
     */
    ModelSamplingTaskClothingReportViewDto entity2ViewDto(ModelSamplingTaskClothingReport source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskClothingReportViewDto }>
     */
    List<ModelSamplingTaskClothingReportViewDto> entityList2ViewDtoList(List<ModelSamplingTaskClothingReport> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskClothingReportGetVo }
     */
    ModelSamplingTaskClothingReportGetVo entity2Vo(ModelSamplingTaskClothingReport source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskClothingReportGetVo }>
     */
    List<ModelSamplingTaskClothingReportGetVo> entityList2VoList(List<ModelSamplingTaskClothingReport> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskClothingReportGetVo }
     */
    ModelSamplingTaskClothingReportGetVo viewDto2Vo(ModelSamplingTaskClothingReportViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskClothingReportGetVo }>
     */
    List<ModelSamplingTaskClothingReportGetVo> viewDtoList2Vo(List<ModelSamplingTaskClothingReportViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSamplingTaskClothingReportViewDto }>
     */
    PageInfo<ModelSamplingTaskClothingReportViewDto> entityPage2ViewPage(PageInfo<ModelSamplingTaskClothingReport> source);
}
