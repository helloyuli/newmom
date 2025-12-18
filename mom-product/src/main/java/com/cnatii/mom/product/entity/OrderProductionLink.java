package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 销售订单关联生产订单表
 * </p>
 *
 * @author zyj
 * @since 2025-08-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OrderProductionLink extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 销售订单主键
     */
    private String orderId;


    /**
     * 生产订单主键
     */
    private String productionOrderId;


    /**
     * 生产订单号
     */
    private String productionNumber;
    
    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
