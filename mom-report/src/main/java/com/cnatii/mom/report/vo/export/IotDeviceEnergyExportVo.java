package com.cnatii.mom.report.vo.export;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * IOT能耗导出对象
 *
 * @author zhuangwj
 * @date 2025/11/21
 */
@Setter
@Getter
public class IotDeviceEnergyExportVo {
    /**
     * 监测点名称
     */
    @Excel(name = "设备名称")
    private String monitorName;

    /**
     * 资产编码
     */
    @Excel(name = "资产编码")
    private String assetsCode;

    /**
     * 日期
     */
    @Excel(name = "日期")
    private String day;

    /**
     * 耗电量
     */
    @Excel(name = "耗电量")
    private BigDecimal used;
    /**
     * 当天电表最大值
     */
    @Excel(name = "实际总电能")
    private BigDecimal maxUsed;
}
