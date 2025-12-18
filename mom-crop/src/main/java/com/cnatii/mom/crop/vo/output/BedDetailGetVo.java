package com.cnatii.mom.crop.vo.output;

import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.swing.*;
import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪指令床次表VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪指令床次表VO")
public class BedDetailGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪指令床次表")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    private String instructFormId;

    /**
     * 流水id ---> 按照款式递增
     */
    private Integer flowingId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式号")
    private String modelCode;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "床次")
    private Integer bedNum;

    @Schema(description = "裁剪开始时间")
    private LocalDateTime cropBeginTime;

    @Schema(description = "裁剪结束时间")
    private LocalDateTime cropEndTime;

    @Schema(description = "裁剪状态(0-待裁剪,1-已裁剪)")
    private Boolean cropFlag;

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

    @Schema(description = "裁剪计划裁次主键")
    private String cropPlanTimesId;

    @Schema(description = "款式图")
    private String image;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "季节")
    private String quarter;

    @Schema(description = "颜色")
    private String color;

    /**
     * bom物料颜色
     */
    @Schema(description = "bom物料颜色")
    private String itemColour;

    @Schema(description = "布种规格")
    private String fabricSpec;

    @Schema(description = "布种规格带部位")
    private String fabricSpecStr;

    @Schema(description = "所有尺码")
    private String allMeasure;

    @Schema(description = "马克合计")
    private BigDecimal markerSum;

    @Schema(description = "总码量")
    private BigDecimal yardSum;

    @Schema(description = "拉布记录信息")
    private List<InstructSpreaderDetailGetVo> spreaderDetailList;

    @Schema(description = "物料编号")
    private String materialNo;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "幅宽")
    private String materialWidth;

    @Schema(description = "部门编号")
    private String workshopId;

    @Schema(description = "克重")
    private String weight;

    @Schema(description = "布头数量")
    private BigDecimal sumClothHeadNum;

    @Schema(description = "颜色尺码")
    private String colorAndMeasure;

    @Schema(description = "层数")
    private Integer currentStorey;

    @Schema(description = "拉布机名称")
    private String spreaderName;

    @Schema(description = "拉布机code")
    private String spreaderCode;

    @Schema(description = "尺码以及尺码配比")
    private String sizeMarker;
}
