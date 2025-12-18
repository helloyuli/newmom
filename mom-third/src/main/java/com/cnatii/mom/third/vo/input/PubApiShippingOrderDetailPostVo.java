package com.cnatii.mom.third.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 公共接口平台-回传发货明细/供应商回传二维码 请求对象
 *
 * @author WangY
 * @date 2025/01/13
 */
@Data
public class PubApiShippingOrderDetailPostVo {

    @Schema(description = "订单编号")
    private String orderNumber;

    @Schema(description = "订单行号")
    private Integer orderDetailRowNo;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "大货款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "商品编号")
    private String productCode;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "用法部位")
    private String usePart;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "对色标准")
    private String colorComparisonStandard;

    @Schema(description = "撞色信息")
    private String clashingColorInformation;

    @Schema(description = "采购单价")
    private BigDecimal price;

    @Schema(description = "计量单位")
    private String unit;

    @Schema(description = "采购数量")
    private BigDecimal purchaseQuantity;

    @Schema(description = "发货数量")
    private BigDecimal shipmentQuantity;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "成分")
    private String ingredient;

    @Schema(description = "纱支")
    private String yarnCount;

    @Schema(description = "幅宽")
    private BigDecimal fabricWidth;

    @Schema(description = "克重")
    private BigDecimal grammage;

    @Schema(description = "密度")
    private String density;

    @Schema(description = "面料功能性")
    private String fabricFunctionality;

    @Schema(description = "面料后整理")
    private String fabricFinish;

    @Schema(description = "印绣花性质")
    private String printProperties;

    @Schema(description = "印绣花温度")
    private Integer printTemperature;

    @Schema(description = "面料评审意见")
    private String fabricCheckMemo;

    @Schema(description = "面料匹配颜色")
    private String fabricColorMatch;

    @Schema(description = "料率ok")
    private String materialRateOk;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "供应商名称")
    private String customerName;

    @Schema(description = "供应商物料二维码")
    private String supplierQrcode;

    @Schema(description = "创建人")
    private String createName;

    @Schema(description = "修改人")
    private String updateName;
}
