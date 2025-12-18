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
 * 库存详情表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StockDetailsReceiptViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 库存详情id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 库存主表id
     */
    private String stockReceiptId;

    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 缸号
     */
    private String deliveryDyelot;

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
     * 物料类型
     */
    private String materialType;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 入库单id
     */
    private String inReceiptId;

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
     * 调拨数量
     */
    private BigDecimal transferQuantity;

    /**
     * 关联采购行号
     */
    private String procureBatchCode;


    /**
     * 出库数量
     */
    private BigDecimal outboundQuantity;

    /**
     * 品名
     */
    private String styleClassifyName;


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
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

    /**
     * 供应商
     */
    private String customer;

    /**
     * 外观检验结果(1:合格2:不合格3:让步接收)
     */
    private String appearanceQualityResult;

    /**
     * 外观处理方式
     */
    private String appearanceQualityDispose;

    /**
     * 异常分类(来源:数据字典)1,2,3
     */
    private String abnormalClassification;

    /**
     * '外观处理方式'
     */
    private String abnormalDescription;

    /**
     * 理化检验结果(1:合格2:不合格)
     */
    private String chemicalQualityResult;

    /**
     * 理化处理方式
     */
    private String chemicalQualityDispose;

    /**
     * 关联采购订单编号
     */
    private String procureCode;

    /**
     * 是否生成退货标识(0:否 1:是)
     */
    private Integer returnStatus;
}
