package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructFormPrintExtractAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintExtractModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintExtractQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintExtractViewDto;
import com.cnatii.mom.crop.entity.InstructFormPrintExtract;
import com.cnatii.mom.crop.vo.input.InstructFormPrintExtractPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormPrintExtractPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormPrintExtractGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormPrintExtractQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁片抽包记录 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormPrintExtractMapper {


    InstructFormPrintExtractMapper INSTANCE = Mappers.getMapper(InstructFormPrintExtractMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormPrintExtractAddDto }
     */
    InstructFormPrintExtractAddDto postVo2Dto(InstructFormPrintExtractPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormPrintExtract }
     */
    InstructFormPrintExtract addDto2Entity(InstructFormPrintExtractAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrintExtract }>
     */
    List<InstructFormPrintExtract> addDtoList2Entity(List<InstructFormPrintExtractAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormPrintExtractModifyDto }
     */
    InstructFormPrintExtractModifyDto putVo2Dto(InstructFormPrintExtractPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormPrintExtract }
     */
    InstructFormPrintExtract modifyDto2Entity(InstructFormPrintExtractModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormPrintExtractQueryDto }
     */
    InstructFormPrintExtractQueryDto queryVo2Dto(InstructFormPrintExtractQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link InstructFormPrintExtractViewDto }
     */
    InstructFormPrintExtractViewDto entity2ViewDto(InstructFormPrintExtract source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrintExtractViewDto }>
     */
    List<InstructFormPrintExtractViewDto> entityList2ViewDtoList(List<InstructFormPrintExtract> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFormPrintExtractGetVo }
     */
    InstructFormPrintExtractGetVo entity2Vo(InstructFormPrintExtract source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrintExtractGetVo }>
     */
    List<InstructFormPrintExtractGetVo> entityList2VoList(List<InstructFormPrintExtract> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link InstructFormPrintExtractGetVo }
     */
    InstructFormPrintExtractGetVo viewDto2Vo(InstructFormPrintExtractViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrintExtractGetVo }>
     */
    List<InstructFormPrintExtractGetVo> viewDtoList2Vo(List<InstructFormPrintExtractViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormPrintExtractViewDto }>
     */
    PageInfo<InstructFormPrintExtractViewDto> entityPage2ViewPage(PageInfo<InstructFormPrintExtract> source);
}
