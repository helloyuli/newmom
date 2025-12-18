package com.cnatii.mom.third.remote;

import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyParam;
import com.cnatii.mom.third.service.IotService;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyDto;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 赞助MES调度器
 *
 * @author zhuangwj
 * @date 2025/05/20
 */
@RestController
@RequestMapping("/remote/third/iot")
public class IotRemote {
    @Resource
    private IotService iotService;


    /**
     * 获取每日电表数据
     */
    @PostMapping("/getIotDeviceEnergy")
    public List<IotDeviceEnergyDto> getIotDeviceEnergy(@RequestBody IotDeviceEnergyParam queryDto) {
        return iotService.getIotDeviceEnergy(queryDto);
    }

    /**
     * 获取当前实时总耗电量
     */
    @PostMapping("/getIotDeviceNowTotalEnergy")
    public List<IotDeviceEnergyDto> getIotDeviceNowTotalEnergy(@RequestBody IotDeviceEnergyParam queryDto) {
        return iotService.getIotDeviceNowTotalEnergy(queryDto);
    }
}
