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
@Schema(description = "更新待采购订单操作记录VO")
public class OperationRecordsPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "待采购订单操作记录主键")
    @NotBlank(message = "待采购订单操作记录主键不能为空")
    private String id;

    @Schema(description = "待采购订单表主键")
    private String procurementOrderId;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "节点状态(0:发起人 1:审批人)")
    private Integer nodeStatus;

    @Schema(description = "办理人员")
    private String handlingPersonnel;

    @Schema(description = "审批状态(0:待审批 1:通过 2:驳回)")
    private Integer approvalStatus;

    @Schema(description = "操作记录")
    private String remark;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
