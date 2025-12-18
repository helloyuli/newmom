package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 派工工序导出
 * </p>

 */
@Data
public class EasyPoiModelAnalysisDispatchProcessExportVo implements Serializable {

    @ExcelProperty(value = "顺序号")
    private Byte sort;

    @ExcelProperty(value = "工序代码")
    private String processCode;


    @ExcelProperty(value = "工序名称")
    private String processName;


    @ExcelProperty(value = "员工工号")
    private String workNo;

    @ExcelProperty(value = "员工姓名")
    private String userName;
}
