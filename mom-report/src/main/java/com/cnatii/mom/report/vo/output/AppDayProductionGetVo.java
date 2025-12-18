package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 日产量回显对象
 *
 * @author WangY
 * @date 2024/04/25
 */
@Data
public class AppDayProductionGetVo {

    @Schema(description = "日期")
    private String currentDate;

    @Schema(description = "目标数")
    private Integer targetNum;

    @Schema(description = "配送数")
    private Integer deliveryNum;

    @Schema(description = "总配送数")
    private Integer totalDeliveryNum;

    @Schema(description = "车间产量")
    private Integer yieldDayNum;

    @Schema(description = "车间总产量")
    private Integer totalYieldDayNum;

    @Schema(description = "对应工段的产量")
    private Integer workshopOutPut;

    @Schema(description = "当日量")
    private Integer thisDayReportCount;


}
