package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @ClassName MergeVo
 * @Description
 * @Author fyname
 * @Date 2023-12-06 18:55
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "序号合并VO")
public class MergeVo {

    @Schema(description = "工作指令单主表主键")
    @NotBlank(message = "工作指令单主表主键不能为空")
    private String instructFormId;

    @Schema(description = "当前序号id")
    @NotNull(message = "当前序号id不能为空")
    private Integer currentTaskId;

    @Schema(description = "目标序号id")
    @NotNull(message = "目标序号id不能为空")
    private Integer targetTaskId;
}
