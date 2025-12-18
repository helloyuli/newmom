package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 班组部门-日历设置表VO
 * </p>
 *
 * @author hcy
 * @since 2024-01-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增班组部门-日历设置表VO")
public class CalendarSettingDeptPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "班组部门-日历设置表主键")
    private String calendarSettingDeptId;

    @Schema(description = "日历设置主键")
    @NotBlank(message = "日历设置主键不能为空")
    private String dataCalendarSettingId;

    @Schema(description = "班组部门主键")
    @NotBlank(message = "班组部门主键不能为空")
    private String accountDeptId;

    @Schema(description = "阳历日期")
    @NotNull(message = "阳历日期不能为空")
    private LocalDate solarCalendarTime;

    @Schema(description = "工作上班状态( 0-上班 1-假期  默认0  ---> 使用字符串拼接)")
    @NotBlank(message = "工作上班状态不能为空")
    private String workStatusStr;

//    @Schema(description = "工作上班状态(0-上班 1-假期  默认0)")
//    @NotNull(message = "工作上班状态(0-上班 1-假期  默认0)不能为空")
//    private Boolean workStatus;

    @Schema(description = "工作时间段的code(1=> 8:00-21:10,时长11小时;  2=>8:00-20:10,时长10小时; 3=> 8：00-17:30,时长8个小时)")
    @NotNull(message = "上班时间段不能为空")
    private Integer timeCode;
}
