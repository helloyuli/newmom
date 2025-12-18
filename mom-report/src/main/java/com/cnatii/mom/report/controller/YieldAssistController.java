package com.cnatii.mom.report.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @program: mom
 * @description: 产量分析报表
 * @author: sxm
 * @create: 2024-04-07 16:53
 **/

@Slf4j
@Validated
@RequestMapping("/yieldAssist")
@Tag(name = "日产量汇总表")
@RestController
public class YieldAssistController {
//    @Resource
//    YieldDayClient client;
//
//    /**
//     * @Description: 移动端车间产量分析本月报表
//     * @Author: sxm
//     * @Date: 2024/4/3 13:27
//     */
//    @GetMapping({"/queryYieldAnalysisByMonth"})
//    @Operation(summary = "移动端车间产量分析本月报表")
//    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisByMonth(@RequestParam(name = "month", required = false) LocalDate month) {
//        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisByMonth(month);
//        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
//        return RestResult.success(list);
//    }
//
//
//    /**
//     * @Description: 移动端车间产量七日产量分析柱状图
//     * @Author: sxm
//     * @Date: 2024/4/3 13:27
//     */
//    @GetMapping({"/standardTendency"})
//    @Operation(summary = "移动端车间产量七日产量分析柱状图")
//    public RestResult<List<YieldAnalysisGetVo>> standardTendency() {
//        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.standardTendency();
//        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
//        return RestResult.success(list);
//    }
//
//
//    /**
//     * @Description: 移动端车间产量分析某日报表
//     * @Author: sxm
//     * @Date: 2024/4/3 13:27
//     */
//    @GetMapping({"/queryYieldAnalysisByDay"})
//    @Operation(summary = "移动端车间产量分析某日报表")
//    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisByDay(@RequestParam(name = "day") LocalDate day) {
//        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisByDay(day);
//        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
//        return RestResult.success(list);
//    }
//
//
//    /**
//     * @Description: 移动端车间产量分析本年报表
//     * @Author: sxm
//     * @Date: 2024/4/3 13:27
//     */
//    @GetMapping({"/queryYieldAnalysisByYear"})
//    @Operation(summary = "移动端车间产量分析本年报表")
//    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisByYear() {
//        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisByYear();
//        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
//        return RestResult.success(list);
//    }
//
//
//    /**
//     * @Description: 移动端车间产量分析月报表明细(按课室维度)
//     * @Author: sxm
//     * @Date: 2024/4/16 11:27
//     */
//    @PostMapping({"/queryYieldAnalysisGroupByClassRoomByMonth"})
//    @Operation(summary = "移动端车间产量分析月报表明细(按课室维度)")
//    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisGroupByClassRoomByMonth(@RequestBody @Valid YieldAnalysisInfoQueryVo queryVo) {
//        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
//        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisGroupByClassRoomByMonth(queryDto);
//        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
//        return RestResult.success(list);
//    }
//
//
//    /**
//     * @Description: 移动端车间产量分析月报表明细(按组别维度)
//     * @Author: sxm
//     * @Date: 2024/4/16 11:27
//     */
//    @PostMapping({"/queryYieldAnalysisGroupByLineByMonth"})
//    @Operation(summary = "移动端车间产量分析月报表明细(按组别维度)")
//    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisGroupByLineByMonth(@RequestBody @Valid YieldAnalysisInfoQueryVo queryVo) {
//        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
//        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisGroupByLineByMonth(queryDto);
//        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
//        return RestResult.success(list);
//    }
//
//    /**
//     * @Description: 移动端车间产量分析月报表明细(按日期维度)
//     * @Author: sxm
//     * @Date: 2024/4/16 11:27
//     */
//    @PostMapping({"/queryYieldAnalysisGroupByDay"})
//    @Operation(summary = "移动端车间产量分析月报表明细(按日期维度)")
//    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisGroupByDay(@RequestBody @Valid YieldAnalysisInfoQueryVo queryVo) {
//        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
//        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisGroupByDay(queryDto);
//        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
//        return RestResult.success(list);
//    }
}
