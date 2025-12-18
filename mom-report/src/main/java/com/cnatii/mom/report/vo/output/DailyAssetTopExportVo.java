package com.cnatii.mom.report.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 配送表导出
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
@Data
@ToString
@ExcelIgnoreUnannotated
public class DailyAssetTopExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "班组")
    private String lineName;

    @ExcelProperty(value = "员工")
    private String userName;

    @ExcelProperty(value = "员工工号")
    private String workNo;

    @ExcelProperty(value = "件资")
    private BigDecimal amount;

}
