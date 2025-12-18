package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 成本分析汇总表
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CostAnalysisSummary extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款号
     */
    private String modelCode;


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
     * 备注
     * */
    private String memo;
}
