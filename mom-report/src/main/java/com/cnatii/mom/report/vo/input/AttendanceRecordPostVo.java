package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 人力考勤表VO
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增人力考勤表VO")
public class AttendanceRecordPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "排序号")
    @NotNull(message = "排序号不能为空")
    private Integer sortNumber;

    @Schema(description = "工号")
    @NotBlank(message = "工号不能为空")
    private String workNo;

    @Schema(description = "姓名")
    @NotBlank(message = "姓名不能为空")
    private String name;

    @Schema(description = "月份")
    @NotBlank(message = "月份不能为空")
    private String month;

    @Schema(description = "入厂日期")
    @NotNull(message = "入厂日期不能为空")
    private LocalDate entryDate;

    @Schema(description = "标记日期")
    @NotNull(message = "标记日期不能为空")
    private LocalDate markDate;

    @Schema(description = "标记类别")
    @NotBlank(message = "标记类别不能为空")
    private String markCategory;

    @Schema(description = "性别")
    @NotBlank(message = "性别不能为空")
    private String gender;

    @Schema(description = "部门全称")
    @NotBlank(message = "部门全称不能为空")
    private String departmentFullName;

    @Schema(description = "部门")
    @NotBlank(message = "部门不能为空")
    private String department;

    @Schema(description = "职称")
    @NotBlank(message = "职称不能为空")
    private String title;

    @Schema(description = "工作日迟到(分)")
    @NotNull(message = "工作日迟到(分)不能为空")
    private BigDecimal workdayLateMinutes;

    @Schema(description = "工作日迟到(次)")
    @NotNull(message = "工作日迟到(次)不能为空")
    private BigDecimal workdayLateTimes;

    @Schema(description = "周末及法定迟到(分)")
    @NotNull(message = "周末及法定迟到(分)不能为空")
    private BigDecimal weekendStatutoryLateMinutes;

    @Schema(description = "周末及法定迟到(次)")
    @NotNull(message = "周末及法定迟到(次)不能为空")
    private BigDecimal weekendStatutoryLateTimes;

    @Schema(description = "工作日早退(分)")
    @NotNull(message = "工作日早退(分)不能为空")
    private BigDecimal workdayEarlyLeaveMinutes;

    @Schema(description = "工作日早退(次)")
    @NotNull(message = "工作日早退(次)不能为空")
    private BigDecimal workdayEarlyLeaveTimes;

    @Schema(description = "周末及法定早退(分)")
    @NotNull(message = "周末及法定早退(分)不能为空")
    private BigDecimal weekendStatutoryEarlyLeaveMinutes;

    @Schema(description = "周末及法定早退(次)")
    @NotNull(message = "周末及法定早退(次)不能为空")
    private BigDecimal weekendStatutoryEarlyLeaveTimes;

    @Schema(description = "工作日漏卡(次)")
    @NotNull(message = "工作日漏卡(次)不能为空")
    private BigDecimal workdayMissCardTimes;

    @Schema(description = "工作日漏卡(天)")
    @NotNull(message = "工作日漏卡(天)不能为空")
    private BigDecimal workdayMissCardDays;

    @Schema(description = "周末及法定漏卡(次)")
    @NotNull(message = "周末及法定漏卡(次)不能为空")
    private BigDecimal weekendStatutoryMissCardTimes;

    @Schema(description = "周末及法定漏卡(天)")
    @NotNull(message = "周末及法定漏卡(天)不能为空")
    private BigDecimal weekendStatutoryMissCardDays;

    @Schema(description = "旷工(次)")
    @NotNull(message = "旷工(次)不能为空")
    private BigDecimal absenceTimes;

    @Schema(description = "请假(事假)")
    @NotNull(message = "请假(事假)不能为空")
    private BigDecimal leavePersonal;

    @Schema(description = "请假(丧假)")
    @NotNull(message = "请假(丧假)不能为空")
    private BigDecimal leaveBereavement;

    @Schema(description = "请假(病假)")
    @NotNull(message = "请假(病假)不能为空")
    private BigDecimal leaveSick;

    @Schema(description = "请假(工伤假)")
    @NotNull(message = "请假(工伤假)不能为空")
    private BigDecimal leaveWorkInjury;

    @Schema(description = "请假(陪产假)")
    @NotNull(message = "请假(陪产假)不能为空")
    private BigDecimal leaveMaternity;

    @Schema(description = "请假(产假-已参保)")
    @NotNull(message = "请假(产假-已参保)不能为空")
    private BigDecimal leaveMaternityInsured;

    @Schema(description = "工作日补卡(次)")
    @NotNull(message = "工作日补卡(次)不能为空")
    private BigDecimal workdayMakeupCardTimes;

    @Schema(description = "周末及法定补卡(次)")
    @NotNull(message = "周末及法定补卡(次)不能为空")
    private BigDecimal weekendStatutoryMakeupCardTimes;

    @Schema(description = "工作日应出勤(天)")
    @NotNull(message = "工作日应出勤(天)不能为空")
    private BigDecimal workdaysExpected;

    @Schema(description = "工作日出勤(天)")
    @NotNull(message = "工作日出勤(天)不能为空")
    private BigDecimal workdaysActual;

    @Schema(description = "周末及法定出勤(天)")
    @NotNull(message = "周末及法定出勤(天)不能为空")
    private BigDecimal weekendStatutoryWorkDays;

    @Schema(description = "基本工时(时)")
    @NotNull(message = "基本工时(时)不能为空")
    private BigDecimal basicWorkingHours;

    @Schema(description = "带薪假工时(时)")
    @NotNull(message = "带薪假工时(时)不能为空")
    private BigDecimal paidLeaveHours;

    @Schema(description = "法定休班工时(时)")
    @NotNull(message = "法定休班工时(时)不能为空")
    private BigDecimal statutoryHolidayHours;

    @Schema(description = "工作日加班(时)")
    @NotNull(message = "工作日加班(时)不能为空")
    private BigDecimal weekdayOvertimeHours;

    @Schema(description = "周末加班(时)")
    @NotNull(message = "周末加班(时)不能为空")
    private BigDecimal weekendOvertimeHours;

    @Schema(description = "法定加班(时)")
    @NotNull(message = "法定加班(时)不能为空")
    private BigDecimal statutoryOvertimeHours;

    @Schema(description = "调休定额(时)")
    @NotNull(message = "调休定额(时)不能为空")
    private BigDecimal compensatoryLeaveHours;

    @Schema(description = "旷工(天)")
    @NotNull(message = "旷工(天)不能为空")
    private BigDecimal absenceDays;

    @Schema(description = "倒推出勤(天)")
    @NotNull(message = "倒推出勤(天)不能为空")
    private BigDecimal backdatedAttendanceDays;

    @Schema(description = "排班应出勤(天)")
    @NotNull(message = "排班应出勤(天)不能为空")
    private BigDecimal scheduledWorkDaysExpected;

    @Schema(description = "实际出勤(天)")
    @NotNull(message = "实际出勤(天)不能为空")
    private BigDecimal actualWorkDays;

    @Schema(description = "导入日期")
    @NotNull(message = "导入日期不能为空")
    private String importDate;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
