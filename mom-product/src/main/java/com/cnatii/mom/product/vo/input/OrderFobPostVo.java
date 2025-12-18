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
public class OrderFobPostVo {

    @Schema(description = "季度")
    @NotBlank(message = "季度不能为空")
    private String quarter;

    @Schema(description = "品牌")
    @NotBlank(message = "品牌不能为空")
    private String brandId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "阶段")
    private String stage;

}
