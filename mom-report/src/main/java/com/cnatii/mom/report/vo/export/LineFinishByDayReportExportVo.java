package com.cnatii.mom.report.vo.export;


import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;


/**
 * 描述: 导出日产量报表
 * 创建人: lifuhao
 * 创建人名称: 2025/04/21 16:50:32
 */
@ExcelIgnoreUnannotated
@Data
public class LineFinishByDayReportExportVo {

    @ExcelProperty(value = "班组")
    private String lineName;
    @ExcelProperty(value = "款号")
    private String modelCode;
    @ExcelProperty(value = "品牌")
    private String brandName;
    @ExcelProperty(value = "品名")
    private String styleClassifyName;
    @ExcelProperty(value = "类别")
    private String knitWovenDictionaryDetailName;
    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;
    @ExcelProperty(value = "应到人数")
    private Integer supposedPeopleNum;
    @ExcelProperty(value = "实到人数")
    private Integer attendancePeopleNum;
    @ExcelProperty(value = "计效率人数")
    private Integer efficiencyPeopleNum;
    @ExcelProperty(value = "上班时间")
    private Integer workTime;
    @ExcelProperty(value = "上班总工时SAH")
    private Integer workTimeSAH;
    @ExcelProperty(value = "上线天数")
    private Long workDay;
    @ExcelProperty(value = "SAH")
    private BigDecimal SAH;
    @ExcelProperty(value = "核定效率")
    private BigDecimal planEfficiency;
    @ExcelProperty(value = "核定产能")
    private Integer planYield;
    @ExcelProperty(value = "实际效率")
    private BigDecimal realityEfficiency;
    @ExcelProperty(value = "实际产能")
    private Integer realityYield;
    @ExcelProperty(value = "完成情况")
    private Integer yieldDifference;
    @ExcelProperty(value = "台产")
    private BigDecimal yieldByUnit;
    @ExcelProperty(value = "单价")
    private BigDecimal price;
    @ExcelProperty(value = "总产值")
    private BigDecimal totalYieldPrice;
    @ExcelProperty(value = "平均工资")
    private BigDecimal avgWage;
    @ExcelProperty(value = "达成率")
    private BigDecimal finishRate;
    @ExcelProperty(value = "计划目标量")
    private Integer planNum;
    @ExcelProperty(value = "计划差异")
    private Integer planDifference;
    @ExcelProperty(value = "负责CI")
    private String responsibleCi;
    @ExcelProperty(value = "产出工时")
    private BigDecimal outputTime;
    @ExcelProperty(value = "税前加工费")
    private BigDecimal preTaxProcessingFee;
    @ExcelProperty(value = "个人产值")
    private BigDecimal personalYieldPrice;
    @ExcelProperty(value = "在制品WIP")
    private Integer wip;
    @ExcelProperty(value = "WIP结存天数")
    private BigDecimal wipDays;
    @ExcelProperty(value = "累计平均工资")
    private BigDecimal avgWageTotal;
    @ExcelProperty(value = "返工率")
    private BigDecimal reworkRate;
    @ExcelProperty(value = "本月平均效率")
    private BigDecimal avgEfficiency;
    @ExcelProperty(value = "达成率得分")
    private BigDecimal finishRateScore;
    @ExcelProperty(value = "效率得分")
    private BigDecimal efficiencyScore;
    @ExcelProperty(value = "品质得分")
    private BigDecimal qualityScore;
    @ExcelProperty(value = "出勤率")
    private BigDecimal attendanceRate;

}
