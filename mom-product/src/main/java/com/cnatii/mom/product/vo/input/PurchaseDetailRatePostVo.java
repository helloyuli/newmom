package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 采购订单详情料率表VO
 * </p>
 *
 * @author WangY
 * @since 2024-05-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增采购订单详情料率表VO")
public class PurchaseDetailRatePostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "采购订单明细表主键")
    @NotBlank(message = "采购订单明细表主键不能为空")
    private String purchaseDetailId;

    @Schema(description = "待采订单主键")
    private String procurementOrderId;

    @Schema(description = "待采订单货号主键")
    private String purchaseOrderArticleId;

    @Schema(description = "料率名称")
    @NotBlank(message = "料率名称不能为空")
    private String passRateName;

    @Schema(description = "料率")
    @NotNull(message = "料率不能为空")
    private BigDecimal passRate;

    @Schema(description = "下单数")
    @NotNull(message = "下单数不能为空")
    private BigDecimal singleQuantity;

    @Schema(description = "差值")
    @NotNull(message = "差值不能为空")
    private BigDecimal different;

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

    @Schema(description = "是否选择(1-是,0-否)")
    private Integer chooseFlag;

    @Schema(description = "尺码区间")
    private String sizeRange;

    @Schema(description = "料率值拼接")
    private String passRateMontage;
}
