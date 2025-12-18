package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataDeviceTypeAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceTypeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.data.entity.DeviceType;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 设备类型表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
public interface DeviceTypeBiz extends IService<DeviceType> {

    /**
     * 新增设备类型表信息
     *
     * @param addDeviceTypeDto 新增设备类型表信息
     * @return 新增设备类型表信息
     */
    Boolean add(DataDeviceTypeAddDto addDeviceTypeDto);


    /**
     * 批量新增设备类型表信息
     *
     * @param addDeviceTypeDtoList 批量新增设备类型表信息
     * @return 批量新增设备类型表信息
     */
    Boolean batchAdd(List<DataDeviceTypeAddDto> addDeviceTypeDtoList);


    /**
     * 更新设备类型表信息
     *
     * @param modifyDeviceTypeDto 更新设备类型表信息
     * @return 更新设备类型表信息
     */
    Boolean update(DataDeviceTypeModifyDto modifyDeviceTypeDto);


    /**
     * 删除设备类型表信息
     *
     * @param id 设备类型表Id
     * @return 删除设备类型表信息
     */
    Boolean delete(String id);


    /**
     * 根据设备类型表ID查询设备类型表信息
     *
     * @param id 设备类型表ID
     * @return 根据设备类型表ID查询设备类型表信息
     */
    DeviceType queryById(String id);


    /**
     * 根据条件查询设备类型表 信息
     *
     * @param queryDeviceTypeDto 查询设备类型表dto
     * @return 设备类型表 信息
     */
    DeviceType queryByModel(DataDeviceTypeQueryDto queryDeviceTypeDto);


    /**
     * 查询设备类型表列表（不分页）
     *
     * @param queryDeviceTypeDto 查询设备类型表dto
     * @return 设备类型表列表
     */
    List<DeviceType> queryList(DataDeviceTypeQueryDto queryDeviceTypeDto);


    /**
     * 分页查询设备类型表列表
     *
     * @param queryDeviceTypeDto 查询设备类型表dto
     * @return 设备类型表列表
     */
    PageInfo<DataDeviceTypeViewDto> queryDeviceTypePage(DataDeviceTypeQueryDto queryDeviceTypeDto);

}
