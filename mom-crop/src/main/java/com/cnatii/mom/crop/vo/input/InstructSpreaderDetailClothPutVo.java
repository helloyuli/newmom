package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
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
@Schema(description = "更新拉布记录卷包明细表VO")
public class InstructSpreaderDetailClothPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "拉布记录卷包明细主键")
//    @NotBlank(message = "拉布记录卷包明细主键不能为空")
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

    @Schema(description = "裁剪任务单主表id")
    private String cropInstructFormMarkerPropId;

    @Schema(description = "裁剪任务单床次主表id")
    private String cropInstructFormBedId;

    @Schema(description = "卷包编号")
    private String clothCode;


    /**
     * 具体货号
     */
    @Schema(description = "货号")
    private List<String> articleNoList;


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

    /**
     * 拆分数据
     */
    @Schema(description = "拆分数据")
    List<InstructSpreaderDetailClothPostVo> totalList;
}
