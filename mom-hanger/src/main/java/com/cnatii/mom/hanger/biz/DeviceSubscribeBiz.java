package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.DeviceSubscribeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DeviceSubscribeModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DeviceSubscribeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DeviceSubscribeViewDto;
import com.cnatii.mom.hanger.entity.DeviceSubscribe;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 设备订阅表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
public interface DeviceSubscribeBiz extends IService<DeviceSubscribe> {

    /**
     * 新增设备订阅表信息
     *
     * @param addDeviceSubscribeDto 新增设备订阅表信息
     * @return 新增设备订阅表信息
     */
    Boolean add(DeviceSubscribeAddDto addDeviceSubscribeDto);


    /**
     * 批量新增设备订阅表信息
     *
     * @param addDeviceSubscribeDtoList 批量新增设备订阅表信息
     * @return 批量新增设备订阅表信息
     */
    Boolean batchAdd(List<DeviceSubscribeAddDto> addDeviceSubscribeDtoList);


    /**
     * 更新设备订阅表信息
     *
     * @param modifyDeviceSubscribeDto 更新设备订阅表信息
     * @return 更新设备订阅表信息
     */
    Boolean update(DeviceSubscribeModifyDto modifyDeviceSubscribeDto);


    /**
     * 删除设备订阅表信息
     *
     * @param id 设备订阅表Id
     * @return 删除设备订阅表信息
     */
    Boolean delete(String id);


    /**
     * 根据设备订阅表ID查询设备订阅表信息
     *
     * @param id 设备订阅表ID
     * @return 根据设备订阅表ID查询设备订阅表信息
     */
    DeviceSubscribe queryById(String id);


    /**
     * 根据条件查询设备订阅表 信息
     *
     * @param queryDeviceSubscribeDto 查询设备订阅表dto
     * @return 设备订阅表 信息
     */
    DeviceSubscribe queryByModel(DeviceSubscribeQueryDto queryDeviceSubscribeDto);


    /**
     * 查询设备订阅表列表（不分页）
     *
     * @param queryDeviceSubscribeDto 查询设备订阅表dto
     * @return 设备订阅表列表
     */
    List<DeviceSubscribe> queryList(DeviceSubscribeQueryDto queryDeviceSubscribeDto);


    /**
     * 分页查询设备订阅表列表
     *
     * @param queryDeviceSubscribeDto 查询设备订阅表dto
     * @return 设备订阅表列表
     */
    PageInfo<DeviceSubscribeViewDto> queryDeviceSubscribePage(DeviceSubscribeQueryDto queryDeviceSubscribeDto);

    /**
     * 根据条件更新对应的信息
     *
     * @param deviceSubscribe
     * @return
     */
    Boolean updateByParam(DeviceSubscribe deviceSubscribe);
}
