package com.cnatii.mom.pdm.vo.output;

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
@Schema(description = "开发日历VO")
public class DevelopCalendarGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "开发日历主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "日历设置主键")
    private String dataCalendarSettingId;

    @Schema(description = "阳历日期")
    private LocalDate solarCalendarTime;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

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


}
