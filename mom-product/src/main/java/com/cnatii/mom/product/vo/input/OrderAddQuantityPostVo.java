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
 * 销售订单加数表VO
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增销售订单加数表VO")
public class OrderAddQuantityPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "订单主键")
    @NotBlank(message = "订单主键不能为空")
    private String orderId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String styleId;

    @Schema(description = "开发款号")
    private String developmentStyleNo;

    @Schema(description = "货号(款号+色组)")
    @NotBlank(message = "货号(款号+色组)不能为空")
    private String articleNo;

    @Schema(description = "套装货号拼接(T1-1,T2-1)")
    @NotBlank(message = "套装货号拼接(T1-1,T2-1)不能为空")
    private String articleNoSuitJoint;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String colour;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "数量")
    @NotNull(message = "数量不能为空")
    private Long number;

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

}
