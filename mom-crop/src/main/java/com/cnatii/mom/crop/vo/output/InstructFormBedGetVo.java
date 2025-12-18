package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "裁剪任务床次唛架VO")
public class InstructFormBedGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "裁剪指令单id")
    private String productInstructCropId;

    @Schema(description = "裁剪指令单号")
    private String productInstructCropCode;

    @Schema(description = "唛架主表id")
    private String productMarkerPropId;

    @Schema(description = "唛架床次表id")
    private String productMarkerPropBedId;

    @Schema(description = "裁剪任务单主表id")
    private String cropInstructFormMarkerPropId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "部件代码备注")
    private String partCodeMemo;

    @Schema(description = "唛架床次")
    private Integer markerBedNum;

    @Schema(description = "实际层数")
    private Integer spreaderTorey;

    @Schema(description = "计划层数")
    private Integer plannedStorey;

    @Schema(description = "顺序号启用状态(0:否|1:是)")
    private Boolean nextIdStartStatus;

    @Schema(description = "尺码合并状态(0:否|1:是)")
    private Boolean measuresMergeStatus;

    @Schema(description = "手工维护,最大顺序号")
    private Integer maxNextId;

    @Schema(description = "床次拉布实际开始时间")
    private LocalDateTime detailSpreaderRealityStartTime;

    @Schema(description = "床次拉布实际结束时间")
    private LocalDateTime detailSpreaderRealityEndTime;

    @Schema(description = "床次裁剪实际开始时间")
    private LocalDateTime detailCropRealityStartTime;

    @Schema(description = "床次明细裁剪实际结束时间")
    private LocalDateTime detailCropRealityEndTime;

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

    @Schema(description = "尺码合并最大层数")
    private Integer mergeMaxStorey;


    @Schema(description = "号连续(0:否|1:是)")
    private Boolean bianhaoContinuous;
}
