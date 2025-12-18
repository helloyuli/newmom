package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
@Schema(description = "发货单主表VO")
public class ShippingOrderGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "发货单主表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "发货单编号")
    private String shippingOrderNumber;

    @Schema(description = "数量")
    private BigDecimal materialQuantity;

    @Schema(description = "订单状态(0:待发货 1:已发货 2:发货中)")
    private Integer shippingOrderStatus;

    @Schema(description = "订单状态中文(0:待发货 1:已发货 2:发货中)")
    private String shippingOrderStatusName;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
