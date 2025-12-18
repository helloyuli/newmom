package com.cnatii.mom.wms.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Builder;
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
public class DeliveryReceiptExportVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @ExcelProperty(value = "收货单号")
    private String deliveryNo;

    @ExcelProperty(value = "关联采购订单编号")
    private String procureCode;

    @ExcelProperty(value = "关联采购订单批次号")
    private String procureBatchCode;

    @ExcelProperty(value = "缸号")
    private String deliveryDyelot;

    @ExcelProperty(value = "收货数量")
    private BigDecimal deliverySum;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "颜色")
    private String color;

    @ExcelProperty(value = "门幅")
    private String width;

    @ExcelProperty(value = "克重")
    private String gram;

    @ExcelProperty(value = "价格")
    private BigDecimal price;

    @ExcelProperty(value = "单位")
    private String unit;

//    @ExcelProperty(value = "物料名称")
//    private String materialName;
//
//    @ExcelProperty(value = "物料编号")
//    private String materialCode;

    @ExcelProperty(value = "物料类型")
    private String materialType;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "供应商名称")
    private String customer;

    @ExcelProperty(value = "收货状态")
    private String deliveryStatus;

    @ExcelProperty(value = "检验结果")
    private String qualityStatus;

    @ExcelProperty(value = "处理方式")
    private String qualityDispose;
//
//    @ExcelProperty(value = "是否松布")
//    private String relaxClothStatus;
//
//    @ExcelProperty(value = "松布天数")
//    private Integer relaxClothDays;

    @ExcelProperty(value = "收货人")
    private String deliveryUser;

    @ExcelProperty(value = "收货时间")
    private LocalDate deliveryDate;

    @ExcelProperty(value = "发货人")
    private String deliveryShipper;

    @ExcelProperty(value = "发货时间")
    private LocalDateTime deliveryTime;

//    @ExcelProperty(value = "备注")
//    private String remarks;
//
//    @ExcelProperty(value = "创建人名称")
//    private String createName;
//
//    @ExcelProperty(value = "创建时间")
//    private LocalDateTime createTime;

    @ExcelProperty(value = "更新人")
    private String updateName;

    @ExcelProperty(value = "更新时间")
    private LocalDateTime updateTime;


}
