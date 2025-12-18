package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 工价创建导出信息
 *
 * @author hcy
 * @date 2024/05/23
 */
@Data
public class EasyPoiAnalysisProcessExport {

    @ExcelProperty(value = "款号", order = 1)
    private String modelCode;

    @ExcelProperty(value = "货号", order = 2)
    private String articleNo;

    @ExcelProperty(value = "套装", order = 3)
    private String suit;

    @ExcelProperty(value = "季度", order = 4)
    private String quarter;

    @ExcelProperty(value = "阶段", order = 5)
    private String stage;

    @ExcelProperty(value = "工段", order = 6)
    private String workshopName;

    @ExcelProperty(value = "工序代码", order = 7)
    private String processCode;

    @ExcelProperty(value = "工序名称", order = 8)
    private String processName;

    @ExcelProperty(value = "工价", order = 9)
    private BigDecimal wages;


}
