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
 * 出库单明细DTO
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OutReceiptDetailViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 出库单明细id
     */
    private String id;

    /**
     * 出库单id
     */
    private String outReceiptId;

    /**
     * 租户ID
     */
    private String tenantId;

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
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 行号
     */
    private String rowNo;

}
