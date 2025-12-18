package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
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
 * 裁片验片退供应商
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class DispatchReturnSupplier extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 菲票包码ID
     */
    private String instructFormPrintId;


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
     * 尺码
     */
    private String measures;


    /**
     * 颜色
     */
    private String color;


    /**
     * 布种
     */
    private String partCode;


    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 款式部位主键
     */
    private String modelPartId;


    /**
     * 款式部位编码
     */
    private String modelPartCode;


    /**
     * 款式部位名称
     */
    private String modelPartName;


    /**
     * 供应商ID
     */
    private String customerId;


    /**
     * 供应商名称
     */
    private String customerName;


    /**
     * 床次
     */
    private Integer bedNumber;


    /**
     * 件数
     */
    private Integer number;


    /**
     * 顺序号
     */
    private Integer nextId;


    /**
     * 编码
     */
    private String code;

    /**
     * 退供发出状态(0-发出|1-回收)
     */
    private Boolean fallbackStatus;


}
