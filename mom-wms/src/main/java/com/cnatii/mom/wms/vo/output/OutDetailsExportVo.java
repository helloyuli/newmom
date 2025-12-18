package com.cnatii.mom.wms.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * WMS出库明细导出
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
@Data
@ExcelIgnoreUnannotated
public class OutDetailsExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "仓库名称")
    private String warehouseName;

    @ExcelProperty(value = "库区名称")
    private String warehouseAreaName;

    @ExcelProperty(value = "库位名称")
    private String warehouseLocationName;

    @ExcelProperty(value = "出库类型")
    private String inoutReceiptTypeName;

    @ExcelProperty(value = "出库数量")
    private BigDecimal operationsQuantity;

    @ExcelProperty(value = "库存数量")
    private BigDecimal stockQuantity;

    @ExcelProperty(value = "出库人")
    private String updateName;

    @ExcelProperty(value = "出库时间")
    private LocalDateTime updateTime;

    @ExcelProperty(value = "缸号")
    private String dyelot;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "颜色")
    private String color;

    @ExcelProperty(value = "门幅")
    private String width;

    @ExcelProperty(value = "克重")
    private String gram;

    @ExcelProperty(value = "计量单位")
    private String unit;

    @ExcelProperty(value = "物料类型")
    private String materialType;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "供应商名称")
    private String customer;

    @ExcelProperty(value = "创建人名称")
    private String createName;

    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "修改人名称")
    private String updateUserName;

    @ExcelProperty(value = "修改时间")
    private LocalDateTime updateUserTime;
}
