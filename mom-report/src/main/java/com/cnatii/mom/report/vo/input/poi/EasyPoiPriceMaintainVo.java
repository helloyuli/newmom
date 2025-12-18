package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 验片单价维护表
 *
 * @author WangY
 * @date 2024/10/15
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiPriceMaintainVo {

    @Excel(name = "月份")
    @ExcelProperty(value = "月份", order = 10)
    private String month;

    @Excel(name = "类别")
    @ExcelProperty(value = "类别", order = 20)
    private String type;

    @Excel(name = "款号")
    @ExcelProperty(value = "款号", order = 30)
    private String modelCode;

    @Excel(name = "款式")
    @ExcelProperty(value = "款式", order = 40)
    private String styleClassifyName;

    @Excel(name = "季度")
    @ExcelProperty(value = "季度", order = 50)
    private String quarterDictionaryDetailName;

    @Excel(name = "阶段")
    @ExcelProperty(value = "阶段", order = 60)
    private String stageDictionaryDetailName;

    @Excel(name = "订单总数量")
    @ExcelProperty(value = "订单总数量", order = 70)
    private Long orderSumNum;

    @Excel(name = "验裁片数")
    @ExcelProperty(value = "验裁片数", order = 80)
    private Integer numberOfInspectedPieces;

    @Excel(name = "验印绣花片数")
    @ExcelProperty(value = "验印绣花片数", order = 90)
    private Integer numberOfInspectedPrintsAndEmbroideries;

    @Excel(name = "验片总数")
    @ExcelProperty(value = "验片总数", order = 100)
    private Integer totalNumberOfInspectedPieces;

    @Excel(name = "验片单价/元")
    @ExcelProperty(value = "验片单价/元", order = 110)
    private BigDecimal unitPriceOfInspectedPieces;

    @Excel(name = "备注")
    @ExcelProperty(value = "备注", order = 120)
    private String memo;
}
