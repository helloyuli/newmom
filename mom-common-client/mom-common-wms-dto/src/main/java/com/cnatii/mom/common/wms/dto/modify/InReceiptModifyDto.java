package com.cnatii.mom.common.wms.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * WMS入库单主表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InReceiptModifyDto implements Serializable {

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
     * 入库单id
     */
    private String id;

    /**
     * 入库单id集合
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;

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

    /**
     * 发货单id
     */
    private String shippingOrderId;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

}
