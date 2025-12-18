package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 季度数据分析中间表VO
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
@Schema(description = "季度数据分析中间表VO")
public class StatQuarterAnalysisGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "当前季度编码（如：25Q4）")
    private String currentQuarter;

    @Schema(description = "统计年份")
    private String year;

    @Schema(description = "季度数据列表")
    private List<QuarterlyData> quarterlyData;

    @Schema(description = "图表纵坐标最大值")
    private Integer maxValue;

    @Schema(description = "当前季度整体进度百分比")
    private BigDecimal overallProgress;

    @Schema(description = "数据更新时间")
    private LocalDateTime updateTime;

    /**
     * 季度数据
     */
    @Data
    @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Schema(description = "季度数据")
    public static class QuarterlyData implements Serializable {

        private static final long serialVersionUID = 1L;

        @Schema(description = "季度编码")
        private String quarter;

        @Schema(description = "是否为当前季度")
        private Boolean isCurrentQuarter;

        @Schema(description = "阶段数据列表")
        private List<StageData> stageData;
    }

    /**
     * 阶段数据
     */
    @Data
    @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Schema(description = "阶段数据")
    public static class StageData implements Serializable {

        private static final long serialVersionUID = 1L;

        @Schema(description = "阶段名称")
        private String stage;

        @Schema(description = "计划完成数")
        private Integer planCount;

        @Schema(description = "已完成数")
        private Integer completedCount;

        @Schema(description = "完成百分比")
        private BigDecimal progress;

        @Schema(description = "是否为当前主要阶段")
        private Boolean isCurrentStage;
    }
}
