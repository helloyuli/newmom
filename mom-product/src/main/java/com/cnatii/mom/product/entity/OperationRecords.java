package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 待采购订单操作记录
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OperationRecords extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 待采购订单操作记录主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 采购销售订单表主键
     */
    private String procurementOrderId;

    /**
     * 节点状态(0:发起人 1:审批人)
     */
    private Integer nodeStatus;

    /**
     * 办理人员
     */
    private String handlingPersonnel;

    /**
     * 审批状态(0:待审批 1:通过 2:驳回)
     */
    private Integer approvalStatus;

    /**
     * 操作记录
     */
    private String remark;

}
