package com.cnatii.mom.report.controller.pubApp;


import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.service.YieldSummaryAnalysisService;
import com.cnatii.mom.report.vo.output.YieldDepartmentAnalysisGetVo;
import com.cnatii.mom.report.vo.output.YieldProduceSummaryReportGetVo;
import com.cnatii.mom.report.vo.output.YieldSummaryAnalysisGetVo;
import com.cnatii.mom.report.vo.output.YieldSummaryMonthRankingGetVo;
import com.cnatii.mom.report.vo.query.YieldSummaryAnalysisQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE+"/yieldSummaryAnalysis")
@Tag(name = "产量汇总分析")
@RestController
public class OutYieldSummaryAnalysisController {

    @Resource
    private YieldSummaryAnalysisService service;

    @PostMapping({"/daySummaryDepartment"})
    @Operation(summary = "日总结-科室汇总")
    public RestResult<List<YieldSummaryAnalysisGetVo>> daySummaryDepartment(@RequestBody YieldSummaryAnalysisQueryVo queryVo) {
        return RestResult.success(service.daySummaryDepartment(queryVo));
    }

    @PostMapping({"/daySummaryLine"})
    @Operation(summary = "日总结-产线汇总")
    public RestResult<List<YieldSummaryAnalysisGetVo>> daySummaryLine(@RequestBody YieldSummaryAnalysisQueryVo queryVo) {

        return RestResult.success(service.daySummaryLine(queryVo));
    }


    @PostMapping({"/weekSummaryDepartment"})
    @Operation(summary = "周总结-科室汇总")
    public RestResult<List<YieldSummaryAnalysisGetVo>> weekSummaryDepartment(@RequestBody YieldSummaryAnalysisQueryVo queryVo) {

        return RestResult.success(service.weekSummaryDepartment(queryVo));
    }


    @PostMapping({"/weekSummaryLine"})
    @Operation(summary = "周总结-产线汇总")
    public RestResult<List<YieldSummaryAnalysisGetVo>> weekSummaryLine(@RequestBody YieldSummaryAnalysisQueryVo queryVo) {

        return RestResult.success(service.weekSummaryLine(queryVo));
    }


    @PostMapping({"/monthSummaryDepartment"})
    @Operation(summary = "月总结-科室汇总")
    public RestResult<List<YieldSummaryAnalysisGetVo>> monthSummaryDepartment(@RequestBody YieldSummaryAnalysisQueryVo queryVo) {

        return RestResult.success(service.monthSummaryDepartment(queryVo));
    }



    @PostMapping({"/monthSummaryEfficiencyAndWorkHours"})
    @Operation(summary = "月总结-效率、工时汇总排名")
    public RestResult<YieldSummaryMonthRankingGetVo> monthSummaryEfficiencyAndWorkHours(@RequestBody YieldSummaryAnalysisQueryVo queryVo) {

        return RestResult.success(service.monthSummaryEfficiencyAndWorkHours(queryVo));
    }


    @PostMapping({"/weekAndMonthDepartmentAnalysis"})
    @Operation(summary = "周月分析-科室分析")
    public RestResult<List<YieldDepartmentAnalysisGetVo>> weekAndMonthDepartmentAnalysis(@RequestBody YieldSummaryAnalysisQueryVo queryVo) {

        return RestResult.success(service.weekAndMonthDepartmentAnalysis(queryVo));
    }


    @PostMapping({"/produceQuarterReport"})
    @Operation(summary = "生产周报-季度")
    public RestResult<List<YieldProduceSummaryReportGetVo>> produceQuarterReport(@RequestBody YieldSummaryAnalysisQueryVo queryVo) {

        return RestResult.success(service.produceQuarterReport(queryVo));
    }

    @PostMapping({"/produceWeekReport"})
    @Operation(summary = "生产周报-周")
    public RestResult<List<ObjectNode>> produceWeekReport(@RequestBody YieldSummaryAnalysisQueryVo queryVo) {

        return RestResult.success(service.produceWeekReport(queryVo));
    }
}
