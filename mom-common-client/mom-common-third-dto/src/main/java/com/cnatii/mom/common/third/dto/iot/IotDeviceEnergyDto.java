package com.cnatii.mom.common.third.dto.iot;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author gcl
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IotDeviceEnergyDto {
    /**
     * 监测点名称
     */
    private String monitorName;

    /**
     * 资产编码
     */
    private String assetsCode;

    /**
     * 日期
     */
    private String day;

    /**
     * 耗电量
     */
    private BigDecimal used;

    /**
     * 当天电表最大值
     */
    private BigDecimal maxUsed;

    /**
     * 分组名称
     */
    private String groupName;

    /**
     * 分组名称路径
     */
    private String namePath;

    /**
     * 设备编号
     */
    private String deviceCode;
}
