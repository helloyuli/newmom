package com.cnatii.mom.crop.vo.input;

import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "更新裁剪任务床次唛架VO")
public class InstructFormBedPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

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

    /**
     * 顺序号设置类型 numberSettingType true =顺延历史顺序号  false=自定义顺序号
     */
    @Schema(description = "顺序号设置类型 false:自定义顺序号|true:顺延历史顺序号")
    private Integer numberSettingType;

    @Schema(description = "床次拉布实际开始时间")
    private LocalDateTime detailSpreaderRealityStartTime;

    @Schema(description = "床次拉布实际结束时间")
    private LocalDateTime detailSpreaderRealityEndTime;

    @Schema(description = "床次裁剪实际开始时间")
    private LocalDateTime detailCropRealityStartTime;

    @Schema(description = "床次明细裁剪实际结束时间")
    private LocalDateTime detailCropRealityEndTime;

    @Schema(description = "床次尺码明细数据")
    private JSONObject bedNumJSON;

    @Schema(description = "尺码合并最大层数")
    private Integer mergeMaxStorey;

    @Schema(description = "号连续(0:否|1:是)")
    private Boolean bianhaoContinuous;

}
