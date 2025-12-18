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
 * 裁剪床次报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁剪床次报工记录表VO")
public class InstructFormRelationGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪指令单主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "裁剪指令单主键")
    private String instructFormId;

    @Schema(description = "床次号")
    private Integer bedNum;

    @Schema(description = "款式号")
    private String modelCode;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "裁次")
    private Integer cropTimes;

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

    @Schema(description = "总件数")
    private Integer totalNumber;

    @Schema(description = "尺码")
    private String allMeasures;

    @Schema(description = "顺序号")
    private String allNextId;

    @Schema(description = "拉布机")
    private String spreaderName;

    @Schema(description = "割纸信息")
    private String separationPaper;

    @Schema(description = "单层用码量")
    private BigDecimal storeyUserMarker;

    /**
     * 流水id ---> 按照款式递增
     */
    @Schema(description = "流水id ---> 按照款式递增")
    private Integer flowingId;

    /**
     * 总层数
     */
    @Schema(description = "实际拉布层数总层数")
    private Integer spreaderStorey;

    /**
     * 尺码以及尺码配比
     * */
    @Schema(description = "尺码以及尺码配比")
    private String sizeMarker;

    /**
     * 物料颜色
     */
    @Schema(description = "物料颜色")
    private String itemColour;

    @Schema(description = "拉布机Code")
    private String spreaderCode;
}
