package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 员工奖励处罚表导入导出对象
 *
 * @author WangY
 * @date 2024/09/23
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiEmployeeAwardPenalty {

    /**
     * 排序号
     */
    @Excel(name = "序号")
    @ExcelProperty(value = "序号", order = 10)
    private Integer sortNumber;


    /**
     * 工号
     */
    @Excel(name = "工 号")
    @ExcelProperty(value = "工号", order = 20)
    private String workNo;


    /**
     * 姓名
     */
    @Excel(name = "姓 名")
    @ExcelProperty(value = "姓名", order = 30)
    private String name;


    /**
     * 部门全称
     */
    @Excel(name = "部门全称")
    @ExcelProperty(value = "部门全称", order = 40)
    private String departmentFullName;


    /**
     * A001补退社保
     */
    @Excel(name = "A001补退社保")
    @ExcelProperty(value = "A001补退社保", order = 50)
    private BigDecimal a001SocialInsurance;


    /**
     * A002产值抽成
     */
    @Excel(name = "A002产值抽成")
    @ExcelProperty(value = "A002产值抽成", order = 60)
    private BigDecimal a002OutputValueCommission;


    /**
     * A003冲负数
     */
    @Excel(name = "A003冲负数")
    @ExcelProperty(value = "A003冲负数", order = 70)
    private BigDecimal a003NegativeNumber;


    /**
     * A004春节路费补贴
     */
    @Excel(name = "A004春节路费补贴")
    @ExcelProperty(value = "A004春节路费补贴", order = 80)
    private BigDecimal a004SpringFestivalTravel;


    /**
     * A005代事业部补贴
     */
    @Excel(name = "A005代事业部补贴")
    @ExcelProperty(value = "A005代事业部补贴", order = 90)
    private BigDecimal a005DepartmentalSubsidy;


    /**
     * A006带薪休假
     */
    @Excel(name = "A006带薪休假")
    @ExcelProperty(value = "A006带薪休假", order = 100)
    private BigDecimal a006PaidVacation;


    /**
     * A007返厂奖金
     */
    @Excel(name = "A007返厂奖金")
    @ExcelProperty(value = "A007返厂奖金", order = 110)
    private BigDecimal a007ReturnFactoryBonus;


    /**
     * A008房租补贴
     */
    @Excel(name = "A008房租补贴")
    @ExcelProperty(value = "A008房租补贴", order = 120)
    private BigDecimal a008RentalSubsidy;


    /**
     * A009工龄奖
     */
    @Excel(name = "A009工龄奖")
    @ExcelProperty(value = "A009工龄奖", order = 130)
    private BigDecimal a009SeniorityBonus;


    /**
     * A011婚假及丧假补贴
     */
    @Excel(name = "A011婚假及丧假补贴")
    @ExcelProperty(value = "A011婚假及丧假补贴", order = 140)
    private BigDecimal a011MarriageBereavementLeaveAllowance;


    /**
     * A012伙食补贴
     */
    @Excel(name = "A012伙食补贴")
    @ExcelProperty(value = "A012伙食补贴", order = 150)
    private BigDecimal a012MealAllowance;


    /**
     * A013绩效考核奖
     */
    @Excel(name = "A013绩效考核奖")
    @ExcelProperty(value = "A013绩效考核奖", order = 160)
    private BigDecimal a013PerformanceEvaluationAward;


    /**
     * A014技能津贴
     */
    @Excel(name = "A014技能津贴")
    @ExcelProperty(value = "A014技能津贴", order = 170)
    private BigDecimal a014SkillAllowance;


    /**
     * A015加班工资
     */
    @Excel(name = "A015加班工资")
    @ExcelProperty(value = "A015加班工资", order = 180)
    private BigDecimal a015OvertimePay;


    /**
     * A016满勤奖
     */
    @Excel(name = "A016满勤奖")
    @ExcelProperty(value = "A016满勤奖", order = 190)
    private BigDecimal a016FullAttendanceBonus;


    /**
     * A017年终奖金
     */
    @Excel(name = "A017年终奖金")
    @ExcelProperty(value = "A017年终奖金", order = 200)
    private BigDecimal a017YearEndBonus;


    /**
     * A018培训补贴
     */
    @Excel(name = "A018培训补贴")
    @ExcelProperty(value = "A018培训补贴", order = 210)
    private BigDecimal a018TrainingSubsidy;


    /**
     * A019尾牙补贴
     */
    @Excel(name = "A019尾牙补贴")
    @ExcelProperty(value = "A019尾牙补贴", order = 220)
    private BigDecimal a019TailToothSubsidy;


    /**
     * A020行政考核奖
     */
    @Excel(name = "A020行政考核奖")
    @ExcelProperty(value = "A020行政考核奖", order = 230)
    private BigDecimal a020AdministrativeEvaluationAward;


    /**
     * A021学费补贴
     */
    @Excel(name = "A021学费补贴")
    @ExcelProperty(value = "A021学费补贴", order = 240)
    private BigDecimal a021TuitionSubsidy;


    /**
     * A022招工奖励
     */
    @Excel(name = "A022招工奖励")
    @ExcelProperty(value = "A022招工奖励", order = 250)
    private BigDecimal a022RecruitmentReward;


    /**
     * A023工艺补贴
     */
    @Excel(name = "A023工艺补贴")
    @ExcelProperty(value = "A023工艺补贴", order = 260)
    private BigDecimal a023ProcessSubsidy;


    /**
     * A024出差补贴
     */
    @Excel(name = "A024出差补贴")
    @ExcelProperty(value = "A024出差补贴", order = 270)
    private BigDecimal a024BusinessTripSubsidy;


    /**
     * B001补料责任落实
     */
    @Excel(name = "B001补料责任落实")
    @ExcelProperty(value = "B001补料责任落实", order = 280)
    private BigDecimal b001MaterialResponsibility;


    /**
     * B002补领厂服成本
     */
    @Excel(name = "B002补领厂服成本")
    @ExcelProperty(value = "B002补领厂服成本", order = 290)
    private BigDecimal b002UniformCost;


    /**
     * B003冲负数责任落实
     */
    @Excel(name = "B003冲负数责任落实")
    @ExcelProperty(value = "B003冲负数责任落实", order = 300)
    private BigDecimal b003NegativeNumberResponsibility;


    /**
     * B004纯净水
     */
    @Excel(name = "B004纯净水")
    @ExcelProperty(value = "B004纯净水", order = 310)
    private BigDecimal b004PurifiedWaterCost;


    /**
     * B005代扣社会保险
     */
    @Excel(name = "B005代扣社会保险")
    @ExcelProperty(value = "B005代扣社会保险", order = 320)
    private BigDecimal b005SocialInsuranceWithheld;


    /**
     * B006代扣住房公积金
     */
    @Excel(name = "B006代扣住房公积金")
    @ExcelProperty(value = "B006代扣住房公积金", order = 330)
    private BigDecimal b006HousingFundWithheld;


    /**
     * B007固定餐
     */
    @Excel(name = "B007固定餐")
    @ExcelProperty(value = "B007固定餐", order = 340)
    private BigDecimal b007FixedMealCost;


    /**
     * B008绩效考核扣
     */
    @Excel(name = "B008绩效考核扣")
    @ExcelProperty(value = "B008绩效考核扣", order = 350)
    private BigDecimal b008PerformanceEvaluationDeduction;


    /**
     * B009考勤考核
     */
    @Excel(name = "B009考勤考核")
    @ExcelProperty(value = "B009考勤考核", order = 360)
    private BigDecimal b009AttendanceEvaluation;


    /**
     * B010扣预付工资
     */
    @Excel(name = "B010扣预付工资")
    @ExcelProperty(value = "B010扣预付工资", order = 370)
    private BigDecimal b010AdvanceSalaryDeduction;


    /**
     * B011宿舍费
     */
    @Excel(name = "B011宿舍费")
    @ExcelProperty(value = "B011宿舍费", order = 380)
    private BigDecimal b011DormitoryFee;


    /**
     * B012行政考核扣
     */
    @Excel(name = "B012行政考核扣")
    @ExcelProperty(value = "B012行政考核扣", order = 390)
    private BigDecimal b012AdministrativeEvaluationDeduction;


    /**
     * B013原残责任落实
     */
    @Excel(name = "B013原残责任落实")
    @ExcelProperty(value = "B013原残责任落实", order = 400)
    private BigDecimal b013DefectiveMaterialResponsibility;


    /**
     * 责任落实
     */
    @Excel(name = "责任落实")
    @ExcelProperty(value = "责任落实", order = 410)
    private String accountabilityImplementation;

}

