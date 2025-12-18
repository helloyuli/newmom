package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.crop.entity.Supermarket;
import com.cnatii.mom.crop.vo.input.SupermarketPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketInOutGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁片超市 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SupermarketMapper {

    SupermarketMapper INSTANCE = Mappers.getMapper(SupermarketMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketAddDto }
     */
    CropSupermarketAddDto postVo2Dto(SupermarketPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Supermarket }
     */
    Supermarket addDto2Entity(CropSupermarketAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Supermarket }>
     */
    List<Supermarket> addDtoList2Entity(List<CropSupermarketAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketModifyDto }
     */
    CropSupermarketModifyDto putVo2Dto(SupermarketPutVo source);

    /**
     * putVo列表转换dto
     *
     * @param sources 来源
     * @return {@link List }<{@link CropSupermarketModifyDto }>
     */
    List<CropSupermarketModifyDto> putVoList2Dto(List<SupermarketPutVo> sources);

/**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Supermarket }
     */
    Supermarket modifyDto2Entity(CropSupermarketModifyDto source);

    /**
     * modifyDto列表转换实体
     *
     * @param sources 来源
     * @return {@link List }<{@link Supermarket }>
     */
    List<Supermarket> modifyDtoList2Entity(List<CropSupermarketModifyDto> sources);

/**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketQueryDto }
     */
    CropSupermarketQueryDto queryVo2Dto(SupermarketQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link CropSupermarketViewDto }
     */
    CropSupermarketViewDto entity2ViewDto(Supermarket source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropSupermarketViewDto }>
     */
    List<CropSupermarketViewDto> entityList2ViewDtoList(List<Supermarket> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SupermarketGetVo }
     */
    SupermarketGetVo entity2Vo(Supermarket source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketGetVo }>
     */
    List<SupermarketGetVo> entityList2VoList(List<Supermarket> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link SupermarketGetVo }
     */
    SupermarketGetVo viewDto2Vo(CropSupermarketViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketGetVo }>
     */
    List<SupermarketGetVo> viewDtoList2Vo(List<CropSupermarketViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CropSupermarketViewDto }>
     */
    PageInfo<CropSupermarketViewDto> entityPage2ViewPage(PageInfo<Supermarket> source);


    /**
     * postVo列表转换dto列表
     *
     * @param sources 来源
     * @return {@link List }<{@link CropSupermarketAddDto }>
     */
    List<CropSupermarketAddDto> postVoList2Dto(List<SupermarketPostVo> sources);


    /**
     * 实体列表转换inOutVo列表
     *
     * @param source  来源
     * @return {@link List }<{@link SupermarketInOutGetVo }>
     */
    PageInfo<SupermarketInOutGetVo> entityList2InOutVoList(PageInfo<Supermarket> source);

}
