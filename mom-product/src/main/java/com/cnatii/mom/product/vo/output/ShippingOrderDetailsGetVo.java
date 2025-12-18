package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 发货单详情VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "发货单详情VO")
public class ShippingOrderDetailsGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "发货单详情表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "季度名称")
    private String quarterDictionaryDetailName;

    @Schema(description = "料率ok")
    private String materialRateOk;

    @Schema(description = "发货单主表主键")
    private String shippingOrderId;

    @Schema(description = "发货单编号")
    private String shippingOrderNumber;

    @Schema(description = "收货状态(1:已收货|0:待收货 2：待发货)")
    private Integer deliveryStatus;

    @Schema(description = "收货状态Name")
    private String deliveryStatusName;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "发货人")
    private String deliveryShipper;

    @Schema(description = "发货时间")
    private LocalDateTime deliveryTime;

    @Schema(description = "物料二维码")
    private String wlCode;

    @Schema(description = "供应商")
    private String customer;

    @Schema(description = "打印次数")
    private Integer printingFrequency;

    @Schema(description = "到货日期")
    private LocalDate arrivalDate;

    @Schema(description = "供应商物料二维码")
    private String supplierQrcode;


}
