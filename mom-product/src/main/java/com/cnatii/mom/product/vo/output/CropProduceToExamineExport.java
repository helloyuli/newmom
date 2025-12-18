package com.cnatii.mom.product.vo.output;


import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
@ColumnWidth(20)
public class CropProduceToExamineExport {

    @ExcelProperty(value = "车间配送日期")
    private LocalDate realityDeliveryTime;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @ExcelProperty(value = "顺序号")
    private String printNextId;

    @ExcelProperty(value = "尺码")
    private String measures;

    @ExcelProperty(value = "件数")
    private String number;

    @ExcelProperty(value = "工段")
    private String workshopName;

    @ExcelProperty(value = "审核时间")
    private String auditTime;
}
