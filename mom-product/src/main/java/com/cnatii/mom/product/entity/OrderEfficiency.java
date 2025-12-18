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
 * 订单时效信息
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OrderEfficiency extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 订单时效信息主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 班组定位主键
     */
    private String teamPositioningId;

    /**
     * 班组主键
     */
    private String lineId;

    /**
     * 款式品类主键
     */
    private String dataStyleClassifyId;

    /**
     * 订单数量
     */
    private Integer orderQuantity;

    /**
     * 10小时计划效率
     */
    private BigDecimal tenHoursEfficiency;

    /**
     * 前端参数配置(btnStatus,rowSpan,rowKey)
     */
    private String frontEndParameters;

}
