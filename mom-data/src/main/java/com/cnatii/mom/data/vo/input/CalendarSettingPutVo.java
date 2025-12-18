package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
@Schema(description = "更新日历设置表VO")
public class CalendarSettingPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "日历设置主键")
    @NotBlank(message = "日历设置主键不能为空")
    private String id;

    @Schema(description = "工作上班状态( 0-上班 1-假期  默认0  ---> 使用字符串拼接)")
    @NotBlank(message = "工作上班状态不能为空")
    private String workStatusStr;
//
//    @Schema(description = "工作上班状态(0-上班 1-假期  默认0)")
//    private Boolean workStatus;


}
