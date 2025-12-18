package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataDevicePersonClient;
import com.cnatii.mom.common.data.dto.modify.DevicePersonModifyDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 设备操作员表
 * </p>
 *
 * @author hcy
 * @since 2025-05-10
 */
@Component
public class DataDevicePersonClientFallback implements DataDevicePersonClient {

    @Override
    public List<DevicePersonViewDto> queryList(DevicePersonQueryDto queryDto) {
        return List.of();
    }

    @Override
    public Boolean updateDevicePerson(DevicePersonModifyDto personModifyDto) {
        throw new RuntimeException();
    }
}
