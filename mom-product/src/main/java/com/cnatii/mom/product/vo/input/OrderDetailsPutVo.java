package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 销售订单详情表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新销售订单详情表VO")
public class OrderDetailsPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "销售订单详情主键")
    @NotBlank(message = "销售订单详情主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "订单主键")
    private String orderId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "货号(款号+色组)")
    private String articleNo;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "数量")
    private Long number;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
