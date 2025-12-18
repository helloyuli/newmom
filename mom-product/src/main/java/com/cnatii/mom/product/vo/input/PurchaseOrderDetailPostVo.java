package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.product.vo.output.ModelBomGetVo;
import com.cnatii.mom.product.vo.output.ThirdEScmAccessoriesGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "新增采购订单明细表VO")
public class PurchaseOrderDetailPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "采购销售单主键")
    private String procurementOrderId;

    @Schema(description = "采购销售单主键列表")
    @NotNull(message = "待采订单提交主键缺失")
    private List<String> procurementOrderIdList;

    @Schema(description = "辅料(羽,棉)列表")
    private List<ThirdEScmAccessoriesGetVo> accessoriesList;

    @Schema(description = "辅料(衬)列表")
    private List<ModelBomGetVo> modelBomList;
}
