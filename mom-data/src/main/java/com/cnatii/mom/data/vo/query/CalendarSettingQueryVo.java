package com.cnatii.mom.data.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
public class CalendarSettingQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;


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

    @Schema(description = "工作上班状态(0-上班 1-假期  默认0)")
    private Boolean workStatus;

}
