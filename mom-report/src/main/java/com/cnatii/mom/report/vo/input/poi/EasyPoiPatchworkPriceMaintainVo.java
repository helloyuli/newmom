package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 补片单价维护表导入导出对象
 *
 * @author WangY
 * @date 2024/10/15
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiPatchworkPriceMaintainVo {

    @Excel(name = "月份")
    @ExcelProperty(value = "月份", order = 10)
    private String month;

    @Excel(name = "款号")
    @ExcelProperty(value = "款号", order = 20)
    private String modelCode;

    @Excel(name = "款式")
    @ExcelProperty(value = "款式", order = 30)
    private String styleClassifyName;

    @Excel(name = "季度")
    @ExcelProperty(value = "季度", order = 40)
    private String quarterDictionaryDetailName;

    @Excel(name = "阶段")
    @ExcelProperty(value = "阶段", order = 50)
    private String stageDictionaryDetailName;

    @Excel(name = "订单数量")
    @ExcelProperty(value = "订单数量", order = 60)
    private Long orderSumNum;

    @Excel(name = "补片工价")
    @ExcelProperty(value = "补片工价", order = 70)
    private BigDecimal patchworkLaborPrice;

}
