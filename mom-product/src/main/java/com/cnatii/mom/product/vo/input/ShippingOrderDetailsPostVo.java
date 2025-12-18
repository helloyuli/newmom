package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增发货单详情VO")
public class ShippingOrderDetailsPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "订单编号")
    @NotNull(message = "订单编号不能为空")
    private String orderNumber;

    @Schema(description = "订单行号")
    @NotNull(message = "订单行号不能为空")
    private Integer orderDetailRowNo;

    @Schema(description = "品名")
    @NotBlank(message = "品名不能为空")
    private String styleClassifyName;

    @Schema(description = "大货款号")
    @NotBlank(message = "大货款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "缸号")
    @NotBlank(message = "缸号不能为空")
    private String deliveryDyelot;

    @Schema(description = "物料类型")
    @NotBlank(message = "物料类型不能为空")
    private String materialType;

    @Schema(description = "商品编号")
    @NotBlank(message = "商品编号不能为空")
    private String productCode;

    @Schema(description = "物料编号")
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;

    @Schema(description = "物料名称")
    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "用法部位")
    @NotBlank(message = "用法部位不能为空")
    private String usePart;

    @Schema(description = "部位代码")
    @NotBlank(message = "部位代码不能为空")
    private String partCode;

    @Schema(description = "对色标准")
    @NotBlank(message = "对色标准不能为空")
    private String colorComparisonStandard;

    @Schema(description = "撞色信息")
    @NotBlank(message = "撞色信息不能为空")
    private String clashingColorInformation;

    @Schema(description = "采购单价")
    @NotNull(message = "采购单价不能为空")
    private BigDecimal price;

    @Schema(description = "计量单位")
    @NotBlank(message = "计量单位不能为空")
    private String unit;

    @Schema(description = "采购数量")
    @NotNull(message = "采购数量不能为空")
    private BigDecimal purchaseQuantity;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remark;

    @Schema(description = "成分")
    @NotBlank(message = "成分不能为空")
    private String ingredient;

    @Schema(description = "纱支")
    @NotBlank(message = "纱支不能为空")
    private String yarnCount;

    @Schema(description = "幅宽")
    @NotNull(message = "幅宽不能为空")
    private BigDecimal fabricWidth;

    @Schema(description = "克重")
    @NotNull(message = "克重不能为空")
    private BigDecimal grammage;

    @Schema(description = "密度")
    @NotNull(message = "密度不能为空")
    private String density;

    @Schema(description = "面料功能性")
    @NotBlank(message = "面料功能性不能为空")
    private String fabricFunctionality;

    @Schema(description = "面料后整理")
    @NotBlank(message = "面料后整理不能为空")
    private String fabricFinish;

    @Schema(description = "印绣花性质")
    @NotBlank(message = "印绣花性质不能为空")
    private String printProperties;

    @Schema(description = "印绣花温度")
    @NotNull(message = "印绣花温度不能为空")
    private Integer printTemperature;

    @Schema(description = "面料评审意见")
    @NotBlank(message = "面料评审意见不能为空")
    private String fabricCheckMemo;

    @Schema(description = "面料匹配颜色")
    @NotBlank(message = "面料匹配颜色不能为空")
    private String fabricColorMatch;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "季度名称")
    @NotBlank(message = "季度名称不能为空")
    private String quarterDictionaryDetailName;

    @Schema(description = "料率ok")
    @NotBlank(message = "料率ok不能为空")
    private String materialRateOk;

    @Schema(description = "发货单主表主键")
    @NotBlank(message = "发货单主表主键不能为空")
    private String shippingOrderId;

    @Schema(description = "发货单编号")
    @NotBlank(message = "发货单编号不能为空")
    private String shippingOrderNumber;

    @Schema(description = "收货状态(1:已收货|0:待收货)")
    private Integer deliveryStatus;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "发货人")
    private String deliveryShipper;

    @Schema(description = "发货时间")
    private LocalDateTime deliveryTime;

    @Schema(description = "打印次数")
    private Integer printingFrequency;

    @Schema(description = "到货日期")
    private LocalDate arrivalDate;

    @Schema(description = "供应商物料二维码")
    private String supplierQrcode;

}
