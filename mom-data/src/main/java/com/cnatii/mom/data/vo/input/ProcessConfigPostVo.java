package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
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
@Schema(description = "新增流程配置表VO")
public class ProcessConfigPostVo implements Serializable {

    private static final long serialVersionUID = 1L;



    @Schema(description = "流程类型(1-打样流程)")
//    @NotNull(message = "流程类型不能为空")
    private Byte processType;

    @Schema(description = "流程名称")
    @NotBlank(message = "流程名称不能为空")
    private String processName;

    @Schema(description = "流程编码")
    private String processCode;

    @Schema(description = "是否启用(0-否,1-是)")
    @NotNull(message = "是否启用(0-否,1-是)不能为空")
    private Boolean openFlag;

    @Schema(description = "排序号")
//    @NotNull(message = "排序号不能为空")
    private Integer sortNum;

    @Schema(description = "默认责任人类型 1-跟单员  2-版师 3-指定人员 4-工艺师 5-唛架师")
    @NotNull(message = "默认责任人类型不能为空")
    private Byte defaultResponsibilityType;

    @Schema(description = "默认责任人主键")
    private List<String> responsibilityPersonIdList;

    @Schema(description = "计划开始时间")
    private Integer planBeginTime;

    @Schema(description = "计划结束时间")
    private Integer planFinishTime;

    @Schema(description = "计划开始提醒(0-关,1-开)")
    private Boolean planBeginReminderTimeFlag;

    @Schema(description = "提前预警天数")
//    @NotNull(message = "提前预警天数不能为空")
    private Integer advanceWarningDays;

//    @Schema(description = "提醒方式 (1-站内信  2-钉钉 3-邮件)")
////    @NotBlank(message = "提醒方式不能为空")
//    private String reminderMethod;

    @Schema(description = "提醒方式 (1-站内信  2-钉钉 3-邮件)")
    private List<String> reminderMethodList;


    @Schema(description = "前置流程id")
    private List<String> frontProcessIdList;

    @Schema(description = "预警方式(1-普通预警  2-递增预警)")
    private Integer warningType;

    @Schema(description = "预警周期数量")
    private Integer cycle;

    @Schema(description = "预警周期类型(1-天 2-小时  3-周 4-月)")
    private Integer cycleType;

    @Schema(description = "提醒类型(1-订单 2-季度)")
    private Integer remindType;

    @Schema(description = "责任人岗位(字典数据编码)")
    private String agencyCode;

    @Schema(description = "预警具体时间(时分秒)")
    private LocalTime specificTime;

    @Schema(description = "计划开始时间类型(1-创建订单后 2-流程开发后  3-交期提前)")
    private Integer planBeginType;

    @Schema(description = "计划完成时间类型(1-创建订单后 2-流程开发后  3-交期提前)")
    private Integer planFinishType;

}
