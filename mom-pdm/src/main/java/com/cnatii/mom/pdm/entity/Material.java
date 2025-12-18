package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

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
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * pdm物料档案
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Material extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 物料档案主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 物料id
     */
    private String dataMaterialId;


    /**
     * 物料代码
     */
    private String materialCode;


    /**
     * 物料名称
     */
    private String materialName;


    /**
     * 供应商主键
     */
    private String customerId;


    /**
     * 供应商名称
     */
    private String customerName;


    /**
     * 颜色
     */
    private String color;


    /**
     * 库存数量
     */
    private Integer inventoryNumber;


    /**
     * 计量单位
     */
    private String unit;


    /**
     * 计量单位名称
     */
    private String unitName;


    /**
     * 采购单位
     */
    private String purchaseUnit;


    /**
     * 规格
     */
    private String specs;


    /**
     * 入库来源类型(1-采购入库 5-其他)
     */
    private Integer sourceType;


    /**
     * 大类名称
     */
    private String bigCategoryName;


    /**
     * 备注
     */
    private String memo;


    /**
     * 功能性
     */
    private String functionality;


    /**
     * 后整理
     */
    private String fabricFinish;


    /**
     * 阶段
     */
    private String stageDetailCode;


    /**
     * 库存数量
     */
    private String stockQty;


    /**
     * 物料编号,物料名称,颜色,后整理,功能性,阶段汇总
     */
    private String combinationSummary;


    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
