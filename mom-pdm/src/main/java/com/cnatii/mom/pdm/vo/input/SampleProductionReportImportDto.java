package com.cnatii.mom.pdm.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


import java.math.BigDecimal;

@Data
@ExcelIgnoreUnannotated
@Schema(description = "导入样衣产量报表表VO")
public class SampleProductionReportImportDto {

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "品名")
    private String styleClassifyName;

    @Excel(name = "品牌")
    private String brandName;

    @Excel(name = "季度")
    private String quarterDictionaryDetailName;

    @Excel(name = "阶段")
    private String stageDictionaryDetailName;

    @Excel(name = "品检报工数")
    private Integer inspectionWorkHoursReport;

    @Excel(name = "报工月份")
    private String reportMonth;

    @Excel(name = "车缝单价")
    private BigDecimal sewingUnitPrice;

    @Excel(name = "样品倍数")
    private Integer sampleMultiple;

    @Excel(name = "样品单价")
    private BigDecimal sampleUnitPrice;

    @Excel(name = "总工价")
    private BigDecimal totalCost;
}
