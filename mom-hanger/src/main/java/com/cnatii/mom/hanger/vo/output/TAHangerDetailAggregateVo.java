package com.cnatii.mom.hanger.vo.output;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Builder;
import lombok.Data;

/**
 * <p>
 * 同安吊挂产量明细聚合VO
 * </p>
 *
 * @author system
 * @since 2025-12-11
 */
@Data
@Builder
public class TAHangerDetailAggregateVo {
    /**
     * 制单号
     */
    @Excel(name = "制单号")
    @ExcelProperty(value = "制单号")
    private String moNo;

    /**
     * 款号
     */
    @Excel(name = "款号")
    @ExcelProperty(value = "款号")
    private String styleNo;

    /**
     * 颜色
     */
    @Excel(name = "颜色")
    @ExcelProperty(value = "颜色")
    private String color;

    /**
     * 尺码
     */
    @Excel(name = "尺码")
    @ExcelProperty(value = "尺码")
    private String sizeName;

    /**
     * 工序号
     */
    @Excel(name = "工序号")
    @ExcelProperty(value = "工序号")
    private Integer seqNo;

    /**
     * 工序代码
     */
    @Excel(name = "工序代码")
    @ExcelProperty(value = "工序代码")
    private String seqCode;
    /**
     * 工序名称
     */
    @Excel(name = "工序名称")
    @ExcelProperty(value = "工序名称")
    private String seqName;

    /**
     * 工号
     */
    @Excel(name = "工号")
    @ExcelProperty(value = "工号")
    private String empId;

    /**
     * 姓名
     */
    @Excel(name = "姓名")
    @ExcelProperty(value = "姓名")
    private String empName;
    /**
     * 组别
     */
    @Excel(name = "组别")
    @ExcelProperty(value = "组别")
    private String workLine;

    /**
     * 站位ID
     */
    @Excel(name = "站位")
    @ExcelProperty(value = "站位")
    private Integer stationId;

    /**
     * 数量汇总
     */
    @Excel(name = "数量汇总")
    @ExcelProperty(value = "数量汇总")
    private Integer totalQty;
}


