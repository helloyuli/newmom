package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * <p>
 * 流程配置表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "流程配置表VO")
public class ProcessConfigGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "流程类型(1-打样流程)")
    private Byte processType;

    @Schema(description = "流程类型名称")
    private String processTypeName;

    @Schema(description = "流程名称")
    private String processName;

    @Schema(description = "是否启用(0-否,1-是)")
    private Boolean openFlag;

    @Schema(description = "排序号")
    private Integer sortNum;

    @Schema(description = "默认责任人类型")
    private Byte defaultResponsibilityType;

    @Schema(description = "默认责任人主键")
    private String defaultResponsibilityPersonId;

    @Schema(description = "默认责任人名称")
    private String defaultResponsibilityPersonName;

    @Schema(description = "默认责任人主键")
    private List<String> responsibilityPersonIdList;
    @Schema(description = "默认责任人名称")
    private List<String> responsibilityPersonNameList;

    @Schema(description = "计划开始时间")
    private Integer planBeginTime;
    private String planBeginTimeName;

    @Schema(description = "计划结束时间")
    private Integer planFinishTime;
    private String planFinishTimeName;

    @Schema(description = "计划开始提醒(0-关,1-开)")
    private Boolean planBeginReminderTimeFlag;

    @Schema(description = "提前预警天数")
    private Integer advanceWarningDays;
    @Schema(description = "提前预警天数name")
    private String advanceWarningDaysName;

    @Schema(description = "提醒方式")
    private String reminderMethod;

    @Schema(description = "提醒方式 (1-站内信  2-钉钉 3-邮件)")
    private List<String> reminderMethodList;
    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "1-只有编辑  2-有编辑和删除")
    private Integer btnsStatus;

    @Schema(description = "前置流程id")
    private String frontProcessId;

    @Schema(description = "前置流程id")
    private List<String> frontProcessIdList;

    @Schema(description = "前置流程name")
    private String frontProcessName;

    @Schema(description = "预警方式(1-普通预警  2-递增预警)")
    private Integer warningType;
    @Schema(description = "预警方式name")
    private String warningTypeName;

    @Schema(description = "预警周期数量")
    private Integer cycle;

    @Schema(description = "预警周期类型(1-天 2-小时  3-周 4-月)")
    private Integer cycleType;
    private String cycleTypeName;

    @Schema(description = "提醒类型(1-订单 2-季度)")
    private Integer remindType;
    @Schema(description = "提醒类型")
    private String remindTypeName;

    @Schema(description = "责任人岗位(字典数据编码)")
    private String agencyCode;

    @Schema(description = "责任人岗位(字典数据编码)")
    private String agencyCodeName;

    @Schema(description = "预警具体时间(时分秒)")
    private LocalTime specificTime;

    @Schema(description = "计划开始时间类型(1-创建订单后 2-流程开发后  3-交期提前)")
    private Integer planBeginType;

    @Schema(description = "计划完成时间类型(1-创建订单后 2-流程开发后  3-交期提前)")
    private Integer planFinishType;

    @Schema(description = "流程编码")
    private String processCode;
}
