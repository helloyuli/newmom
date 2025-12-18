package com.cnatii.mom.common.wms.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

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
public class StockReceiptModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 出库数量
     */
    private BigDecimal outboundQuantity;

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

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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

}
