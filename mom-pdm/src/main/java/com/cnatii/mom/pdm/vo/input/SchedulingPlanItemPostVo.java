package com.cnatii.mom.pdm.vo.input;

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
 * 排产计划明细表VO
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增排产计划明细表VO")
public class SchedulingPlanItemPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "排产计划主键")
    @NotBlank(message = "排产计划主键不能为空")
    private String schedulingPlanId;

    @Schema(description = "打样任务主键")
    @NotBlank(message = "打样任务主键不能为空")
    private String samplingTaskId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "班组主键")
    @NotBlank(message = "班组主键不能为空")
    private String workTeamId;

    @Schema(description = "sku数")
    @NotNull(message = "sku数不能为空")
    private Integer skuNum;

    @Schema(description = "件数")
    @NotNull(message = "件数不能为空")
    private Integer number;

    @Schema(description = "计划目标产量")
    @NotNull(message = "计划目标产量不能为空")
    private BigDecimal planTargetNum;

    @Schema(description = "计划天数")
    @NotNull(message = "计划天数不能为空")
    private Integer planDays;

    @Schema(description = "计划上线日期")
    @NotNull(message = "计划上线日期不能为空")
    private LocalDate planLaunchDate;

    @Schema(description = "计划下线日期")
    @NotNull(message = "计划下线日期不能为空")
    private LocalDate planOfflineDate;

    @Schema(description = "实际上线日期")
    @NotNull(message = "实际上线日期不能为空")
    private LocalDate realityLaunchDate;

    @Schema(description = "实际下线日期")
    @NotNull(message = "实际下线日期不能为空")
    private LocalDate realityOfflineDate;

    @Schema(description = "上线班组名称")
    private String launchWorkTeamName;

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
