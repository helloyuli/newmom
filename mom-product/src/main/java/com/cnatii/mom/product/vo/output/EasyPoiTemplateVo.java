package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 模板报表导出对象
 *
 * @author WangY
 * @date 2024/09/24
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiTemplateVo {

    @ExcelProperty(value = "申请单号")
    private String applyNo;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "季度")
    private String quarterName;

    @ExcelProperty(value = "申请类型")
    private String applyTypeName;

    @ExcelProperty(value = "平车模板部位")
    private String modelPartNameStr;

    @ExcelProperty(value = "自动机模板部位")
    private String machineModelPartNameStr;

    @ExcelProperty(value = "总数量(套)")
    private Long sumNumber;

    @ExcelProperty(value = "计划完成日期")
    private LocalDate planFinishDate;

    @ExcelProperty(value = "实际完成日期")
    private LocalDate realFinishDate;

    @ExcelProperty(value = "板材用量(张)")
    private Long boardQuantity;

    @ExcelProperty(value = "板材用量(吨)")
    private BigDecimal boardTonQuantity;

    @ExcelProperty(value = "申请人")
    private String createName;

    @ExcelProperty(value = "申请时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "设计师")
    private String designerName;

    @ExcelProperty(value = "设计时间")
    private LocalDate designDate;

    @ExcelProperty(value = "制工艺师")
    private String patternMakerName;

    @ExcelProperty(value = "制版时间")
    private LocalDate patternMakeDate;


}
