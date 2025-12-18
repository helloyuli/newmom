package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.report.service.MatingStatisticService;
import com.cnatii.mom.report.vo.output.MatingStatisticGetVo;
import com.cnatii.mom.report.vo.query.MatingStatisticQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 配套统计报表 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/mating-report")
@Tag(name = "配套统计报表")
public class MatingStatisticController {
    @Resource
    private MatingStatisticService service;

    /**
     * 配套统计报表
     *
     * @param queryVo 查询vo
     * @return
     */
    @PostMapping("/query")
    @Operation(summary = "配套统计报表")
    public RestResult<List<MatingStatisticGetVo>> query(@RequestBody @Valid MatingStatisticQueryVo queryVo) {
        List<MatingStatisticGetVo> list = service.query(queryVo);
        return RestResult.success(list);
    }

    @PostMapping("/statisticsTitle")
    @Operation(summary = "配套统计报表-新接口")
    public RestResult<ObjectNode> statisticsTitle(@RequestBody @Valid MatingStatisticQueryVo queryVo) {
        return service.statisticsTitle();
    }

    @PostMapping("/statistics")
    @Operation(summary = "配套统计报表-新接口")
    public RestResult<ObjectNode> statistics(@RequestBody @Valid MatingStatisticQueryVo queryVo) {
        return service.statistics(queryVo);
    }

    @PostMapping("/exportStatistics")
    @Operation(summary = "导出配套统计")
    public void exportStatistics(@RequestBody @Valid MatingStatisticQueryVo queryVo, HttpServletResponse response) {
        service.exportStatistics(queryVo, response);
    }

}
