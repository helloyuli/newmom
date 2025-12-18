package com.cnatii.mom.report.service;

import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyParam;
import com.cnatii.mom.report.vo.output.IotDeviceEnergyVo;
import com.cnatii.mom.report.vo.output.IotDeviceNewTotalEnergyVo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * IOT报表 服务类
 *
 * @author zhuangwj
 * @since 2025-11-21
 */
public interface IotReportService {

    /**
     * 获取每日电表数据
     */
    List<IotDeviceEnergyVo> getIotDeviceEnergyDetail(IotDeviceEnergyParam queryDto);

    /**
     * 获取当前实时总耗电量
     */
    List<IotDeviceNewTotalEnergyVo> getIotDeviceNowTotalEnergy(IotDeviceEnergyParam queryDto);

    /**
     * 获取每日电表数据(行转列)
     */
    DynamicTableTitleVo getIotDeviceEnergyTotal(IotDeviceEnergyParam queryDto);

    /**
     * 获取每日电表数据分组合计(行转列)
     */

    DynamicTableTitleVo getIotDeviceEnergyGroupTotal(IotDeviceEnergyParam queryDto);

    /**
     * 导出报表
     */
    void exportIotDeviceEnergy(IotDeviceEnergyParam queryDto, HttpServletResponse response);
}
