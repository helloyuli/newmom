package com.cnatii.mom.report.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.service.KanbanWmsWarehouseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 仓库看板
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/kanbanWmsWarehouse")
@Tag(name = "仓库看板")
public class KanbanWmsWarehouseController {
    @Resource
    private KanbanWmsWarehouseService service;

    @GetMapping("/queryWarehouseStatistics")
    @Operation(summary = "查询仓库统计")
    public RestResult<JSONObject> queryWarehouseStatistics() {
        return RestResult.success(service.queryWarehouseStatistics());
    }


    @GetMapping("/queryWaitInputList")
    @Operation(summary = "查询待入库列表")
    public RestResult<JSONArray> queryWaitInputList() {
        return RestResult.success(service.queryWaitInputList());
    }


    @GetMapping("/queryWaitOutList")
    @Operation(summary = "查询待出库列表")
    public RestResult<JSONArray> queryWaitOutList() {
        return RestResult.success(service.queryWaitOutList());
    }


}
