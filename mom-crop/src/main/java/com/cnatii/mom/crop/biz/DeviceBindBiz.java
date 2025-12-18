package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.DeviceBind;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.DeviceBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.DeviceBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.DeviceBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.DeviceBindViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 设备绑定明细表 服务类
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */
public interface DeviceBindBiz extends IService<DeviceBind> {

        /**
         * 新增设备绑定明细表信息
         *
         * @param addDeviceBindDto 新增设备绑定明细表信息
         * @return 新增设备绑定明细表信息
         */
        Boolean add(DeviceBindAddDto addDeviceBindDto);


        /**
         * 批量新增设备绑定明细表信息
         *
         * @param addDeviceBindDtoList 批量新增设备绑定明细表信息
         * @return 批量新增设备绑定明细表信息
         */
        Boolean batchAdd(List<DeviceBindAddDto> addDeviceBindDtoList);


        /**
         * 更新设备绑定明细表信息
         *
         * @param modifyDeviceBindDto 更新设备绑定明细表信息
         * @return 更新设备绑定明细表信息
         */
        Boolean update(DeviceBindModifyDto modifyDeviceBindDto);


        /**
         * 删除设备绑定明细表信息
         *
         * @param id 设备绑定明细表Id
         * @return 删除设备绑定明细表信息
         */
        Boolean delete(String id);


        /**
         * 根据设备绑定明细表ID查询设备绑定明细表信息
         *
         * @param id 设备绑定明细表ID
         * @return 根据设备绑定明细表ID查询设备绑定明细表信息
         */
    DeviceBind queryById(String id);


        /**
         * 根据条件查询设备绑定明细表 信息
         *
         * @param queryDeviceBindDto 查询设备绑定明细表dto
         * @return 设备绑定明细表 信息
         */
    DeviceBind queryByModel(DeviceBindQueryDto queryDeviceBindDto);


        /**
         * 查询设备绑定明细表列表（不分页）
         *
         * @param queryDeviceBindDto 查询设备绑定明细表dto
         * @return 设备绑定明细表列表
         */
        List<DeviceBind> queryList(DeviceBindQueryDto queryDeviceBindDto);


        /**
         * 分页查询设备绑定明细表列表
         *
         * @param queryDeviceBindDto 查询设备绑定明细表dto
         * @return 设备绑定明细表列表
         */
        PageInfo<DeviceBindViewDto> queryDeviceBindPage(DeviceBindQueryDto queryDeviceBindDto);

        }
