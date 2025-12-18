package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 产量汇总分析查询VO
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产量汇总分析查询VO")
public class YieldSummaryAnalysisQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "日总结查询时间")
    private LocalDate dayDate;

    @Schema(description = "日总结查询时间区间")
    private List<LocalDate> dayDateList;

    @Schema(description = "科室")
    private String departmentCode;

    @Schema(description = "产线(班组)")
    private String lineId;

    @Schema(description = "产线id(班组)(多选)")
    private List<String> lineIdList;


    @Schema(description = "年")
    private Integer year;
    @Schema(description = "月")
    private Integer month;
    @Schema(description = "周")
    private Integer week;
    @Schema(description = "季度")
    private String quarterCode;


    @Schema(description = "类型(1、本周 2、上周  3、本月  4、上月)")
    private Integer type;
}
