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
 * 待采购订单操作记录VO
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
@Schema(description = "新增待采购订单操作记录VO")
public class OperationRecordsPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "待采购订单表主键")
    @NotBlank(message = "待采购订单表主键不能为空")
    private String procurementOrderId;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "节点状态(0:发起人 1:审批人)")
    @NotBlank(message = "节点状态(0:发起人 1:审批人)不能为空")
    private Integer nodeStatus;

    @Schema(description = "办理人员")
    @NotBlank(message = "办理人员不能为空")
    private String handlingPersonnel;

    @Schema(description = "审批状态(0:待审批 1:通过 2:驳回)")
    @NotBlank(message = "审批状态(0:待审批 1:通过 2:驳回)不能为空")
    private Integer approvalStatus;

    @Schema(description = "操作记录")
    @NotBlank(message = "操作记录不能为空")
    private String remark;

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
