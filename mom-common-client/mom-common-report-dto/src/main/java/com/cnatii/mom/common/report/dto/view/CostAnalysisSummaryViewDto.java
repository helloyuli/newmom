package com.cnatii.mom.common.report.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 成本分析汇总表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CostAnalysisSummaryViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyName;

    /**
     * 大货SAH值
     */
    private BigDecimal largeProductionSah;

    /**
     * 零售价
     */
    private BigDecimal retailPrice;

    /**
     * fob价格
     */
    private BigDecimal fobPrice;

    /**
     * 每分钟含税成本贴合款
     */
    private BigDecimal costPerMinute;

    /**
     * 每分钟含税成本常规款
     */
    private BigDecimal costPerMinuteStandard;

    /**
     * 贴合款订单区间效率
     */
    private BigDecimal matchingModelOrderEfficiencyRange;

    /**
     * 常规款订单区间效率
     */
    private BigDecimal standardModelOrderEfficiencyRange;

    /**
     * 贴合GST
     */
    private BigDecimal fitGst;

    /**
     * 裁GST
     */
    private BigDecimal cutGst;

    /**
     * 车缝GST
     */
    private BigDecimal sewGst;

    /**
     * 包GST
     */
    private BigDecimal packGst;

    /**
     * 报价总工时
     */
    private BigDecimal quotedTotalHours;

    /**
     * 报价工费
     */
    private BigDecimal laborCostQuote;

    /**
     * 总加工占比
     */
    private BigDecimal totalProcessingFeeRate;

    /**
     * 生产人均台产
     */
    private BigDecimal perCapitaProduction;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 订单数量
     */
    private Integer orderNum;

    /**
     * 款式图片集合
     */
    private List<String> imgUrlList;

    /**
     * 备注
     * */
    private String memo;
}
