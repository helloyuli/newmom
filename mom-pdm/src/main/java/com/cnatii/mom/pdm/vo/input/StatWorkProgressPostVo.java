package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "新增工作进度统计中间表VO")
public class StatWorkProgressPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "统计日期")
    @NotNull(message = "统计日期不能为空")
    private LocalDate statDate;

    @Schema(description = "统计类型（CUTTING-裁剪,MERCHANDISER-跟单,PATTERN_MAKER-版师,MARKER_MAKER-唛架师）")
    @NotBlank(message = "统计类型（CUTTING-裁剪,MERCHANDISER-跟单,PATTERN_MAKER-版师,MARKER_MAKER-唛架师）不能为空")
    private String statType;

    @Schema(description = "人员主键")
    @NotBlank(message = "人员主键不能为空")
    private String personId;

    @Schema(description = "人员名称")
    @NotBlank(message = "人员名称不能为空")
    private String personName;

    @Schema(description = "班组主键（裁剪用）")
    @NotBlank(message = "班组主键（裁剪用）不能为空")
    private String workTeamId;

    @Schema(description = "班组名称（裁剪用）")
    @NotBlank(message = "班组名称（裁剪用）不能为空")
    private String workTeamName;

    @Schema(description = "部门主键")
    @NotBlank(message = "部门主键不能为空")
    private String deptId;

    @Schema(description = "部门名称")
    @NotBlank(message = "部门名称不能为空")
    private String deptName;

    @Schema(description = "季度编码")
    @NotBlank(message = "季度编码不能为空")
    private String quarterCode;

    @Schema(description = "季度名称")
    @NotBlank(message = "季度名称不能为空")
    private String quarterName;

    @Schema(description = "阶段编码")
    @NotBlank(message = "阶段编码不能为空")
    private String stageCode;

    @Schema(description = "阶段名称")
    @NotBlank(message = "阶段名称不能为空")
    private String stageName;

    @Schema(description = "品牌主键")
    @NotBlank(message = "品牌主键不能为空")
    private String brandId;

    @Schema(description = "品牌名称")
    @NotBlank(message = "品牌名称不能为空")
    private String brandName;

    @Schema(description = "任务总数")
    @NotNull(message = "任务总数不能为空")
    private Integer totalTaskCount;

    @Schema(description = "待处理任务数")
    @NotNull(message = "待处理任务数不能为空")
    private Integer pendingTaskCount;

    @Schema(description = "进行中任务数")
    @NotNull(message = "进行中任务数不能为空")
    private Integer inProgressTaskCount;

    @Schema(description = "已完成任务数")
    @NotNull(message = "已完成任务数不能为空")
    private Integer completedTaskCount;

    @Schema(description = "今日完成数")
    @NotNull(message = "今日完成数不能为空")
    private Integer todayCompletedCount;

    @Schema(description = "本周完成数")
    @NotNull(message = "本周完成数不能为空")
    private Integer weekCompletedCount;

    @Schema(description = "本月完成数")
    @NotNull(message = "本月完成数不能为空")
    private Integer monthCompletedCount;

    @Schema(description = "逾期任务数")
    @NotNull(message = "逾期任务数不能为空")
    private Integer overdueTaskCount;

    @Schema(description = "预警任务数")
    @NotNull(message = "预警任务数不能为空")
    private Integer warningTaskCount;

    @Schema(description = "平均处理时长（小时）")
    @NotNull(message = "平均处理时长（小时）不能为空")
    private BigDecimal avgProcessHours;

    @Schema(description = "完成率（%）")
    @NotNull(message = "完成率（%）不能为空")
    private BigDecimal completionRate;

    @Schema(description = "按时完成率（%）")
    @NotNull(message = "按时完成率（%）不能为空")
    private BigDecimal onTimeRate;

}
