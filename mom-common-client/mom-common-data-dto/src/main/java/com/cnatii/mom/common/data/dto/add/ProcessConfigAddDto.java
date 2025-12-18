package com.cnatii.mom.common.data.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * <p>
 * 流程配置表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProcessConfigAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;
    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 流程类型(1-打样流程)
     */
    private Byte processType;

    /**
     * 流程名称
     */
    private String processName;

    /**
     * 是否启用(0-否,1-是)
     */
    private Boolean openFlag;

    /**
     * 排序号
     */
    private Integer sortNum;

    /**
     * 默认责任人类型 1-跟单员  2-版师 3-指定人员 4-工艺师 5-唛架师
     */
    private Byte defaultResponsibilityType;

    /**
     * 默认责任人主键
     */
    private List<String> responsibilityPersonIdList;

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
     * 提醒方式 (1-站内信  2-钉钉 3-邮件)
     */
    private List<String> reminderMethodList;

    /**
     * 是否禁用(0-否,1-是)
     */
    private Boolean disableStatus;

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
     * 前置流程id
     */
    private String frontProcessId;

    /**
     * 前置流程id
     */
    private List<String> frontProcessIdList;

    /**
     * 前置流程name
     */
    private String frontProcessName;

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
    private Boolean delFlag;

    /**
     * 流程编码
     */
    private String processCode;

}
