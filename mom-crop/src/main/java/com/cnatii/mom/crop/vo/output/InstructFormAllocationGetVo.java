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
public class InstructFormAllocationGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪任务单分配表主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    private String cropInstructFormAllId;
    @Schema(description = "裁剪指令单号")
    private String cropInstructFormAllCode;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


    @Schema(description = "总层数")
    private Integer sumStorey;

    @Schema(description = "每个拉布任务所关联的卷包数据")
    List<InstructSpreaderDetailClothGetVo> toolTipTableList;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "图片")
    private String image;

    @Schema(description = "色组")
    private String colourDetails;

    @Schema(description = "面料编码")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "物料颜色")
    private String itemColour;

    @Schema(description = "没层件数")
    private Integer storeyQuality;

    @Schema(description = "是否显示 0不显示， 1显示")
    private Integer btnsStatus;

    @Schema(description = "分配班组")
    private String classMete;

    @Schema(description = "本次计划层数")
    private Integer currentStorey;

    @Schema(description = "布种(显示)")
    private String showPartCode;

    /**
     * 注:前端需要用这个展示编辑分配
     * 拉布计划开始,结束时间"
     */
    @Schema(description = "拉布计划开始,结束时间")
    private List<String> spreaderTimeList;

    /**
     * 注:前端需要用这个展示编辑分配
     * 裁剪计划开始,结束时间"
     */
    @Schema(description = "裁剪计划开始,结束时间")
    private List<String> cropTimeList;

    @Schema(description = "工作指令单国家")
    private String  country;

    @Schema(description = "唛架批次名称-对应的是订单批次名称")
    private String batchName;

    @Schema(description = "已分配层数")
    private Integer alreadyAllocatedStorey;

    @Schema(description = "裁剪任务单号")
    private String cropTaskCode;

    @Schema(description = "尺码/顺序号(5xl:1-50)")
    private String sizeOrderNum;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "任务编码")
    private String taskNum;

    @Schema(description = "尺码以及尺码配比")
    private String sizeMarker;

    @Schema(description = "应用码数")
    private BigDecimal usedNumber;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "布种代码备注")
    private String partCodeMemo;


    @Schema(description = "裁剪名称")
    private String cropStatusName;
    @Schema(description = "领料名称")
    private String pickingStatusName;
    @Schema(description = "拉布名称")
    private String spreaderStatusName;
    @Schema(description = "打印名称")
    private String ticketPrintStatusName;


    @Schema(description = "唛架配比拼接(唛架数)")
    private String sizeMarkerJoint;

    @Schema(description = "割纸信息")
    private String separationPaper;

    /**
     * 为打印菲票前端定义颜色
     */
    private Integer rowColorType;


    @Schema(description = "剩余层数")
    private Integer residueStorey;

    @Schema(description = "合并主分配id")
    private String mergeHostAllocationId;

    @Schema(description = "裁剪类型(0常规裁|1补裁)")
    private Boolean cropType;

    @Schema(description = "裁剪类型名称")
    private String cropTypeName;
}
