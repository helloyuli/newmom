package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 销售订单关联生产订单表VO
 * </p>
 *
 * @author zyj
 * @since 2025-08-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增销售订单关联生产订单表VO")
public class OrderProductionLinkPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "销售订单主键")
    @NotBlank(message = "销售订单主键不能为空")
    private String orderId;

    @Schema(description = "生产订单主键")
    @NotBlank(message = "生产订单主键不能为空")
    private String productionOrderId;

    @Schema(description = "生产订单号")
    @NotBlank(message = "生产订单号不能为空")
    private String productionNumber;

}
