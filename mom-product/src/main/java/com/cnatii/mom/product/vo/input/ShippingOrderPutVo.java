package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 发货单主表VO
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
@Schema(description = "更新发货单主表VO")
public class ShippingOrderPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "发货单主表主键")
    @NotBlank(message = "发货单主表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "发货单编号")
    private String shippingOrderNumber;

    @Schema(description = "数量")
    private BigDecimal materialQuantity;

    @Schema(description = "订单状态(0:待发货 1:已发货 2:发货中)")
    private Integer shippingOrderStatus;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "供应商主键")
    private String customerId;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
