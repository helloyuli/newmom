package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.CropSupermarketRegionAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketRegionModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketRegionQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketRegionViewDto;
import com.cnatii.mom.crop.entity.SupermarketRegion;
import com.cnatii.mom.crop.vo.input.SupermarketRegionPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketRegionPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketRegionGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketRegionLocationGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketRegionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁片超市区域 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SupermarketRegionMapper {

    SupermarketRegionMapper INSTANCE = Mappers.getMapper(SupermarketRegionMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketRegionAddDto }
     */
    CropSupermarketRegionAddDto postVo2Dto(SupermarketRegionPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SupermarketRegion }
     */
    SupermarketRegion addDto2Entity(CropSupermarketRegionAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketRegion }>
     */
    List<SupermarketRegion> addDtoList2Entity(List<CropSupermarketRegionAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketRegionModifyDto }
     */
    CropSupermarketRegionModifyDto putVo2Dto(SupermarketRegionPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SupermarketRegion }
     */
    SupermarketRegion modifyDto2Entity(CropSupermarketRegionModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketRegionQueryDto }
     */
    CropSupermarketRegionQueryDto queryVo2Dto(SupermarketRegionQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link CropSupermarketRegionViewDto }
     */
    CropSupermarketRegionViewDto entity2ViewDto(SupermarketRegion source);

    /**
     * 实体列表转换视图dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropSupermarketRegionViewDto }>
     */
    List<CropSupermarketRegionViewDto> entityList2ViewDtoList(List<SupermarketRegion> source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SupermarketRegionGetVo }
     */
    SupermarketRegionGetVo entity2Vo(SupermarketRegion source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketRegionGetVo }>
     */
    List<SupermarketRegionGetVo> entityList2VoList(List<SupermarketRegion> source);

    /**
     * 实体列表2 rl-vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketRegionLocationGetVo }>
     */
    List<SupermarketRegionLocationGetVo> entityList2RlVoList(List<SupermarketRegion> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SupermarketRegionGetVo }
     */
    SupermarketRegionGetVo viewDto2Vo(CropSupermarketRegionViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketRegionGetVo }>
     */
    List<SupermarketRegionGetVo> viewDtoList2Vo(List<CropSupermarketRegionViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CropSupermarketRegionViewDto }>
     */
    PageInfo<CropSupermarketRegionViewDto> entityPage2ViewPage(PageInfo<SupermarketRegion> source);
}
