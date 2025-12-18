package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
@Schema(description = "班组部门-日历设置表VO")
public class CalendarSettingDeptGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "日历设置主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "日历设置主键")
    private String dataCalendarSettingId;

    @Schema(description = "班组部门主键")
    private String accountDeptId;

    @Schema(description = "阳历日期")
    private LocalDate solarCalendarTime;

    @Schema(description = "工作上班状态(0-上班 1-假期  默认0)")
    private Boolean workStatus;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


    @Schema(description = "上班开始时间")
    private LocalTime workStartTime;

    @Schema(description = "上班结束时间")
    private LocalTime workEndTime;
    @Schema(description = "工作时长")
    private Integer workTime;
}
