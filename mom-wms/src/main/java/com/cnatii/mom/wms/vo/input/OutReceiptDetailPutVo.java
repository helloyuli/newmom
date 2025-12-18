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
 * 出库单明细VO
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新出库单明细VO")
public class OutReceiptDetailPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "出库单明细id")
    @NotBlank(message = "出库单明细id不能为空")
    private String id;

    @Schema(description = "出库单id")
    private String outReceiptId;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "剩余数量")
    private BigDecimal spareQuantity;

    @Schema(description = "出库数量")
    private BigDecimal outQuantity;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "包装信息")
    private String packaging;

    @Schema(description = "等级(ABCD)")
    private String grade;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

}
