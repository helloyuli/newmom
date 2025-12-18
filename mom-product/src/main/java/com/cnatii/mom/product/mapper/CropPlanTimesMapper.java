package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProductCropPlanTimesAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanTimesModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.product.entity.CropPlanTimes;
import com.cnatii.mom.product.vo.input.CropPlanTimesPostVo;
import com.cnatii.mom.product.vo.input.CropPlanTimesPutVo;
import com.cnatii.mom.product.vo.output.CropPlanTimesGetVo;
import com.cnatii.mom.product.vo.query.CropPlanTimesQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪计划裁次表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CropPlanTimesMapper {

    CropPlanTimesMapper INSTANCE = Mappers.getMapper(CropPlanTimesMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProductCropPlanTimesAddDto }
     */
    ProductCropPlanTimesAddDto postVo2Dto(CropPlanTimesPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CropPlanTimes }
     */
    CropPlanTimes addDto2Entity(ProductCropPlanTimesAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CropPlanTimes }>
     */
    List<CropPlanTimes> addDtoList2Entity(List<ProductCropPlanTimesAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProductCropPlanTimesModifyDto }
     */
    ProductCropPlanTimesModifyDto putVo2Dto(CropPlanTimesPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CropPlanTimes }
     */
    CropPlanTimes modifyDto2Entity(ProductCropPlanTimesModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProductCropPlanTimesQueryDto }
     */
    ProductCropPlanTimesQueryDto queryVo2Dto(CropPlanTimesQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ProductCropPlanTimesViewDto }
     */
    ProductCropPlanTimesViewDto entity2ViewDto(CropPlanTimes source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductCropPlanTimesViewDto }>
     */
    List<ProductCropPlanTimesViewDto> entityList2ViewDtoList(List<CropPlanTimes> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CropPlanTimesGetVo }
     */
    CropPlanTimesGetVo entity2Vo(CropPlanTimes source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropPlanTimesGetVo }>
     */
    List<CropPlanTimesGetVo> entityList2VoList(List<CropPlanTimes> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CropPlanTimesGetVo }
     */
    CropPlanTimesGetVo viewDto2Vo(ProductCropPlanTimesViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropPlanTimesGetVo }>
     */
    List<CropPlanTimesGetVo> viewDtoList2Vo(List<ProductCropPlanTimesViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProductCropPlanTimesViewDto }>
     */
    PageInfo<ProductCropPlanTimesViewDto> entityPage2ViewPage(PageInfo<CropPlanTimes> source);
}
