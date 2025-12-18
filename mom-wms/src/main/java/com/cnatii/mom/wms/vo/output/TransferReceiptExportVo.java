package com.cnatii.mom.wms.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 物料调拨单导出
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
@Data
@ExcelIgnoreUnannotated
public class TransferReceiptExportVo implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @ExcelProperty(value = "调拨单编号")
    private String transferOrderNumber;

    @ExcelProperty(value = "物料编号")
    private String materialCode;

    @ExcelProperty(value = "物料名称")
    private String materialName;

    @ExcelProperty(value = "物料类型")
    private String materialType;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "颜色")
    private String color;

    @ExcelProperty(value = "库存数量")
    private BigDecimal stockQuantity;

    @ExcelProperty(value = "调拨数量")
    private BigDecimal transferQuantity;

    @ExcelProperty(value = "调拨款号")
    private String transferModelCode;

    @ExcelProperty(value = "调拨货号")
    private String transferArticleNo;

    @ExcelProperty(value = "备注")
    private String remarks;

    @ExcelProperty(value = "状态")
    private String transferStatus;

    @ExcelProperty(value = "审核结果")
    private String transferResult;

    @ExcelProperty(value = "操作人")
    private String createName;

    @ExcelProperty(value = "调拨时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "审核人")
    private String reviewedBy;

    @ExcelProperty(value = "审核时间")
    private LocalDateTime auditTime;

}
