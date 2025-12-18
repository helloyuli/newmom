package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 发货单详情导入
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Data
public class ShippingOrderDetailsExcelPutNewVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name = "客户品名")
    @NotBlank(message = "客户品名不能为空")
    private String materialName;

    @Excel(name = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Excel(name = "客户色花名")
    @NotBlank(message = "客户色花名不能为空")
    private String color;

    @Excel(name = "物料")
    @NotBlank(message = "物料不能为空")
    private String materialCode;

    @Excel(name = "缸次号")
    @NotBlank(message = "缸次号不能为空")
    private String deliveryDyelot;

    @Excel(name = "StoreOutQty")
    @NotBlank(message = "StoreOutQty不能为空")
    private BigDecimal shipmentQuantity;

    @Excel(name = "卷号")
    @NotBlank(message = "卷号不能为空")
    private String volumeNumber;
}
