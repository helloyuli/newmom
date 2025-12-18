package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 工序分析导出对象
 *
 * @author WangY
 * @date 2024/01/24
 */
@Data
@ExcelIgnoreUnannotated
public class ModelAnalysisProcessTaExportVo {
    @ExcelProperty(value = "顺序号", order = 1)
    private Integer costSortNumber;

    @ExcelProperty(value = "工序代码", order = 2)
    private String processCode;

    @ExcelProperty(value = "工序名称", order = 3)
    private String processName;

    @ExcelProperty(value = "工序等级", order = 4)
    private String processLevelName;

    @ExcelProperty(value = "工序类别", order = 5)
    private String categoryCode;

    @ExcelProperty(value = "部件", order = 6)
    private String componentName;

    @ExcelProperty(value = "工段", order = 7)
    private String workshopName;

    @ExcelProperty(value = "针步类别", order = 8)
    private String clothingTypeName;

    @ExcelProperty(value = "机种", order = 9)
    private String machineTypeName;

    @ExcelProperty(value = "宽放", order = 10)
    private BigDecimal timeAllowance;

    @ExcelProperty(value = "订单系数", order = 11)
    private BigDecimal orderCoefficient;

    @ExcelProperty(value = "标准时间", order = 12)
    private Integer standTime;

    @ExcelProperty(value = "工价", order = 13)
    private BigDecimal wages;

    @ExcelProperty(value = "禁用启用标志", order = 14)
    private String disableFlagName;

    @ExcelProperty(value = "更新人", order = 15)
    private String updateName;

    @ExcelProperty(value = "更新时间", order = 16)
    private LocalDateTime updateTime;
}