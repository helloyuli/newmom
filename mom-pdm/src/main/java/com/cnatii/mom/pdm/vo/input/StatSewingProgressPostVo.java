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
@Schema(description = "新增缝制进度中间表VO")
public class StatSewingProgressPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "统计日期")
    @NotNull(message = "统计日期不能为空")
    private LocalDate statDate;

    @Schema(description = "班组主键")
    @NotBlank(message = "班组主键不能为空")
    private String workTeamId;

    @Schema(description = "班组编号")
    @NotBlank(message = "班组编号不能为空")
    private String workTeamCode;

    @Schema(description = "班组名称")
    @NotBlank(message = "班组名称不能为空")
    private String workTeamName;

    @Schema(description = "班组类型")
    @NotBlank(message = "班组类型不能为空")
    private String teamType;

    @Schema(description = "班组类型名称")
    @NotBlank(message = "班组类型名称不能为空")
    private String teamTypeName;

    @Schema(description = "车工主键（明细级别）")
    @NotBlank(message = "车工主键（明细级别）不能为空")
    private String personId;

    @Schema(description = "车工名称")
    @NotBlank(message = "车工名称不能为空")
    private String personName;

    @Schema(description = "工号")
    @NotBlank(message = "工号不能为空")
    private String personWorkNo;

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

    @Schema(description = "分配数量")
    @NotNull(message = "分配数量不能为空")
    private Integer allocatedCount;

    @Schema(description = "完成数量")
    @NotNull(message = "完成数量不能为空")
    private Integer completedCount;

    @Schema(description = "待生产数量")
    @NotNull(message = "待生产数量不能为空")
    private Integer pendingCount;

    @Schema(description = "生产中数量")
    @NotNull(message = "生产中数量不能为空")
    private Integer inProgressCount;

    @Schema(description = "今日报工数量")
    @NotNull(message = "今日报工数量不能为空")
    private Integer todayReportCount;

    @Schema(description = "本周报工数量")
    @NotNull(message = "本周报工数量不能为空")
    private Integer weekReportCount;

    @Schema(description = "本月报工数量")
    @NotNull(message = "本月报工数量不能为空")
    private Integer monthReportCount;

    @Schema(description = "审核通过数量")
    @NotNull(message = "审核通过数量不能为空")
    private Integer auditPassCount;

    @Schema(description = "待审核数量")
    @NotNull(message = "待审核数量不能为空")
    private Integer auditPendingCount;

    @Schema(description = "审核不通过数量")
    @NotNull(message = "审核不通过数量不能为空")
    private Integer auditRejectCount;

    @Schema(description = "人均日产量")
    @NotNull(message = "人均日产量不能为空")
    private BigDecimal dailyProduction;

    @Schema(description = "完成率（%）")
    @NotNull(message = "完成率（%）不能为空")
    private BigDecimal completionRate;

    @Schema(description = "生产效率（%）")
    @NotNull(message = "生产效率（%）不能为空")
    private BigDecimal productionEfficiency;

}
