package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DeviceTypeThreadAddDto;
import com.cnatii.mom.common.data.dto.modify.DeviceTypeThreadModifyDto;
import com.cnatii.mom.common.data.dto.query.DeviceTypeThreadQueryDto;
import com.cnatii.mom.common.data.dto.view.DeviceTypeThreadViewDto;
import com.cnatii.mom.data.entity.DeviceTypeThread;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 设备类型线材配置表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-10
 */
public interface DeviceTypeThreadBiz extends IService<DeviceTypeThread> {

    /**
     * 新增设备类型线材配置表信息
     *
     * @param addDeviceTypeThreadDto 新增设备类型线材配置表信息
     * @return 新增设备类型线材配置表信息
     */
    Boolean add(DeviceTypeThreadAddDto addDeviceTypeThreadDto);


    /**
     * 批量新增设备类型线材配置表信息
     *
     * @param addDeviceTypeThreadDtoList 批量新增设备类型线材配置表信息
     * @return 批量新增设备类型线材配置表信息
     */
    Boolean batchAdd(List<DeviceTypeThreadAddDto> addDeviceTypeThreadDtoList);
 

    /**
     * 更新设备类型线材配置表信息
     *
     * @param modifyDeviceTypeThreadDto 更新设备类型线材配置表信息
     * @return 更新设备类型线材配置表信息
     */
    Boolean update(DeviceTypeThreadModifyDto modifyDeviceTypeThreadDto);


    /**
     * 删除设备类型线材配置表信息
     *
     * @param id 设备类型线材配置表Id
     * @return 删除设备类型线材配置表信息
     */
    Boolean delete(String id);


    /**
     * 根据设备类型线材配置表ID查询设备类型线材配置表信息
     *
     * @param id 设备类型线材配置表ID
     * @return 根据设备类型线材配置表ID查询设备类型线材配置表信息
     */
    DeviceTypeThread queryById(String id);


    /**
     * 根据条件查询设备类型线材配置表 信息
     *
     * @param queryDeviceTypeThreadDto 查询设备类型线材配置表dto
     * @return 设备类型线材配置表 信息
     */
    DeviceTypeThread queryByModel(DeviceTypeThreadQueryDto queryDeviceTypeThreadDto);


    /**
     * 查询设备类型线材配置表列表（不分页）
     *
     * @param queryDeviceTypeThreadDto 查询设备类型线材配置表dto
     * @return 设备类型线材配置表列表
     */
    List<DeviceTypeThread> queryList(DeviceTypeThreadQueryDto queryDeviceTypeThreadDto);


    /**
     * 分页查询设备类型线材配置表列表
     *
     * @param queryDeviceTypeThreadDto 查询设备类型线材配置表dto
     * @return 设备类型线材配置表列表
     */
    PageInfo<DeviceTypeThreadViewDto> queryDeviceTypeThreadPage(DeviceTypeThreadQueryDto queryDeviceTypeThreadDto);

}
