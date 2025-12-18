package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyParam;
import com.cnatii.mom.report.service.IotReportService;
import com.cnatii.mom.report.vo.output.IotDeviceEnergyVo;
import com.cnatii.mom.report.vo.output.IotDeviceNewTotalEnergyVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * Iot能源报表 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2025-11-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/iotReport")
@Tag(name = "Iot能源报表")
public class IotReportController {
    @Resource
    private IotReportService service;

    /**
     * 获取每日电表数据
     */
    @PostMapping("/getIotDeviceEnergyDetail")
    @Operation(summary = "获取每日电表数据")
    public RestResult<List<IotDeviceEnergyVo>> getIotDeviceEnergyDetail(@RequestBody IotDeviceEnergyParam queryDto) {
        return RestResult.success(service.getIotDeviceEnergyDetail(queryDto));
    }

    /**
     * 获取每日电表数据合计
     */
    @PostMapping("/getIotDeviceEnergyTotal")
    @Operation(summary = "获取每日电表数据合计")
    public RestResult<DynamicTableTitleVo> getIotDeviceEnergyTotal(@RequestBody IotDeviceEnergyParam queryDto) {
        return RestResult.success(service.getIotDeviceEnergyTotal(queryDto));
    }

    /**
     * 获取每日电表数据分组合计
     */
    @PostMapping("/getIotDeviceEnergyGroupTotal")
    @Operation(summary = "获取每日电表数据分组合计")
    public RestResult<DynamicTableTitleVo> getIotDeviceEnergyGroupTotal(@RequestBody IotDeviceEnergyParam queryDto) {
        return RestResult.success(service.getIotDeviceEnergyGroupTotal(queryDto));
    }


    /**
     * 获取当前实时总耗电量
     */
    @PostMapping("/getIotDeviceNowTotalEnergy")
    @Operation(summary = "获取当前实时总耗电量")
    public RestResult<List<IotDeviceNewTotalEnergyVo>> getIotDeviceNowTotalEnergy(@RequestBody IotDeviceEnergyParam queryDto) {
        return RestResult.success(service.getIotDeviceNowTotalEnergy(queryDto));
    }

    /**
     * 导出能耗报表
     */
    @PostMapping("/exportIotDeviceEnergy")
    @Operation(summary = "导出能耗报表")
    public void exportIotDeviceEnergy(@RequestBody IotDeviceEnergyParam vo, HttpServletResponse response) {
        service.exportIotDeviceEnergy(vo, response);
    }
}
