package com.cnatii.mom.crop.vo.input;

import com.cnatii.mom.crop.vo.output.PrintSpanVO;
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
@Schema(description = "新增拉布记录详情VO")
public class InstructSpreaderDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户id")
    //@NotBlank(message = "租户id不能为空")
    private String tenantId;
    @Schema(description = "id")
    private String id;


    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;

    @Schema(description = "裁剪单主键")
//    @NotBlank(message = "裁剪单主键不能为空")
    private String instructFormId;

    @Schema(description = "指令单号(床次)")
    //@NotNull(message = "指令单号(床次)不能为空")
    private Integer instructFormBedNum;

    @Schema(description = "裁剪单号")
    @NotBlank(message = "裁剪单号不能为空")
    private String cropCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "裁次")
    //@NotNull(message = "裁次不能为空")
    private Integer cropTimes;

    @Schema(description = "面料编码")
    //@NotBlank(message = "面料编码不能为空")
    private String materialCode;

    @Schema(description = "面料名称")
    //@NotBlank(message = "面料名称不能为空")
    private String materialName;

    @Schema(description = "颜色")
    //@NotBlank(message = "颜色不能为空")
    private String color;

    private transient PrintSpanVO color_cellConfig;

    @Schema(description = "尺码配比")
    private String colorMeasures;

    private transient PrintSpanVO colorMeasures_cellConfig;

    @Schema(description = "马克配比")
    //@NotNull(message = "马克配比不能为空")
    private Integer markerProp;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "计划件数")
    //@NotNull(message = "计划件数不能为空")
    private Integer plannedQuantity;

    private transient PrintSpanVO plannedQuantity_cellConfig;

    @Schema(description = "接图张数")
    //@NotNull(message = "接图张数不能为空")
    private Integer imageNum;

    @Schema(description = "马克长(损耗)")
    //@NotNull(message = "马克长(损耗)不能为空")
    private BigDecimal markerPropLength;

    @Schema(description = "计划层数")
    @NotNull(message = "计划层数不能为空")
    private Integer plannedStorey;

    private transient PrintSpanVO plannedStorey_cellConfig;

    @Schema(description = "计划用码量")
    //@NotNull(message = "计划用码量不能为空")
    private BigDecimal plannedUsedMarker;

    private transient PrintSpanVO plannedUsedMarker_cellConfig;

    @Schema(description = "实际用码量")
    //@NotNull(message = "实际用码量不能为空")
    private BigDecimal usedMarker;

    private transient PrintSpanVO usedMarker_cellConfig;

    @Schema(description = "实际拉布层数")
//    @NotNull(message = "实际拉布层数不能为空")
    private Integer spreaderStorey;

    private transient PrintSpanVO spreaderStorey_cellConfig;

    /**
     * 卷包领料码数
     */
    @Schema(description = "卷包领料码数")
    private BigDecimal pickingMarker;

    @Schema(description = "布头数量")
    //@NotNull(message = "布头数量不能为空")
    private BigDecimal clothHeadNum;

    private transient PrintSpanVO clothHeadNum_cellConfig;

    @Schema(description = "欠布数量")
    //@NotNull(message = "欠布数量不能为空")
    private BigDecimal underdistributionNum;

    private transient PrintSpanVO underdistributionNum_cellConfig;

    @Schema(description = "床次")
    //@NotNull(message = "床次不能为空")
    private Integer bedNum;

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


    @Schema(description = "割纸信息")
    private String separationPaper;

    @Schema(description = "创建人")
    //@NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    //@NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    //@NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    //@NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "裁剪状态(0-否,1-是)")
    private Boolean cropFlag;

    /**
     * 任务流水id
     */
    @Schema(description = "任务流水id")
    private Integer flowingId;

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


    @Schema(description = "仓库备注")
    private String warehouseMemo;


    @Schema(description = "菲票备注")
    private String printMemo;

    @Schema(description = "保存拉布详情布卷信息")
    private List<InstructSpreaderDetailClothPostVo> spreaderDetailClothList;

    @Schema(description = "裁剪任务单主表id")
    private String cropInstructFormMarkerPropId;

    @Schema(description = "裁剪任务单床次主表id")
    private String cropInstructFormBedId;

    @Schema(description = "套装款号")
    private String suitModelCode;

    @Schema(description = "套装标识单个")
    private String suit;

}
