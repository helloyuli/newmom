package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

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
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 款式打样任务缝制分配
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskAllocation extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式编号
     */
    private String modelCode;


    /**
     * 打样任务id
     */
    private String sampleingTaskId;


    /**
     * 班组主键
     */
    private String workTeamId;


    /**
     * 班组名称
     */
    private String workTeamName;


    /**
     * 人均日产量
     */
    private BigDecimal dailyProduction;


    /**
     * 分配数量
     */
    private Integer allocationQuantity;


    /**
     * 计划日产量
     */
    private BigDecimal planDailyProduction;


    /**
     * 计划天数
     */
    private Integer planDays;

    /**
     * (同安用)缝制分配人员主键
     */
    private String personId;

    /**
     * (同安用)缝制分配人员名称
     */
    private String personName;


    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;


    /**
     * 流程编码
     */
    private String processCode;
    /**
     * 流程名称
     */
    private String processName;

    /**
     * 缝制阶段标识(0-待排产，1-待生产，2-生产中，3-已完成)
     */
    private String sewingStageFlag;
}
