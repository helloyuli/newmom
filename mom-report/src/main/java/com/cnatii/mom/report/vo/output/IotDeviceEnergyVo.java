package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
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
public class IotDeviceEnergyVo {
    /**
     * 监测点名称
     */
    @Schema(description = "设备名称")
    private String monitorName;

    /**
     * 资产编码
     */
    @Schema(description = "资产编码")
    private String assetsCode;

    /**
     * 日期
     */
    @Schema(description = "日期")
    private String day;

    /**
     * 耗量
     */
    @Schema(description = "耗能")
    private BigDecimal used;


    /**
     * 当天电表最大值
     */
    @Schema(description = "实际总电能")
    private BigDecimal maxUsed;
    /**
     * 分组名称路径
     */
    @Schema(description = "分组路径")
    private String namePath;



}
