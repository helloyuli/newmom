package com.cnatii.mom.common.data.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 日历设置表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-01-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CalendarSettingModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 日历设置主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 阳历日期
     */
    private LocalDate solarCalendarTime;
    /**
     * 阳历年份 数字 如 2024
     */
    private Integer yearNum;

    /**
     * 阳历月份 数字 如 1
     */
    private Integer monthNum;

    /**
     * 阳历日 数字 如 1
     */
    private Integer dayNum;
    /**
     * 工作上班状态(0-上班 1-假期  默认0)
     */
    private Boolean workStatus;

    /**
     * 农历年份 数字 如 2024
     */
    private Integer chineseYearNum;

    /**
     * 农历月份 数字 如 1
     */
    private Integer chineseMonthNum;

    /**
     * 农历日 数字 如 1
     */
    private Integer chineseDayNum;

    /**
     * 是否闰月(0-否 1-是  默认0)
     */
    private Boolean leapMonthStatus;

    /**
     * 农历月份（中文，例如二月，十二月，或者润一月）
     */
    private String chineseMonth;

    /**
     * 农历月称呼（中文，例如二月，腊月，或者润正月）
     */
    private String chineseMonthName;

    /**
     * 农历日 如:初一
     */
    private String chineseDayName;

    /**
     * 标准的日期格式来表示农历日期
     */
    private String chineseCalendar;

    /**
     * 节气 如:立夏
     */
    private String term;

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

}
