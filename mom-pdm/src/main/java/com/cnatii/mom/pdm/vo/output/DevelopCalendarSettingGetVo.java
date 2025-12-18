package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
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
@Schema(description = "日历设置关联班组上班VO")
public class DevelopCalendarSettingGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "日历设置主键")
    private String dataCalendarSettingId;


    @Schema(description = "阳历日期")
    private LocalDate solarCalendarTime;


    @Schema(description = "款式列表")
    private transient List<HashMap<String,String>> modelCodeList;



}
