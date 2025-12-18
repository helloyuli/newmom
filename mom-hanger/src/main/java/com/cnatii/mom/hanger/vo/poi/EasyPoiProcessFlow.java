package com.cnatii.mom.hanger.vo.poi;


import com.alibaba.excel.annotation.ExcelProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


/** 
* @Description: 款式工序流导入
* @Author: sxm
* @Date: 2024/4/2 11:23
*/
@Data
public class EasyPoiProcessFlow {

    @ExcelProperty(value = "顺序号")
    @NotBlank(message = "顺序号不能为空")
    private Integer sortNum;

    @ExcelProperty(value = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @ExcelProperty(value = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @ExcelProperty(value = "部件")
    @NotBlank(message = "部件不能为空")
    private String componentName;

    @ExcelProperty(value = "工序代码")
    @NotBlank(message = "工序代码不能为空")
    private String processCode;
}
