package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "更新成本分析汇总表VO")
public class CostAnalysisSummaryPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键id")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "大货SAH值")
    private BigDecimal largeProductionSah;

    @Schema(description = "零售价")
    private BigDecimal retailPrice;

    @Schema(description = "fob价格")
    private BigDecimal fobPrice;

    @Schema(description = "每分钟含税成本贴合款")
    private BigDecimal costPerMinute;

    @Schema(description = "每分钟含税成本常规款")
    private BigDecimal costPerMinuteStandard;

    @Schema(description = "贴合款订单区间效率")
    private BigDecimal matchingModelOrderEfficiencyRange;

    @Schema(description = "常规款订单区间效率")
    private BigDecimal standardModelOrderEfficiencyRange;

    @Schema(description = "贴合GST")
    private BigDecimal fitGst;

    @Schema(description = "裁GST")
    private BigDecimal cutGst;

    @Schema(description = "车缝GST")
    private BigDecimal sewGst;

    @Schema(description = "包GST")
    private BigDecimal packGst;

    @Schema(description = "报价总工时")
    private BigDecimal quotedTotalHours;

    @Schema(description = "报价工费")
    private BigDecimal laborCostQuote;

    @Schema(description = "总加工占比")
    private BigDecimal totalProcessingFeeRate;

    @Schema(description = "生产人均台产")
    private BigDecimal perCapitaProduction;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
