package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * VO
 * </p>
 *
 * @author sxm
 * @since 2024-04-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增VO")
public class YearProductionPostVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "租户号")
    private String tenantId;
    @Schema(description = "报表类型，详见reportType枚举")
    @NotNull(message = "报表类型，详见reportType枚举不能为空")
    private Integer reportType;

    @Schema(description = "年份")
    @NotNull(message = "年份不能为空")
    private Integer year;

    @Schema(description = "月份")
    @NotNull(message = "月份不能为空")
    private Integer month;

    @Schema(description = "课室，详见classRoom枚举")
    @NotNull(message = "课室，详见classRoom枚举不能为空")
    private Integer classRoom;

}
