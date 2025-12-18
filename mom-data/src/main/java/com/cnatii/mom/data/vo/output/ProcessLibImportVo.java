package com.cnatii.mom.data.vo.output;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import com.cnatii.mom.common.core.validate.ExcelValid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @ClassName InstructFormSortImportVo
 * @value
 * @Author fyname
 * @Date 2023-12-07 18:43
 * @Version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
@ColumnWidth(20)
public class ProcessLibImportVo {
    @ExcelIgnore
    private String knittingCode;

    @ExcelProperty(value = "工序代码")
    private String processCode;

    @ExcelProperty(value = "工序等级")
    @ExcelValid(message = "工序等级列不能有空数据！")
    private String processLevel;

    @ExcelProperty(value = "工序名称")
    @ExcelValid(message = "工序等级列不能有空数据！")
    private String processName;

    @ExcelIgnore
    private String knCode;

    @ExcelProperty(value = "针梭织")
    @ExcelValid(message = "针梭织列不能有空数据！")
    private String knittingName;

    @ExcelIgnore
    private String styleType;

    @ExcelIgnore
    private String styleTypeCode;

    @ExcelProperty(value = "款式类型")
    @ExcelValid(message = "款式类型列不能有空数据！")
    private String styleName;

    @ExcelIgnore
    private String component;

    private String componentCode;

    @ExcelProperty(value = "部件")
    @ExcelValid(message = "部件列不能有空数据！")
    private String componentName;

    @ExcelIgnore
    private String workshop;

    @ExcelIgnore
    private String workshopCode;

    @ExcelProperty(value = "工段")
    @ExcelValid(message = "工段列不能有空数据！")
    private String workshopName;

    @ExcelIgnore
    private String machineType;

    @ExcelIgnore
    private String machineTypeCode;

    @ExcelProperty(value = "机种")
    @ExcelValid(message = "机种列不能有空数据！")
    private String machineName;

    @ExcelIgnore
    private String clothingTypeCode;

    @ExcelIgnore
    private String ctCode;

    @ExcelProperty(value = "针步类别")
    @ExcelValid(message = "针步类别列不能有空数据！")
    private String clothingTypeName;


    @ExcelProperty(value = "分析时间")
    @ExcelValid(message = "分析时间列不能有空数据！")
    private Integer analysisTime;


    @ExcelProperty(value = "宽放")
    @ExcelValid(message = "宽放列不能有空数据！")
    private BigDecimal widthSite;

    @ExcelIgnore
    private BigDecimal difficultyLevel;

    @ExcelProperty(value = "标准时间")
    @ExcelValid(message = "标准时间列不能有空数据！")
    private Integer standTime;

    @ExcelProperty(value = "工价")
    @ExcelValid(message = "工价列不能有空数据！")
    private BigDecimal wages;
}
