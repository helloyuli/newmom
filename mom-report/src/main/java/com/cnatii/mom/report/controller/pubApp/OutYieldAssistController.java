package com.cnatii.mom.report.controller.pubApp;

import cn.hutool.core.bean.BeanUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.ProductionModelQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldAnalysisInfoQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldAnalysisViewDto;
import com.cnatii.mom.report.service.ProductionModelService;
import com.cnatii.mom.report.vo.output.ProductionModelComparisonGetVo;
import com.cnatii.mom.report.vo.output.ProductionModelGetVo;
import com.cnatii.mom.report.vo.output.YieldAnalysisGetVo;
import com.cnatii.mom.report.vo.query.ProductionModelQueryVo;
import com.cnatii.mom.report.vo.query.YieldAnalysisInfoQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * @program: mom
 * @description: 产量分析报表
 * @author: sxm
 * @create: 2024-04-07 16:53
 **/

@Slf4j
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/yieldAssist")
@Tag(name = "APP-日产量汇总表")
@RestController
public class OutYieldAssistController {
    @Resource
    private YieldDayClient client;
    @Resource
    private ProductionModelService service;


    /**
     * @Description: 移动端车间产量管理今日或或本月产量总计
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryYieldAnalysisTotal"})
    @Operation(summary = "-移动端车间产量管理今日或本月产量总计")
    public RestResult<Object> queryYieldAnalysisTotal() {
        return RestResult.success(client.queryYieldAnalysisTotal());
    }


    /**
     * @Description: 移动端车间产量分析月报表明细(按日期维度)-新
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryYieldAnalysisGroupByDayV2"})
    @Operation(summary = "移动端车间产量分析月报表明细(按日期维度)-新")
    public RestResult<Object> queryYieldAnalysisGroupByDayV2(@RequestBody @Valid YieldAnalysisInfoQueryVo queryVo) {
        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
        Object yieldAnalysisViewDtoList = client.queryYieldAnalysisGroupByDayV2(queryDto);
        return RestResult.success(yieldAnalysisViewDtoList);
    }


    /**
     * @Description: 移动端车间产量分析某年报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryYieldAnalysisByYearV2"})
    @Operation(summary = "移动端车间产量分析某年报表")
    public RestResult<Object> queryYieldAnalysisByYearV2(@RequestBody YieldAnalysisInfoQueryVo queryVo) {
        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
        Object yieldAnalysisViewDtoList = client.queryYieldAnalysisByYearV2(queryDto);
        return RestResult.success(yieldAnalysisViewDtoList);
    }

    /**
     * @Description: 移动端车间产量分析某日报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryYieldAnalysisByDayV2"})
    @Operation(summary = "移动端车间产量分析某日报表")
    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisByDayV2(@RequestBody YieldAnalysisInfoQueryVo queryVo) {
        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisByDayV2(queryDto);
        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
        return RestResult.success(list);
    }

    /**
     * @Description: 移动端车间产量分析某日报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryYieldAnalysisByDayV3"})
    @Operation(summary = "移动端车间产量分析某日报表(APP新)")
    public RestResult<Object> queryYieldAnalysisByDayV3(@RequestBody YieldAnalysisInfoQueryVo queryVo) {
        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
        Object yieldAnalysisViewDtoList = client.queryYieldAnalysisByDayV3(queryDto);
        return RestResult.success(yieldAnalysisViewDtoList);
    }


    /**
     * @Description: 移动端车间生产排名
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryYieldRank"})
    @Operation(summary = "移动端车间生产排名")
    public RestResult<List<YieldAnalysisGetVo>> queryYieldRank(@RequestBody @Valid YieldAnalysisInfoQueryVo queryVo) {
        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldRank(queryDto);
        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
        return RestResult.success(list);
    }


    /**
     * @Description: 移动端在产款式查询
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryProductionModel"})
    @Operation(summary = "移动端在产款式查询")
    public RestResult<List<ProductionModelGetVo>> queryProductionModel(@RequestBody ProductionModelQueryVo queryVo) {
        ProductionModelQueryDto queryDto = BeanUtil.copyProperties(queryVo, ProductionModelQueryDto.class);
        return service.queryProductionModel(queryDto);
    }

    /**
     * @Description: 移动端款式生产对比
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryModelProductionComparison"})
    @Operation(summary = "移动端款式生产对比")
    public RestResult<List<ProductionModelComparisonGetVo>> queryModelProductionComparison(@RequestBody YieldAnalysisInfoQueryVo queryVo) {
        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
        List<ProductionModelComparisonGetVo> list = service.queryModelProductionComparison(queryDto);
        return RestResult.success(list);
    }
    /*------------------------------------------- 以上是改版后的部分接口 -----------------------------------------------------*/

    /**
     * @Description: 移动端车间产量分析本月报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryYieldAnalysisByMonth"})
    @Operation(summary = "移动端车间产量分析本月报表")
    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisByMonth(@RequestParam(name = "month", required = false) LocalDate month) {
        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisByMonth(month);
        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
        return RestResult.success(list);
    }


    /**
     * @Description: 移动端车间产量七日产量分析柱状图
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/standardTendency"})
    @Operation(summary = "移动端车间产量七日产量分析柱状图")
    public RestResult<List<YieldAnalysisGetVo>> standardTendency() {
        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.standardTendency();
        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
        return RestResult.success(list);
    }


    /**
     * @Description: 移动端车间产量分析某日报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryYieldAnalysisByDay"})
    @Operation(summary = "移动端车间产量分析某日报表")
    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisByDay(@RequestParam(name = "day") LocalDate day) {
        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisByDay(day);
        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
        return RestResult.success(list);
    }


    /**
     * @Description: 移动端车间产量分析本年报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryYieldAnalysisByYear"})
    @Operation(summary = "移动端车间产量分析本年报表")
    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisByYear() {
        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisByYear();
        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
        return RestResult.success(list);
    }


    /**
     * @Description: 移动端车间产量分析月报表明细(按课室维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryYieldAnalysisGroupByClassRoomByMonth"})
    @Operation(summary = "移动端车间产量分析月报表明细(按课室维度)")
    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisGroupByClassRoomByMonth(@RequestBody @Valid YieldAnalysisInfoQueryVo queryVo) {
        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisGroupByClassRoomByMonth(queryDto);
        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
        return RestResult.success(list);
    }


    /**
     * @Description: 移动端车间产量分析月报表明细(按组别维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryYieldAnalysisGroupByLineByMonth"})
    @Operation(summary = "移动端车间产量分析月报表明细(按组别维度)")
    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisGroupByLineByMonth(@RequestBody @Valid YieldAnalysisInfoQueryVo queryVo) {
        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisGroupByLineByMonth(queryDto);
        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
        return RestResult.success(list);
    }

    /**
     * @Description: 移动端车间产量分析月报表明细(按日期维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @PostMapping({"/queryYieldAnalysisGroupByDay"})
    @Operation(summary = "移动端车间产量分析月报表明细(按日期维度)")
    public RestResult<List<YieldAnalysisGetVo>> queryYieldAnalysisGroupByDay(@RequestBody @Valid YieldAnalysisInfoQueryVo queryVo) {
        YieldAnalysisInfoQueryDto queryDto = BeanUtil.copyProperties(queryVo, YieldAnalysisInfoQueryDto.class);
        List<YieldAnalysisViewDto> yieldAnalysisViewDtoList = client.queryYieldAnalysisGroupByDay(queryDto);
        List<YieldAnalysisGetVo> list = BeanUtil.copyToList(yieldAnalysisViewDtoList, YieldAnalysisGetVo.class);
        return RestResult.success(list);
    }
}
