package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAllocationAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskAllocationModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskAllocationQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskAllocationViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskAllocation;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskAllocationPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskAllocationPutVo;
import com.cnatii.mom.pdm.vo.input.SampleCapacityPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskAllocationGetVo;
import com.cnatii.mom.pdm.vo.output.SampleCapacitySummaryVo;
import com.cnatii.mom.pdm.vo.poi.EasySampleCapacityDetailVo;
import com.cnatii.mom.pdm.vo.poi.EasySampleCapacitySummaryVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskAllocationQueryVo;
import com.cnatii.mom.pdm.vo.query.SampleCapacityQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式打样任务缝制分配 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelSamplingTaskAllocationMapper {

    ModelSamplingTaskAllocationMapper INSTANCE = Mappers.getMapper(ModelSamplingTaskAllocationMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskAllocationAddDto }
     */
    ModelSamplingTaskAllocationAddDto postVo2Dto(ModelSamplingTaskAllocationPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskAllocation }
     */
    ModelSamplingTaskAllocation addDto2Entity(ModelSamplingTaskAllocationAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskAllocation }>
     */
    List<ModelSamplingTaskAllocation> addDtoList2Entity(List<ModelSamplingTaskAllocationAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskAllocationModifyDto }
     */
    ModelSamplingTaskAllocationModifyDto putVo2Dto(ModelSamplingTaskAllocationPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskAllocation }
     */
    ModelSamplingTaskAllocation modifyDto2Entity(ModelSamplingTaskAllocationModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskAllocationQueryDto }
     */
    ModelSamplingTaskAllocationQueryDto queryVo2Dto(ModelSamplingTaskAllocationQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskAllocationViewDto }
     */
    ModelSamplingTaskAllocationViewDto entity2ViewDto(ModelSamplingTaskAllocation source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskAllocationViewDto }>
     */
    List<ModelSamplingTaskAllocationViewDto> entityList2ViewDtoList(List<ModelSamplingTaskAllocation> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskAllocationGetVo }
     */
    ModelSamplingTaskAllocationGetVo entity2Vo(ModelSamplingTaskAllocation source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskAllocationGetVo }>
     */
    List<ModelSamplingTaskAllocationGetVo> entityList2VoList(List<ModelSamplingTaskAllocation> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelSamplingTaskAllocationGetVo }
     */
    ModelSamplingTaskAllocationGetVo viewDto2Vo(ModelSamplingTaskAllocationViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelSamplingTaskAllocationGetVo }>
     */
    List<ModelSamplingTaskAllocationGetVo> viewDtoList2Vo(List<ModelSamplingTaskAllocationViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelSamplingTaskAllocationViewDto }>
     */
    PageInfo<ModelSamplingTaskAllocationViewDto> entityPage2ViewPage(PageInfo<ModelSamplingTaskAllocation> source);

    List<ModelSamplingTaskAllocationAddDto> postVoList2Dto(List<ModelSamplingTaskAllocationPostVo> source);

    ModelSamplingTaskAllocation postVo2Entity(ModelSamplingTaskAllocationPostVo source);

    /**
     *  样衣产能汇总vo转换dto
     *
     * @param source  来源
     * @return {@link ModelSamplingTaskAllocationQueryDto }
     */
    ModelSamplingTaskAllocationQueryDto capacityQueryVo2Dto(SampleCapacityQueryVo source);

    /**
     * 样衣产能汇总vo转换样衣产能汇总dto
     *
     * @param source  来源
     * @return {@link List }<{@link EasySampleCapacitySummaryVo }>
     */
    List<EasySampleCapacitySummaryVo> easyVoList2SummaryVo (List<SampleCapacitySummaryVo> source);

    /**
     * 样衣产能明细vo转换样衣产能明细dto
     *
     * @param source  来源
     * @return {@link List }<{@link EasySampleCapacityDetailVo }>
     */
    List<EasySampleCapacityDetailVo> easyVoList2DetailVo (List<SampleCapacitySummaryVo> source);
}
