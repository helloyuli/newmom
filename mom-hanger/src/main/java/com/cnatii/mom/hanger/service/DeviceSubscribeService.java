package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.modify.DeviceSubscribeModifyDto;

/**
 * <p>
 * 设备订阅表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
public interface DeviceSubscribeService {

    /**
     * 查询设备是否已经订阅
     *
     * @param mac mac地址
     * @return 是否绑定
     */
    Boolean isBandDeviceSub(String mac);

    /**
     * 设备绑定和解绑
     *
     * @param modifyDto 更新设备订阅表vo
     * @return 更新结果
     */
    Boolean switchBind(DeviceSubscribeModifyDto modifyDto);
}
