package com.cnatii.mom.common.pdm.dto.view;


import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * <p>
 * 款式打样任务流程配置表DTO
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
public class ModelSamplingTaskProocessViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 开发订单主键
     */
    private String developOrderGroupId;

    /**
     * 色域颜色
     */
    private String colorName;

    /**
     * 开发订单齐套状态
     */
    private Boolean developOrderKittingStatus;

    /**
     * 基础数据流程配置表Id
     */
    private String dataProcessConfigId;

    /**
     * 打样任务主键
     */
    private String sampleingTaskId;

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
     * 实际开始时间
     */
    private LocalDateTime actualStartTime;

    /**
     * 实际结束时间
     */
    private LocalDateTime actualFinishTime;

    /**
     * 流程配置任务(0-待开始,1-进行中,2-完成)
     */
    private Byte modelTaskFlag;

    /**
     * 备注
     */
    private String memo;

    /**
     * 附件
     */
    private String uploadFile;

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

    /**
     * 计划开始时间
     */
    private LocalDate planBeginDateTime;

    /**
     * 计划结束时间
     */
    private LocalDate planFinishDateTime;

    /**
     * 确认人name
     */
    private String confirmUserId;

    /**
     * 确认名称
     */
    private String confirmUserName;

    /**
     * 流程编码
     */
    private String processCode;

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

    private String assistantPersonName;

    /**
     * 完成数量
     */
    private Integer completeQuantity;


    /**
     * 完成班组Id
     */
    private String completeTeamId;

    /**
     * 完成班组
     */
    private String completeTeamName;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenCode;

    /**
     * 基础数据业务板块-主键
     */
    private String businessPieceId;

    /**
     * 阶段-字典表详情-name
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailCode;
}
