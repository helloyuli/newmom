package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 日历设置表VO
 * </p>
 *
 * @author hcy
 * @since 2024-01-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "日历设置表VO")
public class CalendarSettingGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "日历设置主键")
    private String id;


    @Schema(description = "阳历日期")
    private LocalDate solarCalendarTime;

    @Schema(description = "工作上班状态(0-上班 1-假期  默认0)")
    private Boolean workStatus;

    @Schema(description = "工作上班状态( 0-上班 1-假期  默认0  ---> 使用字符串拼接)")
    private String workStatusStr;

    @Schema(description = "农历年份 数字 如 2024")
    private Integer chineseYearNum;

    @Schema(description = "农历月份 数字 如 1")
    private Integer chineseMonthNum;

    @Schema(description = "农历日 数字 如 1")
    private Integer chineseDayNum;

//    @Schema(description = "是否闰月(0-否 1-是  默认0)")
//    private Boolean leapMonthStatus;

    @Schema(description = "农历月份（中文，例如二月，十二月，或者润一月）")
    private String chineseMonth;

    @Schema(description = "农历月称呼（中文，例如二月，腊月，或者润正月）")
    private String chineseMonthName;

    @Schema(description = "农历日 如:初一")
    private String chineseDayName;
    /**
     * 标准的日期格式来表示农历日期
     */
    @Schema(description = "标准的日期格式来表示农历日期")
    private String chineseCalendar;

    @Schema(description = "节气 如:立夏")
    private String term;

}
