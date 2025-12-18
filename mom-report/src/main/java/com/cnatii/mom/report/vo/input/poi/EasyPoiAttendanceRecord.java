package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 人力考勤表导入导出对象
 *
 * @author WangY
 * @date 2024/09/23
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiAttendanceRecord {

    @Excel(name = "序号")
    @ExcelProperty(value = "序号", order = 10)
    private Integer sortNumber;

    @Excel(name = "工号")
    @ExcelProperty(value = "工号", order = 20)
    private String workNo;

    @Excel(name = "姓名")
    @ExcelProperty(value = "姓名", order = 30)
    private String name;

    @Excel(name = "月份")
    @ExcelProperty(value = "月份", order = 40)
    private String month;

    @Excel(name = "入厂日期")
    @ExcelProperty(value = "入厂日期", order = 50)
    private LocalDate entryDate;

    @Excel(name = "标记日期")
    @ExcelProperty(value = "标记日期", order = 60)
    private LocalDate markDate;

    @Excel(name = "标记类别")
    @ExcelProperty(value = "标记类别", order = 70)
    private String markCategory;

    @Excel(name = "性别")
    @ExcelProperty(value = "性别", order = 80)
    private String gender;

    @Excel(name = "部门全称")
    @ExcelProperty(value = "部门全称", order = 90)
    private String departmentFullName;

    @Excel(name = "部门")
    @ExcelProperty(value = "部门", order = 100)
    private String department;

    @Excel(name = "职称")
    @ExcelProperty(value = "职称", order = 110)
    private String title;

    @Excel(name = "工作日\r迟到(分)")
    @ExcelProperty(value = "工作日迟到(分)", order = 120)
    private BigDecimal workdayLateMinutes;

    @Excel(name = "工作日\r迟到(次)")
    @ExcelProperty(value = "工作日迟到(次)", order = 130)
    private BigDecimal workdayLateTimes;

    @Excel(name = "周末及法定\r迟到(分)")
    @ExcelProperty(value = "周末及法定迟到(分)", order = 140)
    private BigDecimal weekendStatutoryLateMinutes;

    @Excel(name = "周末及法定\r迟到(次)")
    @ExcelProperty(value = "周末及法定迟到(次)", order = 150)
    private BigDecimal weekendStatutoryLateTimes;

    @Excel(name = "工作日\r早退(分)")
    @ExcelProperty(value = "工作日早退(分)", order = 160)
    private BigDecimal workdayEarlyLeaveMinutes;

    @Excel(name = "工作日\r早退(次)")
    @ExcelProperty(value = "工作日早退(次)", order = 170)
    private BigDecimal workdayEarlyLeaveTimes;

    @Excel(name = "周末及法定\r早退(分)")
    @ExcelProperty(value = "周末及法定早退(分)", order = 180)
    private BigDecimal weekendStatutoryEarlyLeaveMinutes;

    @Excel(name = "周末及法定\r早退(次)")
    @ExcelProperty(value = "周末及法定早退(次)", order = 190)
    private BigDecimal weekendStatutoryEarlyLeaveTimes;

    @Excel(name = "工作日\r漏卡(次)")
    @ExcelProperty(value = "工作日漏卡(次)", order = 200)
    private BigDecimal workdayMissCardTimes;

    @Excel(name = "工作日\r漏卡(天)")
    @ExcelProperty(value = "工作日漏卡(天)", order = 210)
    private BigDecimal workdayMissCardDays;

    @Excel(name = "周末及法定\r漏卡(次)")
    @ExcelProperty(value = "周末及法定漏卡(次)", order = 220)
    private BigDecimal weekendStatutoryMissCardTimes;

    @Excel(name = "周末及法定\r漏卡(天)")
    @ExcelProperty(value = "周末及法定漏卡(天)", order = 230)
    private BigDecimal weekendStatutoryMissCardDays;

    @Excel(name = "旷工(次)")
    @ExcelProperty(value = "旷工(次)", order = 240)
    private BigDecimal absenceTimes;

    @Excel(name = "请假\r(事假)")
    @ExcelProperty(value = "请假(事假)", order = 250)
    private BigDecimal leavePersonal;

    @Excel(name = "请假\r(丧假)")
    @ExcelProperty(value = "请假(丧假)", order = 260)
    private BigDecimal leaveBereavement;

    @Excel(name = "请假\r(病假)")
    @ExcelProperty(value = "请假(病假)", order = 270)
    private BigDecimal leaveSick;

    @Excel(name = "请假\r(工伤假)")
    @ExcelProperty(value = "请假(工伤假)", order = 280)
    private BigDecimal leaveWorkInjury;

    @Excel(name = "请假\r(陪产假)")
    @ExcelProperty(value = "请假(陪产假)", order = 290)
    private BigDecimal leaveMaternity;

    @Excel(name = "请假\r(产假-已参保)")
    @ExcelProperty(value = "请假(产假-已参保)", order = 300)
    private BigDecimal leaveMaternityInsured;

    @Excel(name = "工作日\r补卡(次)")
    @ExcelProperty(value = "工作日补卡(次)", order = 310)
    private BigDecimal workdayMakeupCardTimes;

    @Excel(name = "周末及法定\r补卡(次)")
    @ExcelProperty(value = "周末及法定补卡(次)", order = 320)
    private BigDecimal weekendStatutoryMakeupCardTimes;

    @Excel(name = "工作日\r应出勤(天)")
    @ExcelProperty(value = "工作日应出勤(天)", order = 330)
    private BigDecimal workdaysExpected;

    @Excel(name = "工作日\r出勤(天)")
    @ExcelProperty(value = "工作日出勤(天)", order = 340)
    private BigDecimal workdaysActual;

    @Excel(name = "周末及法定\r出勤(天)")
    @ExcelProperty(value = "周末及法定出勤(天)", order = 350)
    private BigDecimal weekendStatutoryWorkDays;

    @Excel(name = "基本工时\r(时)")
    @ExcelProperty(value = "基本工时(时)", order = 360)
    private BigDecimal basicWorkingHours;

    @Excel(name = "带薪假工时\r(时)")
    @ExcelProperty(value = "带薪假工时(时)", order = 370)
    private BigDecimal paidLeaveHours;

    @Excel(name = "法定休班工时\r(时)")
    @ExcelProperty(value = "法定休班工时(时)", order = 380)
    private BigDecimal statutoryHolidayHours;

    @Excel(name = "工作日\r加班(时)")
    @ExcelProperty(value = "工作日加班(时)", order = 390)
    private BigDecimal weekdayOvertimeHours;

    @Excel(name = "周末\r加班(时)")
    @ExcelProperty(value = "周末加班(时)", order = 400)
    private BigDecimal weekendOvertimeHours;

    @Excel(name = "法定\r加班(时)")
    @ExcelProperty(value = "法定加班(时)", order = 410)
    private BigDecimal statutoryOvertimeHours;

    @Excel(name = "调休定额\r(时)")
    @ExcelProperty(value = "调休定额(时)", order = 420)
    private BigDecimal compensatoryLeaveHours;

    @Excel(name = "旷工(天)")
    @ExcelProperty(value = "旷工(天)", order = 430)
    private BigDecimal absenceDays;

    @Excel(name = "倒推出勤(天)")
    @ExcelProperty(value = "倒推出勤(天)", order = 440)
    private BigDecimal backdatedAttendanceDays;

    @Excel(name = "排班\r应出勤(天)")
    @ExcelProperty(value = "排班应出勤(天)", order = 450)
    private BigDecimal scheduledWorkDaysExpected;

    @Excel(name = "实际\r出勤(天)")
    @ExcelProperty(value = "实际出勤(天)", order = 460)
    private BigDecimal actualWorkDays;


}
