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
 * 产前计划-计划配置VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增产前计划-计划配置VO")
public class PrePlanConfPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "产前计划主键")
    @NotBlank(message = "产前计划主键不能为空")
    private String planId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "是否启用(0-否,1-是)")
    @NotNull(message = "是否启用(0-否,1-是)不能为空")
    private Boolean activeFlag;

    @Schema(description = "流程编码")
    @NotBlank(message = "流程编码不能为空")
    private String processCode;

    @Schema(description = "流程名称")
    @NotBlank(message = "流程名称不能为空")
    private String processName;

    @Schema(description = "责任人")
    @NotBlank(message = "责任人不能为空")
    private String responsiblePerson;

    @Schema(description = "责任人名称")
    @NotBlank(message = "责任人名称不能为空")
    private String responsiblePersonName;

    @Schema(description = "计划完成时间")
    @NotNull(message = "计划完成时间不能为空")
    private LocalDate planFinishDate;

    @Schema(description = "确认人")
    @NotBlank(message = "确认人不能为空")
    private String confirmPerson;

    @Schema(description = "确认人名称")
    @NotBlank(message = "确认人名称不能为空")
    private String confirmPersonName;

    @Schema(description = "实际完成时间")
    @NotNull(message = "实际完成时间不能为空")
    private LocalDate realFinishDate;

    @Schema(description = "状态(0-未完成,1-已完成)")
    @NotNull(message = "状态(0-未完成,1-已完成)不能为空")
    private Byte status;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String memo;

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
