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
 * 拉布记录卷包明细表VO
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布记录卷包明细表VO")
public class InstructSpreaderDetailClothGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "key")
    private String key;

    @Schema(description = "拉布记录卷包明细主键")
    private String id;

    private String tenantId;

    @Schema(description = "关联拉布详情主键")
    private String instructSpreaderDetailId;

    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;

    @Schema(description = "裁剪任务单主键")
    private String instructFormId;

    @Schema(description = "裁剪计划裁次主键")
    private String cropPlanTimesId;

    @Schema(description = "卷号 (每个详情自动递增)")
    private Integer rollsNumber;

    @Schema(description = "缸号")
    private String cylinderNumber;

    @Schema(description = "唛架长 以换算成Y（码）进行计算 ，需要/0.9144")
    private BigDecimal yardLength;

    @Schema(description = "卷布实际用码量")
    private BigDecimal clothUsedMarker;

    @Schema(description = "卷包领料码数")
    private BigDecimal clothPickingMarker;

    @Schema(description = "卷布实际拉布层数")
    private Integer clothSpreaderStorey;

    @Schema(description = "布头数量")
    private BigDecimal clothHeadNum;

    @Schema(description = "欠布数量")
    private BigDecimal clothUnderdistributionNum;

    @Schema(description = "卷包编号")
    private String clothCode;

    @Schema(description = "裁剪任务单主表id")
    private String cropInstructFormMarkerPropId;

    @Schema(description = "裁剪任务单床次主表id")
    private String cropInstructFormBedId;

    /**
     * 床次
     */
    @Schema(description = "床次")
    private Integer bedNum;


    @Schema(description = "流水id ---> 按照款式递增")
    private Integer flowingId;


    /**
     *  实际长度
     */
    @Schema(description = "实际长度")
    private BigDecimal actualYardLength;

    /**
     *  实际长度
     */
    @Schema(description = "实际长度码数")
    private BigDecimal actualYardLengthMarker;

    /**
     * 实际幅宽
     */
    @Schema(description = "实际幅宽")
    private BigDecimal actualWidth;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "克重")
    private String weight;

    /**
     * 具体货号
     */
    @Schema(description = "具体货号")
    private String articleNoItem;

    /**
     * 具体颜色
     */
    @Schema(description = "具体颜色")
    private String colourItem;


}
