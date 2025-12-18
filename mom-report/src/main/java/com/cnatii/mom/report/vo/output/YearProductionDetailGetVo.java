package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
@Schema(description = "年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据VO")
public class YearProductionDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "主表id")
    private String reportYearProductionId;

    @Schema(description = "数据")
    private BigDecimal data;

    @Schema(description = "日期")
    private LocalDate day;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;


}
