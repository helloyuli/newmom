package com.cnatii.mom.wms.entity;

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
 * 面料调整单
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class FabricAdjustment extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 面料调整单id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 调整单号
     */
    private String adjustNumber;


    /**
     * 商品编号
     */
    private String productCode;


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
     * 物料类型
     */
    private String materialType;


    /**
     * 供应商名称
     */
    private String customer;


    /**
     * 缸号
     */
    private String deliveryDyelot;


    /**
     * 卷号
     */
    private String volumeNumber;


    /**
     * 原款号
     */
    private String oldModelCode;


    /**
     * 现款号
     */
    private String newModelCode;


}
