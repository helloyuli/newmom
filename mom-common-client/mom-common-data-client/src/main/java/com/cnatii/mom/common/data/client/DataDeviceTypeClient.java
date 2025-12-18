package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataDeviceTypeClientFallback;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 设备类型表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/deviceType", contextId = "DataDeviceTypeClient", fallback = DataDeviceTypeClientFallback.class)
public interface DataDeviceTypeClient {

    /**
     * 根据条件查询设备类型信息
     *
     * @param queryDto 查询dto
     * @return 设备类型详情
     */
    @PostMapping(value = "/queryDeviceTypeByModel")
    DataDeviceTypeViewDto queryDeviceTypeByModel(@RequestBody DataDeviceTypeQueryDto queryDto);

    /**
     * 根据条件查询设备类型信息
     *
     * @param queryDto 查询dto
     * @return 设备类型详情
     */
    @PostMapping(value = "/queryDeviceTypeList")
    List<DataDeviceTypeViewDto> queryDeviceTypeList(@RequestBody DataDeviceTypeQueryDto queryDto);

}
