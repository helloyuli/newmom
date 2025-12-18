package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.DevicePerson;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DevicePersonAddDto;
import com.cnatii.mom.common.data.dto.modify.DevicePersonModifyDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 设备操作员表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-05-09
 */
public interface DevicePersonBiz extends IService<DevicePerson> {

    /**
     * 新增设备操作员表信息
     *
     * @param addDevicePersonDto 新增设备操作员表信息
     * @return 新增设备操作员表信息
     */
    Boolean add(DevicePersonAddDto addDevicePersonDto);


    /**
     * 批量新增设备操作员表信息
     *
     * @param addDevicePersonDtoList 批量新增设备操作员表信息
     * @return 批量新增设备操作员表信息
     */
    Boolean batchAdd(List<DevicePersonAddDto> addDevicePersonDtoList);


    /**
     * 更新设备操作员表信息
     *
     * @param modifyDevicePersonDto 更新设备操作员表信息
     * @return 更新设备操作员表信息
     */
    Boolean update(DevicePersonModifyDto modifyDevicePersonDto);


    /**
     * 删除设备操作员表信息
     *
     * @param id 设备操作员表Id
     * @return 删除设备操作员表信息
     */
    Boolean delete(String id);


    /**
     * 根据设备操作员表ID查询设备操作员表信息
     *
     * @param id 设备操作员表ID
     * @return 根据设备操作员表ID查询设备操作员表信息
     */
    DevicePerson queryById(String id);


    /**
     * 根据条件查询设备操作员表 信息
     *
     * @param queryDevicePersonDto 查询设备操作员表dto
     * @return 设备操作员表 信息
     */
    DevicePerson queryByModel(DevicePersonQueryDto queryDevicePersonDto);


    /**
     * 查询设备操作员表列表（不分页）
     *
     * @param queryDevicePersonDto 查询设备操作员表dto
     * @return 设备操作员表列表
     */
    List<DevicePerson> queryList(DevicePersonQueryDto queryDevicePersonDto);


    /**
     * 分页查询设备操作员表列表
     *
     * @param queryDevicePersonDto 查询设备操作员表dto
     * @return 设备操作员表列表
     */
    PageInfo<DevicePersonViewDto> queryDevicePersonPage(DevicePersonQueryDto queryDevicePersonDto);

}
