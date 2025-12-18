package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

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
@Schema(description = "更新班组部门-日历设置表VO")
public class CalendarSettingDeptPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "日历设置主键")
    @NotBlank(message = "日历设置主键不能为空")
    private String id;

    @Schema(description = "日历设置主键")
    private String dataCalendarSettingId;

    @Schema(description = "班组部门主键")
    private String accountDeptId;

    @Schema(description = "阳历日期")
    private LocalDate solarCalendarTime;

//    @Schema(description = "工作上班状态(0-上班 1-假期  默认0)")
//    private Boolean workStatus;

    @Schema(description = "工作上班状态( 0-上班 1-假期  默认0  ---> 使用字符串拼接)")
    @NotBlank(message = "工作上班状态不能为空")
    private String workStatusStr;

    @Schema(description = "上班开始时间")
    private LocalTime workStartTime;

    @Schema(description = "上班结束时间")
    private LocalTime workEndTime;
}
