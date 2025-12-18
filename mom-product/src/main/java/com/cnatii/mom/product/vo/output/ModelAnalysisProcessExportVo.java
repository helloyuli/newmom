package com.cnatii.mom.product.vo.output;

import cn.afterturn.easypoi.excel.annotation.Excel;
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
public class ModelAnalysisProcessExportVo {

    @ExcelProperty(value = "顺序号", order = 1)
    private Integer costSortNumber;

    @ExcelProperty(value = "工序代码", order = 2)
    private String processCode;

    @ExcelProperty(value = "工序名称", order = 3)
    private String processName;

    @ExcelProperty(value = "部件", order = 4)
    private String componentName;

    @ExcelProperty(value = "工段", order = 5)
    private String workshopName;

    @ExcelProperty(value = "针步类别", order = 6)
    private String clothingTypeName;

    @ExcelProperty(value = "机种", order = 7)
    private String machineTypeName;

    @ExcelProperty(value = "工序等级", order = 8)
    private String processLevelName;

    @ExcelProperty(value = "难易系数", order = 9)
    private BigDecimal difficultyLevel;

    @ExcelProperty(value = "基准时间", order = 10)
    private Integer analysisTime;

    @ExcelProperty(value = "异常时间", order = 11)
    private Integer abnormalTime;

    @ExcelProperty(value = "测定时间", order = 12)
    private Integer measureTime;

    @ExcelProperty(value = "测时件资", order = 13)
    private BigDecimal measurePrice;

    @ExcelProperty(value = "异常单价", order = 14)
    private BigDecimal abnormalPrice;

    @ExcelProperty(value = "宽放", order = 15)
    private BigDecimal timeAllowance;

    @ExcelProperty(value = "订单系数", order = 16)
    private BigDecimal orderCoefficient;

    @ExcelProperty(value = "秒标准工价", order = 17)
    private BigDecimal secondStandPrice;

    @ExcelProperty(value = "标准时间", order = 18)
    private Integer standTime;

    @ExcelProperty(value = "工价", order = 19)
    private BigDecimal wages;

    @ExcelProperty(value = "禁用启用标志", order = 20)
    private String disableFlagName;

    @ExcelProperty(value = "同步类型名称", order = 21)
    private String syncTypeName;

    @ExcelProperty(value = "更新人", order = 22)
    private String updateName;

    @ExcelProperty(value = "更新时间", order = 23)
    private LocalDateTime updateTime;
}
