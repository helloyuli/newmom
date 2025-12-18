package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 裁剪单价维护表导出对象
 *
 * @author WangY
 * @date 2024/10/15
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiCuttingPriceMaintainVo {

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
    private String orderSumNum;

    @Excel(name = "工价")
    @ExcelProperty(value = "工价", order = 70)
    private BigDecimal cuttingPrice;

    @Excel(name = "备注")
    @ExcelProperty(value = "备注", order = 80)
    private String memo;
}
