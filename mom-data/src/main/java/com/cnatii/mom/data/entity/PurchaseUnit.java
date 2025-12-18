package com.cnatii.mom.data.entity;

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
 * 计量单位采购单位关联表
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PurchaseUnit extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 计量单位采购单位关联表
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 计量单位主键
     */
    private String unitId;


    /**
     * 计量单位code
     */
    private String unitCode;


    /**
     * 计量单位name
     */
    private String unitName;


    /**
     * 采购单位
     */
    private String purchaseUnit;

    /**
     * 是否禁用(0-否,1-是)
     */
    private Boolean disableStatus;


}
