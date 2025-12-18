package com.cnatii.mom.data.vo.output;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnore;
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
 * @ClassName TaProcessLibImportVo
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
@ColumnWidth(20)
public class TaProcessLibImportVo {
    @ExcelIgnore
    private String knittingCode;

    @Excel(name = "工序代码")
    private String processCode;

    @Excel(name = "工序等级")
    @ExcelValid(message = "工序等级列不能有空数据！")
    private String processLevel;

    @Excel(name = "工序名称")
    @ExcelValid(message = "工序等级列不能有空数据！")
    private String processName;

    @ExcelIgnore
    private String categoryName;

    @Excel(name = "工序类别")
    @ExcelValid(message = "工序类别列不能有空数据！")
    private String categoryCode;

    @ExcelIgnore
    private String knCode;

    @Excel(name = "针梭织")
    @ExcelValid(message = "针梭织列不能有空数据！")
    private String knittingName;

    @ExcelIgnore
    private String styleType;

    @ExcelIgnore
    private String styleTypeCode;

    @Excel(name = "款式类型")
    @ExcelValid(message = "款式类型列不能有空数据！")
    private String styleName;

    @ExcelIgnore
    private String component;

    private String componentCode;

    @Excel(name = "部件")
    @ExcelValid(message = "部件列不能有空数据！")
    private String componentName;

    @ExcelIgnore
    private String workshop;

    @ExcelIgnore
    private String workshopCode;

    @Excel(name = "工段")
    @ExcelValid(message = "工段列不能有空数据！")
    private String workshopName;

    @ExcelIgnore
    private String machineType;

    @ExcelIgnore
    private String machineTypeCode;

    @Excel(name = "机种")
    @ExcelValid(message = "机种列不能有空数据！")
    private String machineName;

    @ExcelIgnore
    private String clothingTypeCode;

    @ExcelIgnore
    private String ctCode;

    @Excel(name = "针步类别")
    @ExcelValid(message = "针步类别列不能有空数据！")
    private String clothingTypeName;


    @Excel(name = "基准时间")
    @ExcelValid(message = "基准时间列不能有空数据！")
    private Integer analysisTime;


    @Excel(name = "宽放")
    @ExcelValid(message = "宽放列不能有空数据！")
    private BigDecimal widthSite;

    @ExcelIgnore
    private BigDecimal difficultyLevel;

    @Excel(name = "标准时间")
    @ExcelValid(message = "标准时间列不能有空数据！")
    private Integer standTime;

    @Excel(name = "工价")
    @ExcelValid(message = "工价列不能有空数据！")
    private BigDecimal wages;
}
