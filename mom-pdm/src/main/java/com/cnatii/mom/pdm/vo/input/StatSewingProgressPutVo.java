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
 * 缝制进度中间表VO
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
@Schema(description = "更新缝制进度中间表VO")
public class StatSewingProgressPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "统计日期")
    private LocalDate statDate;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "班组编号")
    private String workTeamCode;

    @Schema(description = "班组名称")
    private String workTeamName;

    @Schema(description = "班组类型")
    private String teamType;

    @Schema(description = "班组类型名称")
    private String teamTypeName;

    @Schema(description = "车工主键（明细级别）")
    private String personId;

    @Schema(description = "车工名称")
    private String personName;

    @Schema(description = "工号")
    private String personWorkNo;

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

    @Schema(description = "分配数量")
    private Integer allocatedCount;

    @Schema(description = "完成数量")
    private Integer completedCount;

    @Schema(description = "待生产数量")
    private Integer pendingCount;

    @Schema(description = "生产中数量")
    private Integer inProgressCount;

    @Schema(description = "今日报工数量")
    private Integer todayReportCount;

    @Schema(description = "本周报工数量")
    private Integer weekReportCount;

    @Schema(description = "本月报工数量")
    private Integer monthReportCount;

    @Schema(description = "审核通过数量")
    private Integer auditPassCount;

    @Schema(description = "待审核数量")
    private Integer auditPendingCount;

    @Schema(description = "审核不通过数量")
    private Integer auditRejectCount;

    @Schema(description = "人均日产量")
    private BigDecimal dailyProduction;

    @Schema(description = "完成率（%）")
    private BigDecimal completionRate;

    @Schema(description = "生产效率（%）")
    private BigDecimal productionEfficiency;

}
