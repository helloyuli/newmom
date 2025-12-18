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
public class IotDeviceNewTotalEnergyVo {
    /**
     * 监测点名称
     */
    @Schema(description = "设备名称")
    private String monitorName;

    /**
     * 表号
     */
    @Schema(description = "表号")
    private Integer num;

    /**
     * 耗量
     */
    @Schema(description = "实际总耗能")
    private BigDecimal maxUsed;


}
