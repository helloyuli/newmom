package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 个税附加专项扣除表导入导出对象
 *
 * @author WangY
 * @date 2024/09/23
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiIndividualTaxDeductions {

    @Excel(name = "序号")
    @ExcelProperty(value = "序号", order = 10)
    private Integer sortNumber;

    @Excel(name = "工 号")
    @ExcelProperty(value = "工号", order = 20)
    private String workNo;

    @Excel(name = "姓 名")
    @ExcelProperty(value = "姓名", order = 30)
    private String name;

    @Excel(name = "子女教育")
    @ExcelProperty(value = "子女教育", order = 40)
    private BigDecimal childrenEducation;

    @Excel(name = "继续教育")
    @ExcelProperty(value = "继续教育", order = 50)
    private BigDecimal continuingEducation;

    @Excel(name = "大病医疗")
    @ExcelProperty(value = "大病医疗", order = 60)
    private BigDecimal majorMedicalExpenses;

    @Excel(name = "住房贷款利息")
    @ExcelProperty(value = "住房贷款利息", order = 70)
    private BigDecimal housingLoanInterest;

    @Excel(name = "住房租金")
    @ExcelProperty(value = "住房租金", order = 80)
    private BigDecimal housingRent;

    @Excel(name = "赡养老人")
    @ExcelProperty(value = "赡养老人", order = 90)
    private BigDecimal supportForElderly;

    @Excel(name = "企业年金")
    @ExcelProperty(value = "企业年金", order = 100)
    private BigDecimal corporateAnnuity;

    @Excel(name = "商业健康保险")
    @ExcelProperty(value = "商业健康保险", order = 110)
    private BigDecimal commercialHealthInsurance;

    @Excel(name = "递延养老保险")
    @ExcelProperty(value = "递延养老保险", order = 120)
    private BigDecimal deferredPension;

    @Excel(name = "婴幼儿照护")
    @ExcelProperty(value = "婴幼儿照护", order = 130)
    private BigDecimal infantCare;

    @Excel(name = "其它扣除")
    @ExcelProperty(value = "其它扣除", order = 140)
    private BigDecimal otherDeductions;

    @Excel(name = "合计扣除")
    @ExcelProperty(value = "合计扣除", order = 150)
    private BigDecimal totalDeductions;

}
