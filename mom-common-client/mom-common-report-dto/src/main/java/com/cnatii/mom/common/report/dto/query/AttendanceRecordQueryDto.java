package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
 * 人力考勤表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AttendanceRecordQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 排序号
     */
    private Integer sortNumber;

    /**
     * 工号
     */
    private String workNo;


    /**
     * 姓名
     */
    private String name;

    /**
     * 工号姓名组合字段
     * */
    private String workNoName;

    /**
     * 月份
     */
    private String month;


    /**
     * 入厂日期
     */
    private LocalDate entryDate;

    /**
     * 标记日期
     */
    private LocalDate markDate;

    /**
     * 标记类别
     */
    private String markCategory;


    /**
     * 性别
     */
    private String gender;


    /**
     * 部门全称
     */
    private String departmentFullName;


    /**
     * 部门
     */
    private String department;


    /**
     * 职称
     */
    private String title;


    /**
     * 工作日迟到(分)
     */
    private BigDecimal workdayLateMinutes;

    /**
     * 工作日迟到(次)
     */
    private BigDecimal workdayLateTimes;

    /**
     * 周末及法定迟到(分)
     */
    private BigDecimal weekendStatutoryLateMinutes;

    /**
     * 周末及法定迟到(次)
     */
    private BigDecimal weekendStatutoryLateTimes;

    /**
     * 工作日早退(分)
     */
    private BigDecimal workdayEarlyLeaveMinutes;

    /**
     * 工作日早退(次)
     */
    private BigDecimal workdayEarlyLeaveTimes;

    /**
     * 周末及法定早退(分)
     */
    private BigDecimal weekendStatutoryEarlyLeaveMinutes;

    /**
     * 周末及法定早退(次)
     */
    private BigDecimal weekendStatutoryEarlyLeaveTimes;

    /**
     * 工作日漏卡(次)
     */
    private BigDecimal workdayMissCardTimes;

    /**
     * 工作日漏卡(天)
     */
    private BigDecimal workdayMissCardDays;

    /**
     * 周末及法定漏卡(次)
     */
    private BigDecimal weekendStatutoryMissCardTimes;

    /**
     * 周末及法定漏卡(天)
     */
    private BigDecimal weekendStatutoryMissCardDays;

    /**
     * 旷工(次)
     */
    private BigDecimal absenceTimes;

    /**
     * 请假(事假)
     */
    private BigDecimal leavePersonal;

    /**
     * 请假(丧假)
     */
    private BigDecimal leaveBereavement;

    /**
     * 请假(病假)
     */
    private BigDecimal leaveSick;

    /**
     * 请假(工伤假)
     */
    private BigDecimal leaveWorkInjury;

    /**
     * 请假(陪产假)
     */
    private BigDecimal leaveMaternity;

    /**
     * 请假(产假-已参保)
     */
    private BigDecimal leaveMaternityInsured;

    /**
     * 工作日补卡(次)
     */
    private BigDecimal workdayMakeupCardTimes;

    /**
     * 周末及法定补卡(次)
     */
    private BigDecimal weekendStatutoryMakeupCardTimes;

    /**
     * 工作日应出勤(天)
     */
    private BigDecimal workdaysExpected;

    /**
     * 工作日出勤(天)
     */
    private BigDecimal workdaysActual;

    /**
     * 周末及法定出勤(天)
     */
    private BigDecimal weekendStatutoryWorkDays;

    /**
     * 基本工时(时)
     */
    private BigDecimal basicWorkingHours;

    /**
     * 带薪假工时(时)
     */
    private BigDecimal paidLeaveHours;

    /**
     * 法定休班工时(时)
     */
    private BigDecimal statutoryHolidayHours;

    /**
     * 工作日加班(时)
     */
    private BigDecimal weekdayOvertimeHours;

    /**
     * 周末加班(时)
     */
    private BigDecimal weekendOvertimeHours;

    /**
     * 法定加班(时)
     */
    private BigDecimal statutoryOvertimeHours;

    /**
     * 调休定额(时)
     */
    private BigDecimal compensatoryLeaveHours;

    /**
     * 旷工(天)
     */
    private BigDecimal absenceDays;

    /**
     * 倒推出勤(天)
     */
    private BigDecimal backdatedAttendanceDays;

    /**
     * 排班应出勤(天)
     */
    private BigDecimal scheduledWorkDaysExpected;

    /**
     * 实际出勤(天)
     */
    private BigDecimal actualWorkDays;

    /**
     * 导入日期
     */
    private String importDate;

    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;


    /**
     * 修改人
     */
    private String updater;


    /**
     * 修改人名称
     */
    private String updateName;


    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
