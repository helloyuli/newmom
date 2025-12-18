package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.query.DeviceTypeThreadQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.data.biz.DeviceTypeBiz;
import com.cnatii.mom.data.biz.DeviceTypeThreadBiz;
import com.cnatii.mom.data.entity.DeviceType;
import com.cnatii.mom.data.entity.DeviceTypeThread;
import com.cnatii.mom.data.mapper.DeviceTypeMapper;
import com.cnatii.mom.data.mapper.DeviceTypeThreadMapper;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 设备表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/deviceType")
public class DeviceTypeRemote {

    private final DeviceTypeBiz biz;

    @Resource
    private DeviceTypeThreadBiz threadBiz;

    @Autowired
    public DeviceTypeRemote(DeviceTypeBiz biz) {
        this.biz = biz;
    }


    /**
     * 根据条件查询设备类型信息
     *
     * @param queryDto 查询dto
     * @return 设备类型详情
     */
    @PostMapping(value = "/queryDeviceTypeByModel")
    DataDeviceTypeViewDto queryDeviceTypeByModel(@RequestBody DataDeviceTypeQueryDto queryDto) {
        DeviceType deviceType = biz.queryByModel(queryDto);
        if (ObjectUtil.isEmpty(deviceType)) {
            return null;
        }

        DataDeviceTypeViewDto deviceTypeView = DeviceTypeMapper.INSTANCE.entity2ViewDto(deviceType);
        List<DeviceTypeThread> threadList = threadBiz.queryList(DeviceTypeThreadQueryDto.builder()
                .deviceTypeId(deviceTypeView.getId())
                .build());

        deviceTypeView.setThreads(DeviceTypeThreadMapper.INSTANCE.entityList2ViewDtoList(threadList));
        return deviceTypeView;
    }

    /**
     * 根据条件查询设备类型信息
     *
     * @param queryDto 查询dto
     * @return 设备类型详情
     */
    @PostMapping(value = "/queryDeviceTypeList")
    List<DataDeviceTypeViewDto> queryDeviceTypeList(@RequestBody DataDeviceTypeQueryDto queryDto) {
        List<DeviceType> deviceTypeList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(deviceTypeList)) {
            return null;
        }

        return DeviceTypeMapper.INSTANCE.entityList2ViewDtoList(deviceTypeList);
    }
}