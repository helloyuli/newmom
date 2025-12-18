package com.cnatii.mom.data.entity;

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
 * 仓储允收规则
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AcceptancaRules extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 仓储允收规则主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 物料档案主键
     */
    private String materialId;


    /**
     * 订单数量大于等于
     */
    private BigDecimal orderQuantityGeEt;


    /**
     * 订单数量小于
     */
    private BigDecimal orderQuantityLt;


    /**
     * 计量单位主键
     */
    private String unitId;


    /**
     * 固定值
     */
    private BigDecimal fixedValue;


    /**
     * 接收范围(%)
     */
    private BigDecimal receivingRange;


    /**
     * 不超过
     */
    private BigDecimal notMoreThan;


    /**
     * 是否启用(1-启用,0-禁用)
     */
    private Boolean enebleFlag;

    /**
     * 单位名称
     */
    private String unitName;


}
