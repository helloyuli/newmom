package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工作进度统计VO（重构版）
 * </p>
 *
 * @author hucj
 * @since 2025-12-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工作进度统计VO")
public class StatWorkProgressGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "角色类型：CUTTING_TEAM,MERCHANDISER,PATTERN_MASTER,MARKER_MASTER")
    private String roleType;

    @Schema(description = "进度数据列表")
    private List<ProgressItem> progressList;

    @Schema(description = "总待完成数")
    private Integer totalPending;

    @Schema(description = "总临期数")
    private Integer totalUrgent;

    @Schema(description = "总日完成数")
    private Integer totalDailyCompleted;

    @Schema(description = "总月累计数")
    private Integer totalMonthlyCompleted;

    @Schema(description = "数据更新时间")
    private LocalDateTime updateTime;

    /**
     * <p>
     * 进度数据项（内部类）
     * </p>
     */
    @Data
    @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Schema(description = "进度数据项")
    public static class ProgressItem implements Serializable {

        private static final long serialVersionUID = 1L;

        @Schema(description = "班组主键（裁剪班组使用）")
        private String teamId;

        @Schema(description = "班组名称（裁剪班组使用）")
        private String teamName;

        @Schema(description = "人员主键（跟单员/版师/唛架师使用）")
        private String personId;

        @Schema(description = "人员名称（跟单员/版师/唛架师使用）")
        private String personName;

        @Schema(description = "待完成数量")
        private Integer pendingCount;

        @Schema(description = "临期数量（3天内到期）")
        private Integer urgentCount;

        @Schema(description = "日完成数量")
        private Integer dailyCompleted;

        @Schema(description = "月累计完成数量")
        private Integer monthlyCompleted;

        @Schema(description = "数据更新时间")
        private LocalDateTime updateTime;
    }
}
