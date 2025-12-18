package com.cnatii.mom.pdm.vo.input;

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
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 开发日历VO
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增开发日历VO")
public class DevelopCalendarPostVo implements Serializable {

    private static final long serialVersionUID = 1L;



    @Schema(description = "日历设置主键")
    @NotBlank(message = "日历设置主键不能为空")
    private String dataCalendarSettingId;

    @Schema(description = "阳历日期")
    @NotNull(message = "阳历日期不能为空")
    private LocalDate solarCalendarTime;

    @Schema(description = "款式列表")
    private transient List<HashMap<String, String>> modelCodeList;

}
