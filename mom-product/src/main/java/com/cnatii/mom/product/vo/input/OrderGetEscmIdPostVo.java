package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 订单获取escm id后vo
 *
 * @author WangY
 * @date 2025/06/29
 */
@Data
public class OrderGetEscmIdPostVo {

    @Schema(description = "季度")
    @NotBlank(message = "季度不能为空")
    private String quarter;

    @Schema(description = "阶段")
    @NotBlank(message = "阶段不能为空")
    private String stage;

    @Schema(description = "款号")
    private String modelCode;


}
