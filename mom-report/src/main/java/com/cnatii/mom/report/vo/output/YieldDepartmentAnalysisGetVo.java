package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/** 
* @Description: 产量科室分析返回VO
*/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "产量科室分析返回VO")
public class YieldDepartmentAnalysisGetVo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Schema(description = "类型(产能、平均工资...)")
    private String typeName;
    @Schema(description = "本周")
    private String currentWeek;
    @Schema(description = "上周")
    private String lastWeek;
    @Schema(description = "比上周(差异)")
    private String weekDiff;

    @Schema(description = "周差异状态(1-上升  0-下降)")
    private Boolean weekDiffStatus;
    @Schema(description = "本月")
    private String currentMonth;
    @Schema(description = "上月")
    private String lastMonth;
    @Schema(description = "比上月(差异)")
    private String monthDiff;
    @Schema(description = "月差异状态(1-上升  0-下降)")
    private Boolean monthDiffStatus;


    @Schema(description = "科室")
    private String departmentCode;
    @Schema(description = "科室名称")
    private String departmentCodeName;
    @Schema(description = "产线名称")
    private String lineName;
    @Schema(description = "产线编号")
    private String lineCode;
    @Schema(description = "产线id")
    private String lineId;


}
