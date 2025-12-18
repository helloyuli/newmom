package com.cnatii.mom.product.vo.input;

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
 * 配套报工审核表VO
 * </p>
 *
 * @author hcy
 * @since 2025-05-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增配套报工审核表VO")
public class ReportRecordCropWorkshopAuditPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "双周计划明细关联主键")
    @NotBlank(message = "双周计划明细关联主键不能为空")
    private String productBiweeklyPlanItemId;

    @Schema(description = "工作指令单顺序号主键")
    private String instructFormCropSortId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式code")
    @NotBlank(message = "款式code不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色(货号颜色)")
    @NotBlank(message = "颜色(货号颜色)不能为空")
    private String colour;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer serialNumber;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "审核总件数")
    @NotNull(message = "审核总件数不能为空")
    private Integer number;

    @Schema(description = "工段代码")
    @NotBlank(message = "工段代码不能为空")
    private String workshopCode;

    @Schema(description = "工段名称")
    @NotBlank(message = "工段名称不能为空")
    private String workshopName;

    @Schema(description = "审核状态(0-否  1-是)")
    @NotNull(message = "审核状态(0-否  1-是)不能为空")
    private Boolean auditStatus;

    @Schema(description = "审核日期")
    private LocalDate auditDate;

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
