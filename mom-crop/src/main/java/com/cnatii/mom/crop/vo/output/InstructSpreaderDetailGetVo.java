package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
 * 拉布记录详情VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布记录详情VO")
public class InstructSpreaderDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "包次部位主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;


    @Schema(description = "裁剪单主键")
    private String instructFormId;

    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "指令单号(床次)")
    private Integer instructFormBedNum;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "货号")
    private String articleNo;
    @Schema(description = "货号列表")
    private List<String> articleNoList;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "面料编码")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "物料bom颜色")
    private String itemColor;

    /**
     * 色组
     */
    @Schema(description = "色组")
    private String colourDetails;

    private transient PrintSpanVO color_cellConfig;

    @Schema(description = "尺码配比")
    private String colorMeasures;

    private transient PrintSpanVO colorMeasures_cellConfig;

    @Schema(description = "马克配比")
    private Integer markerProp;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "计划件数")
    private Integer plannedQuantity;

    private transient PrintSpanVO plannedQuantity_cellConfig;

    @Schema(description = "接图张数")
    private Integer imageNum;

    private transient PrintSpanVO imageNum_cellConfig;

    @Schema(description = "马克长(损耗)")
    private BigDecimal markerPropLength;

    /**
     *  实际长度
     */
    @Schema(description = "实际长度码数")
    private BigDecimal actualYardLengthMarker;

    private transient PrintSpanVO markerPropLength_cellConfig;

    @Schema(description = "计划层数")
    private Integer plannedStorey;

    /**
     * 分配层数
     */
    @Schema(description = "分配层数")
    private Integer allocationStorey;

    /**
     * 分配件数
     */
    @Schema(description = "分配件数")
    private Integer allocationQuantity;

    /**
     * 分配用码量
     */
    @Schema(description = "分配用码量")
    private BigDecimal allocationUsedMarker;

    private transient PrintSpanVO plannedStorey_cellConfig;

    @Schema(description = "剩余层数")
    private Integer residueStorey;
    private transient PrintSpanVO residueStorey_cellConfig;

    @Schema(description = "单层用码量")
    private BigDecimal storeyUserMarker;

    @Schema(description = "计划用码量")
    private BigDecimal plannedUsedMarker;

    private transient PrintSpanVO plannedUsedMarker_cellConfig;

    @Schema(description = "实际用码量")
    private BigDecimal usedMarker;

    private transient PrintSpanVO usedMarker_cellConfig;

    @Schema(description = "实际拉布层数")
    private Integer spreaderStorey;

    private transient PrintSpanVO spreaderStorey_cellConfig;

    /**
     * 卷包领料码数
     */
    @Schema(description = "卷包领料码数")
    private BigDecimal pickingMarker;

    @Schema(description = "布头数量")
    private BigDecimal clothHeadNum;
    private transient PrintSpanVO clothHeadNum_cellConfig;

    @Schema(description = "欠布数量")
    private BigDecimal underdistributionNum;

    private transient PrintSpanVO underdistributionNum_cellConfig;

    @Schema(description = "床次")
    private Integer bedNum;

    @Schema(description = "割纸信息")
    private String separationPaper;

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

    @Schema(description = "裁剪状态(0-否,1-是)")
    private Boolean cropFlag;

    @Schema(description = "流水id ---> 按照款式递增")
    private Integer flowingId;

    /**
     * 码长
     * */
    @Schema(description = "码长  以换算成Y（码）进行计算 ，需要/0.9144")
    private BigDecimal yardLength;
    /**
     * 唛架长度
     * */
    @Schema(description = "唛架长度")
    private BigDecimal markerLength;

    /**
     * 缸号拼接  / 拼接
     */
    @Schema(description = "缸号拼接  / 拼接")
    private String cylinderNumberJoint;

    /**
     * 卷号统计
     */
    @Schema(description = "卷号统计")
    private Integer rollsNumberSize;


    /**
     * 0.3.5.1-拉布详情新增 (计划用码量-实际用码量)
     * 同安字段(就是损耗，取值唛架数据的)
     */
    @Schema(description = "损耗")
    private BigDecimal actualLoss;

    @Schema(description = "总码量")
    private BigDecimal userMarkerSum;


    @Schema(description = "仓库备注")
    private String warehouseMemo;


    @Schema(description = "菲票备注")
    private String printMemo;

    /**
     * 拉布状态 1 待拉布, 2 已拉布  3-部分拉布
     */
    @Schema(description = "拉布状态")
    private String spreaderStatusName;

    @Schema(description = "卷包拉布明细列表")
    transient List<InstructSpreaderDetailClothGetVo> instructSpreaderDetailClothList;

    @Schema(description = "裁剪任务单主表id")
    private String cropInstructFormMarkerPropId;

    @Schema(description = "裁剪任务单床次主表id")
    private String cropInstructFormBedId;


    @Schema(description = "套装款号")
    private String suitModelCode;

    @Schema(description = "套装标识单个")
    private String suit;

    @Schema(description = "物料门幅")
    private String width;

    @Schema(description = "床次拉布实际结束时间")
    private LocalDateTime detailSpreaderRealityEndTime;
}
