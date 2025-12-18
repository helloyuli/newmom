package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.add.DeviceBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.DeviceBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.DeviceBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.DeviceBindViewDto;
import com.cnatii.mom.crop.vo.input.DeviceBindPostVo;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.List;

/**
 * <p>
 * 设备绑定明细表 服务类
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */
public interface DeviceBindService {

    /**
     * 更新绑定拉布机设备列表
     * @param deviceBindAddDto
     * @return
     */
    Boolean updateDeviceBind(DeviceBindAddDto deviceBindAddDto);

    /**
     * 查询拉布机设备列表---> 基础数据来源
     */
    List<ObjectNode> querySpreaderDeviceList();

    /**
     * 根据条件查询设备绑定明细表列表
     * @param queryDeviceBindDto
     * @return
     */
    List<DeviceBindViewDto> queryList(DeviceBindQueryDto queryDeviceBindDto);

    /**
     * 更新设备绑定人员
     * @param param
     * @return
     */
    Boolean updateBindDevicePerson(String param);
}
