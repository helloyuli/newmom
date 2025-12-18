package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 缝制报工表导出VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@ExcelIgnoreUnannotated
public class SeamingReportExportVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "套装属性")
    private String suit;

    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "品牌")
    private String brandName;

    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "颜色")
    private String colorName;

    @ExcelProperty(value = "尺码")
    private String measure;

    @ExcelProperty(value = "数量")
    private Integer reportNum;

    @ExcelProperty(value = "备注")
    private String memo;

    @ExcelProperty(value = "报工人")
    private String reportPersonName;

    @ExcelProperty(value = "工号")
    private String employeeAccount;

    @ExcelProperty(value = "组别名称")
    private String groupName;

    @ExcelProperty(value = "报工时间")
    private String createTime;

    @ExcelProperty(value = "协助人")
    private String assistUserName;

    @ExcelProperty(value = "协助工时")
    private String hours;
}