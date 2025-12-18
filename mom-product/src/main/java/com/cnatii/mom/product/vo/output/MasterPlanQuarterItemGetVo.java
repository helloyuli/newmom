package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 主计划-季度计划明细VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "主计划-季度计划明细VO")
public class MasterPlanQuarterItemGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主计划表主键id")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "生产订单号")
    private String productionNumber;

    @Schema(description = "季度计划ID")
    private String masterPlanQuarterId;

    @Schema(description = "班组主键")
    private String teamId;

    @Schema(description = "班组名称")
    private String teamName;

    @Schema(description = "班组分配数量")
    private Integer teamAllocationNum;

    @Schema(description = "计划上线日期")
    private LocalDate planLaunchDate;

    @Schema(description = "实际上线日期")
    private LocalDate actualLaunchDate;

    @Schema(description = "目标日产量")
    private Integer dailyTargetOutput;

    @Schema(description = "生产周期/天")
    private Integer productionCycle;

    @Schema(description = "计划（理论）下线日期")
    private LocalDate planOfflineDate;

    @Schema(description = "实际下线日期")
    private LocalDate actualOfflineDate;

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


}
