package com.cnatii.mom.wms.mapper;


import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.wms.vo.output.CropPlanTimesGetVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @Description
 * @Author fyname
 * @Date 2023-10-14 14:42
 * @Version 1.0
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductCropPlanTimesFabMapper {

    ProductCropPlanTimesFabMapper INSTANCE = Mappers.getMapper(ProductCropPlanTimesFabMapper.class);

    /**
     * 视图2设置vo
     *
     * @param source 来源
     * @return {@link CropPlanTimesGetVo }
     */
    CropPlanTimesGetVo view2getVO(ProductCropPlanTimesViewDto source);


}
