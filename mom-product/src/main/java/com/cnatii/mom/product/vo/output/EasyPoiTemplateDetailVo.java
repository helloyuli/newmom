package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 模板明细报表导出对象
 *
 * @author WangY
 * @date 2024/09/24
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiTemplateDetailVo {

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "季度")
    private String quarterName;

    @ExcelProperty(value = "申请类型")
    private String applyTypeName;

    @ExcelProperty(value = "领用类型")
    private String receiveTypeName;

    @ExcelProperty(value = "部位")
    private String partName;

    @ExcelProperty(value = "完成数量(套)")
    private Long finishNumber;

    @ExcelProperty(value = "计划完成日期")
    private LocalDate planFinishDate;

    @ExcelProperty(value = "实际完成日期")
    private LocalDate realFinishDate;

    @ExcelProperty(value = "领用人")
    private String lendPersonName;

    @ExcelProperty(value = "领用时间")
    private LocalDateTime lendDate;

    @ExcelProperty(value = "板材用量(张)")
    private Long boardQuantity;

    @ExcelProperty(value = "板材用量(吨)")
    private BigDecimal boardTonQuantity;



}
