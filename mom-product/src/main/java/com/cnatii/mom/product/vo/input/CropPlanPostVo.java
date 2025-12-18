package com.cnatii.mom.product.vo.input;


import java.io.Serializable;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 裁剪计划主表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪计划主表VO")
public class CropPlanPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "裁剪单号")
    @NotBlank(message = "裁剪单号不能为空")
    private String cropCode;

    @Schema(description = "工作指令单主键")
    @NotBlank(message = "工作指令单主键不能为空")
    private String instructFormId;

    @Schema(description = "工作指令单号")
    @NotBlank(message = "工作指令单号不能为空")
    private String instructFormCode;

    @Schema(description = "通用损耗")
    @NotNull(message = "通用损耗不能为空")
    private BigDecimal generalLoss;

    @Schema(description = "状态(0-待处理,1-待下发,2-已下发,3-已撤回)")
    @NotNull(message = "状态(0-待处理,1-待下发,2-已下发,3-已撤回)不能为空")
    private Integer status;

    @Schema(description = "裁剪类型(0常规裁|1补裁)")
    private Boolean cropType;

    @Schema(description = "补裁状态(0部分补裁|1全部补裁)")
    private Boolean restockStatus;

    @Schema(description = "原计划主键")
    private String originPlanId;

    @Schema(description = "下发数量")
    private Integer distributeQuality;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
