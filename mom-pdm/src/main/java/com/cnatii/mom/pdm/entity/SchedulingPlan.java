package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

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
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 排产计划主表
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SchedulingPlan extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 排产计划主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 班组主键
     */
    private String workTeamId;


    /**
     * 班组code
     */
    private String workTeamCode;


    /**
     * 班组name
     */
    private String workTeamName;


    /**
     * 计划创建(更新)时间
     */
    private LocalDate plantRefreshTime;


    /**
     * 已排计划开始日期
     */
    private LocalDate plantStartTime;


    /**
     * 已排计划截止日期
     */
    private LocalDate plantEndTime;


    /**
     * 是否最新(0-否 1-是  默认0)
     */
    private Boolean lastStatus;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


}
