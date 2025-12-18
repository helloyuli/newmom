package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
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


import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * WMS出库单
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
public class OutReceipt extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 出库单id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 出库单编号
     */
    private String outReceiptCode;

    /**
     * 出库类型
     */
    private String outReceiptType;

    /**
     * 仓库主键
     */
    private String warehouseId;

    /**
     * 库区主键
     */
    private String areaId;

    /**
     * 库位主键
     */
    private String locationId;

    /**
     * 松布状态(0:未松布 1:已松布 2:未完成)
     */
    private Integer relaxClothResultStatus;

    /**
     * 出库状态
     */
    private Boolean outStatus;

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
     * 物料名称
     */
    private String materialName;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 出库人
     */
    private String outUser;

    /**
     * 出库时间
     */
    private LocalDateTime outTime;

    /**
     * 出库人id
     */
    private String outUserId;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 面料领料单id
     */
    private String fabricPickingId;

    /**
     * 裁剪指令单id
     */
    private String instructFormId;

    /**
     * 颜色
     */
    private String color;

    /**
     * 领料日期
     */
    private LocalDate pickingTime;

    /**
     * 领料单汇总主表主键
     */
    private String fabricPickingHeaderId;


}
