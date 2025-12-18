package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "排产计划明细表VO")
public class SchedulingPlanItemQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "排产计划明细主键")
    private String id;

    @Schema(description = "排产计划明细主键列表")
    private List<String> idList;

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

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
