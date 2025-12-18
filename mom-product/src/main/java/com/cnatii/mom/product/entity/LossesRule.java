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
 * 面料采购损耗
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
public class LossesRule extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 面料采购损耗主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 面料类型
     */
    private String fabricType;

    /**
     * 状态(0:未启用 1:已启用)
     */
    private Boolean status;

    /**
     * 品牌id
     */
    private String brandId;

}
