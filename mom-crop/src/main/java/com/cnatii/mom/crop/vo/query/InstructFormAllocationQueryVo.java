package com.cnatii.mom.crop.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "裁剪任务单分配表VO")
public class InstructFormAllocationQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "裁剪任务单分配表主键")
    private String id;

    @Schema(description = "裁剪任务单分配表主键列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    private String cropInstructFormAllId;

    @Schema(description = "裁剪任务单主键")
    private String instructFormId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式号")
    private String modelCode;

    @Schema(description = "裁剪计划主键")
    private String productCropPlanId;

    @Schema(description = "流水id")
    private Integer flowingId;

    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "拉布状态 1 待拉布, 2 已拉布  3-部分拉布")
    private Byte spreaderStatus;

    @Schema(description = "裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪")
    private Byte cropStatus;

    @Schema(description = "菲票打印状态(1-未打印 2-部分打印 3-全部打印)")
    private Integer ticketPrintStatus;

    @Schema(description = "部门编码")
    private String workshopId;

    @Schema(description = "部门名称")
    private String workshopName;

    @Schema(description = "拉布机编码")
    private String spreaderId;

    @Schema(description = "拉布机名称")
    private String spreaderName;

    @Schema(description = "分配层数")
    private Integer allocatedStorey;

    @Schema(description = "计划层数")
    private Integer plannedStorey;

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

    @Schema(description = "是否分包: 0 未分包, 1已分包")
    private Boolean subpackage;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "隔纸数据")
    private String separationPaper;

    @Schema(description = "裁剪类型(0常规裁|1补裁)")
    private Boolean cropType;
}
