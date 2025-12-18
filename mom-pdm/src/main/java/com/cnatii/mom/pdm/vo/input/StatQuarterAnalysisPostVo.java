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
@Schema(description = "新增季度数据分析中间表VO")
public class StatQuarterAnalysisPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "统计日期")
    @NotNull(message = "统计日期不能为空")
    private LocalDate statDate;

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

    @Schema(description = "款式大类编码")
    @NotBlank(message = "款式大类编码不能为空")
    private String styleCategoryCode;

    @Schema(description = "款式大类名称")
    @NotBlank(message = "款式大类名称不能为空")
    private String styleCategoryName;

    @Schema(description = "针梭织编码")
    @NotBlank(message = "针梭织编码不能为空")
    private String knitWovenCode;

    @Schema(description = "针梭织名称")
    @NotBlank(message = "针梭织名称不能为空")
    private String knitWovenName;

    @Schema(description = "订单总数")
    @NotNull(message = "订单总数不能为空")
    private Integer totalCount;

    @Schema(description = "待裁剪数量")
    @NotNull(message = "待裁剪数量不能为空")
    private Integer cuttingPendingCount;

    @Schema(description = "裁剪中数量")
    @NotNull(message = "裁剪中数量不能为空")
    private Integer cuttingInProgressCount;

    @Schema(description = "裁剪完成数量")
    @NotNull(message = "裁剪完成数量不能为空")
    private Integer cuttingCompletedCount;

    @Schema(description = "待缝制数量")
    @NotNull(message = "待缝制数量不能为空")
    private Integer sewingPendingCount;

    @Schema(description = "缝制中数量")
    @NotNull(message = "缝制中数量不能为空")
    private Integer sewingInProgressCount;

    @Schema(description = "缝制完成数量")
    @NotNull(message = "缝制完成数量不能为空")
    private Integer sewingCompletedCount;

    @Schema(description = "待印绣花数量")
    @NotNull(message = "待印绣花数量不能为空")
    private Integer embroideryPendingCount;

    @Schema(description = "印绣花中数量")
    @NotNull(message = "印绣花中数量不能为空")
    private Integer embroideryInProgressCount;

    @Schema(description = "印绣花完成数量")
    @NotNull(message = "印绣花完成数量不能为空")
    private Integer embroideryCompletedCount;

    @Schema(description = "质检通过数量")
    @NotNull(message = "质检通过数量不能为空")
    private Integer qualityPassCount;

    @Schema(description = "质检不通过数量")
    @NotNull(message = "质检不通过数量不能为空")
    private Integer qualityFailCount;

    @Schema(description = "已出货数量")
    @NotNull(message = "已出货数量不能为空")
    private Integer shippedCount;

    @Schema(description = "预估产能")
    @NotNull(message = "预估产能不能为空")
    private BigDecimal estimatedCapacity;

    @Schema(description = "实际产能")
    @NotNull(message = "实际产能不能为空")
    private BigDecimal actualCapacity;

    @Schema(description = "产能利用率（%）")
    @NotNull(message = "产能利用率（%）不能为空")
    private BigDecimal capacityUtilizationRate;

    @Schema(description = "阶段进度率（%）")
    @NotNull(message = "阶段进度率（%）不能为空")
    private BigDecimal stageProgressRate;

}
