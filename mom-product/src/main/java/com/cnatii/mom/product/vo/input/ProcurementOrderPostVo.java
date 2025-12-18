package com.cnatii.mom.product.vo.input;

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
@Schema(description = "新增采购销售订单VO")
public class ProcurementOrderPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "销售订单表主键")
    @NotBlank(message = "销售订单表主键不能为空")
    private String productOrderId;

    @Schema(description = "销售订单号")
    @NotBlank(message = "销售订单号不能为空")
    private String orderNumber;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式编号")
    @NotBlank(message = "款式编号不能为空")
    private String modelCode;

    @Schema(description = "审批状态(0:待提交 1:待审批 2:已通过 3:已取消 4:驳回)")
    @NotBlank(message = "审批状态(0:待提交 1:待审批 2:已通过 3:已取消 4:驳回)不能为空")
    private Integer approvalStatus;

    @Schema(description = "审批意见")
    private String approvalReason;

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
