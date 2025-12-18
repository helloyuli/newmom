package com.cnatii.mom.crop.vo.output;

import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪任务单 VO (0.3优化 裁剪指令单功能改成裁剪任务单)
 * <p>
 ********废弃: 裁剪指令单VO ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪任务单VO")
public class CropInstructFormGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪任务单主键")
    private String id;

    @Schema(description = "裁剪任务单主键")
    private String instructFormId;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪任务单号")
    private String cropTaskCode;

    @Schema(description = "尺码/顺序号(5xl:1-50)")
    private String sizeOrderNum;

    @Schema(description = "色组")
    private String colourDetails;


    @Schema(description = "款式主键")
    private String modelId;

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

//    @Schema(description = "色组")
//    private String colourDetailName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "图片")
    private String image;

    /**
     * 裁次 展示来源于裁剪指令单的裁次
     */
    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "任务编码")
    private String taskNum;

    @Schema(description = "应用码数")
    private BigDecimal usedNumber;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "布种代码备注")
    private String partCodeMemo;

    @Schema(description = "布种(显示)")
    private String showPartCode;

    @Schema(description = "面料编码")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "裁剪状态 0 待裁剪，1 已裁剪")
    private Integer cropStatus;


    private String cropStatusName;

    @Schema(description = "领料状态 0 待领料，1 已领料")
    private Integer pickingStatus;

    private String pickingStatusName;


    @Schema(description = "拉布状态 0 待分配， 1 待拉布, 2 已拉布")
    private Integer spreaderStatus;

    private String spreaderStatusName;


    @Schema(description = "菲票打印状态(1-未打印 2-部分打印 3-全部打印)")
    private Integer ticketPrintStatus;
    private String ticketPrintStatusName;

    /**
     * 为打印菲票前端定义颜色
     */
    private Integer rowColorType;

    @Schema(description = "是否显示 0不显示， 1显示")
    private Integer btnsStatus;

    @Schema(description = "车间编码")
    private String workshopId;

    @Schema(description = "车间")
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



    @Schema(description = "裁剪指令单主键")
    private String cropInstructFormAllId;

    @Schema(description = "裁剪计划主键")
    private String productCropPlanId;

    @Schema(description = "尺码以及尺码配比")
    private String sizeMarker;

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

    @Schema(description = "是否分配班组(1是0否)")
    private Boolean isClassMete;
    /**
     * 分配班组
     */
    private String classMete;

    @Schema(description = "流水id ---> 按照款式递增")
    private Integer flowingId;

    /**
     * 唛架配比拼接(唛架数)
     */
    @Schema(description = "唛架配比拼接(唛架数)")
    private String sizeMarkerJoint;

    /**
     * 0 未分包， 1分包
     */
    @Schema(description = "0 未分包， 1分包")
    private Integer subpackage;

    @Schema(description = "分包")
    private String subpackageName;

    @Schema(description = "分包时间")
    private LocalDateTime subpackageTime;

    @Schema(description = "总件数")
    private Integer sumQuality;
    @Schema(description = "总层数")
    private Integer sumStorey;
    /**
     * 每层件数
     */
    private Integer storeyQuality;

    @Schema(description = "割纸信息")
    private String separationPaper;


    /**
     * 本次计划层数
     */
    @Schema(description = "本次计划层数")
    private Integer currentStorey;


    @Schema(description = "工作指令单国家")
    private String  country;


    /**
     * 物料颜色
     */
    @Schema(description = "物料颜色")
    private String itemColour;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 每个拉布任务所关联的卷包数据
     */
    transient List<InstructSpreaderDetailClothGetVo> toolTipTableList;

    /**
     * 唛架批次名称-对应的是订单批次名称
     */
    private String batchName;

    /**
     * 已分配层数
     */
    @Schema(description = "已分配层数")
    private Integer alreadyAllocatedStorey;

    @Schema(description = "剩余层数")
    private Integer residueStorey;

    @Schema(description = "拉布机操作工")
    private String spreaderPerson;

    @Schema(description = "裁剪类型(0常规裁|1补裁)")
    private Boolean cropType;

    @Schema(description = "裁剪类型名称")
    private String cropTypeName;

}
