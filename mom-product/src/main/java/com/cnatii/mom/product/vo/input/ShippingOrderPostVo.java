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
@Schema(description = "新增发货单主表VO")
public class ShippingOrderPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "发货单编号")
    @NotBlank(message = "发货单编号不能为空")
    private String shippingOrderNumber;

    @Schema(description = "数量")
    @NotNull(message = "数量不能为空")
    private BigDecimal materialQuantity;

    @Schema(description = "订单状态(0:待发货 1:已发货 2:发货中)")
    private Integer shippingOrderStatus;

    @Schema(description = "供应商名称")
    @NotBlank(message = "供应商名称不能为空")
    private String customer;

    @Schema(description = "供应商主键")
    @NotBlank(message = "供应商主键不能为空")
    private String customerId;

    @Schema(description = "备注")
    private String remark;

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

}
