package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 财务工资表导入导出Vo
 *
 * @author WangY
 * @date 2024/09/21
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiSalaryDetailVo {

    @Excel(name = "序号")
    @ExcelProperty(value = "序号", order = 10)
    private Integer sortNumber;

    @Excel(name = "工号")
    @ExcelProperty(value = "工号", order = 20)
    private String workNo;

    @Excel(name = "姓名")
    @ExcelProperty(value = "姓名", order = 30)
    private String name;

    @Excel(name = "姓名工号组合字段")
    @ExcelProperty(value = "姓名工号组合字段", order = 40)
    private String workNoName;

    @Excel(name = "月份")
    @ExcelProperty(value = "月份", order = 50)
    private String month;

    @Excel(name = "标记类型")
    @ExcelProperty(value = "标记类型", order = 60)
    private String salaryType;

    @Excel(name = "部门")
    @ExcelProperty(value = "部门", order = 70)
    private String dept;

    @Excel(name = "月度标准")
    @ExcelProperty(value = "月度标准", order = 80)
    private BigDecimal monthlyStandard;

    @Excel(name = "缺勤扣薪")
    @ExcelProperty(value = "缺勤扣薪", order = 90)
    private BigDecimal absenteeismPayCut;

    @Excel(name = "计件工资")
    @ExcelProperty(value = "计件工资", order = 100)
    private BigDecimal pieceworkPay;

    @Excel(name = "保底补贴")
    @ExcelProperty(value = "保底补贴", order = 110)
    private BigDecimal guaranteedMinimumSubsidy;

    @Excel(name = "产值抽成")
    @ExcelProperty(value = "产值抽成", order = 120)
    private BigDecimal outputValueCommission;

    @Excel(name = "代事业部补贴")
    @ExcelProperty(value = "代事业部补贴", order = 130)
    private BigDecimal departmentalSubsidy;

    @Excel(name = "工龄奖")
    @ExcelProperty(value = "工龄奖", order = 140)
    private BigDecimal seniorityBonus;

    @Excel(name = "婚假及丧假补贴")
    @ExcelProperty(value = "婚假及丧假补贴", order = 150)
    private BigDecimal marriageBereavementLeaveAllowance;

    @Excel(name = "伙食补贴")
    @ExcelProperty(value = "伙食补贴", order = 160)
    private BigDecimal mealAllowance;

    @Excel(name = "绩效考核奖")
    @ExcelProperty(value = "绩效考核奖", order = 170)
    private BigDecimal performanceEvaluationAward;

    @Excel(name = "技能津贴")
    @ExcelProperty(value = "技能津贴", order = 180)
    private BigDecimal skillAllowance;

    @Excel(name = "满勤奖")
    @ExcelProperty(value = "满勤奖", order = 190)
    private BigDecimal fullAttendanceBonus;

    @Excel(name = "代扣社会保险")
    @ExcelProperty(value = "代扣社会保险", order = 200)
    private BigDecimal socialInsuranceWithheld;

    @Excel(name = "计件汇总")
    @ExcelProperty(value = "计件汇总", order = 210)
    private BigDecimal pieceworkSummary;

    @Excel(name = "ESG基本工资")
    @ExcelProperty(value = "ESG基本工资", order = 220)
    private BigDecimal esgBaseSalary;

    @Excel(name = "带薪假工资")
    @ExcelProperty(value = "带薪假工资", order = 230)
    private BigDecimal paidLeaveSalary;

    @Excel(name = "ESG加班工资")
    @ExcelProperty(value = "ESG加班工资", order = 240)
    private BigDecimal esgOvertimePay;

    @Excel(name = "计件考核")
    @ExcelProperty(value = "计件考核", order = 250)
    private BigDecimal pieceworkAssessment;

    @Excel(name = "工资总额")
    @ExcelProperty(value = "工资总额", order = 260)
    private BigDecimal totalSalary;

    @Excel(name = "应发合计")
    @ExcelProperty(value = "应发合计", order = 270)
    private BigDecimal totalAmountDue;

    @Excel(name = "个税")
    @ExcelProperty(value = "个税", order = 280)
    private BigDecimal individualIncomeTax;

    @Excel(name = "宿舍费")
    @ExcelProperty(value = "宿舍费", order = 290)
    private BigDecimal dormitoryFee;

    @Excel(name = "行政考核扣")
    @ExcelProperty(value = "行政考核扣", order = 300)
    private BigDecimal administrativeEvaluationDeduction;

    @Excel(name = "实发工资")
    @ExcelProperty(value = "实发工资", order = 310)
    private BigDecimal netSalary;

    @Excel(name = "银行账号")
    @ExcelProperty(value = "银行账号", order = 320)
    private String bankAccountNumber;

    @Excel(name = "签名")
    @ExcelProperty(value = "签名", order = 330)
    private String signature;


}
