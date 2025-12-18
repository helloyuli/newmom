package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.InstructCropAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructCropModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructCropQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructCropViewDto;
import com.cnatii.mom.product.entity.InstructCrop;
import com.cnatii.mom.product.vo.input.InstructCropPostVo;
import com.cnatii.mom.product.vo.input.InstructCropPutVo;
import com.cnatii.mom.product.vo.output.InstructCropGetVo;
import com.cnatii.mom.product.vo.query.InstructCropQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪指令单主表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructCropMapper {


    InstructCropMapper INSTANCE = Mappers.getMapper(InstructCropMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructCropAddDto }
     */
    InstructCropAddDto postVo2Dto(InstructCropPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructCrop }
     */
    InstructCrop addDto2Entity(InstructCropAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructCrop }>
     */
    List<InstructCrop> addDtoList2Entity(List<InstructCropAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructCropModifyDto }
     */
    InstructCropModifyDto putVo2Dto(InstructCropPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructCrop }
     */
    InstructCrop modifyDto2Entity(InstructCropModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructCropQueryDto }
     */
    InstructCropQueryDto queryVo2Dto(InstructCropQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link InstructCropViewDto }
     */
    InstructCropViewDto entity2ViewDto(InstructCrop source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructCropViewDto }>
     */
    List<InstructCropViewDto> entityList2ViewDtoList(List<InstructCrop> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructCropGetVo }
     */
    InstructCropGetVo entity2Vo(InstructCrop source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructCropGetVo }>
     */
    List<InstructCropGetVo> entityList2VoList(List<InstructCrop> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link InstructCropGetVo }
     */
    InstructCropGetVo viewDto2Vo(InstructCropViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructCropGetVo }>
     */
    List<InstructCropGetVo> viewDtoList2Vo(List<InstructCropViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructCropViewDto }>
     */
    PageInfo<InstructCropViewDto> entityPage2ViewPage(PageInfo<InstructCrop> source);
}
