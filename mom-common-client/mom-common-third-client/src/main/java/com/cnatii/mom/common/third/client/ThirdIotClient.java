package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyDto;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyParam;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * Iot系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third/iot", contextId = "ThirdIotClient")
public interface ThirdIotClient {

    /**
     * 获取每日电表数据
     */
    @PostMapping("/getIotDeviceEnergy")
    List<IotDeviceEnergyDto> getIotDeviceEnergy(@RequestBody IotDeviceEnergyParam queryDto);

    /**
     * 获取当前实时总耗电量
     */
    @PostMapping("/getIotDeviceNowTotalEnergy")
    List<IotDeviceEnergyDto> getIotDeviceNowTotalEnergy(@RequestBody IotDeviceEnergyParam queryDto);
}
