package com.cnatii.mom.common.data.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
public class CalendarSettingQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 日历设置主键
     */
    private String id;

    /**
     * 日历设置主键列表
     */
    private List<String> idList;

    /**
     * 阳历日期
     */
    private LocalDate solarCalendarTime;

    /**
     * 开始查询 - 截止查询时间
     */
    private LocalDate startSolarCalendarTime;
    private LocalDate endSolarCalendarTime;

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
     * 精准匹配
     */
    private String eqChineseMonth;

    /**
     * 农历月称呼（中文，例如二月，腊月，或者润正月）
     */
    private String chineseMonthName;
    /**
     * 精准匹配
     */
    private String eqChineseMonthName;

    /**
     * 农历日 如:初一
     */
    private String chineseDayName;
    /**
     * 精准匹配
     */
    private String eqChineseDayName;

    /**
     * 标准的日期格式来表示农历日期
     */
    private String chineseCalendar;

    /**
     * 节气 如:立夏
     */
    private String term;
    /**
     * 精准匹配
     */
    private String eqTerm;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
