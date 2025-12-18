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
 * 发货单主表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ShippingOrderViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 发货单主表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 发货单编号
     */
    private String shippingOrderNumber;

    /**
     * 数量
     */
    private BigDecimal materialQuantity;

    /**
     * 订单状态(0:待发货 1:已发货 2:发货中)
     */
    private Integer shippingOrderStatus;


    /**
     * 订单状态中文(0:待发货 1:已发货)
     */
    private String shippingOrderStatusName;

    /**
     * 供应商名称
     */
    private String customer;

    /**
     * 供应商主键
     */
    private String customerId;

    /**
     * 备注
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

}
