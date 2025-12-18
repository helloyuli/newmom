package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * WMS库存表
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class StockReceipt extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 库存id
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
    private String areaId;

    /**
     * 库位id
     */
    private String locationId;

    /**
     * 最低库存
     */
    private BigDecimal minStock;

    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 最高库存
     */
    private BigDecimal maxStock;

    /**
     * 入库人
     */
    private String inputUserName;

    /**
     * 入库人id
     */
    private String inputUserId;

    /**
     * 入库时间
     */
    private LocalDateTime inputTime;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 缸号
     */
    private String deliveryDyelot;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 物料类型
     */
    private String materialType;

    /**
     * 供应商名称
     */
    private String customer;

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
     * 备注
     */
    private String remarks;

}
