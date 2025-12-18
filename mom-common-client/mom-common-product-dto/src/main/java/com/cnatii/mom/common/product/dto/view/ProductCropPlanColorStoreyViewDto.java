package com.cnatii.mom.common.product.dto.view;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 裁剪计划颜色层级展示对象
 *
 * @author WangY
 * @date 2023/10/11
 */
@Data
public class ProductCropPlanColorStoreyViewDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 颜色名称,举例(152321605-1 浮云灰)
     */
    private String colorName;


    /**
     * 布种层级列表
     */
    private List<ProductCropPlanPartCodeViewDto> partCodeList;
}
