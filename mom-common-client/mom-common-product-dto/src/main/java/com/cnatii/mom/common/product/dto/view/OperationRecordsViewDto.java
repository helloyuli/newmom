package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 待采购订单操作记录DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OperationRecordsViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 待采购订单操作记录主键
     */
    private String id;

    /**
     * 待采购订单表主键
     */
    private String procurementOrderId;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 节点状态(0:发起人 1:审批人)
     */
    private Integer nodeStatus;
    /**
     * 节点状态中文(0:发起人 1:审批人)
     */
    private String nodeStatusName;

    /**
     * 办理人员
     */
    private String handlingPersonnel;

    /**
     * 审批状态(0:待审批 1:通过 2:驳回)
     */
    private Integer approvalStatus;

    /**
     * 审批状态中文(0:待审批 1:通过 2:驳回)
     */
    private String approvalStatusName;

    /**
     * 操作记录
     */
    private String remark;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 款号
     */
    private String modelCode;

}
