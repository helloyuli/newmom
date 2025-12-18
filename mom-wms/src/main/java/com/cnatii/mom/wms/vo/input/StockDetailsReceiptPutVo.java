package com.cnatii.mom.wms.vo.input;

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
 * 库存详情表VO
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新库存详情表VO")
public class StockDetailsReceiptPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "库存详情id")
    @NotBlank(message = "库存详情id不能为空")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "库存主表id")
    private String stockReceiptId;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "入库单id")
    private String inReceiptId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "出库数量")
    private BigDecimal outboundQuantity;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "是否生成退货标识(0:否 1:是)")
    private Integer returnStatus;

}
