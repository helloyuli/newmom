package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.tenant.annotation.DefaultTenant;
import com.cnatii.mom.pdm.service.DashboardService;
import com.cnatii.mom.pdm.vo.output.*;
import com.cnatii.mom.pdm.vo.query.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 研发管理大屏 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-12-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/dashboard")
@Tag(name = "研发管理大屏")
@DefaultTenant(TenantEnum.TONGAN)
public class DashboardController {

    private final DashboardService dashboardService;

    @Autowired
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    /**
     * 获取研发统计数据
     *
     * @param queryVo 查询参数
     * @return 研发统计数据（单对象）
     */
    @PostMapping("/statistics")
    @Operation(summary = "获取研发统计数据", description = "获取研发中心年度累计关键指标")
    public RestResult<StatAnnualStatisticsGetVo> getStatistics(@RequestBody @Valid StatAnnualStatisticsQueryVo queryVo) {
        log.debug("获取研发统计数据, queryVo={}", queryVo);
        return dashboardService.getStatistics(queryVo);
    }

    /**
     * 获取季度数据分析
     *
     * @param queryVo 查询参数
     * @return 季度数据分析
     */
    @PostMapping("/quarter-data")
    @Operation(summary = "获取季度数据分析", description = "支持季度阶段分析和季度阶段进度查询")
    public RestResult<StatQuarterAnalysisGetVo> getQuarterData(@RequestBody @Valid StatQuarterAnalysisQueryVo queryVo) {
        log.debug("获取季度数据分析, queryVo={}", queryVo);
        return dashboardService.getQuarterData(queryVo);
    }

    /**
     * 获取工作进度统计
     *
     * @param queryVo 查询参数
     * @return 工作进度统计
     */
    @PostMapping("/work-progress")
    @Operation(summary = "获取工作进度统计", description = "按角色类型查询不同角色的工作进度")
    public RestResult<StatWorkProgressGetVo> getWorkProgress(@RequestBody @Valid StatWorkProgressQueryVo queryVo) {
        log.debug("获取工作进度统计, queryVo={}", queryVo);
        return dashboardService.getWorkProgress(queryVo);
    }

    /**
     * 获取缝制进度
     *
     * @param queryVo 查询参数
     * @return 缝制进度（按班组分组的嵌套结构）
     */
    @PostMapping("/sewing-progress")
    @Operation(summary = "获取缝制进度", description = "按班组分组展示车工当日完成情况")
    public RestResult<StatSewingProgressGetVo> getSewingProgress(@RequestBody @Valid StatSewingProgressQueryVo queryVo) {
        log.debug("获取缝制进度, queryVo={}", queryVo);
        return dashboardService.getSewingProgress(queryVo);
    }

    /**
     * 分页查询订单进度分析
     *
     * @param queryVo 查询参数
     * @return 订单进度分析分页数据
     */
    @PostMapping("/order-progress/page")
    @Operation(summary = "分页查询订单进度分析", description = "分页查询各订单在各阶段的详细进度")
    public RestResult<List<StatOrderStageProgressGetVo>> getOrderProgressPage(@RequestBody @Valid StatOrderStageProgressQueryVo queryVo) {
        log.debug("分页查询订单进度分析, queryVo={}", queryVo);
        return dashboardService.getOrderProgressPage(queryVo);
    }
}
