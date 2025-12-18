package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增日历设置表VO")
public class CalendarSettingPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "阳历日期")
    @NotNull(message = "阳历日期不能为空")
    private LocalDate solarCalendarTime;

    @Schema(description = "工作上班状态(0-上班 1-假期  默认0)")
    @NotNull(message = "工作上班状态(0-上班 1-假期  默认0)不能为空")
    private Boolean workStatus;

    @Schema(description = "农历年份 数字 如 2024")
    @NotNull(message = "农历年份 数字 如 2024不能为空")
    private Integer chineseYearNum;

    @Schema(description = "农历月份 数字 如 1")
    @NotNull(message = "农历月份 数字 如 1不能为空")
    private Integer chineseMonthNum;

    @Schema(description = "农历日 数字 如 1")
    @NotNull(message = "农历日 数字 如 1不能为空")
    private Integer chineseDayNum;

    @Schema(description = "是否闰月(0-否 1-是  默认0)")
    @NotNull(message = "是否闰月(0-否 1-是  默认0)不能为空")
    private Boolean leapMonthStatus;

    @Schema(description = "农历月份（中文，例如二月，十二月，或者润一月）")
    @NotBlank(message = "农历月份（中文，例如二月，十二月，或者润一月）不能为空")
    private String chineseMonth;

    @Schema(description = "农历月称呼（中文，例如二月，腊月，或者润正月）")
    @NotBlank(message = "农历月称呼（中文，例如二月，腊月，或者润正月）不能为空")
    private String chineseMonthName;

    @Schema(description = "农历日 如:初一")
    @NotBlank(message = "农历日 如:初一不能为空")
    private String chineseDayName;

    /**
     * 标准的日期格式来表示农历日期
     */
    private String chineseCalendar;

    @Schema(description = "节气 如:立夏")
    @NotBlank(message = "节气 如:立夏不能为空")
    private String term;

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
