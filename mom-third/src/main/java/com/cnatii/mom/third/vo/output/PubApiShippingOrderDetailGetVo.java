package com.cnatii.mom.third.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 公共API，发货明细物料二维码返回对象
 *
 * @author WangY
 * @date 2025/01/14
 */
@Data
public class PubApiShippingOrderDetailGetVo {

    @Schema(description = "物料二维码")
    private String wlCode;

    @Schema(description = "订单编号")
    private String orderNumber;

    @Schema(description = "订单行号")
    private Integer orderDetailRowNo;

    @Schema(description = "大货款号")
    private String modelCode;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "供应商物料二维码")
    private String supplierQrcode;
}
