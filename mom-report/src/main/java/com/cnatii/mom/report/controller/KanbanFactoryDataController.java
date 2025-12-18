package com.cnatii.mom.report.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.biz.RuleFactoryDataKanbanBiz;
import com.cnatii.mom.report.service.KanbanFactoryDataService;
import com.cnatii.mom.report.service.RuleFactoryDataKanbanService;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 工厂数据看板规则 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/kanban-factory-data")
@Tag(name = "工厂大数据看板")
public class KanbanFactoryDataController {

    private final KanbanFactoryDataService service;

    @Autowired(required = false)
    public KanbanFactoryDataController(KanbanFactoryDataService service) {
        this.service = service;
    }

    @GetMapping("/todayOverview")
    @Operation(summary = "今日概览数据-实时(每小时)")
    public RestResult<ObjectNode> todayOverview() {
        return RestResult.success(service.todayOverview());
    }

    @GetMapping("/weekOverview")
    @Operation(summary = "生产执行情况-周")
    public RestResult<JSONObject> weekOverview() {
        return RestResult.success(service.weekOverview());
    }
    @GetMapping("/weekQualityEfficiency")
    @Operation(summary = "生产质量分析-周")
    public RestResult<JSONObject> weekQualityEfficiency() {
        return RestResult.success(service.weekQualityEfficiency());
    }
    @GetMapping("/dataScreening")
    @Operation(summary = "数据总览")
    public RestResult<JSONObject> dataScreening() {
        return RestResult.success(service.dataScreening());
    }
    @GetMapping("/quarterBrandComplete")
    @Operation(summary = "季度数据-季度品牌完成情况总览")
    public RestResult<JSONObject> quarterBrandComplete() {
        return RestResult.success(service.quarterBrandComplete());
    }
    @GetMapping("/orderNumAndPeopleNum")
    @Operation(summary = "订单完成数、今日生产数")
    public RestResult<JSONObject> orderNumAndPeopleNum() {
        return RestResult.success(service.orderNumAndPeopleNum());
    }
    @GetMapping("/quarterBrandMonitor")
    @Operation(summary = "在产监控")
    public RestResult<JSONObject> quarterBrandMonitor() {
        return RestResult.success(service.quarterBrandMonitor());
    }
    @GetMapping("/brandProportion")
    @Operation(summary = "数据监控-品牌占比监控")
    public RestResult<JSONArray> brandProportion() {
        return RestResult.success(service.brandProportion());
    }
    @GetMapping("/punctualSummary")
    @Operation(summary = "检验数量比对")
    public RestResult<JSONArray> punctualSummary() {
        return RestResult.success(service.punctualSummary());
    }

    @GetMapping("/monthYieldTrend")
    @Operation(summary = "月产量走势")
    public RestResult<JSONObject> monthYieldTrend() {
        return RestResult.success(service.monthYieldTrend());
    }


}
