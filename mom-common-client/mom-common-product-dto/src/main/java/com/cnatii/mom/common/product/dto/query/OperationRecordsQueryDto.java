package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
public class OperationRecordsQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 待采购订单操作记录主键
     */
    private String id;

    /**
     * 待采购订单操作记录主键列表
     */
    private List<String> idList;

    /**
     * 待采购订单表主键
     */
    private String procurementOrderId;

    /**
     * 待采购订单表主键集合
     */
    private List<String> procurementOrderIdList;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
