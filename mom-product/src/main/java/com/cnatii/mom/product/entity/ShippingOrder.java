package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.math.BigDecimal;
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
 * 发货单主表
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ShippingOrder extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 发货单主表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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

}
