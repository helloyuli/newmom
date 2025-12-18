package com.cnatii.mom.third.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 公共接口平台-回传发货明细/供应商回传二维码 请求对象
 *
 * @author WangY
 * @date 2025/01/13
 */
@Data
public class PubApiSupplierQrcodePostVo {

    @Schema(description = "订单编号")
    @NotNull(message = "订单编号不能为空")
    private String orderNumber;

    @Schema(description = "订单行号")
    @NotNull(message = "订单行号不能为空")
    private Integer orderDetailRowNo;

    @Schema(description = "大货款号")
    @NotNull(message = "大货款号不能为空")
    private String modelCode;

    @Schema(description = "缸号")
    @NotNull(message = "缸号不能为空")
    private String deliveryDyelot;

    @Schema(description = "卷号")
    @NotNull(message = "卷号不能为空")
    private String volumeNumber;

    @Schema(description = "供应商物料二维码")
    @NotNull(message = "供应商物料二维码不能为空")
    private String supplierQrcode;
}
