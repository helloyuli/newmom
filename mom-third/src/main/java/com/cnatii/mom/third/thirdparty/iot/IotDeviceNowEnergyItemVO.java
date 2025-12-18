package com.cnatii.mom.third.thirdparty.iot;

import lombok.Data;

/**
 * @author gcl
 */
@Data
public class IotDeviceNowEnergyItemVO {
    /**
     * id
     */
    private  String id;

    /**
     * 名称 实际总电能
     */
    private  String name;

    /**
     * 总耗电量
     */
    private  String defaultValue;

}
