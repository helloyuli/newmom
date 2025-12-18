package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 易poi捆绑价格维持vo
 *
 * @author WangY
 * @date 2024/10/15
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiBundlePriceMaintainVo {

    @Excel(name = "月份")
    @ExcelProperty(value = "月份", order = 10)
    private String month;

    @Excel(name = "款号")
    @ExcelProperty(value = "月份", order = 10)
    private String modelCode;

    @Excel(name = "车捆条单价")
    @ExcelProperty(value = "月份", order = 10)
    private BigDecimal bundlePrice;

}
