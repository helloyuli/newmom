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
import java.util.List;

/**
 * <p>
 * 排产计划主表VO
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
@Schema(description = "更新排产计划主表VO")
public class SchedulingPlanPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "排产计划主键")
    private String id;

    @Schema(description = "排产计划主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "班组主键")
    private List<String> workTeamIdList;

    @Schema(description = "班组code")
    private String workTeamCode;

    @Schema(description = "班组name")
    private String workTeamName;

    @Schema(description = "计划创建(更新)时间")
    private LocalDate plantRefreshTime;

    @Schema(description = "已排计划开始日期")
    private LocalDate plantStartTime;

    @Schema(description = "已排计划截止日期")
    private LocalDate plantEndTime;

    @Schema(description = "是否最新(0-否 1-是  默认0)")
    private Boolean lastStatus;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "计划上线日期查询范围")
    private List<LocalDate> planLaunchDateList;

}
