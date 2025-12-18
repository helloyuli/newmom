package com.cnatii.mom.common.wms.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * WMS库存表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StockReceiptViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 库存id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 仓库id
     */
    private String warehouseId;

    /**
     * 仓库名称
     */
    private String warehouseName;

    /**
     * 库区id
     */
    private String areaId;

    /**
     * 库区名称
     */
    private String areaName;

    /**
     * 库位id
     */
    private String locationId;

    /**
     * 库位名称
     */
    private String locationName;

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
     * 款式id
     */
    private String modelId;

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

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 出库数量
     */
    private BigDecimal outboundQuantity;

    /**
     * 调拨数量
     */
    private BigDecimal transferQuantity;

    /**
     * 库存年龄 = 入库时间与当前时间差
     */
    private long stockAge;

    /**
     * 盘点人名称
     */
    private String stockTakingName;

    /*
     * 盘点时间
     */
    private LocalDateTime stockTakingTime;

    /**
     * 盘点库存
     */
    private BigDecimal stocktakingQuantity;
}
