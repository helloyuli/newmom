package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 工序编排导出对象
 *
 * @author WangY
 * @date 2024/01/24
 */
@Data
@ExcelIgnoreUnannotated
public class ModelAnalysisProcessArrangeExportVo {

    @ExcelProperty(value = "成本顺序号", order = 1)
    private Integer costSortNumber;

    @ExcelProperty(value = "顺序号", order = 10)
    private Integer sortNumber;

    @ExcelProperty(value = "款号", order = 20)
    private String modelCode;

    @ExcelProperty(value = "品名", order = 30)
    private String styleClassifyName;

    @ExcelProperty(value = "季度", order = 40)
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "颜色", order = 50)
    private String colourDetails;

    @ExcelProperty(value = "工序代码", order = 60)
    private String processCode;

    @ExcelProperty(value = "线内线外", order = 70)
    private String lineType;

    @ExcelProperty(value = "工序名称", order = 80)
    private String processName;

    @ExcelProperty(value = "禁用标志(启用,禁用)")
    private String disableFlagName;

    @ExcelProperty(value = "工序等级", order = 90)
    private String processLevelName;

    @ExcelProperty(value = "部件", order = 100)
    private String componentName;

    @ExcelProperty(value = "工段", order = 110)
    private String workshopName;

    @ExcelProperty(value = "机种", order = 120)
    private String machineTypeName;

    @ExcelProperty(value = "针布类别", order = 130)
    private String clothingTypeName;

    @ExcelProperty(value = "排单时间", order = 140)
    private Integer leadTime;

    @ExcelProperty(value = "创建人", order = 150)
    private String createName;

    @ExcelProperty(value = "创建时间", order = 160)
    private LocalDateTime createTime;

    @ExcelProperty(value = "修改人", order = 170)
    private String updateName;

    @ExcelProperty(value = "修改时间", order = 180)
    private LocalDateTime updateTime;
}
