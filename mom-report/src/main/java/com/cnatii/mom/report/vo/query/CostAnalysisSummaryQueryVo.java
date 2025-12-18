package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 成本分析汇总表VO
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "成本分析汇总表VO")
public class CostAnalysisSummaryQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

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

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "季度")
    private String quarterDictionaryDetailCode;

    @Schema(description = "品牌主键")
    private String brandId;
}
