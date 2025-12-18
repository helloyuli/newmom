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
 *
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Loss extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 损耗主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 损耗规则id
     */
    private String lossesRuleId;

    /**
     * 订单数
     */
    private Integer orderQuantityGt;

    /**
     * 损耗值
     */
    private BigDecimal lossValue;

    /**
     * 是否删除
     */
    private Boolean delFlag;

}
