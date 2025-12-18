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
 * 缝制进度VO（重构版 - 按班组分组）
 * </p>
 *
 * @author hucj
 * @since 2025-12-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "缝制进度VO")
public class StatSewingProgressGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "班组数据列表")
    private List<TeamData> teamList;

    @Schema(description = "总日完成数")
    private Integer totalDailyCompleted;

    /**
     * <p>
     * 班组数据（内部类）
     * </p>
     */
    @Data
    @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Schema(description = "班组数据")
    public static class TeamData implements Serializable {

        private static final long serialVersionUID = 1L;

        @Schema(description = "班组主键")
        private String teamId;

        @Schema(description = "班组名称")
        private String teamName;

        @Schema(description = "车工数据列表")
        private List<WorkerData> workers;

        @Schema(description = "班组日完成数")
        private Integer totalDailyCompleted;
    }

    /**
     * <p>
     * 车工数据（内部类）
     * </p>
     */
    @Data
    @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Schema(description = "车工数据")
    public static class WorkerData implements Serializable {

        private static final long serialVersionUID = 1L;


        @Schema(description = "班组主键")
        private String teamId;

        @Schema(description = "班组名称")
        private String teamName;

        @Schema(description = "车工主键")
        private String personId;

        @Schema(description = "车工名称")
        private String personName;

        @Schema(description = "当日完成样衣数")
        private Integer dailyCompleted;

        @Schema(description = "数据更新时间")
        private LocalDateTime updateTime;
    }
}
