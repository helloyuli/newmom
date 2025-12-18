package com.cnatii.mom.common.report.dto.query;

import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 成本分析汇总表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CostAnalysisSummaryQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式主键id
     */
    private String modelId;

    /**
     * 款式主键列表
     * */
    private List<String> modelIdList;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款号列表
     * */
    private List<String> modelCodeList;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 季度
     * */
    private String quarterDictionaryDetailCode;

    /**
     * 品牌主键
     * */
    private String brandId;
}
