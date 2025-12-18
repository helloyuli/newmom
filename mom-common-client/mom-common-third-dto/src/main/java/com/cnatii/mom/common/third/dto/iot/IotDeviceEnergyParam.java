package com.cnatii.mom.common.third.dto.iot;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class IotDeviceEnergyParam {
    /**
     * 查询时间
     */
    private LocalDate queryDate;
    /**
     * 设备id列表
     */
    private List<String> monitorIds;
    /**
     * 设备名称
     */
    private String monitorName;
    /**
     * 园区
     */
    private String namePath;



    /**
     * 分组级别(从0开始，0为根节点)
     */
    private Integer groupLevel;
    /**
     * 分组级别
     */
    private String groupCode;
}
