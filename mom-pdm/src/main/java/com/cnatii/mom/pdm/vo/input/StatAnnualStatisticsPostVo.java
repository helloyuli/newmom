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
 * 研发年度统计中间表VO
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
@Schema(description = "新增研发年度统计中间表VO")
public class StatAnnualStatisticsPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "统计日期（每日快照）")
    @NotNull(message = "统计日期（每日快照）不能为空")
    private LocalDate statDate;

    @Schema(description = "统计年份")
    @NotNull(message = "统计年份不能为空")
    private Integer statYear;

    @Schema(description = "品牌主键")
    @NotBlank(message = "品牌主键不能为空")
    private String brandId;

    @Schema(description = "品牌名称（冗余）")
    @NotBlank(message = "品牌名称（冗余）不能为空")
    private String brandName;

    @Schema(description = "季度编码")
    @NotBlank(message = "季度编码不能为空")
    private String quarterCode;

    @Schema(description = "季度名称（冗余）")
    @NotBlank(message = "季度名称（冗余）不能为空")
    private String quarterName;

    @Schema(description = "阶段编码")
    @NotBlank(message = "阶段编码不能为空")
    private String stageCode;

    @Schema(description = "阶段名称（冗余）")
    @NotBlank(message = "阶段名称（冗余）不能为空")
    private String stageName;

    @Schema(description = "开发订单总数")
    @NotNull(message = "开发订单总数不能为空")
    private Integer totalOrderCount;

    @Schema(description = "已完成订单数")
    @NotNull(message = "已完成订单数不能为空")
    private Integer completedOrderCount;

    @Schema(description = "进行中订单数")
    @NotNull(message = "进行中订单数不能为空")
    private Integer inProgressOrderCount;

    @Schema(description = "待开始订单数")
    @NotNull(message = "待开始订单数不能为空")
    private Integer pendingOrderCount;

    @Schema(description = "急单数量")
    @NotNull(message = "急单数量不能为空")
    private Integer urgentOrderCount;

    @Schema(description = "追单数量")
    @NotNull(message = "追单数量不能为空")
    private Integer chaseOrderCount;

    @Schema(description = "复版订单数")
    @NotNull(message = "复版订单数不能为空")
    private Integer repeatOrderCount;

    @Schema(description = "按时完成数")
    @NotNull(message = "按时完成数不能为空")
    private Integer onTimeCompletionCount;

    @Schema(description = "延期数量")
    @NotNull(message = "延期数量不能为空")
    private Integer delayedCount;

    @Schema(description = "按时完成率（%）")
    @NotNull(message = "按时完成率（%）不能为空")
    private BigDecimal onTimeRate;

    @Schema(description = "样衣总数")
    @NotNull(message = "样衣总数不能为空")
    private Integer totalSampleCount;

    @Schema(description = "已完成样衣数")
    @NotNull(message = "已完成样衣数不能为空")
    private Integer completedSampleCount;

    @Schema(description = "平均开发天数")
    @NotNull(message = "平均开发天数不能为空")
    private BigDecimal avgDevDays;

}
