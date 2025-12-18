package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 采购订单明细表VO
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新采购订单明细表VO")
public class PurchaseOrderDetailPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "采购订单明细主键")
    @NotBlank(message = "采购订单明细主键不能为空")
    private String id;

    @Schema(description = "预下单数量")
    private Long preOrderQuantity;

    @Schema(description = "材料配套交货期")
    private LocalDateTime coordinateMaterialDeliveryDate;

    @Schema(description = "首回交期")
    private LocalDateTime firstDeliveryDate;

    @Schema(description = "跟进交期")
    private LocalDateTime deliveryScheduleTracking;

    @Schema(description = "要求最晚材料配套期")
    private LocalDateTime latestMaterialDate;

    @Schema(description = "批板信息")
    private String batchBoardInformation;

    @Schema(description = "条件")
    private String orderCondition;

    @Schema(description = "扣减库存数量")
    private Long deductStockQuantity;

    @Schema(description = "损耗")
    private BigDecimal wastage;
}
