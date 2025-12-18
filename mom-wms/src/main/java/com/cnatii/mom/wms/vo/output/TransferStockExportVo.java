package com.cnatii.mom.wms.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 调拨库存表导出VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Data
@ExcelIgnoreUnannotated
public class TransferStockExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "物料编号")
    private String materialCode;

    @ExcelProperty(value = "物料名称")
    private String materialName;

    @ExcelProperty(value = "物料类型")
    private String materialType;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @ExcelProperty(value = "库存数量")
    private BigDecimal stockQuantity;

    @ExcelProperty(value = "入库人")
    private String inputUserName;

    @ExcelProperty(value = "入库时间")
    private LocalDateTime inputTime;

    @ExcelProperty(value = "创建人")
    private String createName;

    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "修改人")
    private String updateName;

    @ExcelProperty(value = "修改时间")
    private LocalDateTime updateTime;

}
