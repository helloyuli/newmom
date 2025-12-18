package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProductCropPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanPartCodeViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import com.cnatii.mom.product.entity.CropPlan;
import com.cnatii.mom.product.vo.input.CropPlanPostVo;
import com.cnatii.mom.product.vo.input.CropPlanPutVo;
import com.cnatii.mom.product.vo.output.CropPlanGetVo;
import com.cnatii.mom.product.vo.query.CropPlanQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪计划主表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CropPlanMapper {

    CropPlanMapper INSTANCE = Mappers.getMapper(CropPlanMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProductCropPlanAddDto }
     */
    ProductCropPlanAddDto postVo2Dto(CropPlanPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CropPlan }
     */
    CropPlan addDto2Entity(ProductCropPlanAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CropPlan }>
     */
    List<CropPlan> addDtoList2Entity(List<ProductCropPlanAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProductCropPlanModifyDto }
     */
    ProductCropPlanModifyDto putVo2Dto(CropPlanPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CropPlan }
     */
    CropPlan modifyDto2Entity(ProductCropPlanModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProductCropPlanQueryDto }
     */
    ProductCropPlanQueryDto queryVo2Dto(CropPlanQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ProductCropPlanViewDto }
     */
    ProductCropPlanViewDto entity2ViewDto(CropPlan source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductCropPlanViewDto }>
     */
    List<ProductCropPlanViewDto> entityList2ViewDtoList(List<CropPlan> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CropPlanGetVo }
     */
    CropPlanGetVo entity2Vo(CropPlan source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropPlanGetVo }>
     */
    List<CropPlanGetVo> entityList2VoList(List<CropPlan> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CropPlanGetVo }
     */
    CropPlanGetVo viewDto2Vo(ProductCropPlanViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropPlanGetVo }>
     */
    List<CropPlanGetVo> viewDtoList2Vo(List<ProductCropPlanViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProductCropPlanViewDto }>
     */
    PageInfo<ProductCropPlanViewDto> entityPage2ViewPage(PageInfo<CropPlan> source);

    /**
     * 零件视图2零件视图
     *
     * @param source 来源
     * @return {@link ProductCropPlanPartCodeViewDto }
     */
    ProductCropPlanPartCodeViewDto partView2PartView(ProductCropPlanPartCodeViewDto source);

    /**
     * 实体转换addDto
     *
     * @param source  来源
     * @return {@link ProductCropPlanAddDto }
     */
    ProductCropPlanAddDto entity2AddDto(CropPlan source);
}
