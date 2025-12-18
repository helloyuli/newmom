package com.cnatii.mom.product.vo.input.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.math.BigDecimal;


/**
 * 销售订单导出
 *
 * @author WangY
 * @date 2023/09/26
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiProductionCapacityViewDto {

    @Excel(name = "ID")
    @ExcelProperty(value = "ID")
    private String id;


    /**
     * 款式code
     */
    @ColumnWidth(20)
    @Excel(name = "款号")
    @ExcelProperty(value = "款号")
    private String modelCode;

    /**
     * 品类-name
     */
    @ColumnWidth(20)
    @Excel(name = "品名")
    @ExcelProperty(value = "品名")
    private String styleClassifyName;


    /**
     * 季度-字典表详情-name
     */
    @ColumnWidth(20)
    @Excel(name = "季度")
    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    /**
     * 阶段-字典表详情-name
     */
    @ColumnWidth(20)
    @Excel(name = "阶段")
    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;


    /**
     * 针梭织-字典表详情-name
     */
    @ColumnWidth(20)
    @Excel(name = "针梭织")
    @ExcelProperty(value = "针梭织")
    private String knitWovenDictionaryDetailName;


    /**
     * 订单总数
     */
    @ColumnWidth(20)
    @Excel(name = "订单数量")
    @ExcelProperty(value = "订单数量")
    private Integer totalOrderNum;


    /**
     * 车缝工时
     */
    @ColumnWidth(20)
    @Excel(name = "车缝工时(S)")
    @ExcelProperty(value = "车缝工时(S)")
    private BigDecimal sewingHours;


    /**
     * IE产能
     */
    @ColumnWidth(20)
    @Excel(name = "IE产能")
    @ExcelProperty(value = "IE产能")
    private BigDecimal ieCapacity;

    /**
     * 生产产能
     */
    @ColumnWidth(20)
    @Excel(name = "生产产能")
    @ExcelProperty(value = "生产产能")
    private BigDecimal productionCapacity;
}