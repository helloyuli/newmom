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
 * WMS出入库汇总DTO
 * </p>
 *
 * @author lfh
 * @since 2024-06-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OutInReceiptModifyDto implements Serializable {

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
     * 仓库id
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
    private String warehouseAreaId;

    /**
     * 库位id
     */
    private String warehouseLocationId;

    /**
     * 入库数量
     */
    private BigDecimal inputQuantity;

    /**
     * 出库数量
     */
    private BigDecimal outQuantity;

    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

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

}
