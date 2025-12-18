package com.cnatii.mom.report.vo.output;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 吊挂产量上报表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Data
@ToString
@ExcelIgnoreUnannotated
public class YieldApproveSummaryReportVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "款号")
    @ExcelProperty(value = "款号", order = 2)
    private String modelCode;

    @Schema(description = "阶段")
    @ExcelProperty(value = "阶段", order = 3)
    private String stage;

    @Schema(description = "颜色")
    @ExcelProperty(value = "颜色", order = 4)
    private String color;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 5)
    private String articleNo;

    @Schema(description = "工序编码")
    @ExcelProperty(value = "工序编码", order = 6)
    private String processLibCode;

    @Schema(description = "工序名")
    @ExcelProperty(value = "工序名称", order = 7)
    private String processLibName;

    @Schema(description = "工价")
    @ExcelProperty(value = "工价", order = 8)
    private BigDecimal wages;

    @Schema(description = "产线id")
    private String lineId;
    @Schema(description = "产线名称")
    @ExcelProperty(value = "产线名称", order = 1)
    private String lineName;
    /**
     * 员工工号
     */
    @Schema(description = "员工工号")
    @ExcelProperty(value = "员工工号", order = 9)
    private String userWorkCode;

    @Schema(description = "员工姓名")
    @ExcelProperty(value = "员工姓名", order = 10)
    private String userName;

    @Schema(description = "当日产量")
    @ExcelProperty(value = "当日产量", order = 11)
    private Integer dayNum;

    /**
     * 审核数量
     */
    @Schema(description = "报工产量")
    @ExcelProperty(value = "报工产量", order = 12)
    private Integer presentNum;

    @Schema(description = "件资")
    @ExcelProperty(value = "件资", order = 13)
    private BigDecimal pieceCost;

    /**
     * 领裁数
     */
    @Schema(description = "领裁数")
    @ExcelProperty(value = "领裁数", order = 14)
    private Integer lineTotalNum;

    @Schema(description = "款式主键")
    @ExcelIgnore
    private String modelId;
}
