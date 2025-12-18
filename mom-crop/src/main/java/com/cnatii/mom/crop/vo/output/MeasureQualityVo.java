package com.cnatii.mom.crop.vo.output;

import com.cnatii.mom.common.core.validate.Split;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName MeasureQuaityVo
 * @Description
 * @Author fyname
 * @Date 2023-12-12 16:11
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布详情VO")
public class MeasureQualityVo {

    @Schema(description = "顺序序号")
    @NotNull(message = "顺序序号不能为空")
    private Integer serialNumber;


    @Schema(description = "计划件数")
    private Integer qualityPlan;


    @Schema(description = "可绑定件数")
    private Integer qualityWait;


    @Schema(description = "绑定件数")
    private Integer qualityBind;

}
