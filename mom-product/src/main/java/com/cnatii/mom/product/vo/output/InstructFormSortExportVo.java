package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import lombok.Builder;
import lombok.Data;

/**
 * @ClassName InstructFormSortImportVo
 * @Description
 * @Author fyname
 * @Date 2023-12-07 18:43
 * @Version 1.0
 */
@Data
@Builder
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
@ColumnWidth(20)
public class InstructFormSortExportVo {

    @ExcelProperty(value = "裁剪任务序号")
    private Integer sort;

    @ExcelProperty(value = "唛架配比")
    private String markerPropMeasure;

    @ExcelProperty(value = "顺序号")
    private Integer serialNumber;

    @ExcelProperty(value = "颜色")
    private String colour;

    @ExcelProperty(value = "尺码")
    private String measures;

    @ExcelProperty(value = "数量")
    private Integer quality;

}
