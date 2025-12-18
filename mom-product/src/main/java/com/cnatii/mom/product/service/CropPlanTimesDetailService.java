package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.modify.ProductCropPlanTimesDetailModifyDto;

import java.util.List;

/**
 * <p>
 * 裁剪计划裁次详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
public interface CropPlanTimesDetailService {


    /**
     * 更新顺序号
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean update(ProductCropPlanTimesDetailModifyDto modifyDto);


    /**
     * 批量更新顺序号
     *
     * @param modifyDtoList 修改dto列表
     * @return {@link Boolean}
     */
    Boolean batchUpdateSortNumber(List<ProductCropPlanTimesDetailModifyDto> modifyDtoList);
}
