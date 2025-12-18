package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 线外工序单价维护表导入对象
 *
 * @author WangY
 * @date 2024/10/15
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiOutsidePriceMaintainVo {

    @Excel(name = "月份")
    @ExcelProperty(value = "月份", order = 10)
    private String month;

    @Excel(name = "款号")
    @ExcelProperty(value = "款号", order = 20)
    private String modelCode;

    @Excel(name = "季度")
    @ExcelProperty(value = "季度", order = 30)
    private String quarterDictionaryDetailName;

    @Excel(name = "阶段")
    @ExcelProperty(value = "阶段", order = 40)
    private String stageDictionaryDetailName;

    @Excel(name = "工段")
    @ExcelProperty(value = "工段", order = 50)
    private String workshopName;

    @Excel(name = "自动代码")
    @ExcelProperty(value = "自动代码", order = 60)
    private String processCode;

    @Excel(name = "自动机工价")
    @ExcelProperty(value = "自动机工价", order = 70)
    private BigDecimal automatedMachineLaborPrice;

    @Excel(name = "工段名称")
    @ExcelProperty(value = "工段名称", order = 80)
    private String workshopMemo;
}
