package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 生产订单表VO
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增生产订单表VO")
public class ProductionOrderPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "生产订单号")
    @NotBlank(message = "生产订单号不能为空")
    private String productionNumber;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式编码")
    @NotBlank(message = "款式编码不能为空")
    private String modelCode;

    @Schema(description = "套装款号")
    private String suitModelCode;

    @Schema(description = "预订单数量")
    @NotNull(message = "预订单数量不能为空")
    private Integer preOrderQuantity;

    @Schema(description = "初订单数量")
    @NotNull(message = "初订单数量不能为空")
    private Integer firstOrderQuantity;

    @Schema(description = "最终订单数量")
    @NotNull(message = "最终订单数量不能为空")
    private Integer finalOrderQuantity;

    @Schema(description = "正式订单数量")
    @NotNull(message = "正式订单数量不能为空")
    private Integer confirmOrderQuantity;

    @Schema(description = "订单数量")
    @NotNull(message = "订单数量不能为空")
    private Integer orderQuantity;

    @Schema(description = "生产状态")
    @NotNull(message = "生产状态不能为空")
    private Integer productionStatus;

    @Schema(description = "创建人主键")
    @NotBlank(message = "创建人主键不能为空")
    private String creator;

    @Schema(description = "创建人姓名")
    @NotBlank(message = "创建人姓名不能为空")
    private String createName;

    @Schema(description = "修改人主键")
    @NotBlank(message = "修改人主键不能为空")
    private String updater;

    @Schema(description = "修改人姓名")
    @NotBlank(message = "修改人姓名不能为空")
    private String updateName;

}
