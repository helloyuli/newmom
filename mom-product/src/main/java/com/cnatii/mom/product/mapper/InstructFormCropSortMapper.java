package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.InstructFormCropSortAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropSortModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.product.entity.InstructFormCropSort;
import com.cnatii.mom.product.vo.input.InstructFormCropSortPostVo;
import com.cnatii.mom.product.vo.input.InstructFormCropSortPutVo;
import com.cnatii.mom.product.vo.output.InstructFormCropSortGetVo;
import com.cnatii.mom.product.vo.query.InstructFormCropSortQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工作指令单裁剪顺序信息表 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormCropSortMapper {

    InstructFormCropSortMapper INSTANCE = Mappers.getMapper(InstructFormCropSortMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormCropSortAddDto }
     */
    @Mappings({
            @Mapping(target = "modelId", source = "styleId"),
    })
    InstructFormCropSortAddDto postVo2Dto(InstructFormCropSortPostVo source);

    /**
     * postVo转换dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropSortAddDto }>
     */
    List<InstructFormCropSortAddDto> postVo2DtoList(List<InstructFormCropSortPostVo> source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormCropSort }
     */
    InstructFormCropSort addDto2Entity(InstructFormCropSortAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropSort }>
     */
    List<InstructFormCropSort> addDtoList2Entity(List<InstructFormCropSortAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormCropSortModifyDto }
     */
    InstructFormCropSortModifyDto putVo2Dto(InstructFormCropSortPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormCropSort }
     */
    InstructFormCropSort modifyDto2Entity(InstructFormCropSortModifyDto source);


    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropSort }>
     */
    List<InstructFormCropSort> modifyDto2Entity(List<InstructFormCropSortModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormCropSortQueryDto }
     */
    InstructFormCropSortQueryDto queryVo2Dto(InstructFormCropSortQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructFormCropSortViewDto }
     */
    InstructFormCropSortViewDto entity2ViewDto(InstructFormCropSort source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropSortViewDto }>
     */
    List<InstructFormCropSortViewDto> entityList2ViewDtoList(List<InstructFormCropSort> source);


    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFormCropSortGetVo }
     */
    @Mappings({
            @Mapping(target = "styleId", source = "modelId"),
    })
    InstructFormCropSortGetVo entity2Vo(InstructFormCropSort source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropSortGetVo }>
     */
    List<InstructFormCropSortGetVo> entityList2VoList(List<InstructFormCropSort> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructFormCropSortGetVo }
     */
    InstructFormCropSortGetVo viewDto2Vo(InstructFormCropSortViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropSortGetVo }>
     */
    List<InstructFormCropSortGetVo> viewDtoList2Vo(List<InstructFormCropSortViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormCropSortViewDto }>
     */
    PageInfo<InstructFormCropSortViewDto> entityPage2ViewPage(PageInfo<InstructFormCropSort> source);
}
