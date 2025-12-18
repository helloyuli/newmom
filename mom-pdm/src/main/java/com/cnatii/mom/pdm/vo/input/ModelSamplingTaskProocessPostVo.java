package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 款式打样任务流程配置表VO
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
@Schema(description = "新增款式打样任务流程配置表VO")
public class ModelSamplingTaskProocessPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式编号")
    @NotBlank(message = "款式编号不能为空")
    private String modelCode;

    @Schema(description = "打样任务主键")
    @NotBlank(message = "打样任务主键不能为空")
    private String sampleingTaskId;

    @Schema(description = "流程名称")
    @NotBlank(message = "流程名称不能为空")
    private String processName;

    @Schema(description = "是否启用(0-否,1-是)")
    @NotNull(message = "是否启用(0-否,1-是)不能为空")
    private Boolean openFlag;

    @Schema(description = "排序号")
    @NotNull(message = "排序号不能为空")
    private Integer sortNum;

    @Schema(description = "默认责任人主键")
    @NotBlank(message = "默认责任人主键不能为空")
    private String defaultResponsibilityPersonId;

    @Schema(description = "默认责任人名称")
    @NotBlank(message = "默认责任人名称不能为空")
    private String defaultResponsibilityPersonName;

    @Schema(description = "计划开始时间")
    @NotNull(message = "计划开始时间不能为空")
    private Integer planBeginTime;

    @Schema(description = "计划结束时间")
    @NotNull(message = "计划结束时间不能为空")
    private Integer planFinishTime;

    @Schema(description = "计划开始提醒(0-关,1-开)")
    @NotNull(message = "计划开始提醒(0-关,1-开)不能为空")
    private Boolean planBeginReminderTimeFlag;

    @Schema(description = "提前预警天数")
    @NotNull(message = "提前预警天数不能为空")
    private Integer advanceWarningDays;

    @Schema(description = "实际开始时间")
    @NotNull(message = "实际开始时间不能为空")
    private LocalDateTime actualStartTime;

    @Schema(description = "实际结束时间")
    @NotNull(message = "实际结束时间不能为空")
    private LocalDateTime actualFinishTime;

    @Schema(description = "流程配置任务(0-待开始,1-进行中,2-完成)")
    @NotNull(message = "流程配置任务(0-待开始,1-进行中,2-完成)不能为空")
    private Byte modelTaskFlag;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String memo;

    @Schema(description = "附件")
    @NotBlank(message = "附件不能为空")
    private String uploadFile;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
