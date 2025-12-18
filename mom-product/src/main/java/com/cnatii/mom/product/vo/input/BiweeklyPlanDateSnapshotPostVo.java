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
 * 双周计划日期关联表推送副本VO
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增双周计划日期关联表推送副本VO")
public class BiweeklyPlanDateSnapshotPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "双周计划主键")
    @NotBlank(message = "双周计划主键不能为空")
    private String productBiweeklyPlanId;

    @Schema(description = "日期计划总件数")
    @NotNull(message = "日期计划总件数不能为空")
    private Integer datePlantNumber;

    @Schema(description = "日期计划总件数")
    @NotNull(message = "日期计划总件数不能为空")
    private Integer targetNumber;

    @Schema(description = "计划时间")
    @NotNull(message = "计划时间不能为空")
    private LocalDate plantTime;

    @Schema(description = "星期 1,2..,7")
    @NotNull(message = "星期 1,2..,7不能为空")
    private Integer week;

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

    @Schema(description = "部门id")
    @NotBlank(message = "部门id不能为空")
    private String deptId;

}
