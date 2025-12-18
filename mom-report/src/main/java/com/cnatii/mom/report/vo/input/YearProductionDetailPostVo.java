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
import java.time.LocalDate;

/**
 * <p>
 * 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据VO
 * </p>
 *
 * @author sxm
 * @since 2024-04-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据VO")
public class YearProductionDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "主表id")
    @NotBlank(message = "主表id不能为空")
    private String reportYearProductionId;

    @Schema(description = "数据")
    @NotNull(message = "数据不能为空")
    private BigDecimal data;

    @Schema(description = "日期")
    @NotNull(message = "日期不能为空")
    private LocalDate day;

}
