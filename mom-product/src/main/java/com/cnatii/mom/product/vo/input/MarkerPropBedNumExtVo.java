package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName MarkerPropBedNumExtVo
 * @Description 工作指令单 马克配比
 * @Author fyname
 * @Date 2023-09-25 13:28
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新工作指令单表VO")
public class MarkerPropBedNumExtVo {

    @NotBlank(message = "款式主键不能为空")
    @Schema(description = "款式主键")
    private String styleId;

    @NotBlank(message = "货号不能为空")
    @Schema(description = "货号")
    private String articleNo;

    @NotBlank(message = "批次不能为空")
    @Schema(description = "批次")
    private Integer batchId;

}
