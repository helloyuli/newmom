package com.cnatii.mom.wms.entity;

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
 * 库存详情表
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class StockDetailsReceipt extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 库存详情id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 库存主表id
     */
    private String stockReceiptId;


    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;


    /**
     * 缸号
     */
    private String deliveryDyelot;


    /**
     * 颜色
     */
    private String color;


    /**
     * 门幅
     */
    private String width;


    /**
     * 克重
     */
    private String gram;


    /**
     * 单位
     */
    private String unit;


    /**
     * 物料类型
     */
    private String materialType;


    /**
     * 卷号
     */
    private String volumeNumber;


    /**
     * 入库单id
     */
    private String inReceiptId;


    /**
     * 备注
     */
    private String remarks;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

    /**
     * 是否生成退货标识(0:否 1:是)
     */
    private Integer returnStatus;


}
