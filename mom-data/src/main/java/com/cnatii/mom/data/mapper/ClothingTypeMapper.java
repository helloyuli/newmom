package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.ClothingTypeAddDto;
import com.cnatii.mom.common.data.dto.modify.ClothingTypeModifyDto;
import com.cnatii.mom.common.data.dto.query.ClothingTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.ClothingTypeViewDto;
import com.cnatii.mom.data.entity.ClothingType;
import com.cnatii.mom.data.vo.input.ClothingTypePostVo;
import com.cnatii.mom.data.vo.input.ClothingTypePutVo;
import com.cnatii.mom.data.vo.output.ClothingTypeGetVo;
import com.cnatii.mom.data.vo.query.ClothingTypeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 针布类别 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-12-01
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ClothingTypeMapper {

    ClothingTypeMapper INSTANCE = Mappers.getMapper(ClothingTypeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ClothingTypeAddDto }
     */
    ClothingTypeAddDto postVo2Dto(ClothingTypePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ClothingType }
     */
    ClothingType addDto2Entity(ClothingTypeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ClothingType }>
     */
    List<ClothingType> addDtoList2Entity(List<ClothingTypeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ClothingTypeModifyDto }
     */
    ClothingTypeModifyDto putVo2Dto(ClothingTypePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ClothingType }
     */
    ClothingType modifyDto2Entity(ClothingTypeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ClothingTypeQueryDto }
     */
    ClothingTypeQueryDto queryVo2Dto(ClothingTypeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ClothingTypeViewDto }
     */
    ClothingTypeViewDto entity2ViewDto(ClothingType source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ClothingTypeViewDto }>
     */
    List<ClothingTypeViewDto> entityList2ViewDtoList(List<ClothingType> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ClothingTypeGetVo }
     */
    ClothingTypeGetVo entity2Vo(ClothingType source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ClothingTypeGetVo }>
     */
    List<ClothingTypeGetVo> entityList2VoList(List<ClothingType> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ClothingTypeGetVo }
     */
    ClothingTypeGetVo viewDto2Vo(ClothingTypeViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ClothingTypeGetVo }>
     */
    List<ClothingTypeGetVo> viewDtoList2Vo(List<ClothingTypeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ClothingTypeViewDto }>
     */
    PageInfo<ClothingTypeViewDto> entityPage2ViewPage(PageInfo<ClothingType> source);
}
