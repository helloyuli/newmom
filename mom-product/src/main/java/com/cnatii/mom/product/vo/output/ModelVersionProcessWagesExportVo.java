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
public class ModelVersionProcessWagesExportVo {

    @ExcelProperty(value = "顺序号", order = 10)
    private Integer costSortNumber;

    @ExcelProperty(value = "工序代码", order = 20)
    private String processCode;

    @ExcelProperty(value = "工序名称", order = 30)
    private String processName;

    @ExcelProperty(value = "工序类别", order = 40)
    private String categoryName;

    @ExcelProperty(value = "工序备注", order = 50)
    private String processMemo;

    @ExcelProperty(value = "工序等级名", order = 60)
    private String processLevelName;

    @ExcelProperty(value = "订单系数", order = 70)
    private BigDecimal orderCoefficient;

    @ExcelProperty(value = "标准工价", order = 80)
    private BigDecimal wages;

    @ExcelProperty(value = "倍率工价", order = 90)
    private BigDecimal multipleWages;

    @ExcelProperty(value = "基准时间", order = 100)
    private Integer analysisTime;

    @ExcelProperty(value = "标准时间", order = 110)
    private Integer standTime;

    @ExcelProperty(value = "部件", order = 120)
    private String componentName;

    @ExcelProperty(value = "工段", order = 130)
    private String workshopName;

    @ExcelProperty(value = "机种", order = 140)
    private String machineTypeName;

    @ExcelProperty(value = "针步类别", order = 150)
    private String clothingTypeName;

    @ExcelProperty(value = "排流水时间", order = 160)
    private Integer drainageTime;

    @ExcelProperty(value = "创建人", order = 170)
    private String createName;

    @ExcelProperty(value = "创建时间", order = 180)
    private LocalDateTime createTime;

    @ExcelProperty(value = "修改人", order = 190)
    private String updateName;
    @ExcelProperty(value = "修改时间", order = 200)
    private LocalDateTime updateTime;
}
