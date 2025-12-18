package com.cnatii.mom.third.thirdparty.iot;

import lombok.Data;

import java.util.List;

/**
 * @author gcl
 */
@Data
public class IotDeviceNowEnergyVO {
    /**
     * 名称
     */
    private  String name;
    /**
     * 设备编号
     */
    private  String deviceNum;

    /**
     * 电能数据
     */
    private List<IotDeviceNowEnergyItemVO> modelAttrs;
}
