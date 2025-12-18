package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单详情表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OrderAuditHisViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 销售订单ID
     */
    private String orderId;

    /**
     * 变更类型： 1-审核 2-反审核
     */
    private Integer auditType;

    /**
     * 变更类型： 1-审核 2-反审核
     */
    private String auditTypeName;

    /**
     * 审核时间
     */
    private LocalDateTime auditDate;

    /**
     * 审核人
     */
    private String createName;
}
