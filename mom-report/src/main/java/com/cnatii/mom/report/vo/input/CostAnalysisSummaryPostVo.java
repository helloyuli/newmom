package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 成本分析汇总表VO
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增成本分析汇总表VO")
public class CostAnalysisSummaryPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键id")
    @NotBlank(message = "款式主键id不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "大货SAH值")
    @NotNull(message = "大货SAH值不能为空")
    private BigDecimal largeProductionSah;

    @Schema(description = "零售价")
    @NotNull(message = "零售价不能为空")
    private BigDecimal retailPrice;

    @Schema(description = "fob价格")
    @NotNull(message = "fob价格不能为空")
    private BigDecimal fobPrice;

    @Schema(description = "每分钟含税成本贴合款")
    @NotNull(message = "每分钟含税成本贴合款不能为空")
    private BigDecimal costPerMinute;

    @Schema(description = "每分钟含税成本常规款")
    @NotNull(message = "每分钟含税成本常规款不能为空")
    private BigDecimal costPerMinuteStandard;

    @Schema(description = "贴合款订单区间效率")
    @NotNull(message = "贴合款订单区间效率不能为空")
    private BigDecimal matchingModelOrderEfficiencyRange;

    @Schema(description = "常规款订单区间效率")
    @NotNull(message = "常规款订单区间效率不能为空")
    private BigDecimal standardModelOrderEfficiencyRange;

    @Schema(description = "贴合GST")
    @NotNull(message = "贴合GST不能为空")
    private BigDecimal fitGst;

    @Schema(description = "裁GST")
    @NotNull(message = "裁GST不能为空")
    private BigDecimal cutGst;

    @Schema(description = "车缝GST")
    @NotNull(message = "车缝GST不能为空")
    private BigDecimal sewGst;

    @Schema(description = "包GST")
    @NotNull(message = "包GST不能为空")
    private BigDecimal packGst;

    @Schema(description = "报价总工时")
    @NotNull(message = "报价总工时不能为空")
    private BigDecimal quotedTotalHours;

    @Schema(description = "报价工费")
    @NotNull(message = "报价工费不能为空")
    private BigDecimal laborCostQuote;

    @Schema(description = "总加工占比")
    @NotNull(message = "总加工占比不能为空")
    private BigDecimal totalProcessingFeeRate;

    @Schema(description = "生产人均台产")
    @NotNull(message = "生产人均台产不能为空")
    private BigDecimal perCapitaProduction;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
