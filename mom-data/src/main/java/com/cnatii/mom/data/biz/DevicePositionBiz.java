package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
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
public interface DevicePositionBiz extends IService<DevicePosition> {

    /**
     * 新增设备位置表信息
     *
     * @param addDevicePositionDto 新增设备位置表信息
     * @return 新增设备位置表信息
     */
    Boolean add(DataDevicePositionAddDto addDevicePositionDto);


    /**
     * 批量新增设备位置表信息
     *
     * @param addDevicePositionDtoList 批量新增设备位置表信息
     * @return 批量新增设备位置表信息
     */
    Boolean batchAdd(List<DataDevicePositionAddDto> addDevicePositionDtoList);


    /**
     * 更新设备位置表信息
     *
     * @param modifyDevicePositionDto 更新设备位置表信息
     * @return 更新设备位置表信息
     */
    Boolean update(DataDevicePositionModifyDto modifyDevicePositionDto);


    /**
     * 删除设备位置表信息
     *
     * @param id 设备位置表Id
     * @return 删除设备位置表信息
     */
    Boolean delete(String id);


    /**
     * 根据设备位置表ID查询设备位置表信息
     *
     * @param id 设备位置表ID
     * @return 根据设备位置表ID查询设备位置表信息
     */
    DevicePosition queryById(String id);


    /**
     * 根据条件查询设备位置表 信息
     *
     * @param queryDevicePositionDto 查询设备位置表dto
     * @return 设备位置表 信息
     */
    DevicePosition queryByModel(DataDevicePositionQueryDto queryDevicePositionDto);


    /**
     * 查询设备位置表列表（不分页）
     *
     * @param queryDevicePositionDto 查询设备位置表dto
     * @return 设备位置表列表
     */
    List<DevicePosition> queryList(DataDevicePositionQueryDto queryDevicePositionDto);


    /**
     * 分页查询设备位置表列表
     *
     * @param queryDevicePositionDto 查询设备位置表dto
     * @return 设备位置表列表
     */
    PageInfo<DataDevicePositionViewDto> queryDevicePositionPage(DataDevicePositionQueryDto queryDevicePositionDto);

}
