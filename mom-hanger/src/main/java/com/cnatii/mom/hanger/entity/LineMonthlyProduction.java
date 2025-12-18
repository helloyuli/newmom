package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.math.BigDecimal;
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
 * 吊挂产线月计划产值表
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class LineMonthlyProduction extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 产线id
     */
    private String lineId;


    /**
     * 月产值(万元)
     */
    private BigDecimal monthlyProduction;


    /**
     * 年份
     */
    private Integer yearName;


    /**
     * 月份
     */
    private Integer monthName;


    /**
     * 部门班组id
     */
    private String deptId;

    /**
     * 计划产量
     */
    private BigDecimal plannedProduction;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

}
