package com.cnatii.mom.hanger.controller.board;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.service.KanbanMaintainDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author sxm
 * @describe 产线看板
 * @date 2024/1/2 11:14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/kanban")
@Tag(name = "看板数据维护")
public class LineKanBanController {

    private final KanbanMaintainDetailService maintainDetailService;

    @Autowired(required = false)
    public LineKanBanController(KanbanMaintainDetailService maintainDetailService) {
        this.maintainDetailService = maintainDetailService;
    }

    /**
     * @describe 七日内生产任务执行情况
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @GetMapping("/taskPerformance/{lineId}")
    @Operation(summary = "七日内生产任务执行情况")
    public RestResult<Object> taskPerformance(@PathVariable String lineId) {
        JSONArray responseJa = maintainDetailService.taskPerformance(lineId);
        return RestResult.success(responseJa);
    }


    /**
     * @describe 数据概要
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @GetMapping("/dataSummary/{lineId}")
    @Operation(summary = "数据概要")
    public RestResult<Object> dataSummary(@PathVariable String lineId) {
        JSONObject responseJb = maintainDetailService.dataSummary(lineId);
        return RestResult.success(responseJb);
    }


    /**
     * @describe 不良指标分布
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @GetMapping("/badIndicator/{lineId}")
    @Operation(summary = "不良指标分布")
    public RestResult<Object> badIndicator(@PathVariable String lineId) {
        JSONArray responseJa = maintainDetailService.badIndicator(lineId);
        return RestResult.success(responseJa);
    }

    /**
     * @describe 近7天良品率趋势
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @GetMapping("/standardTendency/{lineId}")
    @Operation(summary = "近7天良品率趋势")
    public RestResult<Object> standardTendency(@PathVariable String lineId) {
        JSONArray responseJa = maintainDetailService.standardTendency(lineId);
        return RestResult.success(responseJa);
    }


    /**
     * @describe 当日员工产量统计
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @GetMapping("/employeeOutputStatistics/{lineId}")
    @Operation(summary = "当日员工产量统计")
    public RestResult<Object> employeeOutputStatistics(@PathVariable String lineId) {
        JSONArray responseJa = maintainDetailService.employeeOutputStatistics(lineId);
        return RestResult.success(responseJa);
    }


    /**
     * @describe 在产款式信息
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @GetMapping("/inProductionModelInfo/{lineId}")
    @Operation(summary = "在产款式信息")
    public RestResult<Object> inProductionModelInfo(@PathVariable String lineId) {
        JSONArray jsonArray = maintainDetailService.inProductionModelInfo(lineId);
        return RestResult.success(jsonArray);
    }


    /**
     * @describe 人机排位图
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @GetMapping("/hangerRank/{lineId}")
    @Operation(summary = "人机排位图")
    public RestResult<Object> hangerRank(@PathVariable String lineId) {
        JSONObject responseJb = maintainDetailService.hangerRank(lineId);
        return RestResult.success(responseJb);
    }

    /**
     * 按照条件查询工序线产量平衡图
     *
     * @return 查询结果
     */
    @GetMapping("/yieldProcessLibBalance/{lineId}/{modelCode}")
    @Operation(summary = "工序线产量平衡图")
    public RestResult<Object> yieldProcessLibBalance(@PathVariable String lineId, @PathVariable String modelCode) {
        return RestResult.success(maintainDetailService.yieldProcessLibBalance(lineId, modelCode));
    }


    /**
     * 月度达成情况
     *
     * @param lineId 产线id
     * @return {@link RestResult }<{@link Object }>
     * @author lifuhao
     * @date 2025/03/20 11:18:17
     */
    @GetMapping("/monthlyAchievement/{lineId}")
    @Operation(summary = "月度达成情况")
    public RestResult<Object> monthlyAchievement(@PathVariable String lineId) {
        JSONObject responseJb = maintainDetailService.monthlyAchievement(lineId);
        return RestResult.success(responseJb);
    }

    /**
     * 当月度达成情况
     *
     * @param lineId 产线id
     * @return {@link RestResult }<{@link Object }>
     * @author lifuhao
     * @date 2025/03/20 11:18:19
     */
    @GetMapping("/thisMonthlyAchievement/{lineId}")
    @Operation(summary = "当月度达成情况")
    public RestResult<Object> thisMonthlyAchievement(@PathVariable String lineId) {
        JSONObject responseJb = maintainDetailService.thisMonthlyAchievement(lineId);
        return RestResult.success(responseJb);
    }
}
