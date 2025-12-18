package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "采购订单详情料率表VO")
public class PurchaseDetailRateQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "采购订单详情料率主键")
    private String id;

    @Schema(description = "采购订单详情料率主键列表")
    private List<String> idList;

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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    /**
     * 是否选择(1-是,0-否)
     * */
    @Schema(description = "是否选择(1-是,0-否)")
    private Integer chooseFlag;

    @Schema(description = "尺码区间")
    private String sizeRange;

    @Schema(description = "料率值拼接")
    private String passRateMontage;
}
