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
 * WMS出入库汇总
 * </p>
 *
 * @author lfh
 * @since 2024-06-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OutInReceipt extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 仓库id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 仓库id
     */
    private String warehouseId;

    /**
     * 库区id
     */
    private String warehouseAreaId;

    /**
     * 库位id
     */
    private String warehouseLocationId;

    /**
     * 入库数量
     */
    private BigDecimal inputQuantity;

    /**
     * 出库数量
     */
    private BigDecimal outQuantity;

    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 缸号
     */
    private String dyelot;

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
     * 包装信息
     */
    private String packaging;

    /**
     * 等级(ABCD)
     */
    private String grade;

    /**
     * 单位
     */
    private String unit;

    /**
     * 物料类型
     */
    private String materialType;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 供应商名称
     */
    private String customer;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 卷号
     */
    private String volumeNumber;

}
