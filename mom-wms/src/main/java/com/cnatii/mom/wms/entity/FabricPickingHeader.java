package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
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
 * 面料领料单主表
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class FabricPickingHeader extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 面料领料单主表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 物料编号
     */
    private String materialCode;


    /**
     * 物料名称
     */
    private String materialName;


    /**
     * 颜色
     */
    private String color;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 状态 1正在发货，0未发货，2已发货
     */
    private Integer status;


    /**
     * 单位
     */
    private String inventoryUnit;


    /**
     * 应用码
     */
    private BigDecimal appNumber;


    /**
     * 领料日期
     */
    private LocalDate pickingTime;


    /**
     * 出库类型: 1面料领料单
     */
    private Boolean outType;


    /**
     * 领料车间
     */
    private String workshop;


}
