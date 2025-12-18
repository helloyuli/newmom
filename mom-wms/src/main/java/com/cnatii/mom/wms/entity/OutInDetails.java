package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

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
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 出入库明细
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OutInDetails extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 出入库明细id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 操作数量
     */
    private BigDecimal operationsQuantity;

    /**
     * 出入库标识(0:入库 1:出库)
     */
    private Integer inoutStatus;

    /**
     * 出入库类型(数据字典)
     */
    private String inoutReceiptType;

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
     * 卷号
     */
    private String volumeNumber;

    /**
     * 库存详细id
     */
    private String stockDetailsReceiptId;

}
