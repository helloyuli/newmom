package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataDeviceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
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
public interface DeviceBiz extends IService<Device> {

    /**
     * 新增设备信息表信息
     *
     * @param addDeviceDto 新增设备信息表信息
     * @return 新增设备信息表信息
     */
    Boolean add(DataDeviceAddDto addDeviceDto);


    /**
     * 批量新增设备信息表信息
     *
     * @param addDeviceDtoList 批量新增设备信息表信息
     * @return 批量新增设备信息表信息
     */
    Boolean batchAdd(List<DataDeviceAddDto> addDeviceDtoList);


    /**
     * 更新设备信息表信息
     *
     * @param modifyDeviceDto 更新设备信息表信息
     * @return 更新设备信息表信息
     */
    Boolean update(DataDeviceModifyDto modifyDeviceDto);


    /**
     * 删除设备信息表信息
     *
     * @param id 设备信息表Id
     * @return 删除设备信息表信息
     */
    Boolean delete(String id);


    /**
     * 根据设备信息表ID查询设备信息表信息
     *
     * @param id 设备信息表ID
     * @return 根据设备信息表ID查询设备信息表信息
     */
    Device queryById(String id);


    /**
     * 根据条件查询设备信息表 信息
     *
     * @param queryDeviceDto 查询设备信息表dto
     * @return 设备信息表 信息
     */
    Device queryByModel(DataDeviceQueryDto queryDeviceDto);


    /**
     * 查询设备信息表列表（不分页）
     *
     * @param queryDeviceDto 查询设备信息表dto
     * @return 设备信息表列表
     */
    List<Device> queryList(DataDeviceQueryDto queryDeviceDto);


    /**
     * 分页查询设备信息表列表
     *
     * @param queryDeviceDto 查询设备信息表dto
     * @return 设备信息表列表
     */
    PageInfo<DataDeviceViewDto> queryDevicePage(DataDeviceQueryDto queryDeviceDto);

}
