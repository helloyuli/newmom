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
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/** 
* @Description: 产量汇总分析返回VO
*/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "产量汇总分析返回VO")
public class YieldSummaryAnalysisGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "科室")
    private String departmentCode;
    @Schema(description = "科室名称")
    private String departmentCodeName;
    @Schema(description = "产线名称")
    private String lineName;
    @Schema(description = "产线排序")
    private Integer lineSort;
    @Schema(description = "产线编号")
    private String lineCode;
    @Schema(description = "产线id")
    private String lineId;
    @Schema(description = "投入工时")
    private String inputWorkHours;
    @Schema(description = "产出工时")
    private String outputWorkHours;
    @Schema(description = "生产效率")
    private String productivity;
    @Schema(description = "转款次数")
    private Integer changeModelNum;
    @Schema(description = "差异(投入产出)")
    private String inputAndOututDiff;
    @Schema(description = "人均台产")
    private String averageYield;
    @Schema(description = "人均日资")
    private String averagewages;
    @Schema(description = "排名")
    private Integer ranking;
    @Schema(description = "统计日期")
    private LocalDate countDate;


    /**
     * 总投入工时
     */
    private final AtomicInteger totalInputWorkHours = new AtomicInteger(0);
    /**
     * 总产出工时
     */
    private  final AtomicReference<BigDecimal> totalOutputWorkHours = new AtomicReference<>(BigDecimal.ZERO);
    /**
     * 总工价(款式产量 * 吊挂工段单价)
     */
    private final AtomicReference<BigDecimal> totalWages = new AtomicReference<>(BigDecimal.ZERO);
    /**
     * 总出勤人数
     */
    private final AtomicInteger totalPeopleNumber =  new AtomicInteger(0);
    /**
     * 实际出勤人数，计效人数
     */
    private final AtomicInteger totalRealityPeopleNumber =  new AtomicInteger(0);
    /**
     * 总出勤时间
     */
    private final AtomicInteger totalWorkTimeAtmoic =  new AtomicInteger(0);
    /**
     * 总产量
     */
    private final AtomicInteger totalDayNumSum =  new AtomicInteger(0);

    /**
     * 出勤天数
     */
    private final AtomicInteger totalAttendanceDayNum =  new AtomicInteger(0);

    /**
     * 转款款式id集合
     */
    private Set<String> modelIdSet;

}
