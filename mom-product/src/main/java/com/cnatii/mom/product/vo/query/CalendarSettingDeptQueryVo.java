package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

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
public class CalendarSettingDeptQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "班组部门主键")
    private String accountDeptId;


    @Schema(description = "阳历日期")
    private LocalDate solarCalendarTime;
    /**
     * 阳历年份 数字 如 2024
     */
    @Schema(description = "阳历年份 数字 如 2024")
    private Integer yearNum;

    /**
     * 阳历月份 数字 如 1
     */
    @Schema(description = "阳历月份 数字 如 1")
    private Integer monthNum;

    /**
     * 阳历日 数字 如 1
     */
    @Schema(description = "阳历日 数字 如 1")
    private Integer dayNum;

    /**
     * 车缝班组主键(产线主键)
     */
    @Schema(description = "车缝班组主键(产线主键)")
    private String hangerLineId;

    /**
     * 部门上班时间区间
     */
    @Schema(description = "开始和结束")
    private List<LocalDate> deptWorkDateInterval;

    @Schema(description = "上班开始时间")
    private LocalTime workStartTime;

    @Schema(description = "上班结束时间")
    private LocalTime workEndTime;
}
