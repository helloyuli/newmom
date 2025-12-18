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
 * @Description: 拉布记录卷包明细表VO
 * @Author: sxm
 * @Date: 2024/4/10 14:43
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "拉布记录卷包明细表VO")
@NoArgsConstructor
@AllArgsConstructor
public class SpreaderClothInfoGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "任务编码")
    private Integer taskNum;

    @Schema(description = "尺码")
    private String size;

    @Schema(description = "卷号")
    private Integer rollsNumber;

    @Schema(description = "缸号")
    private String cylinderNumber;

    @Schema(description = "唛架长")
    private BigDecimal yardLength;

    @Schema(description = "卷布实际用码量")
    private BigDecimal clothUsedMarker;

    @Schema(description = "卷包领料码数")
    private BigDecimal clothPickingMarker;

    @Schema(description = "领料码数")
    private BigDecimal pickingMarker;

    @Schema(description = "卷布实际拉布层数")
    private Integer clothSpreaderStorey;

    @Schema(description = "布头数量")
    private BigDecimal clothHeadNum;

    @Schema(description = "欠布数量")
    private BigDecimal clothUnderdistributionNum;

}
