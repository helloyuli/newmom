package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.service.YieldBalanceService;
import com.cnatii.mom.hanger.vo.query.YieldProcessLibBalanceQueryVo;
import com.cnatii.mom.hanger.vo.query.YieldStationBalanceQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 日产量汇总表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/yield-station-balance")
@Tag(name = "产量站位-工序平衡图")
public class YieldBalanceController {
    private final YieldBalanceService service;


    @Autowired(required = false)
    public YieldBalanceController(YieldBalanceService service) {
        this.service = service;
    }

    /**
     * 查询站位产量平衡图图表
     *
     * @param queryVo 信息vo
     * @return 查询结果
     */
    @PostMapping("/queryYieldStationBalance")
    @Operation(summary = "按照条件查询线内站位平衡图")
    public RestResult<Object> queryYieldStationBalance(@RequestBody YieldStationBalanceQueryVo queryVo) {
        return RestResult.success(service.queryYieldStationBalance(queryVo));
    }

    /**
     * 按照条件查询线内工序线产量平衡图
     *
     * @param queryVo 信息vo
     * @return 查询结果
     */
    @PostMapping("/queryYieldProcessLibBalance")
    @Operation(summary = "按照条件查询线内工序线平衡图")
    public RestResult<Object> queryYieldProcessLibBalance(@RequestBody YieldProcessLibBalanceQueryVo queryVo) {
        return RestResult.success(service.queryYieldProcessLibBalance(queryVo));
    }

    /**
     * 按照条件查询线外工序线产量平衡图
     *
     * @param queryVo 信息vo
     * @return 查询结果
     */
    @PostMapping("/queryOutProcessLibBalance")
    @Operation(summary = "按照条件查询线外工序线产量平衡图")
    public RestResult<Object> queryOutProcessLibBalance(@RequestBody YieldProcessLibBalanceQueryVo queryVo) {
        return RestResult.success(service.queryOutProcessLibBalance(queryVo));
    }
}
