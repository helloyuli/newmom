package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.data.biz.DeviceBiz;
import com.cnatii.mom.data.entity.Device;
import com.cnatii.mom.data.mapper.DeviceMapper;
import com.cnatii.mom.data.service.DeviceService;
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
@RequestMapping("/remote/device")
public class DeviceRemote {

    private final DeviceBiz biz;
    private final DeviceService service;

    @Autowired
    public DeviceRemote(DeviceBiz biz, DeviceService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 查询设备信息列表
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryDeviceList")
    public List<DataDeviceViewDto> queryDeviceList(@RequestBody DataDeviceQueryDto queryDto) {

        List<DataDeviceViewDto> devices = service.queryList(queryDto);

        return devices;
    }


    /**
     * 根据条件查询设备信息
     * @param queryDto 查询dto
     * @return 设备详情
     */
    @PostMapping(value = "/queryDeviceByModel")
    DataDeviceViewDto queryDeviceByModel(@RequestBody  DataDeviceQueryDto queryDto){
        Device device = biz.queryByModel(queryDto);
        if (ObjectUtil.isEmpty(device)){
            return null;
        }

        return DeviceMapper.INSTANCE.entity2ViewDto(device);
    }
}
