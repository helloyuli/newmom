package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 计时工资表导入导出对象
 *
 * @author WangY
 * @date 2024/09/23
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiHourlySalary {

    @Excel(name = "序号")
    @ExcelProperty(value = "序号", order = 10)
    private Integer sortNumber;

    @Excel(name = "工号")
    @ExcelProperty(value = "工号", order = 20)
    private String workNo;

    @Excel(name = "姓名")
    @ExcelProperty(value = "序号", order = 30)
    private String name;

    @Excel(name = "部门全称")
    @ExcelProperty(value = "部门全称", order = 40)
    private String departmentFullName;

    @Excel(name = "职称")
    @ExcelProperty(value = "职称", order = 50)
    private String title;

    @Excel(name = "基本工资")
    @ExcelProperty(value = "基本工资", order = 60)
    private BigDecimal baseSalary;

    @Excel(name = "带薪假汇总工资")
    @ExcelProperty(value = "带薪假汇总工资", order = 70)
    private BigDecimal paidLeaveTotalSalary;

    @Excel(name = "法定休班工资")
    @ExcelProperty(value = "法定休班工资", order = 80)
    private BigDecimal statutoryHolidaySalary;

    @Excel(name = "工作日加班工资")
    @ExcelProperty(value = "工作日加班工资", order = 90)
    private BigDecimal weekdayOvertimeSalary;

    @Excel(name = "周末加班工资")
    @ExcelProperty(value = "周末加班工资", order = 100)
    private BigDecimal weekendOvertimeSalary;

    @Excel(name = "法定加班工资")
    @ExcelProperty(value = "法定加班工资", order = 110)
    private BigDecimal statutoryOvertimeSalary;

    @Excel(name = "合计")
    @ExcelProperty(value = "合计", order = 120)
    private BigDecimal totalSalary;

    @Excel(name = "病假")
    @ExcelProperty(value = "病假", order = 130)
    private BigDecimal sickLeave;

    @Excel(name = "工伤假")
    @ExcelProperty(value = "工伤假", order = 140)
    private BigDecimal workInjuryLeave;

    @Excel(name = "陪产假")
    @ExcelProperty(value = "陪产假", order = 150)
    private BigDecimal maternityLeave;

    @Excel(name = "丧假")
    @ExcelProperty(value = "丧假", order = 160)
    private BigDecimal bereavementLeave;

}
