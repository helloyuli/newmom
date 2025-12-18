package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 订单同步到请求对象
 *
 * @author WangY
 * @date 2025/06/21
 */
@Data
public class OrderSyncTaPostVo {

    @Schema(description = "季度")
    @NotBlank(message = "季度不能为空")
    private String quarter;

    @Schema(description = "阶段")
    @NotBlank(message = "阶段不能为空")
    private String stage;

    @Schema(description = "品牌")
    @NotBlank(message = "品牌不能为空")
    private String brandId;

    @Schema(description = "订单批次")
    @NotBlank(message = "订单批次不能为空")
    private String orderBatch;


    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "来源列表")
    private String source;


    /**
     * 系列
     */
    private String seriesName;
}
