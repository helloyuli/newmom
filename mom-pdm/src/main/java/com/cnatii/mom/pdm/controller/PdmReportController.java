package com.cnatii.mom.pdm.controller;


import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.pdm.NodeNameColorEnum;
import com.cnatii.mom.pdm.service.PdmReportService;
import com.cnatii.mom.pdm.vo.output.*;
import com.cnatii.mom.pdm.vo.query.SampleCapacityQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * <p>
 * pdm报表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pdmReport")
@Tag(name = "pdm报表")
public class PdmReportController {
    @Resource
    private PdmReportService pdmReportService;

    /**
     *  样衣产能汇总
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link SampleCapacitySummaryVo }>>
     */
    @PostMapping("/sampleCapacitySummary")
    @Operation(summary = "样衣产能汇总报表")
    public RestResult<List<SampleCapacitySummaryVo>> sampleCapacitySummary(@RequestBody SampleCapacityQueryVo putVo) {
        return pdmReportService.sampleCapacitySummary(putVo);
    }


    /**
     * 样衣产能汇总报表导出
     *
     * @param putVo 查询vo
     */
    @PostMapping("/sampleCapacitySummaryExport")
    @Operation(summary = "样衣产能汇总报表导出")
    public void sampleCapacitySummaryExport(@RequestBody SampleCapacityQueryVo putVo, HttpServletResponse response) {
        pdmReportService.sampleCapacitySummaryExport(putVo, response);
    }


    /**
     * 样衣产能明细
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link SampleCapacitySummaryVo }>>
     */
    @PostMapping("/sampleCapacityDetailPage")
    @Operation(summary = "样衣产能明细报表")
    public RestResult<List<SampleCapacitySummaryVo>> sampleCapacityDetail(@RequestBody SampleCapacityQueryVo putVo) {
        return pdmReportService.sampleCapacityDetailPage(putVo);
    }

    /**
     * 样衣产能明细报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @PostMapping("/sampleCapacityDetailExport")
    @Operation(summary = "样衣产能明细报表导出")
    public void sampleCapacityDetailExport(@RequestBody SampleCapacityQueryVo putVo, HttpServletResponse response) {
        pdmReportService.sampleCapacityDetailExport(putVo, response);
    }


    /**
     *  跟单汇总
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @PostMapping("/followOrderSummary")
    @Operation(summary = "跟单员订单汇总报表")
    public RestResult<List<TaskProcessSummaryGetVo>> followOrderSummary(@RequestBody SampleCapacityQueryVo putVo) {
        putVo.setProcessName(NodeNameColorEnum.KD.getName());
        return pdmReportService.taskProcessSummary(putVo);
    }

    /**
     *  跟单员订单汇总报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @PostMapping("/followOrderSummaryExport")
    @Operation(summary = "跟单员订单汇总报表导出")
    public void followOrderSummaryExport(@RequestBody SampleCapacityQueryVo putVo, HttpServletResponse response) {
        putVo.setProcessName(NodeNameColorEnum.KD.getName());
        pdmReportService.taskProcessSummaryExport(putVo, response);
    }


    /**
     * 跟单员订单明细报表
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @PostMapping("/followOrderDetailPage")
    @Operation(summary = "跟单员订单明细报表")
    public RestResult<List<TaskProcessDetailGetVo>> followOrderDetail(@RequestBody SampleCapacityQueryVo putVo) {
        putVo.setProcessName(NodeNameColorEnum.KD.getName());
        return pdmReportService.taskProcessDetailPage(putVo);
    }

    /**
     *  跟单员订单汇总报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @PostMapping("/followOrderDetailExport")
    @Operation(summary = "跟单员订单汇总报表导出")
    public void followOrderDetailExport(@RequestBody SampleCapacityQueryVo putVo, HttpServletResponse response) {
        putVo.setProcessName(NodeNameColorEnum.KD.getName());
        pdmReportService.taskProcessDetailExport(putVo, response);
    }


    /**
     *  版师订单汇总
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @PostMapping("/patternOrderSummary")
    @Operation(summary = "版师订单汇总报表")
    public RestResult<List<TaskProcessSummaryGetVo>> patternOrderSummary(@RequestBody SampleCapacityQueryVo putVo) {
        putVo.setProcessName(NodeNameColorEnum.BS.getName());
        return pdmReportService.taskProcessSummary(putVo);
    }

    /**
     *  版师订单汇总报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @PostMapping("/patternOrderSummaryExport")
    @Operation(summary = "版师订单汇总报表导出")
    public void patternOrderSummaryExport(@RequestBody SampleCapacityQueryVo putVo, HttpServletResponse response) {
        putVo.setProcessName(NodeNameColorEnum.BS.getName());
        pdmReportService.taskProcessSummaryExport(putVo, response);
    }


    /**
     *  版师订单明细报表
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @PostMapping("/patternOrderDetailPage")
    @Operation(summary = "版师订单明细报表")
    public RestResult<List<TaskProcessDetailGetVo>> patternOrderDetail(@RequestBody SampleCapacityQueryVo putVo) {
        putVo.setProcessName(NodeNameColorEnum.BS.getName());
        return pdmReportService.taskProcessDetailPage(putVo);
    }

    /**
     *  版师订单汇总报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @PostMapping("/patternOrderDetailExport")
    @Operation(summary = "版师订单汇总报表导出")
    public void patternOrderDetailExport(@RequestBody SampleCapacityQueryVo putVo, HttpServletResponse response) {
        putVo.setProcessName(NodeNameColorEnum.BS.getName());
        pdmReportService.taskProcessDetailExport(putVo, response);
    }


    /**
     *  品质问题报表
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @PostMapping("/qualitySummary")
    @Operation(summary = "质检汇总报表")
    public RestResult<List<QualitySummaryGetVo>> qualitySummary(@RequestBody SampleCapacityQueryVo putVo) {
        return pdmReportService.qualitySummary(putVo);
    }

    /**
     *  质检问题报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @PostMapping("/qualitySummaryExport")
    @Operation(summary = "质检汇总报表导出")
    public void qualitySummaryExport(@RequestBody SampleCapacityQueryVo putVo, HttpServletResponse response) {
        pdmReportService.qualitySummaryExport(putVo, response);
    }


    /**
     *  订单中单率报表
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    @PostMapping("/orderSingleRate")
    @Operation(summary = "订单中单率报表")
    public RestResult<List<OrderSingleRateGetVo>> orderSingleRate(@RequestBody SampleCapacityQueryVo putVo) {
        return pdmReportService.orderSingleRate(putVo);
    }


    /**
     *  订单中单率报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    @PostMapping("/orderSingleRateExport")
    @Operation(summary = "订单中单率报表导出")
    public void orderSingleRateExport(@RequestBody SampleCapacityQueryVo putVo, HttpServletResponse response) {
        pdmReportService.orderSingleRateExport(putVo, response);
    }

}
