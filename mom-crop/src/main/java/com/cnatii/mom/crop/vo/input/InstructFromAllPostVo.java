package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 裁剪指令任务表VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪指令任务表VO")
public class InstructFromAllPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "裁剪计划主键")
    @NotBlank(message = "裁剪计划主键不能为空")
    private String productCropPlanId;

    @Schema(description = "裁剪指令单号")
    @NotBlank(message = "裁剪指令单号不能为空")
    private String cropInstructFormCode;

    @Schema(description = "裁剪任务单号")
    @NotBlank(message = "裁剪任务单号不能为空")
    private String cropTaskCode;

//    @Schema(description = "裁剪计划裁次表主键")
//    @NotBlank(message = "裁剪计划裁次表主键不能为空")
//    private String cropPlanTimesId;

    @Schema(description = "款式货号")
    @NotBlank(message = "款式货号不能为空")
    private String articleNo;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "任务编码(应用码数)")
    @NotBlank(message = "任务编码(应用码数)不能为空")
    private String taskNum;

    @Schema(description = "任务数量")
    @NotBlank(message = "任务数量不能为空")
    private String jobNum;

    @Schema(description = "裁剪状态 0 待裁剪，1 已裁剪")
    @NotNull(message = "裁剪状态 0 待裁剪，1 已裁剪不能为空")
    private Byte cropStatus;

    @Schema(description = "领料状态 0 待领料，1 已领料")
    @NotNull(message = "领料状态 0 待领料，1 已领料不能为空")
    private Byte pickingStatus;

    @Schema(description = "拉布状态 0 待分配， 1 待拉布, 2 已拉布")
    @NotNull(message = "拉布状态 0 待分配， 1 待拉布, 2 已拉布不能为空")
    private Byte spreaderStatus;

    @Schema(description = "部门id(车间)")
    @NotBlank(message = "部门id(车间)不能为空")
    private String workshopId;

    @Schema(description = "部门名称(车间)")
    @NotBlank(message = "部门名称(车间)不能为空")
    private String workshopName;

    @Schema(description = "拉布机编码")
    @NotBlank(message = "拉布机编码不能为空")
    private String spreaderId;

    @Schema(description = "拉布机名称")
    @NotBlank(message = "拉布机名称不能为空")
    private String spreaderName;

    @Schema(description = "拉布计划开始时间")
    @NotNull(message = "拉布计划开始时间不能为空")
    private LocalDateTime spreaderStartTime;

    @Schema(description = "拉布计划结束时间")
    @NotNull(message = "拉布计划结束时间不能为空")
    private LocalDateTime spreaderEndTime;

    @Schema(description = "裁剪计划开始时间")
    @NotNull(message = "裁剪计划开始时间不能为空")
    private LocalDateTime cropStartTime;

    @Schema(description = "裁剪计划结束时间")
    @NotNull(message = "裁剪计划结束时间不能为空")
    private LocalDateTime cropEndTime;

    @Schema(description = "拉布实际开始时间")
    @NotNull(message = "拉布实际开始时间不能为空")
    private LocalDateTime spreaderRealityStartTime;

    @Schema(description = "拉布实际结束时间")
    @NotNull(message = "拉布实际结束时间不能为空")
    private LocalDateTime spreaderRealityEndTime;

    @Schema(description = "裁剪实际开始时间")
    @NotNull(message = "裁剪实际开始时间不能为空")
    private LocalDateTime cropRealityStartTime;

    @Schema(description = "裁剪实际结束时间")
    @NotNull(message = "裁剪实际结束时间不能为空")
    private LocalDateTime cropRealityEndTime;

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

    @Schema(description = "裁次")
    private Integer cropTimes;

}
