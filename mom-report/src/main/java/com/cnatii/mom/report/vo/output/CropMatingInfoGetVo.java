package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Description: 裁剪配套主报表VO
 * @Author: sxm
 * @Date: 2024/4/10 14:43
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁剪配套主报表VO")
@NoArgsConstructor
@AllArgsConstructor
public class CropMatingInfoGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "面料")
    private String materialName;

    @Schema(description = "应用码数")
    private BigDecimal usedMarker;

    @Schema(description = "领料码数")
    private BigDecimal pickingMarker;

    @Schema(description = "实际码数")
    private BigDecimal realityUsedMarker;

    @Schema(description = "损耗")
    private BigDecimal wastage;

    @Schema(description = "任务编码")
    private Integer taskNum;

    @Schema(description = "尺码")
    private String size;

    @Schema(description = "计划层数")
    private Integer plannedStorey;

    @Schema(description = "唛架数")
    private String sizeMarker;

    @Schema(description = "计划件数")
    private Integer plannedQuantity;

    @Schema(description = "裁剪任务主键")
    private String instructFormId;

    @Schema(description = "布头数量")
    private BigDecimal clothHeadNum;

    @Schema(description = "仓库备注")
    private String warehouseMemo;

}
