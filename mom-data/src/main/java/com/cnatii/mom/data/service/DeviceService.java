package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataDeviceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.data.entity.Device;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 设备信息表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
public interface DeviceService {

    /**
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataDeviceViewDto}>
     */
    PageInfo<DataDeviceViewDto> queryDevicePage(DataDeviceQueryDto queryDto);

    /**
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertModel(DataDeviceAddDto addDto);


    /**
     * @param modifyDto 更新dto
     * @return {@link Boolean}
     */
    Boolean updateModel(DataDeviceModifyDto modifyDto);

    /**
     * 根据id查询详情
     *
     * @param id 设备id
     * @return 详情
     */
    DataDeviceViewDto queryById(String id);

    List<DataDeviceViewDto> queryList(DataDeviceQueryDto queryDeviceDto);
}
