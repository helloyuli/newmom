package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.*;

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
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * WMS入库单主表
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InReceipt extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 入库单id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 收货单主键
     */
    private String deliveryId;

    /**
     * 入库单编号
     */
    private String inReceiptCode;

    /**
     * 入库类型
     */
    private String inReceiptType;

    /**
     * 入库数量
     */
    private BigDecimal inQuantity;

    /**
     * 免费入库数量
     */
    private BigDecimal freeInQuantity;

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
     * 入库状态
     */
    private Integer inStatus;

    /**
     * 入库时间
     */
    private LocalDateTime inTime;

    /**
     * 入库人
     */
    private String inUserName;

    /**
     * 入库人id
     */
    private String inUserId;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 检验按钮状态(1:可用 0:不可用)
     */
    private Integer btnsStatus;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 发货单id
     */
    private String shippingOrderId;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

}
