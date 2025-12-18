package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 工价创建导出对象
 *
 * @author WangY
 * @date 2024/07/10
 */
@Data
@ExcelIgnoreUnannotated
public class ModelAnalysisProcessWagesExportVo {

    @ExcelProperty(value = "顺序号", order = 10)
    private Integer costSortNumber;

    @ExcelProperty(value = "工序代码", order = 20)
    private String processCode;

    @ExcelProperty(value = "工序名称", order = 30)
    private String processName;

    @ExcelProperty(value = "工价", order = 40)
    private BigDecimal wages;

    @ExcelProperty(value = "标准时间", order = 50)
    private Integer standTime;

    @ExcelProperty(value = "是否禁用", order = 60)
    private String disableFlagName;

    @ExcelProperty(value = "部件", order = 70)
    private String componentName;

    @ExcelProperty(value = "工段", order = 80)
    private String workshopName;

    @ExcelProperty(value = "机种", order = 90)
    private String machineTypeName;

    @ExcelProperty(value = "针步类别", order = 100)
    private String clothingTypeName;

    @ExcelProperty(value = "排流水时间", order = 110)
    private Integer drainageTime;

    @ExcelProperty(value = "基准时间", order = 120)
    private Integer analysisTime;

    @ExcelProperty(value = "异常时间", order = 130)
    private Integer abnormalTime;

    @ExcelProperty(value = "测定时间", order = 140)
    private Integer measureTime;

    @ExcelProperty(value = "测时件资", order = 150)
    private BigDecimal measurePrice;

    @ExcelProperty(value = "异常单价", order = 160)
    private BigDecimal abnormalPrice;

    @ExcelProperty(value = "款宽放", order = 170)
    private BigDecimal timeAllowance;

    @ExcelProperty(value = "工序等级名", order = 180)
    private String processLevelName;

    @ExcelProperty(value = "秒标准工价", order = 190)
    private BigDecimal secondStandPrice;

    @ExcelProperty(value = "难易系数", order = 200)
    private BigDecimal difficultyLevel;

    @ExcelProperty(value = "订单系数", order = 210)
    private BigDecimal orderCoefficient;

    @ExcelProperty(value = "创建人", order = 220)
    private String createName;

    @ExcelProperty(value = "创建时间", order = 230)
    private LocalDateTime createTime;

    @ExcelProperty(value = "修改人", order = 240)
    private String updateName;
    @ExcelProperty(value = "修改时间", order = 250)
    private LocalDateTime updateTime;

    @ExcelProperty(value = "同步类型名称", order = 260)
    private String syncTypeName;
}
