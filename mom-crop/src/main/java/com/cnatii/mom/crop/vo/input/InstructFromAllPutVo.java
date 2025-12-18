package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "更新裁剪指令任务表VO")
public class InstructFromAllPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪指令单主键")
    @NotBlank(message = "裁剪指令单主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "裁剪计划主键")
    private String productCropPlanId;

    @Schema(description = "裁剪指令单号")
    private String cropInstructFormCode;

    @Schema(description = "裁剪任务单号")
    private String cropTaskCode;
//
//    @Schema(description = "裁剪计划裁次表主键")
//    private String cropPlanTimesId;

    @Schema(description = "款式货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "任务编码(应用码数)")
    private String taskNum;

    @Schema(description = "任务数量")
    private String jobNum;

    @Schema(description = "裁剪状态 0 待裁剪，1 已裁剪")
    private Byte cropStatus;

    @Schema(description = "领料状态 0 待领料，1 已领料")
    private Byte pickingStatus;

    @Schema(description = "拉布状态 0 待分配， 1 待拉布, 2 已拉布")
    private Byte spreaderStatus;

    @Schema(description = "部门id(车间)")
    private String workshopId;

    @Schema(description = "部门名称(车间)")
    private String workshopName;

    @Schema(description = "拉布机编码")
    private String spreaderId;

    @Schema(description = "拉布机名称")
    private String spreaderName;

    @Schema(description = "拉布计划开始时间")
    private LocalDateTime spreaderStartTime;

    @Schema(description = "拉布计划结束时间")
    private LocalDateTime spreaderEndTime;

    @Schema(description = "裁剪计划开始时间")
    private LocalDateTime cropStartTime;

    @Schema(description = "裁剪计划结束时间")
    private LocalDateTime cropEndTime;

    @Schema(description = "拉布实际开始时间")
    private LocalDateTime spreaderRealityStartTime;

    @Schema(description = "拉布实际结束时间")
    private LocalDateTime spreaderRealityEndTime;

    @Schema(description = "裁剪实际开始时间")
    private LocalDateTime cropRealityStartTime;

    @Schema(description = "裁剪实际结束时间")
    private LocalDateTime cropRealityEndTime;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "裁次")
    private Integer cropTimes;
}
