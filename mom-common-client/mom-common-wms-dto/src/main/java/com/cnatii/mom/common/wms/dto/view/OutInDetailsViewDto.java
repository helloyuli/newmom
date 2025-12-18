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
 * 出入库明细DTO
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OutInDetailsViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 出入库明细id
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
    private String warehouseAreaId;

    /**
     * 库区名称
     */
    private String warehouseAreaName;

    /**
     * 库位id
     */
    private String warehouseLocationId;

    /**
     * 库位名称
     */
    private String warehouseLocationName;

    /**
     * 操作数量
     */
    private BigDecimal operationsQuantity;

    /**
     * 出入库标识(0:入库 1:出库)
     */
    private Integer inoutStatus;

    /**
     * 出入库标识Name
     */
    private String inoutStatusName;

    /**
     * 出入库类型(数据字典)
     */
    private String inoutReceiptType;

    /**
     * 出入库类型(数据字典)Name
     */
    private String inoutReceiptTypeName;

    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 缸号
     */
    private String dyelot;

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
     * 单位
     */
    private String unit;

    /**
     * 物料类型
     */
    private String materialType;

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
    private Byte delFlag;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 库存详细id
     */
    private String stockDetailsReceiptId;


}
