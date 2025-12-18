package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 工作进度统计中间表VO
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新工作进度统计中间表VO")
public class StatWorkProgressPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "统计日期")
    private LocalDate statDate;

    @Schema(description = "统计类型（CUTTING-裁剪,MERCHANDISER-跟单,PATTERN_MAKER-版师,MARKER_MAKER-唛架师）")
    private String statType;

    @Schema(description = "人员主键")
    private String personId;

    @Schema(description = "人员名称")
    private String personName;

    @Schema(description = "班组主键（裁剪用）")
    private String workTeamId;

    @Schema(description = "班组名称（裁剪用）")
    private String workTeamName;

    @Schema(description = "部门主键")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "季度编码")
    private String quarterCode;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "阶段编码")
    private String stageCode;

    @Schema(description = "阶段名称")
    private String stageName;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "任务总数")
    private Integer totalTaskCount;

    @Schema(description = "待处理任务数")
    private Integer pendingTaskCount;

    @Schema(description = "进行中任务数")
    private Integer inProgressTaskCount;

    @Schema(description = "已完成任务数")
    private Integer completedTaskCount;

    @Schema(description = "今日完成数")
    private Integer todayCompletedCount;

    @Schema(description = "本周完成数")
    private Integer weekCompletedCount;

    @Schema(description = "本月完成数")
    private Integer monthCompletedCount;

    @Schema(description = "逾期任务数")
    private Integer overdueTaskCount;

    @Schema(description = "预警任务数")
    private Integer warningTaskCount;

    @Schema(description = "平均处理时长（小时）")
    private BigDecimal avgProcessHours;

    @Schema(description = "完成率（%）")
    private BigDecimal completionRate;

    @Schema(description = "按时完成率（%）")
    private BigDecimal onTimeRate;

}
