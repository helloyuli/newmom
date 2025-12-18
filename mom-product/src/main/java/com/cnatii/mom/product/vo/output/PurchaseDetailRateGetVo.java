package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "采购订单详情料率表VO")
public class PurchaseDetailRateGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "采购订单详情料率主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "采购订单明细表主键")
    private String purchaseDetailId;

    @Schema(description = "待采订单主键")
    private String procurementOrderId;

    @Schema(description = "待采订单货号主键")
    private String purchaseOrderArticleId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "料率名称")
    private String passRateName;

    @Schema(description = "料率代码")
    private String passRateCode;

    @Schema(description = "料率")
    private BigDecimal passRate;

    @Schema(description = "下单数")
    private BigDecimal singleQuantity;

    @Schema(description = "差值")
    private BigDecimal different;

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

    @Schema(description = "是否选择(1-是,0-否)")
    private Integer chooseFlag;

    @Schema(description = "尺码区间")
    private String sizeRange;

    @Schema(description = "料率值拼接")
    private String passRateMontage;
}
