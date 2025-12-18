package com.cnatii.mom.report.vo.export;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 成本分析汇总导入导出对象
 *
 * @author WangY
 * @date 2024/11/07
 */
@ExcelIgnoreUnannotated
@Data
public class PoiCostAnalysisSummaryVo {

    @ExcelProperty(value = "款号")
    @Excel(name = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名")
    @Excel(name = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "大货SAH值(*)")
    @Excel(name = "大货SAH值(*)")
    private BigDecimal largeProductionSah;

    @ExcelProperty(value = "大货数量")
    @Excel(name = "大货数量")
    private Integer orderNum;

    @ExcelProperty(value = "零售价(*)")
    @Excel(name = "零售价(*)")
    private BigDecimal retailPrice;

    @ExcelProperty(value = "fob价格(*)")
    @Excel(name = "fob价格(*)")
    private BigDecimal fobPrice;

    @ExcelProperty(value = "每分钟含税成本贴合款(*)")
    @Excel(name = "每分钟含税成本贴合款(*)")
    private BigDecimal costPerMinute;

    @ExcelProperty(value = "每分钟含税成本常规款(*)")
    @Excel(name = "每分钟含税成本常规款(*)")
    private BigDecimal costPerMinuteStandard;

    @ExcelProperty(value = "贴合款订单区间效率(*)")
    @Excel(name = "贴合款订单区间效率(*)")
    private BigDecimal matchingModelOrderEfficiencyRange;

    @ExcelProperty(value = "常规款订单区间效率(*)")
    @Excel(name = "常规款订单区间效率(*)")
    private BigDecimal standardModelOrderEfficiencyRange;

    @ExcelProperty(value = "贴合GST(*)")
    @Excel(name = "贴合GST(*)")
    private BigDecimal fitGst;

    @ExcelProperty(value = "裁GST(*)")
    @Excel(name = "裁GST(*)")
    private BigDecimal cutGst;

    @ExcelProperty(value = "车缝GST(*)")
    @Excel(name = "车缝GST(*)")
    private BigDecimal sewGst;

    @ExcelProperty(value = "包GST(*)")
    @Excel(name = "包GST(*)")
    private BigDecimal packGst;

    @ExcelProperty(value = "报价总工时")
    private BigDecimal quotedTotalHours;

    @ExcelProperty(value = "报价工费")
    private BigDecimal laborCostQuote;

    @ExcelProperty(value = "总加工占比")
    private BigDecimal totalProcessingFeeRate;

    @ExcelProperty(value = "生产人均台产")
    private BigDecimal perCapitaProduction;

    @ExcelProperty(value = "备注(*)")
    @Excel(name = "备注(*)")
    private String memo;
}
