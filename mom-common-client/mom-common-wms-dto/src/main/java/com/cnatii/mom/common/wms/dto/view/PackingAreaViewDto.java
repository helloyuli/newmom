package com.cnatii.mom.common.wms.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 成品仓装箱区表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PackingAreaViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 箱码状态
     */
    private String caseCodeStatus;

    /**
     * 装箱类型
     */
    private String packingType;

    /**
     * 箱码
     */
    private String caseCode;

    /**
     * 采购订单号
     */
    private String poNum;

    /**
     * 行号
     */
    private String rowNo;

    /**
     * 箱号
     */
    private Integer caseNo;

    /**
     * 品名主键
     */
    private String styleClassifyId;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 箱规
     */
    private String boxGauge;

    /**
     * 装箱量
     */
    private Integer packingQuantity;

    /**
     * 总装箱量
     */
    private Integer totalPackingQuantity;

    /**
     * 衣服条形码
     */
    private String clothingBarcode;

    /**
     * 重量
     */
    private BigDecimal weight;

    /**
     * 装箱日期
     */
    private LocalDate packingDate;

    /**
     * 入库状态(0-未入库|1-待入库|2-已入库)
     */
    private Integer stockStatus;

    /**
     * 入库状态名称
     */
    private String stockStatusName;


    /**
     * 出库状态(0-待出库|1-已出库)
     */
    private Boolean outStatus;

    /**
     * 出货状态(0-待出货|1-已出货)
     */
    private Boolean shippingStatus;


    /**
     * 出库件数
     */
    private Integer outQuantity;

    /**
     * 出货日期
     */
    private LocalDate shippingDate;

    /**
     * 入库日期
     */
    private LocalDate receiptDate;


    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 总箱数
     */
    private Integer totalCaseNum;

    /**
     * 入库箱数
     */
    private Integer receiptCaseNum;

    /**
     * 出库箱数
     */
    private Integer outboundCaseNum;

    /**
     * 入库件数
     */
    private Integer receiptQuantity;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 库区主键
     */
    private String warehouseAreaId;

    /**
     * 库区名称
     */
    private String warehouseAreaName;

}
