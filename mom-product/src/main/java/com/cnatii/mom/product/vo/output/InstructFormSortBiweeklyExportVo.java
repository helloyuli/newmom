package com.cnatii.mom.product.vo.output;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import lombok.Builder;
import lombok.Data;

/**
 * @ClassName InstructFormSortBiweeklyExportVo
 */
@Data
@Builder
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
@ColumnWidth(20)
public class InstructFormSortBiweeklyExportVo {



    @ExcelProperty(value = "顺序号")
    private Integer serialNumber;

    @ExcelProperty(value = "排序号")
    private Integer sortNum;

    @ExcelProperty(value = "颜色")
    private String colour;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "尺码")
    private String measures;

    @ExcelProperty(value = "数量")
    private Integer quality;


    @ExcelProperty(value = "顺序号Id勿动")
    private String id;


}
