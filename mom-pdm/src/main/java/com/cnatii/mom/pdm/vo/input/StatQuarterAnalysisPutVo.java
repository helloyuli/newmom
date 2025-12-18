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
@Schema(description = "更新季度数据分析中间表VO")
public class StatQuarterAnalysisPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "统计日期")
    private LocalDate statDate;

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

    @Schema(description = "款式大类编码")
    private String styleCategoryCode;

    @Schema(description = "款式大类名称")
    private String styleCategoryName;

    @Schema(description = "针梭织编码")
    private String knitWovenCode;

    @Schema(description = "针梭织名称")
    private String knitWovenName;

    @Schema(description = "订单总数")
    private Integer totalCount;

    @Schema(description = "待裁剪数量")
    private Integer cuttingPendingCount;

    @Schema(description = "裁剪中数量")
    private Integer cuttingInProgressCount;

    @Schema(description = "裁剪完成数量")
    private Integer cuttingCompletedCount;

    @Schema(description = "待缝制数量")
    private Integer sewingPendingCount;

    @Schema(description = "缝制中数量")
    private Integer sewingInProgressCount;

    @Schema(description = "缝制完成数量")
    private Integer sewingCompletedCount;

    @Schema(description = "待印绣花数量")
    private Integer embroideryPendingCount;

    @Schema(description = "印绣花中数量")
    private Integer embroideryInProgressCount;

    @Schema(description = "印绣花完成数量")
    private Integer embroideryCompletedCount;

    @Schema(description = "质检通过数量")
    private Integer qualityPassCount;

    @Schema(description = "质检不通过数量")
    private Integer qualityFailCount;

    @Schema(description = "已出货数量")
    private Integer shippedCount;

    @Schema(description = "预估产能")
    private BigDecimal estimatedCapacity;

    @Schema(description = "实际产能")
    private BigDecimal actualCapacity;

    @Schema(description = "产能利用率（%）")
    private BigDecimal capacityUtilizationRate;

    @Schema(description = "阶段进度率（%）")
    private BigDecimal stageProgressRate;

}
