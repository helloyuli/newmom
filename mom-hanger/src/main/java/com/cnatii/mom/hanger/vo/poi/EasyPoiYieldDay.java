package com.cnatii.mom.hanger.vo.poi;


import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDate;


/**
 * 日产量汇总导出
 *
 * @author WangY
 * @date 2023/09/26
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiYieldDay {

    @ExcelProperty(value = "序号")
    private Integer serialNumber;

    @ExcelProperty(value = "员工姓名")
    private String userName;

    @ExcelProperty(value = "产线编号")
    private String lineCode;

    @ExcelProperty(value = "产线名称")
    private String lineName;

    @ExcelProperty(value = "站位编号")
    private String stationCode;

    @ExcelProperty(value = "站位名称")
    private String stationName;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "颜色")
    private String color;

    @ExcelProperty(value = "尺码")
    private String measures;

    @ExcelProperty(value = "部位名称")
    private String modelPartName;
    /**
     * 工序编码
     */
    @ExcelProperty(value = "工序编码")
    private String processLibCode;
    @ExcelProperty(value = "工序名称")
    private String processLibName;

    @ExcelProperty(value = "当日产量")
    private Integer dayNum;

    @ExcelIgnore
    private LocalDate dayDate;

    @ExcelProperty(value = "日期")
    private String dayDateStr;
}
