package com.cnatii.mom.data.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 同安标准工序库导出
 *
 * @Author csy
 * @Date 2023-12-07 18:43
 * @Version 1.0
 */
@Data
@Builder
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
@ColumnWidth(20)
public class TaProcessLibExportVo {
//    @ExcelProperty(value = "序号")
//    private String id;

    @ExcelProperty(value = "工序代码")
    private String processCode;

    @ExcelProperty(value = "工序等级")
    private String processLevel;

    @ExcelProperty(value = "工序名称")
    private String processName;

    @ExcelProperty(value = "工序类别")
    private String categoryCode;

    @ExcelProperty(value = "针梭织")
    private String knittingName;

    @ExcelProperty(value = "款式类型")
    private String styleName;

    @ExcelProperty(value = "部件")
    private String componentName;

    @ExcelProperty(value = "工段")
    private String workshopName;

    @ExcelProperty(value = "机种")
    private String machineName;

    @ExcelProperty(value = "针步类别")
    private String clothingTypeName;

    @ExcelProperty(value = "分析时间")
    private Integer analysisTime;

    @ExcelProperty(value = "宽放")
    private BigDecimal widthSite;

    @ExcelProperty(value = "难度系数")
    private BigDecimal difficultyLevel;

    @ExcelProperty(value = "标准时间")
    private Integer standTime;

    @ExcelProperty(value = "工价")
    private BigDecimal wages;
}
