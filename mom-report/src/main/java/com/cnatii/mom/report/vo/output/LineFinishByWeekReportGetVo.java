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
 * @Description: 周各组完成情况报表
 * @Author: sxm
 * @Date: 2024/4/3 13:32
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "周各组完成情况报表VO")
public class LineFinishByWeekReportGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "课室编码")
    private Integer classRoomCode;
    @Schema(description = "课室名称")
    private String classRoom;
    @Schema(description = "班组主键")
    private String lineId;
    @Schema(description = "组别")
    private String lineName;

    @Schema(description = "上周产量")
    private Integer lastWeekYield;

    @Schema(description = "本周产量")
    private Integer thisWeekYield;

    @Schema(description = "产量同比上周")
    private Integer yieldDifference;

    @Schema(description = "上周生产效率")
    private BigDecimal lastWeekEfficiency;

    @Schema(description = "本周生产效率")
    private BigDecimal thisWeekEfficiency;

    @Schema(description = "效率同比上周")
    private BigDecimal efficiencyDifference;

    @Schema(description = "上周人均产值")
    private BigDecimal lastWeekProduction;

    @Schema(description = "本周人均产值")
    private BigDecimal thisWeekProduction;
    @Schema(description = "产值同比上周")
    private BigDecimal productionDifference;
    @Schema(description = "上周平均工资")
    private BigDecimal lastWeekWage;

    @Schema(description = "本周平均工资")
    private BigDecimal thisWeekWage;
    @Schema(description = "平均工资同比上周")
    private BigDecimal wageDifference;
    @Schema(description = "本周产量效率")
    private BigDecimal thisWeekYieldEfficiency;

}