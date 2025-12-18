package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.cnatii.mom.crop.entity.InstructFormMarkerProp;
import com.cnatii.mom.crop.vo.input.InstructFormMarkerPropPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormMarkerPropPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormMarkerPropGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormMarkerPropQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪任务主表(布种) 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormMarkerPropMapper {


    InstructFormMarkerPropMapper INSTANCE = Mappers.getMapper(InstructFormMarkerPropMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormMarkerPropAddDto }
     */
    InstructFormMarkerPropAddDto postVo2Dto(InstructFormMarkerPropPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormMarkerProp }
     */
    InstructFormMarkerProp addDto2Entity(InstructFormMarkerPropAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormMarkerProp }>
     */
    List<InstructFormMarkerProp> addDtoList2Entity(List<InstructFormMarkerPropAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormMarkerPropModifyDto }
     */
    InstructFormMarkerPropModifyDto putVo2Dto(InstructFormMarkerPropPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormMarkerProp }
     */
    InstructFormMarkerProp modifyDto2Entity(InstructFormMarkerPropModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormMarkerPropQueryDto }
     */
    InstructFormMarkerPropQueryDto queryVo2Dto(InstructFormMarkerPropQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link InstructFormMarkerPropViewDto }
     */
    InstructFormMarkerPropViewDto entity2ViewDto(InstructFormMarkerProp source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormMarkerPropViewDto }>
     */
    List<InstructFormMarkerPropViewDto> entityList2ViewDtoList(List<InstructFormMarkerProp> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFormMarkerPropGetVo }
     */
    InstructFormMarkerPropGetVo entity2Vo(InstructFormMarkerProp source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormMarkerPropGetVo }>
     */
    List<InstructFormMarkerPropGetVo> entityList2VoList(List<InstructFormMarkerProp> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link InstructFormMarkerPropGetVo }
     */
    InstructFormMarkerPropGetVo viewDto2Vo(InstructFormMarkerPropViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormMarkerPropGetVo }>
     */
    List<InstructFormMarkerPropGetVo> viewDtoList2Vo(List<InstructFormMarkerPropViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormMarkerPropViewDto }>
     */
    PageInfo<InstructFormMarkerPropViewDto> entityPage2ViewPage(PageInfo<InstructFormMarkerProp> source);
}
