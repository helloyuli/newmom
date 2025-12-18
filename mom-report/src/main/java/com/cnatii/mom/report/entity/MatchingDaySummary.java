package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 配套日产量报表
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MatchingDaySummary extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 配套日产量报表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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


}
