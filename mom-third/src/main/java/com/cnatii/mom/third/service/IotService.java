package com.cnatii.mom.third.service;

import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyParam;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyDto;

import java.util.List;

public interface IotService {
    /**
     * 获取每日电表数据
     */
    List<IotDeviceEnergyDto> getIotDeviceEnergy(IotDeviceEnergyParam param);

    /**
     * 获取当前实时总耗电量
     */
    List<IotDeviceEnergyDto> getIotDeviceNowTotalEnergy(IotDeviceEnergyParam param);
}
