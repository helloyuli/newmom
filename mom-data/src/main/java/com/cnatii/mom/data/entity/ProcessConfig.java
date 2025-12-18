package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalTime;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 流程配置表
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ProcessConfig extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 流程类型(1-打样流程)
     */
    private Byte processType;

    /**
     * 流程名称
     */
    private String processName;

    /**
     * 流程编码
     */
    private String processCode;


    /**
     * 是否启用(0-否,1-是)
     */
    private Boolean openFlag;

    /**
     * 排序号
     */
    private Integer sortNum;

    /**
     * 默认责任人类型 1-跟单员  2-版师 3-指定人员
     */
    private Byte defaultResponsibilityType;

    /**
     * 默认责任人主键
     */
    private String defaultResponsibilityPersonId;

    /**
     * 默认责任人名称
     */
    private String defaultResponsibilityPersonName;

    /**
     * 计划开始时间
     */
    private Integer planBeginTime;

    /**
     * 计划结束时间
     */
    private Integer planFinishTime;

    /**
     * 计划开始提醒(0-关,1-开)
     */
    private Boolean planBeginReminderTimeFlag;

    /**
     * 提前预警天数
     */
    private Integer advanceWarningDays;

    /**
     * 提醒方式
     */
    private String reminderMethod;

    /**
     * 是否禁用(0-否,1-是)
     */
    private Boolean disableStatus;



    /**
     * 前置流程id
     */
    private String frontProcessId;


    /**
     * 预警方式(1-普通预警  2-递增预警)
     */
    private Integer warningType;

    /**
     * 预警周期数量
     */
    private Integer cycle;

    /**
     * 预警周期类型(1-天 2-小时  3-周 4-月)
     */
    private Integer cycleType;

    /**
     * 提醒类型(1-订单 2-季度)
     */
    private Integer remindType;

    /**
     * 责任人岗位(字典数据编码)
     */
    private String agencyCode;

    /**
     * 预警具体时间(时分秒)
     */
    private LocalTime specificTime;

    /**
     * 计划开始时间类型(1-创建订单后 2-流程开发后  3-交期提前)
     */
    private Integer planBeginType;

    /**
     * 计划完成时间类型(1-创建订单后 2-流程开发后  3-交期提前)
     */
    private Integer planFinishType;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
