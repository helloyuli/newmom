package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataDeviceTypeClient;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 设备类型表
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Component
public class DataDeviceTypeClientFallback implements DataDeviceTypeClient {


    @Override
    public DataDeviceTypeViewDto queryDeviceTypeByModel(DataDeviceTypeQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");

    }

    @Override
    public List<DataDeviceTypeViewDto> queryDeviceTypeList(DataDeviceTypeQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
