package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataDevicePersonClientFallback;
import com.cnatii.mom.common.data.dto.modify.DevicePersonModifyDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 设备操作员表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-05-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_device_person", contextId = "DataDevicePersonClient", fallback = DataDevicePersonClientFallback.class)
public interface DataDevicePersonClient {

    /**
     * 查询设备操作员表列表
     *
     * @return 设备操作员表列表
     */
    @PostMapping("/queryList")
    List<DevicePersonViewDto> queryList(@RequestBody DevicePersonQueryDto queryDto);

    /**
     * 更新设备操作员表
     *
     * @param personModifyDto 设备操作员表
     * @return 是否成功
     */
    @PostMapping("/updateDevicePerson")
    Boolean updateDevicePerson(@RequestBody DevicePersonModifyDto personModifyDto);
}
