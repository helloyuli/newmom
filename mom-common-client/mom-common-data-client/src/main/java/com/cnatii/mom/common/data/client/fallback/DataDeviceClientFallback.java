package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataDeviceClient;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 设备信息表
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Component
public class DataDeviceClientFallback implements DataDeviceClient {

    @Override
    public List<DataDeviceViewDto> queryDeviceList(DataDeviceQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataDeviceViewDto queryDeviceByModel(DataDeviceQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");

    }

}
