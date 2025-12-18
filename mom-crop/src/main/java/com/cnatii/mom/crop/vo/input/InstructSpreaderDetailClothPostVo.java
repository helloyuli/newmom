package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增拉布记录卷包明细表VO")
public class InstructSpreaderDetailClothPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

//
//    @Schema(description = "关联拉布详情主键")
//    @NotBlank(message = "关联拉布详情主键不能为空")
//    private String instructSpreaderDetailId;
//
//    @Schema(description = "裁剪任务单主键")
//    @NotBlank(message = "裁剪任务单主键不能为空")
//    private String instructFormId;
//
//    @Schema(description = "裁剪计划裁次主键")
////    @NotBlank(message = "裁剪计划裁次主键不能为空")
//    private String cropPlanTimesId;


    private String id;

    @Schema(description = "卷号 (每个详情自动递增)")
    @NotNull(message = "卷号 (每个详情自动递增)不能为空")
    private Integer rollsNumber;

    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;

    @Schema(description = "缸号")
    @NotBlank(message = "缸号不能为空")
    private String cylinderNumber;

    @Schema(description = "唛架长 以换算成Y（码）进行计算 ，需要/0.9144")
    @NotNull(message = "唛架长不能为空")
    private BigDecimal yardLength;

    @Schema(description = "卷布实际用码量")
    @NotNull(message = "卷布实际用码量不能为空")
    private BigDecimal clothUsedMarker;

    /**
     * 卷包领料码数
     */
    @Schema(description = "卷包领料码数")
    private BigDecimal clothPickingMarker;

    @Schema(description = "卷布实际拉布层数")
    @NotNull(message = "卷布实际拉布层数不能为空")
    private Integer clothSpreaderStorey;

    @Schema(description = "布头数量")
    @NotNull(message = "布头数量不能为空")
    private BigDecimal clothHeadNum;

    @Schema(description = "欠布数量")
    @NotNull(message = "欠布数量不能为空")
    private BigDecimal clothUnderdistributionNum;

    @Schema(description = "卷包编号")
    private String clothCode;

    @Schema(description = "备注")
//    @NotBlank(message = "备注不能为空")
    private String remarks;

    /**
     *  实际长度
     */
    @Schema(description = "实际长度")
    private BigDecimal actualYardLength;

    /**
     *  实际长度码数
     */
    @Schema(description = "实际长度码数")
    private BigDecimal actualYardLengthMarker;

    /**
     * 实际幅宽
     */
    @Schema(description = "实际幅宽")
    private BigDecimal actualWidth;

//    @Schema(description = "创建人")
//    @NotBlank(message = "创建人不能为空")
//    private String creator;
//
//    @Schema(description = "创建人名称")
//    @NotBlank(message = "创建人名称不能为空")
//    private String createName;
//
//    @Schema(description = "修改人")
//    @NotBlank(message = "修改人不能为空")
//    private String updater;
//
//    @Schema(description = "修改人名称")
//    @NotBlank(message = "修改人名称不能为空")
//    private String updateName;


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
