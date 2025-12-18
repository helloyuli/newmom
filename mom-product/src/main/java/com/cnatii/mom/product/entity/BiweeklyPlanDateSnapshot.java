package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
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
 * 双周计划日期关联表推送副本
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class BiweeklyPlanDateSnapshot extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 双周计划明细主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 双周计划主键
     */
    private String productBiweeklyPlanId;


    /**
     * 日期计划总件数
     */
    private Integer datePlantNumber;


    /**
     * 日期计划总件数
     */
    private Integer targetNumber;


    /**
     * 计划时间
     */
    private LocalDate plantTime;


    /**
     * 星期 1,2..,7
     */
    private Integer week;


    /**
     * 部门id
     */
    private String deptId;


}
