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
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "更新采购订单详情料率表VO")
public class PurchaseDetailRatePutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "采购订单详情料率主键")
    @NotBlank(message = "采购订单详情料率主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "采购订单明细表主键")
    private String purchaseDetailId;

    @Schema(description = "待采订单主键")
    private String procurementOrderId;

    @Schema(description = "待采订单主键集合")
    private List<String> procurementOrderIdList;

    @Schema(description = "待采订单货号主键")
    private String purchaseOrderArticleId;

    @Schema(description = "料率名称")
    private String passRateName;

    @Schema(description = "料率")
    private BigDecimal passRate;

    @Schema(description = "下单数")
    private BigDecimal singleQuantity;

    @Schema(description = "差值")
    private BigDecimal different;

    /**
     * 是否选择(1-是,0-否)
     * */
    private Integer chooseFlag;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "尺码区间")
    private String sizeRange;

    @Schema(description = "料率值拼接")
    private String passRateMontage;

}
