package com.cnatii.mom.common.report.dto.view;

import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 配套日产量报表DTO
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MatchingDaySummaryViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 配套日产量报表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 款式编号
     */
    private String modelCode;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 部门id
     */
    private String deptId;

    /**
     * 日期
     */
    private LocalDate dayDate;

    /**
     * 车缝WIP
     */
    private Integer sewingWip;

    /**
     * 配套WIP
     */
    private Integer supportingWip;

    /**
     * 裁剪WIP
     */
    private Integer cuttingWip;

    /**
     * 车缝WIP天数
     */
    private BigDecimal sewingWipDays;

    /**
     * 配送数
     */
    private Integer deliveryQuantity;

    /**
     * 总配套数
     */
    private Integer totalDeliveryQuantity;

    /**
     * 车缝完成数
     */
    private Integer sewingCompleted;

    /**
     * 总车缝完成数
     */
    private Integer totalSewingCompleted;

    /**
     * 裁剪完成数
     */
    private Integer cropCompleted;

    /**
     * 日目标量
     */
    private Integer solarScalar;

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
     * 明细
     */
    private ObjectNode detail;

    /**
     * 颜色
     */
    private String sewingWipDays_color;

}
