package com.cnatii.mom.report.vo.input.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;


/**
 * 配套用量核对报表导出
 *
 * @author WangY
 * @date 2023/09/26
 */
@Data
public class EasyPoiCropMatingInfo {
    @Excel(name = "序号", width = 5)
    private Integer serialNumber;

    @Excel(name = "款号", width = 15)
    private String modelCode;

    @Excel(name = "货号", width = 15)
    private String articleNo;

    @Excel(name = "颜色", width = 15)
    private String color;

    @Excel(name = "布种", width = 5)
    private String partCode;

    @Excel(name = "面料", width = 15)
    private String materialName;

    @Excel(name = "应用码数", isStatistics = true, width = 15)
    private BigDecimal usedMarker;

    @Excel(name = "实际码数", isStatistics = true, width = 15)
    private BigDecimal realityUsedMarker;

    @Excel(name = "损耗", isStatistics = true, width = 15)
    private BigDecimal wastage;

}
