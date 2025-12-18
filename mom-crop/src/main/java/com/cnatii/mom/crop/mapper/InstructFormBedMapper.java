package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructFormBedAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedViewDto;
import com.cnatii.mom.crop.entity.InstructFormBed;
import com.cnatii.mom.crop.vo.input.InstructFormBedPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormBedPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormBedGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormBedQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪任务床次唛架 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormBedMapper {


    InstructFormBedMapper INSTANCE = Mappers.getMapper(InstructFormBedMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormBedAddDto }
     */
    InstructFormBedAddDto postVo2Dto(InstructFormBedPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormBed }
     */
    InstructFormBed addDto2Entity(InstructFormBedAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormBed }>
     */
    List<InstructFormBed> addDtoList2Entity(List<InstructFormBedAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormBedModifyDto }
     */
    InstructFormBedModifyDto putVo2Dto(InstructFormBedPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormBed }
     */
    InstructFormBed modifyDto2Entity(InstructFormBedModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormBedQueryDto }
     */
    InstructFormBedQueryDto queryVo2Dto(InstructFormBedQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link InstructFormBedViewDto }
     */
    InstructFormBedViewDto entity2ViewDto(InstructFormBed source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormBedViewDto }>
     */
    List<InstructFormBedViewDto> entityList2ViewDtoList(List<InstructFormBed> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFormBedGetVo }
     */
    InstructFormBedGetVo entity2Vo(InstructFormBed source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormBedGetVo }>
     */
    List<InstructFormBedGetVo> entityList2VoList(List<InstructFormBed> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link InstructFormBedGetVo }
     */
    InstructFormBedGetVo viewDto2Vo(InstructFormBedViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormBedGetVo }>
     */
    List<InstructFormBedGetVo> viewDtoList2Vo(List<InstructFormBedViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormBedViewDto }>
     */
    PageInfo<InstructFormBedViewDto> entityPage2ViewPage(PageInfo<InstructFormBed> source);
}
