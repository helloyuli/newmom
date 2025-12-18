package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Description: 移动端车间产量管理今日产量总计
 * @Author: sxm
 * @Date: 2024/4/3 13:32
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "移动端车间产量管理今日产量总计VO")
public class YieldAnalysisTotalGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "目标数")
    private Integer dailyTargetQuantity;


    @Schema(description = "实际产量")
    private Integer yieldQuantity;


    @Schema(description = "达成率")
    private BigDecimal finishRate;
}
