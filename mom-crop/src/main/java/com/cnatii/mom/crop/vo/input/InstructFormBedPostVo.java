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
 * 裁剪任务床次唛架VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪任务床次唛架VO")
public class InstructFormBedPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式code")
    @NotBlank(message = "款式code不能为空")
    private String modelCode;

    @Schema(description = "裁剪指令单id")
    @NotBlank(message = "裁剪指令单id不能为空")
    private String productInstructCropId;

    @Schema(description = "裁剪指令单号")
    @NotBlank(message = "裁剪指令单号不能为空")
    private String productInstructCropCode;

    @Schema(description = "唛架主表id")
    @NotBlank(message = "唛架主表id不能为空")
    private String productMarkerPropId;

    @Schema(description = "唛架床次表id")
    @NotBlank(message = "唛架床次表id不能为空")
    private String productMarkerPropBedId;

    @Schema(description = "裁剪任务单主表id")
    @NotBlank(message = "裁剪任务单主表id不能为空")
    private String cropInstructFormMarkerPropId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "部位代码")
    @NotBlank(message = "部位代码不能为空")
    private String partCode;

    @Schema(description = "部件代码备注")
    @NotBlank(message = "部件代码备注不能为空")
    private String partCodeMemo;

    @Schema(description = "唛架床次")
    @NotNull(message = "唛架床次不能为空")
    private Integer markerBedNum;

    @Schema(description = "实际层数")
    @NotNull(message = "实际层数不能为空")
    private Integer spreaderTorey;

    @Schema(description = "计划层数")
    @NotNull(message = "计划层数不能为空")
    private Integer plannedStorey;

    @Schema(description = "顺序号启用状态(0:否|1:是)")
    @NotNull(message = "顺序号启用状态(0:否|1:是)不能为空")
    private Boolean nextIdStartStatus;

    @Schema(description = "尺码合并状态(0:否|1:是)")
    @NotNull(message = "尺码合并状态(0:否|1:是)不能为空")
    private Boolean measuresMergeStatus;

    @Schema(description = "手工维护,最大顺序号")
    @NotNull(message = "手工维护,最大顺序号不能为空")
    private Integer maxNextId;

    @Schema(description = "床次拉布实际开始时间")
    @NotNull(message = "床次拉布实际开始时间不能为空")
    private LocalDateTime detailSpreaderRealityStartTime;

    @Schema(description = "床次拉布实际结束时间")
    @NotNull(message = "床次拉布实际结束时间不能为空")
    private LocalDateTime detailSpreaderRealityEndTime;

    @Schema(description = "床次裁剪实际开始时间")
    @NotNull(message = "床次裁剪实际开始时间不能为空")
    private LocalDateTime detailCropRealityStartTime;

    @Schema(description = "床次明细裁剪实际结束时间")
    @NotNull(message = "床次明细裁剪实际结束时间不能为空")
    private LocalDateTime detailCropRealityEndTime;

}
