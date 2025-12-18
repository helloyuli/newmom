package com.cnatii.mom.report.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.ProductionModelQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldAnalysisInfoQueryDto;
import com.cnatii.mom.report.vo.output.*;
import com.cnatii.mom.report.vo.query.YieldSummaryAnalysisQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.List;

/**
 * 产量汇总分析
 */
public interface YieldSummaryAnalysisService {


    /**
     * 日总结-科室汇总
     *
     * @param queryVo
     * @return
     */
    List<YieldSummaryAnalysisGetVo> daySummaryDepartment(YieldSummaryAnalysisQueryVo queryVo);

    /**
     * 日总结-产线汇总
     *
     * @param queryVo
     * @return
     */
    List<YieldSummaryAnalysisGetVo> daySummaryLine(YieldSummaryAnalysisQueryVo queryVo);

    /**
     * 周总结-科室汇总
     *
     * @param queryVo
     * @return
     */
    List<YieldSummaryAnalysisGetVo> weekSummaryDepartment(YieldSummaryAnalysisQueryVo queryVo);

    /**
     * 周总结-产线汇总
     *
     * @param queryVo
     * @return
     */
    List<YieldSummaryAnalysisGetVo> weekSummaryLine(YieldSummaryAnalysisQueryVo queryVo);

    /**
     * 月总结-科室汇总
     *
     * @param queryVo
     * @return
     */
    List<YieldSummaryAnalysisGetVo> monthSummaryDepartment(YieldSummaryAnalysisQueryVo queryVo);

    /**
     * 月总结-效率、工时汇总排名
     * @param queryVo
     * @return
     */
    YieldSummaryMonthRankingGetVo monthSummaryEfficiencyAndWorkHours(YieldSummaryAnalysisQueryVo queryVo);


    /**
     * 周分析-科室分析
     *
     * @param queryVo
     * @return
     */
    List<YieldDepartmentAnalysisGetVo> weekAndMonthDepartmentAnalysis(YieldSummaryAnalysisQueryVo queryVo);

    /**
     * 生产周报-季度
     * @param queryVo
     * @return
     */
    List<YieldProduceSummaryReportGetVo> produceQuarterReport(YieldSummaryAnalysisQueryVo queryVo);

    /**
     * 生产周报-周
     * @param queryVo
     * @return
     */
    List<ObjectNode> produceWeekReport(YieldSummaryAnalysisQueryVo queryVo);


}
