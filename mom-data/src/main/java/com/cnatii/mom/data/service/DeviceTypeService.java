package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataDeviceTypeAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceTypeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 设备类型表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
public interface DeviceTypeService {

    Boolean add(DataDeviceTypeAddDto addDto);

    Boolean update(DataDeviceTypeModifyDto modifyDto);

    PageInfo<DataDeviceTypeViewDto> queryDeviceTypePage(DataDeviceTypeQueryDto queryDeviceTypeDto);

    Boolean delete(String id);
}
