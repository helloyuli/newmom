package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
@Schema(description = "排产计划主表VO")
public class SchedulingPlanGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "排产计划主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "班组主键")
    private String workTeamId;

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

    @Schema(description = "sku总数")
    private Integer totalSkuNum;

    @Schema(description = "组长")
    private String leader;

    @Schema(description = "人数")
    private Integer personNum;

    @Schema(description = "计划款数")
    private Integer planModelNum;

    @Schema(description = "计划总数")
    private Integer planTotalNum;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "排产计划明细列表")
    private List<SchedulingPlanItemGetVo> schedulingPlanItemList;


}
