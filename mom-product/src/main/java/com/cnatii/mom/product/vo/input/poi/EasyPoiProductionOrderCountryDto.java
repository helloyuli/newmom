package com.cnatii.mom.product.vo.input.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.time.LocalDateTime;


/**
 * 生产订单国家导出
 *
 * @author hcy
 * @date 2025/09/05
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiProductionOrderCountryDto {

    @Excel(name = "SAP销售订单号")
    @ExcelProperty(value = "SAP销售订单号")
    private String vbeln;

    @Excel(name = "款号")
    @ExcelProperty(value = "款号")
    private String suitModelCode;

    @Excel(name = "季度")
    @ExcelProperty(value = "季度")
    private String quarterName;

    @Excel(name = "品名")
    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @Excel(name = "品牌")
    @ExcelProperty(value = "品牌")
    private String brandName;

    @Excel(name = "国家名称")
    @ExcelProperty(value = "国家名称")
    private String countryName;

    @Excel(name = "国家代码")
    @ExcelProperty(value = "国家代码")
    private String countryCode;

    @Excel(name = "订单数量")
    @ExcelProperty(value = "订单数量")
    private Long orderCount;

    @Excel(name = "针梭织")
    @ExcelProperty(value = "针梭织")
    private String knitWovenDictionaryDetailName;

    @Excel(name = "业务板块")
    @ExcelProperty(value = "业务板块")
    private String businessPieceName;

    @Excel(name = "系列")
    @ExcelProperty(value = "系列")
    private String seriesName;

    @Excel(name = "创建人")
    @ExcelProperty(value = "创建人")
    private String createName;

    @ColumnWidth(20)
    @DateTimeFormat(value = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间")
    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @Excel(name = "更新人")
    @ExcelProperty(value = "更新人")
    private String updateName;

    @ColumnWidth(20)
    @DateTimeFormat(value = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间")
    @ExcelProperty(value = "更新时间")
    private LocalDateTime updateTime;
}