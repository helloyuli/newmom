package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 配套日产量报表明细对象
 *
 * @author WangY
 * @date 2024/11/22
 */
@Data
public class AppDayProductionDetailGetVo {

    @Schema(description = "组别")
    private String lineGroup;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "目标数")
    private Integer targetNum;

    @Schema(description = "车间产量")
    private Integer yieldDayNum;

    @Schema(description = "对应工段的产量")
    private Integer workshopOutPut;

    @Schema(description = "达成率")
    private BigDecimal finishRate;
}
