package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataDeviceClientFallback;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 设备信息表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/device", contextId = "DataDeviceClient", fallback = DataDeviceClientFallback.class)
public interface DataDeviceClient {
    /**
     * 查询设备信息列表
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryDeviceList")
    List<DataDeviceViewDto> queryDeviceList(@RequestBody DataDeviceQueryDto queryDto);

    /**
     * 根据条件查询设备信息
     *
     * @param queryDto 查询dto
     * @return 设备详情
     */
    @PostMapping(value = "/queryDeviceByModel")
    DataDeviceViewDto queryDeviceByModel(@RequestBody DataDeviceQueryDto queryDto);
}
