package com.cnatii.mom.common.pdm.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 样衣产量报表表DTO
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SampleProductionReportViewDto implements Serializable {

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
     * 品名
     */
    private String styleClassifyName;

    /**
     * 品牌
     */
    private String brandName;

    /**
     * 季度
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段
     */
    private String stageDictionaryDetailName;

    /**
     * 品检报工数
     */
    private Integer inspectionWorkHoursReport;

    /**
     * 报工月份
     */
    private String reportMonth;

    /**
     * 车缝单价
     */
    private BigDecimal sewingUnitPrice;

    /**
     * 样品倍数
     */
    private Integer sampleMultiple;

    /**
     * 样品单价
     */
    private BigDecimal sampleUnitPrice;

    /**
     * 总工价
     */
    private BigDecimal totalCost;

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

}
