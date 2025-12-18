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
 * @Description: 班组日产量效率报表
 * @Author: sxm
 * @Date: 2024/4/3 13:32
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "班组日产量效率报表")
public class LineFinishByDayReportGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "产线主键")
    private String lineId;
    @Schema(description = "产线")
    private String lineName;
    @Schema(description = "班组主键")
    private String deptId;
    @Schema(description = "班组")
    private String deptName;
    @Schema(description = "班组排序")
    private Integer lineSort;
    @Schema(description = "款号")
    private String modelCode;
    @Schema(description = "货号")
    private String articleNo;
    @Schema(description = "应到人数")
    private Integer supposedPeopleNum;
    @Schema(description = "实到人数")
    private Integer attendancePeopleNum;
    @Schema(description = "计效率人数")
    private Integer efficiencyPeopleNum;
    @Schema(description = "上班时间")
    private Integer workTime;
    @Schema(description = "上班总工时SAH")
    private Integer workTimeSAH;
    @Schema(description = "上线天数")
    private Long workDay;
    @Schema(description = "SAH")
    private BigDecimal SAH;
    @Schema(description = "核定效率")
    private BigDecimal planEfficiency;
    @Schema(description = "核定产能")
    private Integer planYield;
    @Schema(description = "实际效率")
    private BigDecimal realityEfficiency;
    @Schema(description = "实际产能")
    private Integer realityYield;
    @Schema(description = "完成情况")
    private Integer yieldDifference;
    @Schema(description = "台产")
    private BigDecimal yieldByUnit;
    @Schema(description = "单价")
    private BigDecimal price;
    @Schema(description = "总产值")
    private BigDecimal totalYieldPrice;
    @Schema(description = "平均工资")
    private BigDecimal avgWage;
    @Schema(description = "达成率")
    private BigDecimal finishRate;
    @Schema(description = "计划目标量")
    private Integer planNum;
    @Schema(description = "计划差异")
    private Integer planDifference;
    @Schema(description = "负责CI")
    private String responsibleCi;
    @Schema(description = "产出工时")
    private BigDecimal outputTime;
    @Schema(description = "税前加工费")
    private BigDecimal preTaxProcessingFee;
    @Schema(description = "个人产值")
    private BigDecimal personalYieldPrice;
    @Schema(description = "在制品WIP")
    private Integer wip;
    @Schema(description = "WIP结存天数")
    private BigDecimal wipDays;
    @Schema(description = "累计平均工资")
    private BigDecimal avgWageTotal;
    @Schema(description = "返工率")
    private BigDecimal reworkRate;
    @Schema(description = "本月平均效率")
    private BigDecimal avgEfficiency;
    @Schema(description = "达成率得分")
    private BigDecimal finishRateScore;
    @Schema(description = "效率得分")
    private BigDecimal efficiencyScore;
    @Schema(description = "品质得分")
    private BigDecimal qualityScore;
    @Schema(description = "出勤率")
    private BigDecimal attendanceRate;
    @Schema(description = "品牌")
    private String brandName;
    @Schema(description = "品名")
    private String styleClassifyName;
    @Schema(description = "类别")
    private String knitWovenDictionaryDetailName;
    @Schema(description = "季度")
    private String quarterDictionaryDetailName;



    /**
     * 以下是合计报表
     */
    @Schema(description = "课室编码")
    private Integer classRoomCode;
    @Schema(description = "课室名称")
    private String classRoom;
    @Schema(description = "科室实际效率")
    private BigDecimal efficiency;
    @Schema(description = "产量")
    private Integer yield;
    @Schema(description = "科室应到人数")
    private Integer totalSupposedPeopleNum;
    @Schema(description = "科室实到人数")
    private Integer totalAttendancePeopleNum;
    @Schema(description = "科室记效率人数")
    private Integer peopleNum;
    @Schema(description = "科室平均工资")
    private BigDecimal wage;
    @Schema(description = "科室上班总工时SAH")
    private Integer totalWorkTimeSAH;
    @Schema(description = "科室核定效率")
    private BigDecimal totalPlanEfficiency;
    @Schema(description = "科室核定产能")
    private Integer totalPlanYield;
    @Schema(description = "科室实际效率")
    private BigDecimal totalRealityEfficiency;
    @Schema(description = "科室台产")
    private BigDecimal totalYieldByUnit;
    @Schema(description = "科室达成率")
    private BigDecimal totalFinishRate;
    @Schema(description = "科室计划目标量")
    private Integer totalPlanNum;
    @Schema(description = "科室计划差异")
    private Integer totalPlanDifference;
    @Schema(description = "科室个人产值")
    private BigDecimal totalPersonalYieldPrice;
    @Schema(description = "科室在制品WIP")
    private Integer totalWip;
    @Schema(description = "科室WIP结存天数")
    private BigDecimal totalWipDays;
    @Schema(description = "科室累计平均工资")
    private BigDecimal totalAvgWageTotal;
    @Schema(description = "科室返工率")
    private BigDecimal totalReworkRate;
    @Schema(description = "科室本月平均效率")
    private BigDecimal totalAvgEfficiency;
    @Schema(description = "科室达成率得分")
    private BigDecimal totalFinishRateScore;
    @Schema(description = "科室效率得分")
    private BigDecimal totalEfficiencyScore;
    @Schema(description = "科室品质得分")
    private BigDecimal totalQualityScore;
    @Schema(description = "科室出勤率")
    private BigDecimal totalAttendanceRate;

    @Schema(description = "科室排名计算")
    private BigDecimal classRoomRankCalculate;
    @Schema(description = "科室排名")
    private Integer classRoomRank;
}