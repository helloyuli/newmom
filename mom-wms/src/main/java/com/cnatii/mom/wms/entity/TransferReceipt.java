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
 * 物料调拨单
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class TransferReceipt extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 物料调拨单id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 调出物料库存id
     */
    private String stockDetailsReceiptId;


    /**
     * 调拨单编号
     */
    private String transferOrderNumber;


    /**
     * 物料编号
     */
    private String materialCode;


    /**
     * 物料名称
     */
    private String materialName;


    /**
     * 物料类型
     */
    private String materialType;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String color;


    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;


    /**
     * 调拨数量
     */
    private BigDecimal transferQuantity;


    /**
     * 调拨款号
     */
    private String transferModelCode;


    /**
     * 调拨货号
     */
    private String transferArticleNo;


    /**
     * 调拨审核状态(0:待审核 1:已审核)
     */
    private Integer transferStatus;


    /**
     * 调拨审核结果(0:不通过 1:通过)
     */
    private Integer transferResult;


    /**
     * 审核人
     */
    private String reviewedBy;


    /**
     * 审核时间
     */
    private LocalDateTime auditTime;


    /**
     * 备注
     */
    private String remarks;


}
