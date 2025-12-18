package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 拉布详情VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布详情VO")
public class InstructSpreaderGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "包次部位主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;

    @Schema(description = "裁剪单指令主键")
    private String instructFormId;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "布种(展现)")
    private String showPartCode;

    @Schema(description = "马克配比")
    private Integer markerProp;

    @Schema(description = "面料编码")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "图片")
    private String image;

    @Schema(description = "拉布机编码")
    private String spreaderCode;

    @Schema(description = "布种规格")
    private String fabricSpecs;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "马克合计")
    private BigDecimal markerSum;

    @Schema(description = "总码量")
    private BigDecimal yardSum;

    @Schema(description = "计划数量")
    private BigDecimal plannedNum;

    @Schema(description = "待裁数量")
    private Integer waitNum;

    @Schema(description = "裁剪状态 0 待分配，1 待拉布，2 待裁剪，3 已裁剪")
    private Integer cropStatus;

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


    /**
     * product_crop_plan_times_detail ---》 sort_number
     */
    @Schema(description = "顺序号")
    private String sortNumber;


    @Schema(description = "计划层数")
    private Integer plannedStorey;

//    /**
//     * 分配件数
//     */
//    @Schema(description = "分配件数")
//    private Integer allocationQuantity;

    /**
     * 分配层数
     */
    @Schema(description = "分配层数")
    private Integer allocationStorey;

//    /**
//     * 分配用码量
//     */
//    @Schema(description = "分配用码量")
//    private BigDecimal allocationUsedMarker;

    @Schema(description = "剩余层数")
    private Integer residueStorey;

    @Schema(description = "流水id")
    private Integer flowingId;

    @Schema(description = "工作指令单国家")
    private String  country;
}
