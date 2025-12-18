package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
@Schema(description = "人力考勤表VO")
public class AttendanceRecordQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "排序号")
    private Integer sortNumber;

    @Schema(description = "工号")
    private String workNo;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "工号姓名组合字段")
    private String workNoName;

    @Schema(description = "月份")
    private String month;

    @Schema(description = "入厂日期")
    private LocalDate entryDate;

    @Schema(description = "标记日期")
    private LocalDate markDate;

    @Schema(description = "标记类别")
    private String markCategory;

    @Schema(description = "性别")
    private String gender;

    @Schema(description = "部门全称")
    private String departmentFullName;

    @Schema(description = "部门")
    private String department;

    @Schema(description = "职称")
    private String title;

    @Schema(description = "工作日迟到(分)")
    private BigDecimal workdayLateMinutes;

    @Schema(description = "工作日迟到(次)")
    private BigDecimal workdayLateTimes;

    @Schema(description = "周末及法定迟到(分)")
    private BigDecimal weekendStatutoryLateMinutes;

    @Schema(description = "周末及法定迟到(次)")
    private BigDecimal weekendStatutoryLateTimes;

    @Schema(description = "工作日早退(分)")
    private BigDecimal workdayEarlyLeaveMinutes;

    @Schema(description = "工作日早退(次)")
    private BigDecimal workdayEarlyLeaveTimes;

    @Schema(description = "周末及法定早退(分)")
    private BigDecimal weekendStatutoryEarlyLeaveMinutes;

    @Schema(description = "周末及法定早退(次)")
    private BigDecimal weekendStatutoryEarlyLeaveTimes;

    @Schema(description = "工作日漏卡(次)")
    private BigDecimal workdayMissCardTimes;

    @Schema(description = "工作日漏卡(天)")
    private BigDecimal workdayMissCardDays;

    @Schema(description = "周末及法定漏卡(次)")
    private BigDecimal weekendStatutoryMissCardTimes;

    @Schema(description = "周末及法定漏卡(天)")
    private BigDecimal weekendStatutoryMissCardDays;

    @Schema(description = "旷工(次)")
    private BigDecimal absenceTimes;

    @Schema(description = "请假(事假)")
    private BigDecimal leavePersonal;

    @Schema(description = "请假(丧假)")
    private BigDecimal leaveBereavement;

    @Schema(description = "请假(病假)")
    private BigDecimal leaveSick;

    @Schema(description = "请假(工伤假)")
    private BigDecimal leaveWorkInjury;

    @Schema(description = "请假(陪产假)")
    private BigDecimal leaveMaternity;

    @Schema(description = "请假(产假-已参保)")
    private BigDecimal leaveMaternityInsured;

    @Schema(description = "工作日补卡(次)")
    private BigDecimal workdayMakeupCardTimes;

    @Schema(description = "周末及法定补卡(次)")
    private BigDecimal weekendStatutoryMakeupCardTimes;

    @Schema(description = "工作日应出勤(天)")
    private BigDecimal workdaysExpected;

    @Schema(description = "工作日出勤(天)")
    private BigDecimal workdaysActual;

    @Schema(description = "周末及法定出勤(天)")
    private BigDecimal weekendStatutoryWorkDays;

    @Schema(description = "基本工时(时)")
    private BigDecimal basicWorkingHours;

    @Schema(description = "带薪假工时(时)")
    private BigDecimal paidLeaveHours;

    @Schema(description = "法定休班工时(时)")
    private BigDecimal statutoryHolidayHours;

    @Schema(description = "工作日加班(时)")
    private BigDecimal weekdayOvertimeHours;

    @Schema(description = "周末加班(时)")
    private BigDecimal weekendOvertimeHours;

    @Schema(description = "法定加班(时)")
    private BigDecimal statutoryOvertimeHours;

    @Schema(description = "调休定额(时)")
    private BigDecimal compensatoryLeaveHours;

    @Schema(description = "旷工(天)")
    private BigDecimal absenceDays;

    @Schema(description = "倒推出勤(天)")
    private BigDecimal backdatedAttendanceDays;

    @Schema(description = "排班应出勤(天)")
    private BigDecimal scheduledWorkDaysExpected;

    @Schema(description = "实际出勤(天)")
    private BigDecimal actualWorkDays;

    @Schema(description = "导入日期")
    private String importDate;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
