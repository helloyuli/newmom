package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 核算明细表导入导出对象
 *
 * @author WangY
 * @date 2024/10/15
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiAccountingDetailVo {

    @Excel(name = "月份")
    @ExcelProperty(value = "月份", order = 10)
    private String month;

    @Excel(name = "款号")
    @ExcelProperty(value = "款号", order = 20)
    private String modelCode;

    @Excel(name = "业务分类")
    @ExcelProperty(value = "业务分类", order = 30)
    private String brandName;

    @Excel(name = "品名")
    @ExcelProperty(value = "品名", order = 40)
    private String styleClassifyName;

    @Excel(name = "季度")
    @ExcelProperty(value = "季度", order = 50)
    private String quarterDictionaryDetailName;

    @Excel(name = "阶段")
    @ExcelProperty(value = "阶段", order = 60)
    private String stageDictionaryDetailName;

    @Excel(name = "单件加工费")
    @ExcelProperty(value = "单件加工费", order = 70)
    private BigDecimal singleFee;

    @Excel(name = "数量")
    @ExcelProperty(value = "数量", order = 80)
    private Long orderNum;

    @ExcelProperty(value = "系统订单数", order = 90)
    private Long systemOrderNum;

    @ExcelProperty(value = "差异", order = 100)
    private Long difference;

    @ExcelProperty(value = "裁剪", order = 110)
    private BigDecimal averageCuttingLaborPrice;

    @ExcelProperty(value = "包装", order = 120)
    private BigDecimal averagePackagingLaborPrice;

    @ExcelProperty(value = "车缝", order = 130)
    private BigDecimal averageSewingLaborPrice;

    @ExcelProperty(value = "冲绒", order = 140)
    private BigDecimal averageDownFillingLaborPrice;

    @ExcelProperty(value = "大烫", order = 150)
    private BigDecimal averageLargeIroningLaborPrice;

    @ExcelProperty(value = "模板机", order = 160)
    private BigDecimal averageTemplateMachineLaborPrice;

    @ExcelProperty(value = "线外", order = 170)
    private BigDecimal averageOffLineLaborPrice;

    @ExcelProperty(value = "车捆条", order = 180)
    private BigDecimal averageSeamingBindingLaborPrice;

    @ExcelProperty(value = "验片", order = 190)
    private BigDecimal averageInspectionLaborPrice;

    @ExcelProperty(value = "补片", order = 200)
    private BigDecimal averagePatchworkLaborPrice;


}
