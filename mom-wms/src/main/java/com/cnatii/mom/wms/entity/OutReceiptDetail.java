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
 * 出库单明细
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OutReceiptDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 出库单明细id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 出库单id
     */
    private String outReceiptId;

    /**
     * 缸号
     */
    private String deliveryDyelot;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 剩余数量
     */
    private BigDecimal spareQuantity;

    /**
     * 出库数量
     */
    private BigDecimal outQuantity;

    /**
     * 货号
     */
    private String articleNo;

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
     * 包装信息
     */
    private String packaging;

    /**
     * 等级(ABCD)
     */
    private String grade;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

}
