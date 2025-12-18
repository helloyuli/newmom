package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "待采购订单操作记录VO")
public class OperationRecordsQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "待采购订单操作记录主键")
    private String id;

    @Schema(description = "待采购订单操作记录主键列表")
    private List<String> idList;

    @Schema(description = "待采购订单表主键")
    private String procurementOrderId;

    @Schema(description = "待采购订单表主键集合")
    private List<String> procurementOrderIdList;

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

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
