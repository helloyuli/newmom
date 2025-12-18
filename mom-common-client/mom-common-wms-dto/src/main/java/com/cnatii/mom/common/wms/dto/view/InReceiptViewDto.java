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
public class InReceiptViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 入库单id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 收货单主键
     */
    private String deliveryId;

    /**
     * 收货单号
     */
    private String deliveryNo;

    /**
     * 入库单编号
     */
    private String inReceiptCode;

    /**
     * 入库类型
     */
    private String inReceiptType;

    /**
     * 入库类型Name
     */
    private String inReceiptTypeName;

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
     * 仓库名称Name
     */
    private String warehouseName;

    /**
     * 库区主键
     */
    private String areaId;

    /**
     * 库区名称Name
     */
    private String areaName;

    /**
     * 库位主键
     */
    private String locationId;

    /**
     * 库位名称Name
     */
    private String locationName;

    /**
     * 入库状态
     */
    private Integer inStatus;

    /**
     * 入库状态Name
     */
    private String inStatusName;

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
     * 关联采购订单编号
     */
    private String procureCode;

    /**
     * 关联采购订单批次号
     */
    private String procureBatchCode;

    /**
     * 缸号
     */
    private String deliveryDyelot;

    /**
     * 收货数量
     */
    private BigDecimal deliverySum;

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
     * 价格
     */
    private BigDecimal price;

    /**
     * 单位
     */
    private String unit;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料类型
     */
    private String materialType;

    /**
     * 物料类型Name (1:面料 2:辅料)
     */
    private String materialTypeName;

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
     * 发货人
     */
    private String deliveryShipper;

    /**
     * 发货时间
     */
    private LocalDateTime deliveryTime;

    /**
     * 发货单id
     */
    private String shippingOrderId;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

    /**
     * 外观检验结果Name(1:合格2:不合格3:让步接收)
     */
    private String appearanceQualityResultName;

    /**
     * 外观检验状态Name(1:已检验0:未检验)
     */
    private String appearanceQualityStatusName;

    /**
     * 理化检验状态Name(1:已检验0:未检验
     */
    private String chemicalQualityStatusName;

    /**
     * 理化检验结果Name(1:合格2:不合格)
     */
    private String chemicalQualityResultName;

}
