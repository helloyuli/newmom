package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
public class ShippingOrderDetailsExcelPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name = "订单编号")
    @NotBlank(message = "订单编号不能为空")
    private String orderNumber;

    @Excel(name = "订单行号")
    @NotBlank(message = "订单行号不能为空")
    private Integer orderDetailRowNo;

    @Excel(name = "季度")
    @NotBlank(message = "季度不能为空")
    private String quarterDictionaryDetailName;

    @Excel(name = "品名")
    @NotBlank(message = "品名不能为空")
    private String styleClassifyName;

    @Excel(name = "大货款号")
    @NotBlank(message = "大货款号不能为空")
    private String modelCode;

    @Excel(name = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Excel(name = "供应商名称")
    @NotBlank(message = "供应商名称不能为空")
    private String customerName;

    @Excel(name = "物料类型")
    @NotBlank(message = "物料类型不能为空")
    private String materialType;

    @Excel(name = "商品编号")
    @NotBlank(message = "商品编号不能为空")
    private String productCode;

    @Excel(name = "下单数量")
    @NotBlank(message = "下单数量不能为空")
    private BigDecimal purchaseQuantity;

    @Excel(name = "发货数量")
    @NotBlank(message = "发货数量不能为空")
    private BigDecimal shipmentQuantity;

    @Excel(name = "缸号")
    @NotBlank(message = "缸号不能为空")
    private String deliveryDyelot;

    @Excel(name = "卷号")
    @NotBlank(message = "卷号不能为空")
    private String volumeNumber;

    @Excel(name = "物料编号")
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;

    @Excel(name = "物料名称")
    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Excel(name = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Excel(name = "用法部位")
    @NotBlank(message = "用法部位不能为空")
    private String usePart;

    @Excel(name = "部位代号")
    @NotBlank(message = "部位代号不能为空")
    private String partCode;

    @Excel(name = "对色标准")
    @NotBlank(message = "对色标准不能为空")
    private String colorComparisonStandard;

    @Excel(name = "撞色信息")
    @NotBlank(message = "撞色信息不能为空")
    private String clashingColorInformation;

    @Excel(name = "采购单价")
    @NotBlank(message = "采购单价不能为空")
    private BigDecimal price;

    @Excel(name = "计量单位")
    @NotBlank(message = "计量单位不能为空")
    private String unit;

    @Excel(name = "料率OK")
    @NotBlank(message = "料率OK不能为空")
    private String materialRateOk;

    @Excel(name = "备注")
    @NotBlank(message = "备注不能为空")
    private String remark;

    @Excel(name = "成份")
    @NotBlank(message = "成份不能为空")
    private String ingredient;

    @Excel(name = "纱支")
    @NotBlank(message = "纱支不能为空")
    private String yarnCount;

    @Excel(name = "幅宽")
    @NotBlank(message = "幅宽不能为空")
    private BigDecimal fabricWidth;

    @Excel(name = "克重")
    @NotBlank(message = "克重不能为空")
    private BigDecimal grammage;

    @Excel(name = "密度")
    @NotBlank(message = "密度不能为空")
    private String density;

    @Excel(name = "面料功能性")
    @NotBlank(message = "面料功能性不能为空")
    private String fabricFunctionality;

    @Excel(name = "面料后整理")
    @NotBlank(message = "面料后整理不能为空")
    private String fabricFinish;

    @Excel(name = "印绣花性质")
    @NotBlank(message = "印绣花性质不能为空")
    private String printProperties;

    @Excel(name = "印绣花温度")
    @NotBlank(message = "印绣花温度不能为空")
    private Integer printTemperature;

    @Excel(name = "面料评审意见")
    @NotBlank(message = "面料评审意见不能为空")
    private String fabricCheckMemo;

    @Excel(name = "面料匹配颜色")
    @NotBlank(message = "面料匹配颜色不能为空")
    private String fabricColorMatch;

}
