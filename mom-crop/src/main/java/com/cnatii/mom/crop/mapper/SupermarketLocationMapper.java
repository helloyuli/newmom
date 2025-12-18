package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.CropSupermarketLocationAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketLocationModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketLocationQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketLocationViewDto;
import com.cnatii.mom.crop.entity.SupermarketLocation;
import com.cnatii.mom.crop.vo.input.SupermarketLocationPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketLocationPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketLocationCbGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketLocationGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketLocationQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁片超市库位 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SupermarketLocationMapper {

    SupermarketLocationMapper INSTANCE = Mappers.getMapper(SupermarketLocationMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketLocationAddDto }
     */
    CropSupermarketLocationAddDto postVo2Dto(SupermarketLocationPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SupermarketLocation }
     */
    SupermarketLocation addDto2Entity(CropSupermarketLocationAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketLocation }>
     */
    List<SupermarketLocation> addDtoList2Entity(List<CropSupermarketLocationAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketLocationModifyDto }
     */
    CropSupermarketLocationModifyDto putVo2Dto(SupermarketLocationPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SupermarketLocation }
     */
    SupermarketLocation modifyDto2Entity(CropSupermarketLocationModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketLocationQueryDto }
     */
    CropSupermarketLocationQueryDto queryVo2Dto(SupermarketLocationQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link CropSupermarketLocationViewDto }
     */
    CropSupermarketLocationViewDto entity2ViewDto(SupermarketLocation source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropSupermarketLocationViewDto }>
     */
    List<CropSupermarketLocationViewDto> entityList2ViewDtoList(List<SupermarketLocation> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SupermarketLocationGetVo }
     */
    SupermarketLocationGetVo entity2Vo(SupermarketLocation source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketLocationGetVo }>
     */
    List<SupermarketLocationGetVo> entityList2VoList(List<SupermarketLocation> source);
/**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link SupermarketLocationGetVo }
     */
    SupermarketLocationGetVo viewDto2Vo(CropSupermarketLocationViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketLocationGetVo }>
     */
    List<SupermarketLocationGetVo> viewDtoList2Vo(List<CropSupermarketLocationViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CropSupermarketLocationViewDto }>
     */
    PageInfo<CropSupermarketLocationViewDto> entityPage2ViewPage(PageInfo<SupermarketLocation> source);
}
