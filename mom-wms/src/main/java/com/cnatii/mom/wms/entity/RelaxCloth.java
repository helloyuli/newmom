package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDate;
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
 * WMS松布管理
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RelaxCloth extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 松布管理id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 出库单ID
     */
    private String outReceiptId;

    /**
     * 领料单明细主键
     */
    private String fabricPickingDetailId;

    /**
     * 松布单号
     */
    private String relaxClothCode;

    /**
     * 关联裁剪计划单号
     */
    private String cropCode;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 单位
     */
    private String unit;

    /**
     * 松布天数
     */
    private Integer relaxClothDays;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 松布状态(0:未松布 1:已松布 2:未完成)
     */
    private Integer relaxClothResultStatus;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 应用码数
     */
    private BigDecimal appNumber;

    /**
     * 领料日期
     */
    private LocalDate pickingTime;

    /**
     * 松布日期
     */
    private LocalDateTime relaxClothTime;

    /**
     * 松布未完成原因
     */
    private String reason;
}
