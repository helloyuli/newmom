package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 采购销售订单VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新采购销售订单VO")
public class ProcurementOrderPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "采购销售订单表主键")
    @NotBlank(message = "采购销售订单表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "销售订单表主键")
    private String productOrderId;

    @Schema(description = "销售订单号")
    private String orderNumber;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "审批状态(0:待提交 1:待审批 2:已通过 3:已取消 4:驳回)")
    private Integer approvalStatus;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
