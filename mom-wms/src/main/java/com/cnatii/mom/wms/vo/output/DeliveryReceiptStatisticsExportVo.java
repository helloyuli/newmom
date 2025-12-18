package com.cnatii.mom.wms.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * WMS 出库单导出
 * </p>
 *
 * @author lfh
 * @since 2024-04-16
 */
@Data
@ExcelIgnoreUnannotated
public class DeliveryReceiptStatisticsExportVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @ExcelProperty(value = "收货单号")
    private String deliveryNo;

    @ExcelProperty(value = "采购订单编号")
    private String procureCode;

    @ExcelProperty(value = "行号")
    private String procureBatchCode;

    @ExcelProperty(value = "采购数量")
    private BigDecimal purchaseQuantity;

    @ExcelProperty(value = "收货数量")
    private BigDecimal deliverySum;

    @ExcelProperty(value = "剩余数量")
    private BigDecimal residueQuantity;

    @ExcelProperty(value = "供应商名称")
    private String customer;

    @ExcelProperty(value = "缸号")
    private String deliveryDyelot;

    @ExcelProperty(value = "物料编号")
    private String materialCode;

    @ExcelProperty(value = "物料名称")
    private String materialName;

    @ExcelProperty(value = "颜色")
    private String color;

    @ExcelProperty(value = "入库数量")
    private BigDecimal inQuantity;

    @ExcelProperty(value = "发货人")
    private String deliveryShipper;

    @ExcelProperty(value = "发货时间")
    private LocalDateTime deliveryTime;

    @ExcelProperty(value = "收货人")
    private String deliveryUser;

    @ExcelProperty(value = "收货时间")
    private LocalDate deliveryDate;




}
