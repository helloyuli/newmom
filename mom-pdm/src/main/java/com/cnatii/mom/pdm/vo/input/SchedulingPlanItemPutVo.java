package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
@Schema(description = "更新排产计划明细表VO")
public class SchedulingPlanItemPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "排产计划明细主键")
    @NotBlank(message = "排产计划明细主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "排产计划主键")
    private String schedulingPlanId;

    @Schema(description = "打样任务主键")
    private String samplingTaskId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "sku数")
    private Integer skuNum;

    @Schema(description = "件数")
    private Integer number;

    @Schema(description = "计划目标产量")
    private BigDecimal planTargetNum;

    @Schema(description = "计划天数")
    private Integer planDays;

    @Schema(description = "计划上线日期")
    private LocalDate planLaunchDate;

    @Schema(description = "计划下线日期")
    private LocalDate planOfflineDate;

    @Schema(description = "实际上线日期")
    private LocalDate realityLaunchDate;

    @Schema(description = "实际下线日期")
    private LocalDate realityOfflineDate;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
