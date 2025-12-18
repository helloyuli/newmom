package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProductCropPlanTimesDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanTimesDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import com.cnatii.mom.product.entity.CropPlanTimesDetail;
import com.cnatii.mom.product.vo.input.CropPlanTimesDetailPostVo;
import com.cnatii.mom.product.vo.input.CropPlanTimesDetailPutVo;
import com.cnatii.mom.product.vo.output.CropPlanTimesDetailGetVo;
import com.cnatii.mom.product.vo.query.CropPlanTimesDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪计划裁次详情表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CropPlanTimesDetailMapper {

    CropPlanTimesDetailMapper INSTANCE = Mappers.getMapper(CropPlanTimesDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProductCropPlanTimesDetailAddDto }
     */
    ProductCropPlanTimesDetailAddDto postVo2Dto(CropPlanTimesDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CropPlanTimesDetail }
     */
    CropPlanTimesDetail addDto2Entity(ProductCropPlanTimesDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CropPlanTimesDetail }>
     */
    List<CropPlanTimesDetail> addDtoList2Entity(List<ProductCropPlanTimesDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProductCropPlanTimesDetailModifyDto }
     */
    ProductCropPlanTimesDetailModifyDto putVo2Dto(CropPlanTimesDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CropPlanTimesDetail }
     */
    CropPlanTimesDetail modifyDto2Entity(ProductCropPlanTimesDetailModifyDto source);

    /**
     * 修改dto列表2实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropPlanTimesDetail }>
     */
    List<CropPlanTimesDetail> modifyDtoList2EntityList(List<ProductCropPlanTimesDetailModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProductCropPlanTimesDetailQueryDto }
     */
    ProductCropPlanTimesDetailQueryDto queryVo2Dto(CropPlanTimesDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ProductCropPlanTimesDetailViewDto }
     */
    ProductCropPlanTimesDetailViewDto entity2ViewDto(CropPlanTimesDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductCropPlanTimesDetailViewDto }>
     */
    List<ProductCropPlanTimesDetailViewDto> entityList2ViewDtoList(List<CropPlanTimesDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CropPlanTimesDetailGetVo }
     */
    CropPlanTimesDetailGetVo entity2Vo(CropPlanTimesDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropPlanTimesDetailGetVo }>
     */
    List<CropPlanTimesDetailGetVo> entityList2VoList(List<CropPlanTimesDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CropPlanTimesDetailGetVo }
     */
    CropPlanTimesDetailGetVo viewDto2Vo(ProductCropPlanTimesDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropPlanTimesDetailGetVo }>
     */
    List<CropPlanTimesDetailGetVo> viewDtoList2Vo(List<ProductCropPlanTimesDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProductCropPlanTimesDetailViewDto }>
     */
    PageInfo<ProductCropPlanTimesDetailViewDto> entityPage2ViewPage(PageInfo<CropPlanTimesDetail> source);
}
