package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>

 * * 裁剪任务单 VO (0.3优化 裁剪指令单功能改成裁剪任务单)
 *  *
 *  ********废弃: 裁剪指令单VO ****************
 * @author fyname
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪任务单VO")
public class CropInstructFormPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪任务单主键")
    private String id;

    @Schema(description = "裁剪任务单主键")
    private String instructFormId;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;


    @Schema(description = "裁剪任务单号")
    private String cropTaskCode;

    @Schema(description = "尺码/顺序号(5xl:1-50)")
    private String sizeOrderNum;

    @Schema(description = "色组")
    private String colourDetails;
    /**
     * bom物料颜色
     */
    @Schema(description = "bom物料颜色")
    private String itemColour;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "色组")
    private String colourDetailName;

    @Schema(description = "货号")
    private String articleNo;

    /**
     * 裁次
     * **********废弃：裁次 ： 0.3优化废弃字段裁剪任务没有裁次*******
     */
//    @Schema(description = "裁次")
//    private Integer cropTimes;

    @Schema(description = "任务编码")
    private String taskNum;

    @Schema(description = "应用码数")
    private BigDecimal usedNumber;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "面料编码")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;


    @Schema(description = "裁剪状态 0 待裁剪，1 已裁剪")
    private Integer cropStatus;


    @Schema(description = "领料状态 0 待领料，1 已领料")
    private Integer pickingStatus;


    @Schema(description = "拉布状态 0 待分配， 1 待拉布, 2 已拉布")
    private Integer spreaderStatus;


    @Schema(description = "车间编码")
    private String workshopId;

    @Schema(description = "车间")
    private String workshopName;

    @Schema(description = "拉布机编码")
    private String spreaderId;

    @Schema(description = "拉布机名称")
    private String spreaderName;

    @Schema(description = "拉布计划开始,结束时间")
    private List<String> spreaderTimeList;

    @Schema(description = "裁剪计划开始,结束时间")
    private List<String> cropTimeList;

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

    @Schema(description = "裁剪指令单主键")
    private String cropInstructFormAllId;

    @Schema(description = "裁剪计划主键")
    private String productCropPlanId;

    @Schema(description = "尺码以及尺码配比")
    private String sizeMarker;

    @Schema(description = "是否分配班组(1是0否)")
    private Boolean isClassMete;

    @Schema(description = "流水id ---> 按照款式递增")
    private Integer flowingId;

//    /**
//     * 0 未分包， 1分包
//     */
//    @Schema(description = "0 未分包， 1分包")
//    private Integer subpackage;

    @Schema(description = "分包时间")
    private LocalDateTime subpackageTime;

    @Schema(description = "总件数")
    private Integer sumQuality;

    @Schema(description = "国家")
    private String country;



    @Schema(description = "分配层数")
    private Integer allocatedStorey;

    @Schema(description = "剩余层数")
    private Integer residueStorey;

    @Schema(description = "隔纸数据")
    private String separationPaper;

    @Schema(description = "裁剪类型(0常规裁|1补裁)")
    private Boolean cropType;
}
