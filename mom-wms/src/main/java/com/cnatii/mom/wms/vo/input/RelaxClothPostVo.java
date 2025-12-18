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
 * WMS松布管理VO
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增WMS松布管理VO")
public class RelaxClothPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "出库单ID")
    private String outReceiptId;

    @Schema(description = "领料单明细主键")
    private String fabricPickingDetailId;

    @Schema(description = "松布单号")
    @NotBlank(message = "松布单号不能为空")
    private String relaxClothCode;

    @Schema(description = "关联裁剪计划单号")
    @NotBlank(message = "关联裁剪计划单号不能为空")
    private String cropCode;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "品名")
    @NotBlank(message = "品名不能为空")
    private String styleClassifyName;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "物料编号")
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;

    @Schema(description = "物料名称")
    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "单位")
    @NotBlank(message = "单位不能为空")
    private String unit;

    @Schema(description = "松布天数")
    @NotNull(message = "松布天数不能为空")
    private Integer relaxClothDays;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remarks;

    @Schema(description = "松布状态(0:未松布 1:已松布 2:未完成)")
    private Integer relaxClothResultStatus;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "应用码数")
    private BigDecimal appNumber;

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

    @Schema(description = "领料日期")
    private LocalDate pickingTime;

    @Schema(description = "松布日期")
    private LocalDateTime relaxClothTime;

    @Schema(description = "松布未完成原因")
    private String reason;

}
