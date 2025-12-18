package com.cnatii.mom.common.wms.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
public class PackingAreaModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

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
     * 库区主键
     */
    private String warehouseAreaId;

    /**
     * 库区名称
     */
    private String warehouseAreaName;

    /**
     * 出货日期
     */
    private LocalDate shippingDate;

    /**
     * 入库日期
     */
    private LocalDate receiptDate;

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
