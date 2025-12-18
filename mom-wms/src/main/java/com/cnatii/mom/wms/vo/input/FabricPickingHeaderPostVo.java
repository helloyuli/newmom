package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 面料领料单主表VO
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增面料领料单主表VO")
public class FabricPickingHeaderPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户id")
    @NotBlank(message = "租户id不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "物料编号")
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;

    @Schema(description = "物料名称")
    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "状态 1正在发货，0未发货，2已发货")
    @NotNull(message = "状态 1正在发货，0未发货，2已发货不能为空")
    private Integer status;

    @Schema(description = "单位")
    @NotBlank(message = "单位不能为空")
    private String inventoryUnit;

    @Schema(description = "应用码")
    @NotNull(message = "应用码不能为空")
    private BigDecimal appNumber;

    @Schema(description = "领料日期")
    @NotNull(message = "领料日期不能为空")
    private LocalDate pickingTime;

    @Schema(description = "出库类型: 1面料领料单")
    @NotNull(message = "出库类型: 1面料领料单不能为空")
    private Boolean outType;

    @Schema(description = "领料车间")
    @NotBlank(message = "领料车间不能为空")
    private String workshop;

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
