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
 * @Description: 在产款式信息产线对比
 * @Author: sxm
 * @Date: 2024/8/7 11:40
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "在产款式信息产线对比VO")
@AllArgsConstructor
@NoArgsConstructor
public class ProductionModelComparisonGetVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Schema(description = "产线名称")
    private String lineName;
    @Schema(description = "出勤人数")
    private Long attendance;
    @Schema(description = "产量")
    private Integer yieldQuantity;
    @Schema(description = "台产")
    private String yieldByUnit;
    @Schema(description = "效率")
    private BigDecimal efficient;
    @Schema(description = "合格率")
    private Integer qualifiedRate;
    @Schema(description = "达成率")
    private Integer finishRate;
    @Schema(description = "计划数")
    private Integer dailyTargetQuantity;
}
