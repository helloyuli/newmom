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
 * WMS库存表导出VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Data
@Builder
@ExcelIgnoreUnannotated
public class StockReceiptExportVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @ExcelProperty(value = "仓库名称")
    private String warehouseName;

    @ExcelProperty(value = "库区名称")
    private String areaName;

    @ExcelProperty(value = "库位名称")
    private String locationName;

    @ExcelProperty(value = "最低库存")
    private BigDecimal minStock;

    @ExcelProperty(value = "库存数量")
    private BigDecimal stockQuantity;

    @ExcelProperty(value = "最高库存")
    private BigDecimal maxStock;

    @ExcelProperty(value = "入库人")
    private String inputUserName;

    @ExcelProperty(value = "入库时间")
    private LocalDateTime inputTime;

    @ExcelProperty(value = "物料编号")
    private String materialCode;

    @ExcelProperty(value = "物料名称")
    private String materialName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "单位")
    private String unit;

}
