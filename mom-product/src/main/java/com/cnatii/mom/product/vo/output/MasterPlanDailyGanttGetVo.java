package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 主计划-日计划VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "主计划-日计划VO")
public class MasterPlanDailyGanttGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主计划表主键id")
    private String id;

    @Schema(description = "班组主键")
    private String deptId;

    @Schema(description = "班组名称")
    private String deptName;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "总订单数")
    private Integer totalQuantity;

    @Schema(description = "实际总产出")
    private Integer actualOutput;

    @Schema(description = "合同交期")
    private LocalDate deliveryTime;

    
    @Schema(description = "计划上线日期")
    private LocalDate planLaunchDate;

    @Schema(description = "计划下线日期")
    private LocalDate planOfflineDate;


    @Schema(description = "进度百分比（实际产出/总订单数）")
    private double progress;
}
