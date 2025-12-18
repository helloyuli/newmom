package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 裁剪计划颜色层级展示对象
 *
 * @author WangY
 * @date 2023/10/12
 */
@Data
public class ProductCropPlanColorStoreyGetVo {

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "颜色名称,举例(152321605-1 浮云灰)")
    private String colorName;

    @Schema(description = "布种层级列表")
    private List<ProductCropPlanPartCodeGetVo> partCodeList;
}
