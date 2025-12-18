package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
@Schema(description = "双周计划日期关联表推送副本VO")
public class BiweeklyPlanDateSnapshotGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "双周计划明细主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "双周计划主键")
    private String productBiweeklyPlanId;

    @Schema(description = "日期计划总件数")
    private Integer datePlantNumber;

    @Schema(description = "日期计划总件数")
    private Integer targetNumber;

    @Schema(description = "计划时间")
    private LocalDate plantTime;

    @Schema(description = "星期 1,2..,7")
    private Integer week;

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

    @Schema(description = "部门id")
    private String deptId;


}
