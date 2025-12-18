package com.cnatii.mom.product.vo.input.poi;


import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * @Description: 编号报工明细表-裁片维度-导出
 * @Author: sxm
 * @Date: 2024/7/19 15:46
 */
@Data
@ExcelIgnoreUnannotated
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EasyPoiReportRecordByPart {

    @ExcelProperty(value = "款号")
    private String modelCode;
    @ExcelProperty(value = "货号")
    private String articleNo;
    @ExcelProperty(value = "色组")
    private String colourDetails;
    @ExcelProperty(value = "尺码")
    private String measures;

    @ExcelProperty(value = "顺序号")
    private Integer printNextId;

    @ExcelProperty(value = "床次")
    private Integer bedNumber;

    @ExcelProperty(value = "裁片名称")
    private String modelPartName;

    @ExcelProperty(value = "顺序号件数")
    private Integer printNumber;

    @ExcelProperty(value = "报工数量")
    private Integer reportCount;

    @ExcelProperty(value = "员工")
    private String userName;
    @ExcelProperty(value = "报工日期")
    private String reportDate;
}
