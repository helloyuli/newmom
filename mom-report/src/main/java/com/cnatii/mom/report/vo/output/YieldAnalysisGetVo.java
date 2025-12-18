package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * @Description: 移动端车间产量分析日报表
 * @Author: sxm
 * @Date: 2024/4/3 13:32
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "移动端车间产量分析日报表VO")
public class YieldAnalysisGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "课室名称")
    private String classRoomName;
    ;

    @Schema(description = "课室编码")
    private Integer classRoomCode;
    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "用于展示的时间(日期/月份)")
    private String dateFormatter;

    @Schema(description = "用于超链接查询的时间(日期/月份)")
    private LocalDate date;

    @Schema(description = "目标数")
    private Integer dailyTargetQuantity;

    @Schema(description = "当前目标数")
    private Integer dailyTargetQuantityByNow;

    @Schema(description = "投入")
    private Integer inputQuantity;

    @Schema(description = "(产出)")
    private Integer yieldQuantity;
    @Schema(description = "人数")
    private Integer peopleCount;
    @Schema(description = "效率")
    private BigDecimal efficiency;

    @Schema(description = "达成率")
    private BigDecimal finishRate;

    @Schema(description = "工作时间")
    private String workHours;

    @Schema(description = "工作时间维护标志(1-已维护,0-待维护)")
    private Integer workHoursMaintenanceFlag;
}
