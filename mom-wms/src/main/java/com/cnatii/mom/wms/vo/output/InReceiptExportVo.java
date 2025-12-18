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
 * WMS 检验单导出
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Data
@ExcelIgnoreUnannotated
public class InReceiptExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "入库单编号")
    private String inReceiptCode;

    @ExcelProperty(value = "入库类型")
    private String inReceiptTypeName;

    @ExcelProperty(value ="入库数量")
    private BigDecimal inQuantity;

    @ExcelProperty(value ="免费入库数量")
    private BigDecimal freeInQuantity;

    @ExcelProperty(value ="仓库名称")
    private String warehouseName;

    @ExcelProperty(value = "入库状态")
    private String inStatusName;

    @ExcelProperty(value = "入库时间")
    private LocalDateTime inTime;

    @ExcelProperty(value = "入库人")
    private String inUserName;

    @ExcelProperty(value = "发货人")
    private String deliveryShipper;

    @ExcelProperty(value = "发货时间")
    private LocalDateTime deliveryTime;

    @ExcelProperty(value = "关联采购订单编号")
    private String procureCode;

    @ExcelProperty(value = "关联采购行号")
    private String procureBatchCode;

    @ExcelProperty(value = "缸号")
    private String deliveryDyelot;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "颜色")
    private String color;

    @ExcelProperty(value = "门幅")
    private String width;

    @ExcelProperty(value = "克重")
    private String gram;
//
//    @ExcelProperty(value = "包装信息")
//    private String packaging;
//
//    @ExcelProperty(value = "等级")
//    private String grade;

//    @ExcelProperty(value = "价格")
//    private BigDecimal price;

    @ExcelProperty(value = "单位")
    private String unit;

    @ExcelProperty(value = "物料名称")
    private String materialName;

    @ExcelProperty(value = "物料编号")
    private String materialCode;

    @ExcelProperty(value = "物料类型")
    private String materialType;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "供应商名称")
    private String customer;




}
