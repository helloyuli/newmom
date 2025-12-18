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
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/** 
* @Description: 产量汇总分析返回VO
*/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "产量汇总分析返回VO")
public class YieldSummaryMonthRankingGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "效率排名")
    transient List<YieldSummaryAnalysisGetVo> efficiencyRanking;

    @Schema(description = "工时排名")
    transient List<YieldSummaryAnalysisGetVo> workHoursRanking;

}
