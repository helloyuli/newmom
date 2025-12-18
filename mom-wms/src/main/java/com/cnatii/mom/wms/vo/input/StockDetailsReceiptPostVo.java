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
@Schema(description = "新增库存详情表VO")
public class StockDetailsReceiptPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "库存主表id")
    @NotBlank(message = "库存主表id不能为空")
    private String stockReceiptId;

    @Schema(description = "库存数量")
    @NotNull(message = "库存数量不能为空")
    private BigDecimal stockQuantity;

    @Schema(description = "缸号")
    @NotBlank(message = "缸号不能为空")
    private String deliveryDyelot;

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
    @NotBlank(message = "单位不能为空")
    private String unit;

    @Schema(description = "物料类型")
    @NotBlank(message = "物料类型不能为空")
    private String materialType;

    @Schema(description = "卷号")
    @NotBlank(message = "卷号不能为空")
    private String volumeNumber;

    @Schema(description = "入库单id")
    @NotBlank(message = "入库单id不能为空")
    private String inReceiptId;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remarks;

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

    @Schema(description = "主键id")
    private String id;

    @Schema(description = "是否生成退货标识(0:否 1:是)")
    private Integer returnStatus;

}
