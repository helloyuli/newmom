package com.cnatii.mom.crop.vo.input;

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
 * 裁剪任务单分配表VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪任务单分配表VO")
public class InstructFormAllocationPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户id")
    @NotBlank(message = "租户id不能为空")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    @NotBlank(message = "裁剪指令单主键不能为空")
    private String cropInstructFormAllId;

    @Schema(description = "裁剪任务单主键")
    @NotBlank(message = "裁剪任务单主键不能为空")
    private String instructFormId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式号")
    @NotBlank(message = "款式号不能为空")
    private String modelCode;

    @Schema(description = "裁剪计划主键")
    @NotBlank(message = "裁剪计划主键不能为空")
    private String productCropPlanId;

    @Schema(description = "流水id")
    @NotNull(message = "流水id不能为空")
    private Integer flowingId;

    @Schema(description = "裁剪计划裁次表主键")
    @NotBlank(message = "裁剪计划裁次表主键不能为空")
    private String cropPlanTimesId;

    @Schema(description = "拉布状态 1 待拉布, 2 已拉布  3-部分拉布")
    @NotNull(message = "拉布状态 1 待拉布, 2 已拉布  3-部分拉布不能为空")
    private Byte spreaderStatus;

    @Schema(description = "裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪")
    @NotNull(message = "裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪不能为空")
    private Byte cropStatus;

    @Schema(description = "菲票打印状态(1-未打印 2-部分打印 3-全部打印)")
    @NotNull(message = "菲票打印状态(1-未打印 2-部分打印 3-全部打印)不能为空")
    private Integer ticketPrintStatus;

    @Schema(description = "部门编码")
    @NotBlank(message = "部门编码不能为空")
    private String workshopId;

    @Schema(description = "部门名称")
    @NotBlank(message = "部门名称不能为空")
    private String workshopName;

    @Schema(description = "拉布机编码")
    @NotBlank(message = "拉布机编码不能为空")
    private String spreaderId;

    @Schema(description = "拉布机名称")
    @NotBlank(message = "拉布机名称不能为空")
    private String spreaderName;

    @Schema(description = "分配层数")
    @NotNull(message = "分配层数不能为空")
    private Integer allocatedStorey;

    @Schema(description = "计划层数")
    @NotNull(message = "计划层数不能为空")
    private Integer plannedStorey;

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

    @Schema(description = "是否分包: 0 未分包, 1已分包")
    @NotNull(message = "是否分包: 0 未分包, 1已分包不能为空")
    private Boolean subpackage;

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

    @Schema(description = "隔纸数据")
    private String separationPaper;

    @Schema(description = "裁剪类型(0常规裁|1补裁)")
    private Boolean cropType;

}
