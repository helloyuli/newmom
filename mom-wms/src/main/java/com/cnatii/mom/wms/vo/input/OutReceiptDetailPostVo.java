package com.cnatii.mom.wms.vo.input;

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
@Schema(description = "新增出库单明细VO")
public class OutReceiptDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "出库单id")
    @NotBlank(message = "出库单id不能为空")
    private String outReceiptId;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "缸号")
    @NotBlank(message = "缸号不能为空")
    private String deliveryDyelot;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "品名")
    @NotBlank(message = "品名不能为空")
    private String styleClassifyName;

    @Schema(description = "库存数量")
    @NotNull(message = "库存数量不能为空")
    private BigDecimal stockQuantity;

    @Schema(description = "剩余数量")
    @NotNull(message = "剩余数量不能为空")
    private BigDecimal spareQuantity;

    @Schema(description = "出库数量")
    @NotNull(message = "出库数量不能为空")
    private BigDecimal outQuantity;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "门幅")
    @NotBlank(message = "门幅不能为空")
    private String width;

    @Schema(description = "克重")
    @NotBlank(message = "克重不能为空")
    private String gram;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "包装信息")
    @NotBlank(message = "包装信息不能为空")
    private String packaging;

    @Schema(description = "等级(ABCD)")
    @NotBlank(message = "等级(ABCD)不能为空")
    private String grade;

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

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

}
