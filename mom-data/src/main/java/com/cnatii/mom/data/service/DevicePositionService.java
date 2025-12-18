package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataDevicePositionAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDevicePositionModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDevicePositionQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDevicePositionViewDto;
import com.cnatii.mom.data.entity.DevicePosition;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 设备位置表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
public interface DevicePositionService {


    /**
     * 按照条件分页查列表
     * @param queryDto 查询dto
     * @return 返回列表
     */
    PageInfo<DataDevicePositionViewDto> queryDevicePositionPage(DataDevicePositionQueryDto queryDto);

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return 返回列表
     */
    List<DataDevicePositionViewDto> queryList(DataDevicePositionQueryDto queryDto);

    /**
     * 新增设备位置
     * @param addDto 新增dto
     * @return
     */
    Boolean add(DataDevicePositionAddDto addDto);

    /**
     * 新增设备位置
     * @param modifyDto 修改dto
     * @return
     */
    Boolean update(DataDevicePositionModifyDto modifyDto);
}
