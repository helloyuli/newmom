package com.cnatii.mom.crop.mapper;


import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.crop.vo.output.CropPlanTimesDetailGetVo;
import com.cnatii.mom.crop.vo.output.CropPlanTimesGetVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 产品作物计划时间映射器
 *
 * @author WangY
 * @date 2024/07/03
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductCropPlanTimesMapper {

    ProductCropPlanTimesMapper INSTANCE = Mappers.getMapper(ProductCropPlanTimesMapper.class);

    /**
     * viewDto转换get
     *
     * @param source 来源
     * @return {@link CropPlanTimesGetVo }
     */
    CropPlanTimesGetVo view2get(ProductCropPlanTimesViewDto source);

    /**
     * 明细viewDto列表转换get
     *
     * @param sourece 微笑
     * @return {@link List }<{@link CropPlanTimesDetailGetVo }>
     */
    List<CropPlanTimesDetailGetVo> viewDeatail2get(List<ProductCropPlanTimesDetailViewDto> sourece);

}
