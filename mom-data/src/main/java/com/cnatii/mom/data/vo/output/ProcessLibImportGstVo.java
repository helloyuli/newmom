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
 * @ClassName ProcessLibImportGstVo
 * @value
 * @Author zhuangwj
 * @Date 2024-03-07 18:43
 * @Version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
@ColumnWidth(20)
public class ProcessLibImportGstVo {


    @ExcelProperty(value = "部件")
    @ExcelValid(message = "部件列不能有空数据！")
    private String componentName;
    @ExcelProperty(value = "代码")
    private String processCode;
    @ExcelProperty(value = "描述")
    @ExcelValid(message = "工序名称(描述)列不能有空数据！")
    private String processName;
    @ExcelIgnore
    private String workshop;
    /**
     * code
     */
    @ExcelIgnore
    private String workshopCode;
    @ExcelProperty(value = "工段")
    @ExcelValid(message = "工段列不能有空数据！")
    private String workshopName;
    @ExcelIgnore
    private String machineType;
    /**
     * code
     */
    @ExcelIgnore
    private String machineTypeCode;
    @ExcelProperty(value = "机器")
    @ExcelValid(message = "机器列不能有空数据！")
    private String machineName;
    @ExcelProperty(value = "标准工时/分")
    private Double analysisTimeByMinute;
    @ExcelProperty(value = "秒工时")
    private Integer analysisTime;






    @ExcelProperty(value = "工序等级")
    private String processLevel;
    @ExcelProperty(value = "针梭织")
    private String knittingName;
    @ExcelIgnore
    private String clothingTypeCode;
    /**
     * code
     */
    @ExcelIgnore
    private String ctCode;
    @ExcelProperty(value = "针步类别")
    private String clothingTypeName;
    @ExcelProperty(value = "宽放")
    private BigDecimal widthSite;
    @ExcelIgnore
    private BigDecimal difficultyLevel;
    @ExcelProperty(value = "标准时间")
    private Integer standTime;
    @ExcelProperty(value = "工价")
    private BigDecimal wages;

}
